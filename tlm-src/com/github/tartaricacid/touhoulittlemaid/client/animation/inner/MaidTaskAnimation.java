/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.entity.Mob
 */
package com.github.tartaricacid.touhoulittlemaid.client.animation.inner;

import com.github.tartaricacid.touhoulittlemaid.api.entity.IMaid;
import com.github.tartaricacid.touhoulittlemaid.client.animation.inner.IAnimation;
import com.github.tartaricacid.touhoulittlemaid.client.animation.inner.InnerAnimation;
import com.github.tartaricacid.touhoulittlemaid.client.animation.script.ModelRendererWrapper;
import java.util.HashMap;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Mob;

public final class MaidTaskAnimation {
    public static void init() {
        InnerAnimation.INNER_ANIMATION.put(new ResourceLocation("touhou_little_maid:animation/maid/default/task/attack.js"), MaidTaskAnimation.getTaskAttack());
        InnerAnimation.INNER_ANIMATION.put(new ResourceLocation("touhou_little_maid:animation/maid/default/task/danmaku_attack.js"), MaidTaskAnimation.getTaskDanmakuAttack());
        InnerAnimation.INNER_ANIMATION.put(new ResourceLocation("touhou_little_maid:animation/maid/default/task/farm.js"), MaidTaskAnimation.getTaskFarm());
        InnerAnimation.INNER_ANIMATION.put(new ResourceLocation("touhou_little_maid:animation/maid/default/task/feed_animal.js"), MaidTaskAnimation.getTaskFeedAnimal());
        InnerAnimation.INNER_ANIMATION.put(new ResourceLocation("touhou_little_maid:animation/maid/default/task/idle.js"), MaidTaskAnimation.getTaskIdle());
        InnerAnimation.INNER_ANIMATION.put(new ResourceLocation("touhou_little_maid:animation/maid/default/task/milk.js"), MaidTaskAnimation.getTaskMilk());
        InnerAnimation.INNER_ANIMATION.put(new ResourceLocation("touhou_little_maid:animation/maid/default/task/shears.js"), MaidTaskAnimation.getTaskShears());
        InnerAnimation.INNER_ANIMATION.put(new ResourceLocation("touhou_little_maid:animation/maid/default/task/sugar_cane.js"), MaidTaskAnimation.getTaskSugarCane());
        InnerAnimation.INNER_ANIMATION.put(new ResourceLocation("touhou_little_maid:animation/maid/default/task/cocoa.js"), MaidTaskAnimation.getTaskCocoa());
        InnerAnimation.INNER_ANIMATION.put(new ResourceLocation("touhou_little_maid:animation/maid/default/task/extinguishing.js"), MaidTaskAnimation.getTaskExtinguishing());
        InnerAnimation.INNER_ANIMATION.put(new ResourceLocation("touhou_little_maid:animation/maid/default/task/feed.js"), MaidTaskAnimation.getTaskFeed());
        InnerAnimation.INNER_ANIMATION.put(new ResourceLocation("touhou_little_maid:animation/maid/default/task/grass.js"), MaidTaskAnimation.getTaskGrass());
        InnerAnimation.INNER_ANIMATION.put(new ResourceLocation("touhou_little_maid:animation/maid/default/task/melon.js"), MaidTaskAnimation.getTaskMelon());
        InnerAnimation.INNER_ANIMATION.put(new ResourceLocation("touhou_little_maid:animation/maid/default/task/ranged_attack.js"), MaidTaskAnimation.getTaskRangedAttack());
        InnerAnimation.INNER_ANIMATION.put(new ResourceLocation("touhou_little_maid:animation/maid/default/task/snow.js"), MaidTaskAnimation.getTaskSnow());
        InnerAnimation.INNER_ANIMATION.put(new ResourceLocation("touhou_little_maid:animation/maid/default/task/torch.js"), MaidTaskAnimation.getTaskTorch());
    }

