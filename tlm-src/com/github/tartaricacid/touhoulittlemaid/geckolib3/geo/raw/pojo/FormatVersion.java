/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonDeserializationContext
 *  com.google.gson.JsonDeserializer
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonParseException
 *  com.google.gson.JsonPrimitive
 *  com.google.gson.JsonSerializationContext
 *  com.google.gson.JsonSerializer
 *  com.google.gson.annotations.JsonAdapter
 *  org.apache.maven.artifact.versioning.ArtifactVersion
 *  org.apache.maven.artifact.versioning.DefaultArtifactVersion
 *  org.apache.maven.artifact.versioning.InvalidVersionSpecificationException
 *  org.apache.maven.artifact.versioning.VersionRange
 */
package com.github.tartaricacid.touhoulittlemaid.geckolib3.geo.raw.pojo;

import com.github.tartaricacid.touhoulittlemaid.TouhouLittleMaid;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import com.google.gson.annotations.JsonAdapter;
import java.io.IOException;
import java.lang.reflect.Type;
import org.apache.maven.artifact.versioning.ArtifactVersion;
import org.apache.maven.artifact.versioning.DefaultArtifactVersion;
import org.apache.maven.artifact.versioning.InvalidVersionSpecificationException;
import org.apache.maven.artifact.versioning.VersionRange;

@JsonAdapter(value=Serializer.class)
public enum FormatVersion {
    LEGACY("[1.10.0]"),
    NEW("[1.12.0,)");

    private final VersionRange versionRange;

    private FormatVersion(String version) {
        this.versionRange = FormatVersion.createFromVersionSpec(version);
    }

    public static FormatVersion forValue(String value) throws IOException {
        DefaultArtifactVersion inputVersion = new DefaultArtifactVersion(value);
        if (FormatVersion.NEW.versionRange.containsVersion((ArtifactVersion)inputVersion)) {
            return NEW;
        }
        return LEGACY;
    }

    public String toValue() {
        return switch (this) {
            default -> throw new IncompatibleClassChangeError();
            case LEGACY -> "1.10.0";
            case NEW -> "1.12.0";
        };
    }

    private static VersionRange createFromVersionSpec(String spec) {
        try {
            return VersionRange.createFromVersionSpec((String)spec);
        }
        catch (InvalidVersionSpecificationException e) {
            TouhouLittleMaid.LOGGER.fatal("Failed to parse version spec {}", (Object)spec, (Object)e);
            throw new RuntimeException("Failed to parse spec", e);
        }
    }

    protected static class Serializer
    implements JsonSerializer<FormatVersion>,
    JsonDeserializer<FormatVersion> {
        protected Serializer() {
        }

        public FormatVersion deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) throws JsonParseException {
            try {
                return FormatVersion.forValue(json.getAsString());
            }
            catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        public JsonElement serialize(FormatVersion src, Type typeOfSrc, JsonSerializationContext context) {
            return new JsonPrimitive(src.toValue());
        }
    }
}

