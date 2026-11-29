/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.libs.snakeyaml.serializer;

import com.github.tartaricacid.touhoulittlemaid.libs.snakeyaml.DumperOptions;
import com.github.tartaricacid.touhoulittlemaid.libs.snakeyaml.comments.CommentLine;
import com.github.tartaricacid.touhoulittlemaid.libs.snakeyaml.emitter.Emitable;
import com.github.tartaricacid.touhoulittlemaid.libs.snakeyaml.events.AliasEvent;
import com.github.tartaricacid.touhoulittlemaid.libs.snakeyaml.events.CommentEvent;
import com.github.tartaricacid.touhoulittlemaid.libs.snakeyaml.events.DocumentEndEvent;
import com.github.tartaricacid.touhoulittlemaid.libs.snakeyaml.events.DocumentStartEvent;
import com.github.tartaricacid.touhoulittlemaid.libs.snakeyaml.events.ImplicitTuple;
import com.github.tartaricacid.touhoulittlemaid.libs.snakeyaml.events.MappingEndEvent;
import com.github.tartaricacid.touhoulittlemaid.libs.snakeyaml.events.MappingStartEvent;
import com.github.tartaricacid.touhoulittlemaid.libs.snakeyaml.events.ScalarEvent;
import com.github.tartaricacid.touhoulittlemaid.libs.snakeyaml.events.SequenceEndEvent;
import com.github.tartaricacid.touhoulittlemaid.libs.snakeyaml.events.SequenceStartEvent;
import com.github.tartaricacid.touhoulittlemaid.libs.snakeyaml.events.StreamEndEvent;
import com.github.tartaricacid.touhoulittlemaid.libs.snakeyaml.events.StreamStartEvent;
import com.github.tartaricacid.touhoulittlemaid.libs.snakeyaml.nodes.AnchorNode;
import com.github.tartaricacid.touhoulittlemaid.libs.snakeyaml.nodes.MappingNode;
import com.github.tartaricacid.touhoulittlemaid.libs.snakeyaml.nodes.Node;
import com.github.tartaricacid.touhoulittlemaid.libs.snakeyaml.nodes.NodeId;
import com.github.tartaricacid.touhoulittlemaid.libs.snakeyaml.nodes.NodeTuple;
import com.github.tartaricacid.touhoulittlemaid.libs.snakeyaml.nodes.ScalarNode;
import com.github.tartaricacid.touhoulittlemaid.libs.snakeyaml.nodes.SequenceNode;
import com.github.tartaricacid.touhoulittlemaid.libs.snakeyaml.nodes.Tag;
import com.github.tartaricacid.touhoulittlemaid.libs.snakeyaml.resolver.Resolver;
import com.github.tartaricacid.touhoulittlemaid.libs.snakeyaml.serializer.AnchorGenerator;
import com.github.tartaricacid.touhoulittlemaid.libs.snakeyaml.serializer.SerializerException;
import com.github.tartaricacid.touhoulittlemaid.libs.snakeyaml.util.MergeUtils;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class Serializer {
    private final Emitable emitter;
    private final Resolver resolver;
    private final boolean explicitStart;
    private final boolean explicitEnd;
    private DumperOptions.Version useVersion;
    private final Map<String, String> useTags;
    private final Set<Node> serializedNodes;
    private final Map<Node, String> anchors;
    private final AnchorGenerator anchorGenerator;
    private Boolean closed;
    private final Tag explicitRoot;
    private final boolean dereferenceAliases;
    private final Set<Node> recursive;
    private final MergeUtils mergeUtils;

    public Serializer(Emitable emitter, Resolver resolver, DumperOptions opts, Tag rootTag) {
        if (emitter == null) {
            throw new NullPointerException("Emitter must  be provided");
        }
        if (resolver == null) {
            throw new NullPointerException("Resolver must  be provided");
        }
        if (opts == null) {
            throw new NullPointerException("DumperOptions must  be provided");
        }
        this.emitter = emitter;
        this.resolver = resolver;
        this.explicitStart = opts.isExplicitStart();
        this.explicitEnd = opts.isExplicitEnd();
        if (opts.getVersion() != null) {
            this.useVersion = opts.getVersion();
        }
        this.useTags = opts.getTags();
        this.serializedNodes = new HashSet<Node>();
        this.anchors = new HashMap<Node, String>();
        this.anchorGenerator = opts.getAnchorGenerator();
        this.dereferenceAliases = opts.isDereferenceAliases();
        this.recursive = Collections.newSetFromMap(new IdentityHashMap());
        this.closed = null;
        this.explicitRoot = rootTag;
        this.mergeUtils = new MergeUtils(){

            @Override
            public MappingNode asMappingNode(Node node) {
                if (node instanceof MappingNode) {
                    return (MappingNode)node;
                }
                throw new SerializerException("expecting MappingNode while processing merge.");
            }
        };
    }

    public void open() throws IOException {
        if (this.closed != null) {
            if (Boolean.TRUE.equals(this.closed)) {
                throw new SerializerException("serializer is closed");
            }
            throw new SerializerException("serializer is already opened");
        }
        this.emitter.emit(new StreamStartEvent(null, null));
        this.closed = Boolean.FALSE;
    }

    public void close() throws IOException {
        if (this.closed == null) {
            throw new SerializerException("serializer is not opened");
        }
        if (!Boolean.TRUE.equals(this.closed)) {
            this.emitter.emit(new StreamEndEvent(null, null));
            this.closed = Boolean.TRUE;
            this.serializedNodes.clear();
            this.anchors.clear();
            this.recursive.clear();
        }
    }

    public void serialize(Node node) throws IOException {
        if (this.closed == null) {
            throw new SerializerException("serializer is not opened");
        }
        if (this.closed.booleanValue()) {
            throw new SerializerException("serializer is closed");
        }
        this.emitter.emit(new DocumentStartEvent(null, null, this.explicitStart, this.useVersion, this.useTags));
        this.anchorNode(node);
        if (this.explicitRoot != null) {
            node.setTag(this.explicitRoot);
        }
        this.serializeNode(node, null);
        this.emitter.emit(new DocumentEndEvent(null, null, this.explicitEnd));
        this.serializedNodes.clear();
        this.anchors.clear();
        this.recursive.clear();
    }

    private void anchorNode(Node node) {
        if (node.getNodeId() == NodeId.anchor) {
            node = ((AnchorNode)node).getRealNode();
        }
        if (this.anchors.containsKey(node)) {
            String anchor = this.anchors.get(node);
            if (null == anchor) {
                anchor = this.anchorGenerator.nextAnchor(node);
                this.anchors.put(node, anchor);
            }
        } else {
            this.anchors.put(node, node.getAnchor() != null ? this.anchorGenerator.nextAnchor(node) : null);
            switch (node.getNodeId()) {
                case sequence: {
                    SequenceNode seqNode = (SequenceNode)node;
                    List<Node> list = seqNode.getValue();
                    for (Node item : list) {
                        this.anchorNode(item);
                    }
                    break;
                }
                case mapping: {
                    MappingNode mnode = (MappingNode)node;
                    List<NodeTuple> map = mnode.getValue();
                    for (NodeTuple object : map) {
                        Node key = object.getKeyNode();
                        Node value = object.getValueNode();
                        this.anchorNode(key);
                        this.anchorNode(value);
                    }
                    break;
                }
            }
        }
    }

    private void serializeNode(Node node, Node parent) throws IOException {
        String tAlias;
        if (node.getNodeId() == NodeId.anchor) {
            node = ((AnchorNode)node).getRealNode();
        }
        if (this.dereferenceAliases && this.recursive.contains(node)) {
            throw new SerializerException("Cannot dereferenceAliases for recursive structures.");
        }
        this.recursive.add(node);
        String string = tAlias = !this.dereferenceAliases ? this.anchors.get(node) : null;
        if (!this.dereferenceAliases && this.serializedNodes.contains(node)) {
            this.emitter.emit(new AliasEvent(tAlias, null, null));
        } else {
            this.serializedNodes.add(node);
            switch (node.getNodeId()) {
                case scalar: {
                    ScalarNode scalarNode = (ScalarNode)node;
                    this.serializeComments(node.getBlockComments());
                    Tag detectedTag = this.resolver.resolve(NodeId.scalar, scalarNode.getValue(), true);
                    Tag defaultTag = this.resolver.resolve(NodeId.scalar, scalarNode.getValue(), false);
                    ImplicitTuple tuple = new ImplicitTuple(node.getTag().equals(detectedTag), node.getTag().equals(defaultTag));
                    ScalarEvent event = new ScalarEvent(tAlias, node.getTag().getValue(), tuple, scalarNode.getValue(), null, null, scalarNode.getScalarStyle());
                    this.emitter.emit(event);
                    this.serializeComments(node.getInLineComments());
                    this.serializeComments(node.getEndComments());
                    break;
                }
                case sequence: {
                    SequenceNode seqNode = (SequenceNode)node;
                    this.serializeComments(node.getBlockComments());
                    boolean implicitS = node.getTag().equals(this.resolver.resolve(NodeId.sequence, null, true));
                    this.emitter.emit(new SequenceStartEvent(tAlias, node.getTag().getValue(), implicitS, null, null, seqNode.getFlowStyle()));
                    List<Node> list = seqNode.getValue();
                    for (Node item : list) {
                        this.serializeNode(item, node);
                    }
                    this.emitter.emit(new SequenceEndEvent(null, null));
                    this.serializeComments(node.getInLineComments());
                    this.serializeComments(node.getEndComments());
                    break;
                }
                default: {
                    this.serializeComments(node.getBlockComments());
                    if (node.getTag() == Tag.COMMENT) break;
                    Tag implicitTag = this.resolver.resolve(NodeId.mapping, null, true);
                    boolean implicitM = node.getTag().equals(implicitTag);
                    MappingNode mnode = (MappingNode)node;
                    List<NodeTuple> map = mnode.getValue();
                    if (this.dereferenceAliases && mnode.isMerged()) {
                        map = this.mergeUtils.flatten(mnode);
                    }
                    this.emitter.emit(new MappingStartEvent(tAlias, mnode.getTag().getValue(), implicitM, null, null, mnode.getFlowStyle()));
                    for (NodeTuple row : map) {
                        Node key = row.getKeyNode();
                        Node value = row.getValueNode();
                        this.serializeNode(key, mnode);
                        this.serializeNode(value, mnode);
                    }
                    this.emitter.emit(new MappingEndEvent(null, null));
                    this.serializeComments(node.getInLineComments());
                    this.serializeComments(node.getEndComments());
                }
            }
        }
        this.recursive.remove(node);
    }

    private void serializeComments(List<CommentLine> comments) throws IOException {
        if (comments == null) {
            return;
        }
        for (CommentLine line : comments) {
            CommentEvent commentEvent = new CommentEvent(line.getCommentType(), line.getValue(), line.getStartMark(), line.getEndMark());
            this.emitter.emit(commentEvent);
        }
    }
}