    public static IAnimation<Mob> getTaskAttack() {
        return new IAnimation<Mob>(){

            @Override
            public void setRotationAngles(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Mob mob, HashMap<String, ModelRendererWrapper> modelMap) {
                ModelRendererWrapper attackShow;
                IMaid maid = IMaid.convert(mob);
                if (maid == null) {
                    return;
                }
                ModelRendererWrapper attackHidden = modelMap.get("attackHidden");
                if (attackHidden != null) {
                    attackHidden.setHidden("attack".equals(maid.getTask().getUid().m_135815_()));
                }
                if ((attackShow = modelMap.get("attackShow")) != null) {
                    attackShow.setHidden(!"attack".equals(maid.getTask().getUid().m_135815_()));
                }
            }
        };
    }

    public static IAnimation<Mob> getTaskDanmakuAttack() {
        return new IAnimation<Mob>(){

            @Override
            public void setRotationAngles(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Mob mob, HashMap<String, ModelRendererWrapper> modelMap) {
                ModelRendererWrapper danmakuAttackShow;
                IMaid maid = IMaid.convert(mob);
                if (maid == null) {
                    return;
                }
                ModelRendererWrapper danmakuAttackHidden = modelMap.get("danmakuAttackHidden");
                if (danmakuAttackHidden != null) {
                    danmakuAttackHidden.setHidden("danmaku_attack".equals(maid.getTask().getUid().m_135815_()));
                }
                if ((danmakuAttackShow = modelMap.get("danmakuAttackShow")) != null) {
                    danmakuAttackShow.setHidden(!"danmaku_attack".equals(maid.getTask().getUid().m_135815_()));
                }
            }
        };
    }

    public static IAnimation<Mob> getTaskFarm() {
        return new IAnimation<Mob>(){

            @Override
            public void setRotationAngles(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Mob mob, HashMap<String, ModelRendererWrapper> modelMap) {
                ModelRendererWrapper farmShow;
                IMaid maid = IMaid.convert(mob);
                if (maid == null) {
                    return;
                }
                ModelRendererWrapper farmHidden = modelMap.get("farmHidden");
                if (farmHidden != null) {
                    farmHidden.setHidden("farm".equals(maid.getTask().getUid().m_135815_()));
                }
                if ((farmShow = modelMap.get("farmShow")) != null) {
                    farmShow.setHidden(!"farm".equals(maid.getTask().getUid().m_135815_()));
                }
            }
        };
    }

    public static IAnimation<Mob> getTaskFeedAnimal() {
        return new IAnimation<Mob>(){

            @Override
            public void setRotationAngles(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Mob mob, HashMap<String, ModelRendererWrapper> modelMap) {
                ModelRendererWrapper feedAnimalShow;
                IMaid maid = IMaid.convert(mob);
                if (maid == null) {
                    return;
                }
                ModelRendererWrapper feedAnimalHidden = modelMap.get("feedAnimalHidden");
                if (feedAnimalHidden != null) {
                    feedAnimalHidden.setHidden("feed_animal".equals(maid.getTask().getUid().m_135815_()));
                }
                if ((feedAnimalShow = modelMap.get("feedAnimalShow")) != null) {
                    feedAnimalShow.setHidden(!"feed_animal".equals(maid.getTask().getUid().m_135815_()));
                }
            }
        };
    }

    public static IAnimation<Mob> getTaskIdle() {
        return new IAnimation<Mob>(){

            @Override
            public void setRotationAngles(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Mob mob, HashMap<String, ModelRendererWrapper> modelMap) {
                ModelRendererWrapper idleShow;
                IMaid maid = IMaid.convert(mob);
                if (maid == null) {
                    return;
                }
                ModelRendererWrapper idleHidden = modelMap.get("idleHidden");
                if (idleHidden != null) {
                    idleHidden.setHidden("idle".equals(maid.getTask().getUid().m_135815_()));
                }
                if ((idleShow = modelMap.get("idleShow")) != null) {
                    idleShow.setHidden(!"idle".equals(maid.getTask().getUid().m_135815_()));
                }
            }
        };
    }

    public static IAnimation<Mob> getTaskMilk() {
        return new IAnimation<Mob>(){

            @Override
            public void setRotationAngles(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Mob mob, HashMap<String, ModelRendererWrapper> modelMap) {
                ModelRendererWrapper milkShow;
                IMaid maid = IMaid.convert(mob);
                if (maid == null) {
                    return;
                }
                ModelRendererWrapper milkHidden = modelMap.get("milkHidden");
                if (milkHidden != null) {
                    milkHidden.setHidden("milk".equals(maid.getTask().getUid().m_135815_()));
                }
                if ((milkShow = modelMap.get("milkShow")) != null) {
                    milkShow.setHidden(!"milk".equals(maid.getTask().getUid().m_135815_()));
                }
            }
        };
    }

