/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonPrimitive
 *  javax.annotation.Nullable
 */
package com.github.tartaricacid.touhoulittlemaid.geckolib3.util.json;

import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.keyframe.bone.EasingType;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.keyframe.bone.RawBoneKeyFrame;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.MolangParser;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.value.IValue;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.util.AnimationUtils;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import javax.annotation.Nullable;

public class JsonKeyFrameUtils {
    public static void getKeyFrames(List<RawBoneKeyFrame> boneKeyFrames, @Nullable JsonElement element, MolangParser parser) throws NumberFormatException {
        if (element == null) {
            return;
        }
        if (element.isJsonPrimitive() || element.isJsonArray()) {
            RawBoneKeyFrame keyframe = new RawBoneKeyFrame();
            keyframe.startTick = 0.0;
            JsonKeyFrameUtils.readPreKeyFrame(element, keyframe, parser);
            boneKeyFrames.add(keyframe);
            return;
        }
        if (!element.isJsonObject()) {
            return;
        }
        JsonObject obj = element.getAsJsonObject();
        for (String time : obj.keySet()) {
            RawBoneKeyFrame keyframe = new RawBoneKeyFrame();
            keyframe.startTick = AnimationUtils.convertSecondsToTicks(Double.parseDouble(time));
            JsonElement item = obj.get(time);
            if (item.isJsonPrimitive() || item.isJsonArray()) {
                JsonKeyFrameUtils.readPreKeyFrame(item, keyframe, parser);
            } else if (item.isJsonObject()) {
                JsonObject jsonObject = item.getAsJsonObject();
                if (jsonObject.has("vector")) {
                    JsonElement vector = jsonObject.get("vector");
                    JsonElement easing = jsonObject.get("easing");
                    JsonKeyFrameUtils.readPreKeyFrame(vector, keyframe, parser);
                    JsonKeyFrameUtils.tryGetEasingType(easing, keyframe);
                } else {
                    JsonElement pre = jsonObject.get("pre");
                    JsonElement post = jsonObject.get("post");
                    JsonElement easing = jsonObject.get("lerp_mode");
                    if (pre != null && post != null) {
                        JsonKeyFrameUtils.readPreKeyFrame(pre, keyframe, parser);
                        JsonKeyFrameUtils.readPostKeyFrame(post, keyframe, parser);
                        keyframe.contiguous = false;
                    } else if (pre != null) {
                        JsonKeyFrameUtils.readPreKeyFrame(pre, keyframe, parser);
                    } else if (post != null) {
                        JsonKeyFrameUtils.readPreKeyFrame(post, keyframe, parser);
                    }
                    JsonKeyFrameUtils.tryGetEasingType(easing, keyframe);
                }
            }
            boneKeyFrames.add(keyframe);
        }
        boneKeyFrames.sort(Comparator.comparingDouble(k -> k.startTick));
    }

    private static void tryGetEasingType(JsonElement element, RawBoneKeyFrame keyframe) {
        if (element == null || !element.isJsonPrimitive() || !element.getAsJsonPrimitive().isString()) {
            return;
        }
        String easingTypeText = element.getAsJsonPrimitive().getAsString().toLowerCase(Locale.ENGLISH);
        if ("linear".equals(easingTypeText)) {
            keyframe.easingType = EasingType.LINEAR;
        } else if ("catmullrom".equals(easingTypeText)) {
            keyframe.easingType = EasingType.CATMULLROM;
        }
    }

