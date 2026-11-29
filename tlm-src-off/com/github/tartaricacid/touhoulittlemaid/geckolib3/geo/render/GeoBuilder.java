/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3f
 */
package com.github.tartaricacid.touhoulittlemaid.geckolib3.geo.render;

import com.github.tartaricacid.touhoulittlemaid.geckolib3.geo.raw.pojo.Bone;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.geo.raw.pojo.Cube;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.geo.raw.pojo.ModelProperties;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.geo.raw.tree.RawBoneGroup;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.geo.raw.tree.RawGeometryTree;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.geo.render.IGeoBuilder;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.geo.render.built.GeoBone;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.geo.render.built.GeoMesh;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.geo.render.built.GeoModel;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.util.VectorUtils;
import java.util.ArrayList;
import org.joml.Vector3f;

public class GeoBuilder
implements IGeoBuilder {
    private static final IGeoBuilder DEFAULT_BUILDER = new GeoBuilder();

    public static IGeoBuilder getGeoBuilder() {
        return DEFAULT_BUILDER;
    }

    @Override
    public GeoModel constructGeoModel(RawGeometryTree geometryTree) {
        ArrayList<GeoBone> topLevelBones = new ArrayList<GeoBone>();
        for (RawBoneGroup rawBone : geometryTree.topLevelBones.values()) {
            GeoBone bone = this.constructBone(rawBone, geometryTree.properties, 0);
            topLevelBones.add(bone);
        }
        return new GeoModel(topLevelBones, geometryTree.properties);
    }

    public GeoBone constructBone(RawBoneGroup bone, ModelProperties properties, int depth) {
        Bone rawBone = bone.selfBone;
        Vector3f rotation = VectorUtils.convertDoubleToFloat(VectorUtils.fromArray(rawBone.getRotation()));
        Vector3f pivot = VectorUtils.convertDoubleToFloat(VectorUtils.fromArray(rawBone.getPivot()));
        rotation.mul(-1.0f, -1.0f, 1.0f);
        Cube[] cubes = rawBone.getCubes();
        GeoMesh.GeoMeshBuilder meshBuilder = new GeoMesh.GeoMeshBuilder(cubes == null ? 0 : cubes.length);
        if (cubes != null) {
            for (int i = 0; i < cubes.length; ++i) {
                meshBuilder.addCube(cubes[i], properties, rawBone.getInflate() == null ? 0.0 : rawBone.getInflate(), rawBone.getMirror());
            }
        }
        GeoMesh mesh = meshBuilder.build();
        ArrayList<GeoBone> children = new ArrayList<GeoBone>();
        for (RawBoneGroup child : bone.children.values()) {
            children.add(this.constructBone(child, properties, depth + 1));
        }
        GeoBone geoBone = new GeoBone(children, rawBone.getName(), new Vector3f(-pivot.x, pivot.y, pivot.z), new Vector3f((float)Math.toRadians(rotation.x()), (float)Math.toRadians(rotation.y()), (float)Math.toRadians(rotation.z())), mesh, rawBone.getMirror(), rawBone.getInflate(), rawBone.getNeverRender(), rawBone.getReset());
        for (GeoBone child : children) {
            child.setParent(geoBone);
        }
        return geoBone;
    }
}