    public static IAnimation<Mob> getTaskShears() {
        return new IAnimation<Mob>(){

            @Override
            public void setRotationAngles(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Mob mob, HashMap<String, ModelRendererWrapper> modelMap) {
                ModelRendererWrapper shearsShow;
                IMaid maid = IMaid.convert(mob);
                if (maid == null) {
                    return;
                }
                ModelRendererWrapper shearsHidden = modelMap.get("shearsHidden");
                if (shearsHidden != null) {
                    shearsHidden.setHidden("shears".equals(maid.getTask().getUid().m_135815_()));
                }
                if ((shearsShow = modelMap.get("shearsShow")) != null) {
                    shearsShow.setHidden(!"shears".equals(maid.getTask().getUid().m_135815_()));
                }
            }
        };
    }

    public static IAnimation<Mob> getTaskSugarCane() {
        return new IAnimation<Mob>(){

            @Override
            public void setRotationAngles(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Mob mob, HashMap<String, ModelRendererWrapper> modelMap) {
                ModelRendererWrapper sugarCaneShow;
                IMaid maid = IMaid.convert(mob);
                if (maid == null) {
                    return;
                }
                ModelRendererWrapper sugarCaneHidden = modelMap.get("sugarCaneHidden");
                if (sugarCaneHidden != null) {
                    sugarCaneHidden.setHidden("sugar_cane".equals(maid.getTask().getUid().m_135815_()));
                }
                if ((sugarCaneShow = modelMap.get("sugarCaneShow")) != null) {
                    sugarCaneShow.setHidden(!"sugar_cane".equals(maid.getTask().getUid().m_135815_()));
                }
            }
        };
    }

    public static IAnimation<Mob> getTaskCocoa() {
        return new IAnimation<Mob>(){

            @Override
            public void setRotationAngles(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Mob mob, HashMap<String, ModelRendererWrapper> modelMap) {
                ModelRendererWrapper cocoaShow;
                IMaid maid = IMaid.convert(mob);
                if (maid == null) {
                    return;
                }
                ModelRendererWrapper cocoaHidden = modelMap.get("cocoaHidden");
                if (cocoaHidden != null) {
                    cocoaHidden.setHidden("cocoa".equals(maid.getTask().getUid().m_135815_()));
                }
                if ((cocoaShow = modelMap.get("cocoaShow")) != null) {
                    cocoaShow.setHidden(!"cocoa".equals(maid.getTask().getUid().m_135815_()));
                }
            }
        };
    }

    public static IAnimation<Mob> getTaskExtinguishing() {
        return new IAnimation<Mob>(){

            @Override
            public void setRotationAngles(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Mob mob, HashMap<String, ModelRendererWrapper> modelMap) {
                ModelRendererWrapper extinguishingShow;
                IMaid maid = IMaid.convert(mob);
                if (maid == null) {
                    return;
                }
                ModelRendererWrapper extinguishingHidden = modelMap.get("extinguishingHidden");
                if (extinguishingHidden != null) {
                    extinguishingHidden.setHidden("extinguishing".equals(maid.getTask().getUid().m_135815_()));
                }
                if ((extinguishingShow = modelMap.get("extinguishingShow")) != null) {
                    extinguishingShow.setHidden(!"extinguishing".equals(maid.getTask().getUid().m_135815_()));
                }
            }
        };
    }

    public static IAnimation<Mob> getTaskFeed() {
        return new IAnimation<Mob>(){

            @Override
            public void setRotationAngles(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Mob mob, HashMap<String, ModelRendererWrapper> modelMap) {
                ModelRendererWrapper feedShow;
                IMaid maid = IMaid.convert(mob);
                if (maid == null) {
                    return;
                }
                ModelRendererWrapper feedHidden = modelMap.get("feedHidden");
                if (feedHidden != null) {
                    feedHidden.setHidden("feed".equals(maid.getTask().getUid().m_135815_()));
                }
                if ((feedShow = modelMap.get("feedShow")) != null) {
                    feedShow.setHidden(!"feed".equals(maid.getTask().getUid().m_135815_()));
                }
            }
        };
    }