    private static void readPreKeyFrame(JsonElement element, RawBoneKeyFrame keyframe, MolangParser parser) {
        if (element.isJsonPrimitive()) {
            JsonPrimitive primitive = element.getAsJsonPrimitive();
            if (primitive.isString()) {
                IValue value;
                keyframe.preXValue = value = parser.parseExpression(primitive.getAsString());
                keyframe.preYValue = value;
                keyframe.preZValue = value;
            } else if (primitive.isNumber()) {
                double value;
                keyframe.preX = value = primitive.getAsDouble();
                keyframe.preY = value;
                keyframe.preZ = value;
            }
            return;
        }
        if (element.isJsonArray()) {
            JsonArray array = element.getAsJsonArray();
            if (array.size() <= 0) {
                return;
            }
            if (array.size() >= 3) {
                JsonPrimitive xPri = array.get(0).getAsJsonPrimitive();
                JsonPrimitive yPri = array.get(1).getAsJsonPrimitive();
                JsonPrimitive zPri = array.get(2).getAsJsonPrimitive();
                if (xPri.isString()) {
                    keyframe.preXValue = parser.parseExpression(xPri.getAsString());
                } else if (xPri.isNumber()) {
                    keyframe.preX = xPri.getAsDouble();
                }
                if (yPri.isString()) {
                    keyframe.preYValue = parser.parseExpression(yPri.getAsString());
                } else if (yPri.isNumber()) {
                    keyframe.preY = yPri.getAsDouble();
                }
                if (zPri.isString()) {
                    keyframe.preZValue = parser.parseExpression(zPri.getAsString());
                } else if (zPri.isNumber()) {
                    keyframe.preZ = zPri.getAsDouble();
                }
                return;
            }
            JsonPrimitive primitive = array.get(0).getAsJsonPrimitive();
            if (primitive.isString()) {
                IValue value;
                keyframe.preXValue = value = parser.parseExpression(primitive.getAsString());
                keyframe.preYValue = value;
                keyframe.preZValue = value;
            } else if (primitive.isNumber()) {
                double value;
                keyframe.preX = value = primitive.getAsDouble();
                keyframe.preY = value;
                keyframe.preZ = value;
            }
        }
    }

    private static void readPostKeyFrame(JsonElement element, RawBoneKeyFrame keyframe, MolangParser parser) {
        if (element.isJsonPrimitive()) {
            JsonPrimitive primitive = element.getAsJsonPrimitive();
            if (primitive.isString()) {
                IValue value;
                keyframe.postXValue = value = parser.parseExpression(primitive.getAsString());
                keyframe.postYValue = value;
                keyframe.postZValue = value;
            } else if (primitive.isNumber()) {
                double value;
                keyframe.postX = value = primitive.getAsDouble();
                keyframe.postY = value;
                keyframe.postZ = value;
            }
            return;
        }
        if (element.isJsonArray()) {
            JsonArray array = element.getAsJsonArray();
            if (array.size() <= 0) {
                return;
            }
            if (array.size() >= 3) {
                JsonPrimitive xPri = array.get(0).getAsJsonPrimitive();
                JsonPrimitive yPri = array.get(1).getAsJsonPrimitive();
                JsonPrimitive zPri = array.get(2).getAsJsonPrimitive();
                if (xPri.isString()) {
                    keyframe.postXValue = parser.parseExpression(xPri.getAsString());
                } else if (xPri.isNumber()) {
                    keyframe.postX = xPri.getAsDouble();
                }
                if (yPri.isString()) {
                    keyframe.postYValue = parser.parseExpression(yPri.getAsString());
                } else if (yPri.isNumber()) {
                    keyframe.postY = yPri.getAsDouble();
                }
                if (zPri.isString()) {
                    keyframe.postZValue = parser.parseExpression(zPri.getAsString());
                } else if (zPri.isNumber()) {
                    keyframe.postZ = zPri.getAsDouble();
                }
                return;
            }
            JsonPrimitive primitive = array.get(0).getAsJsonPrimitive();
            if (primitive.isString()) {
                IValue value;
                keyframe.postXValue = value = parser.parseExpression(primitive.getAsString());
                keyframe.postYValue = value;
                keyframe.postZValue = value;
            } else if (primitive.isNumber()) {
                double value;
                keyframe.postX = value = primitive.getAsDouble();
                keyframe.postY = value;
                keyframe.postZ = value;
            }
        }
    }
}