    public static IAnimation<Mob> getTaskGrass() {
        return new IAnimation<Mob>(){

            @Override
            public void setRotationAngles(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Mob mob, HashMap<String, ModelRendererWrapper> modelMap) {
                ModelRendererWrapper grassShow;
                IMaid maid = IMaid.convert(mob);
                if (maid == null) {
                    return;
                }
                ModelRendererWrapper grassHidden = modelMap.get("grassHidden");
                if (grassHidden != null) {
                    grassHidden.setHidden("grass".equals(maid.getTask().getUid().m_135815_()));
                }
                if ((grassShow = modelMap.get("grassShow")) != null) {
                    grassShow.setHidden(!"grass".equals(maid.getTask().getUid().m_135815_()));
                }
            }
        };
    }

    public static IAnimation<Mob> getTaskMelon() {
        return new IAnimation<Mob>(){

            @Override
            public void setRotationAngles(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Mob mob, HashMap<String, ModelRendererWrapper> modelMap) {
                ModelRendererWrapper melonShow;
                IMaid maid = IMaid.convert(mob);
                if (maid == null) {
                    return;
                }
                ModelRendererWrapper melonHidden = modelMap.get("melonHidden");
                if (melonHidden != null) {
                    melonHidden.setHidden("melon".equals(maid.getTask().getUid().m_135815_()));
                }
                if ((melonShow = modelMap.get("melonShow")) != null) {
                    melonShow.setHidden(!"melon".equals(maid.getTask().getUid().m_135815_()));
                }
            }
        };
    }

    public static IAnimation<Mob> getTaskRangedAttack() {
        return new IAnimation<Mob>(){

            @Override
            public void setRotationAngles(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Mob mob, HashMap<String, ModelRendererWrapper> modelMap) {
                ModelRendererWrapper rangedAttackShow;
                IMaid maid = IMaid.convert(mob);
                if (maid == null) {
                    return;
                }
                ModelRendererWrapper rangedAttackHidden = modelMap.get("rangedAttackHidden");
                if (rangedAttackHidden != null) {
                    rangedAttackHidden.setHidden("ranged_attack".equals(maid.getTask().getUid().m_135815_()));
                }
                if ((rangedAttackShow = modelMap.get("rangedAttackShow")) != null) {
                    rangedAttackShow.setHidden(!"ranged_attack".equals(maid.getTask().getUid().m_135815_()));
                }
            }
        };
    }

    public static IAnimation<Mob> getTaskSnow() {
        return new IAnimation<Mob>(){

            @Override
            public void setRotationAngles(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Mob mob, HashMap<String, ModelRendererWrapper> modelMap) {
                ModelRendererWrapper snowShow;
                IMaid maid = IMaid.convert(mob);
                if (maid == null) {
                    return;
                }
                ModelRendererWrapper snowHidden = modelMap.get("snowHidden");
                if (snowHidden != null) {
                    snowHidden.setHidden("snow".equals(maid.getTask().getUid().m_135815_()));
                }
                if ((snowShow = modelMap.get("snowShow")) != null) {
                    snowShow.setHidden(!"snow".equals(maid.getTask().getUid().m_135815_()));
                }
            }
        };
    }

    public static IAnimation<Mob> getTaskTorch() {
        return new IAnimation<Mob>(){

            @Override
            public void setRotationAngles(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Mob mob, HashMap<String, ModelRendererWrapper> modelMap) {
                ModelRendererWrapper torchShow;
                IMaid maid = IMaid.convert(mob);
                if (maid == null) {
                    return;
                }
                ModelRendererWrapper torchHidden = modelMap.get("torchHidden");
                if (torchHidden != null) {
                    torchHidden.setHidden("torch".equals(maid.getTask().getUid().m_135815_()));
                }
                if ((torchShow = modelMap.get("torchShow")) != null) {
                    torchShow.setHidden(!"torch".equals(maid.getTask().getUid().m_135815_()));
                }
            }
        };
    }
}

