/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.model.geom.ModelLayerLocation
 *  net.minecraft.client.model.geom.PartPose
 *  net.minecraft.client.model.geom.builders.CubeDeformation
 *  net.minecraft.client.model.geom.builders.CubeListBuilder
 *  net.minecraft.client.model.geom.builders.LayerDefinition
 *  net.minecraft.client.model.geom.builders.MeshDefinition
 *  net.minecraft.client.model.geom.builders.PartDefinition
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.util.Mth
 */
package com.github.tartaricacid.touhoulittlemaid.client.model;

import com.github.tartaricacid.simplebedrockmodel.client.bedrock.model.BedrockPart;
import com.github.tartaricacid.touhoulittlemaid.client.model.bedrock.SimpleBedrockModel;
import com.github.tartaricacid.touhoulittlemaid.entity.monster.EntityFairy;
import java.io.InputStream;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

public class NewEntityFairyModel
extends SimpleBedrockModel<EntityFairy> {
    @Deprecated
    public static ModelLayerLocation LAYER = new ModelLayerLocation(new ResourceLocation("touhou_little_maid", "main"), "new_fairy");
    private final BedrockPart head = this.getPart("head");
    private final BedrockPart blink = this.getPart("blink");
    private final BedrockPart armLeft = this.getPart("armLeft");
    private final BedrockPart legLeft = this.getPart("legLeft");
    private final BedrockPart legRight = this.getPart("legRight");
    private final BedrockPart wingLeft = this.getPart("wingLeft");
    private final BedrockPart wingRight = this.getPart("wingRight");
    private final BedrockPart armRight = this.getPart("armRight");

    public NewEntityFairyModel(InputStream stream) {
        super(stream);
    }

    public void setupAnim(EntityFairy entityIn, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        this.head.xRot = headPitch * ((float)Math.PI / 180);
        this.head.yRot = netHeadYaw * ((float)Math.PI / 180);
        this.armLeft.zRot = Mth.m_14089_((float)(ageInTicks * 0.05f)) * 0.05f - 0.4f;
        this.armRight.zRot = -Mth.m_14089_((float)(ageInTicks * 0.05f)) * 0.05f + 0.4f;
        if (entityIn.m_20096_()) {
            this.legLeft.xRot = Mth.m_14089_((float)(limbSwing * 0.67f)) * 0.3f * limbSwingAmount;
            this.legRight.xRot = -Mth.m_14089_((float)(limbSwing * 0.67f)) * 0.3f * limbSwingAmount;
            this.armLeft.xRot = -Mth.m_14089_((float)(limbSwing * 0.67f)) * 0.7f * limbSwingAmount;
            this.armRight.xRot = Mth.m_14089_((float)(limbSwing * 0.67f)) * 0.7f * limbSwingAmount;
            this.wingLeft.yRot = -Mth.m_14089_((float)(ageInTicks * 0.3f)) * 0.2f + 1.0f;
            this.wingRight.yRot = Mth.m_14089_((float)(ageInTicks * 0.3f)) * 0.2f - 1.0f;
        } else {
            this.legLeft.xRot = 0.0f;
            this.legRight.xRot = 0.0f;
            this.armLeft.xRot = -0.17453292f;
            this.armRight.xRot = -0.17453292f;
            this.head.xRot -= 0.13962634f;
            this.wingLeft.yRot = -Mth.m_14089_((float)(ageInTicks * 0.5f)) * 0.4f + 1.2f;
            this.wingRight.yRot = Mth.m_14089_((float)(ageInTicks * 0.5f)) * 0.4f - 1.2f;
        }
        float remainder = ageInTicks % 60.0f;
        this.blink.visible = 55.0f < remainder && remainder < 60.0f;
    }

    @Deprecated
    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.m_171576_();
        PartDefinition head = partdefinition.m_171599_("head", CubeListBuilder.m_171558_().m_171514_(76, 20).m_171488_(-9.0f, -12.75f, -1.0f, 18.0f, 13.0f, 0.0f, new CubeDeformation(0.0f)).m_171514_(76, 33).m_171488_(-9.0f, -12.75f, -0.9375f, 18.0f, 13.0f, 0.0f, new CubeDeformation(0.0f)).m_171514_(0, 0).m_171488_(-4.0f, -8.0f, -4.0f, 8.0f, 8.0f, 8.0f, new CubeDeformation(0.0f)).m_171514_(32, 0).m_171488_(-4.0f, -7.75f, -4.0f, 8.0f, 12.0f, 8.0f, new CubeDeformation(0.5f)).m_171514_(83, 10).m_171488_(-3.0f, -7.95f, 4.75f, 6.0f, 6.0f, 3.0f, new CubeDeformation(0.0f)).m_171514_(80, 10).m_171488_(-1.0f, -5.95f, 3.9375f, 2.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)), PartPose.m_171419_((float)0.0f, (float)6.0f, (float)0.0f));
        PartDefinition og_hair_r1 = head.m_171599_("og_hair_r1", CubeListBuilder.m_171558_().m_171514_(70, 10).m_171488_(-0.1799f, -0.2112f, 0.0f, 1.0f, 9.0f, 0.0f, new CubeDeformation(0.0f)), PartPose.m_171423_((float)0.0f, (float)0.0812f, (float)4.161f, (float)0.2616f, (float)0.0113f, (float)-0.0421f));
        PartDefinition og_hair_r2 = head.m_171599_("og_hair_r2", CubeListBuilder.m_171558_().m_171514_(66, 10).m_171488_(1.2039f, -0.0236f, 0.0f, 1.0f, 9.0f, 0.0f, new CubeDeformation(0.0f)), PartPose.m_171423_((float)0.0f, (float)0.0812f, (float)4.161f, (float)0.2568f, (float)0.0516f, (float)-0.194f));
        PartDefinition og_hair_r3 = head.m_171599_("og_hair_r3", CubeListBuilder.m_171558_().m_171514_(64, 10).m_171488_(2.1776f, -0.0219f, 0.0f, 1.0f, 9.0f, 0.0f, new CubeDeformation(0.0f)), PartPose.m_171423_((float)0.0f, (float)0.0812f, (float)4.161f, (float)0.2549f, (float)0.0605f, (float)-0.2279f));
        PartDefinition og_hair_r4 = head.m_171599_("og_hair_r4", CubeListBuilder.m_171558_().m_171514_(72, 10).m_171488_(-0.8201f, -0.2112f, 0.0f, 1.0f, 9.0f, 0.0f, new CubeDeformation(0.0f)), PartPose.m_171423_((float)0.0f, (float)0.0812f, (float)4.161f, (float)0.2616f, (float)-0.0113f, (float)0.0421f));
        PartDefinition og_hair_r5 = head.m_171599_("og_hair_r5", CubeListBuilder.m_171558_().m_171514_(74, 10).m_171488_(-1.3099f, -0.2495f, 0.0f, 1.0f, 9.0f, 0.0f, new CubeDeformation(0.0f)), PartPose.m_171423_((float)0.0f, (float)0.0812f, (float)4.161f, (float)0.2587f, (float)-0.0405f, (float)0.1518f));
        PartDefinition og_hair_r6 = head.m_171599_("og_hair_r6", CubeListBuilder.m_171558_().m_171514_(78, 10).m_171488_(-3.1776f, -0.0219f, 0.0f, 1.0f, 9.0f, 0.0f, new CubeDeformation(0.0f)), PartPose.m_171423_((float)0.0f, (float)0.0812f, (float)4.161f, (float)0.2549f, (float)-0.0605f, (float)0.2279f));
        PartDefinition og_hair_r7 = head.m_171599_("og_hair_r7", CubeListBuilder.m_171558_().m_171514_(68, 10).m_171488_(0.3099f, -0.2495f, 0.0f, 1.0f, 9.0f, 0.0f, new CubeDeformation(0.0f)), PartPose.m_171423_((float)0.0f, (float)0.0812f, (float)4.161f, (float)0.2587f, (float)0.0405f, (float)-0.1518f));
        PartDefinition og_hair_r8 = head.m_171599_("og_hair_r8", CubeListBuilder.m_171558_().m_171514_(76, 10).m_171488_(-2.2039f, -0.0236f, 0.0f, 1.0f, 9.0f, 0.0f, new CubeDeformation(0.0f)), PartPose.m_171423_((float)0.0f, (float)0.0812f, (float)4.161f, (float)0.2568f, (float)-0.0516f, (float)0.194f));
        PartDefinition bone40_r1 = head.m_171599_("bone40_r1", CubeListBuilder.m_171558_().m_171514_(101, 9).m_171488_(-3.75f, 0.25f, 0.25f, 8.0f, 11.0f, 0.0f, new CubeDeformation(0.0f)), PartPose.m_171423_((float)-0.25f, (float)-0.2f, (float)3.8f, (float)0.2618f, (float)0.0f, (float)0.0f));
        PartDefinition rear_ponytail_r1 = head.m_171599_("rear_ponytail_r1", CubeListBuilder.m_171558_().m_171514_(100, 0).m_171488_(-1.75f, -1.5f, 1.0f, 3.0f, 7.0f, 2.0f, new CubeDeformation(0.0f)).m_171514_(120, 0).m_171488_(-1.2f, -1.0f, 0.0f, 2.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)), PartPose.m_171423_((float)-2.25f, (float)-1.75f, (float)4.05f, (float)0.0f, (float)0.0f, (float)0.1745f));
        PartDefinition rear_ponytail_r2 = head.m_171599_("rear_ponytail_r2", CubeListBuilder.m_171558_().m_171514_(110, 0).m_171488_(-1.25f, -1.5f, 1.0f, 3.0f, 7.0f, 2.0f, new CubeDeformation(0.0f)).m_171514_(120, 3).m_171488_(-0.8f, -1.0f, 0.0f, 2.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)), PartPose.m_171423_((float)2.25f, (float)-1.75f, (float)4.05f, (float)0.0f, (float)0.0f, (float)-0.1745f));
        PartDefinition pigtails_r1 = head.m_171599_("pigtails_r1", CubeListBuilder.m_171558_().m_171514_(64, 0).m_171488_(-3.5f, -0.75f, -1.75f, 3.0f, 7.0f, 3.0f, new CubeDeformation(0.0f)).m_171514_(61, 0).m_171488_(-0.75f, -0.25f, -0.75f, 2.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)), PartPose.m_171423_((float)-4.0f, (float)-7.0f, (float)2.0f, (float)0.0f, (float)0.0f, (float)0.1745f));
        PartDefinition pigtails_r2 = head.m_171599_("pigtails_r2", CubeListBuilder.m_171558_().m_171514_(73, 0).m_171488_(-1.25f, -0.25f, -0.75f, 2.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).m_171514_(76, 0).m_171488_(0.5f, -0.75f, -1.75f, 3.0f, 7.0f, 3.0f, new CubeDeformation(0.0f)), PartPose.m_171423_((float)4.0f, (float)-7.0f, (float)2.0f, (float)0.0f, (float)0.0f, (float)-0.1745f));
        PartDefinition bone42_r1 = head.m_171599_("bone42_r1", CubeListBuilder.m_171558_().m_171514_(85, 0).m_171488_(-1.0f, -0.25f, -0.5f, 2.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)).m_171514_(88, 0).m_171488_(-1.5f, -0.25f, 0.5f, 3.0f, 7.0f, 3.0f, new CubeDeformation(0.0f)), PartPose.m_171423_((float)0.0f, (float)-7.5f, (float)4.25f, (float)0.1745f, (float)0.0f, (float)0.0f));
        PartDefinition blink = head.m_171599_("blink", CubeListBuilder.m_171558_().m_171514_(24, 0).m_171488_(-4.0f, -26.0f, -4.001f, 8.0f, 8.0f, 0.0f, new CubeDeformation(0.0f)), PartPose.m_171419_((float)0.0f, (float)18.0f, (float)0.0f));
        PartDefinition armLeft = partdefinition.m_171599_("armLeft", CubeListBuilder.m_171558_().m_171514_(32, 40).m_171488_(-0.2113f, -0.0469f, -1.0f, 2.0f, 8.0f, 2.0f, new CubeDeformation(0.0f)).m_171514_(36, 33).m_171488_(-0.7113f, -1.0469f, -1.5f, 3.0f, 4.0f, 3.0f, new CubeDeformation(0.0f)).m_171514_(60, 35).m_171488_(-0.7113f, -1.0469f, -1.5f, 3.0f, 8.0f, 3.0f, new CubeDeformation(-0.3f)), PartPose.m_171423_((float)2.5341f, (float)7.7588f, (float)0.0f, (float)0.0f, (float)0.0f, (float)-0.2618f));
        PartDefinition body = partdefinition.m_171599_("body", CubeListBuilder.m_171558_().m_171514_(0, 16).m_171488_(-3.0f, -7.5f, -3.0f, 6.0f, 9.0f, 6.0f, new CubeDeformation(0.0f)).m_171514_(24, 20).m_171488_(-4.0f, -7.5f, -3.0f, 8.0f, 7.0f, 6.0f, new CubeDeformation(0.2f)).m_171514_(0, 33).m_171488_(-3.5f, 0.5f, -2.0f, 7.0f, 2.0f, 4.0f, new CubeDeformation(-0.0625f)).m_171514_(18, 16).m_171488_(-0.5f, -7.0f, -4.01f, 1.0f, 1.0f, 1.0f, new CubeDeformation(0.0f)).m_171514_(52, 28).m_171488_(-0.5f, -3.5f, 2.5f, 1.0f, 3.0f, 2.0f, new CubeDeformation(0.0f)), PartPose.m_171419_((float)0.0f, (float)13.5f, (float)0.0f));
        PartDefinition bone168_r1 = body.m_171599_("bone168_r1", CubeListBuilder.m_171558_().m_171514_(0, 31).m_171488_(-1.5f, -0.5f, -0.5f, 3.0f, 1.0f, 1.0f, new CubeDeformation(0.0f)), PartPose.m_171423_((float)-1.6875f, (float)-7.25f, (float)-2.75f, (float)0.0f, (float)0.0f, (float)0.3491f));
        PartDefinition backbow_r1 = body.m_171599_("backbow_r1", CubeListBuilder.m_171558_().m_171514_(64, 20).m_171488_(-0.2056f, -0.208f, -1.4023f, 5.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)), PartPose.m_171423_((float)0.0f, (float)-1.5962f, (float)4.1137f, (float)0.0f, (float)-0.2618f, (float)-3.1241f));
        PartDefinition backbow_r2 = body.m_171599_("backbow_r2", CubeListBuilder.m_171558_().m_171514_(64, 23).m_171488_(-4.7441f, -0.7487f, -1.3889f, 5.0f, 1.0f, 1.0f, new CubeDeformation(0.0f)), PartPose.m_171423_((float)0.0f, (float)-1.5962f, (float)4.1137f, (float)0.0f, (float)0.2618f, (float)-0.1745f));
        PartDefinition backbow_r3 = body.m_171599_("backbow_r3", CubeListBuilder.m_171558_().m_171514_(64, 25).m_171488_(-4.6903f, -0.7817f, -1.3744f, 5.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)), PartPose.m_171423_((float)0.0f, (float)-1.5962f, (float)4.1137f, (float)0.0f, (float)0.2618f, (float)-0.384f));
        PartDefinition backbow_r4 = body.m_171599_("backbow_r4", CubeListBuilder.m_171558_().m_171514_(62, 28).m_171488_(-0.4847f, 0.1799f, -1.1529f, 1.0f, 6.0f, 1.0f, new CubeDeformation(0.0f)), PartPose.m_171423_((float)0.0f, (float)-1.5962f, (float)4.1137f, (float)0.3927f, (float)0.0f, (float)0.48f));
        PartDefinition backbow_r5 = body.m_171599_("backbow_r5", CubeListBuilder.m_171558_().m_171514_(52, 23).m_171488_(-0.2559f, -0.7487f, -1.3889f, 5.0f, 1.0f, 1.0f, new CubeDeformation(0.0f)), PartPose.m_171423_((float)0.0f, (float)-1.5962f, (float)4.1137f, (float)0.0f, (float)-0.2618f, (float)0.1745f));
        PartDefinition backbow_r6 = body.m_171599_("backbow_r6", CubeListBuilder.m_171558_().m_171514_(52, 25).m_171488_(-0.3097f, -0.7817f, -1.3744f, 5.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)), PartPose.m_171423_((float)0.0f, (float)-1.5962f, (float)4.1137f, (float)0.0f, (float)-0.2618f, (float)0.384f));
        PartDefinition backbow_r7 = body.m_171599_("backbow_r7", CubeListBuilder.m_171558_().m_171514_(58, 28).m_171488_(-0.5153f, 0.1799f, -1.1529f, 1.0f, 6.0f, 1.0f, new CubeDeformation(0.0f)), PartPose.m_171423_((float)0.0f, (float)-1.5962f, (float)4.1137f, (float)0.3927f, (float)0.0f, (float)-0.48f));
        PartDefinition backbow_r8 = body.m_171599_("backbow_r8", CubeListBuilder.m_171558_().m_171514_(52, 20).m_171488_(-4.7944f, -0.208f, -1.4023f, 5.0f, 2.0f, 1.0f, new CubeDeformation(0.0f)), PartPose.m_171423_((float)0.0f, (float)-1.5962f, (float)4.1137f, (float)0.0f, (float)0.2618f, (float)3.1241f));
        PartDefinition bowtie_r1 = body.m_171599_("bowtie_r1", CubeListBuilder.m_171558_().m_171514_(18, 20).m_171488_(-1.0f, -1.0f, 0.0f, 2.0f, 2.0f, 0.0f, new CubeDeformation(0.0f)), PartPose.m_171423_((float)-1.5f, (float)-6.5f, (float)-3.75f, (float)-0.3185f, (float)-0.3035f, (float)0.8345f));
        PartDefinition bowtie_r2 = body.m_171599_("bowtie_r2", CubeListBuilder.m_171558_().m_171514_(22, 16).m_171488_(-1.5f, -2.0f, 0.5f, 3.0f, 4.0f, 0.0f, new CubeDeformation(0.0f)), PartPose.m_171423_((float)0.0f, (float)-5.0f, (float)-4.01f, (float)-0.1745f, (float)0.0f, (float)0.0f));
        PartDefinition bowtie_r3 = body.m_171599_("bowtie_r3", CubeListBuilder.m_171558_().m_171514_(18, 18).m_171488_(-1.0f, -1.0f, 0.0f, 2.0f, 2.0f, 0.0f, new CubeDeformation(0.0f)), PartPose.m_171423_((float)1.5f, (float)-6.5f, (float)-3.75f, (float)-0.3185f, (float)0.3035f, (float)-0.8345f));
        PartDefinition bone168_r2 = body.m_171599_("bone168_r2", CubeListBuilder.m_171558_().m_171514_(8, 31).m_171488_(-1.5f, -0.5f, -0.5f, 3.0f, 1.0f, 1.0f, new CubeDeformation(0.0f)), PartPose.m_171423_((float)1.6875f, (float)-7.25f, (float)-2.75f, (float)0.0f, (float)0.0f, (float)-0.3491f));
        PartDefinition skirt = body.m_171599_("skirt", CubeListBuilder.m_171558_().m_171514_(24, 50).m_171488_(-2.5f, -11.0f, -2.5f, 7.0f, 2.0f, 7.0f, new CubeDeformation(0.0f)), PartPose.m_171419_((float)-1.0f, (float)10.5f, (float)-1.0f));
        PartDefinition apron2_r1 = skirt.m_171599_("apron2_r1", CubeListBuilder.m_171558_().m_171514_(45, 48).m_171488_(-4.0f, -0.5f, 0.0f, 8.0f, 9.0f, 0.0f, new CubeDeformation(0.0f)), PartPose.m_171423_((float)1.0f, (float)-11.183f, (float)-2.5335f, (float)-0.3054f, (float)0.0f, (float)0.0f));
        PartDefinition bone59_r1 = skirt.m_171599_("bone59_r1", CubeListBuilder.m_171558_().m_171514_(16, 59).m_171488_(1.3605f, -3.9541f, 0.0311f, 3.0f, 9.0f, 0.0f, new CubeDeformation(0.0f)), PartPose.m_171423_((float)1.0f, (float)-6.1385f, (float)-3.238f, (float)-0.1601f, (float)-0.0388f, (float)-0.2135f));
        PartDefinition bone58_r1 = skirt.m_171599_("bone58_r1", CubeListBuilder.m_171558_().m_171514_(60, 59).m_171488_(-4.3605f, -3.9541f, 0.0311f, 3.0f, 9.0f, 0.0f, new CubeDeformation(0.0f)), PartPose.m_171423_((float)1.0f, (float)-6.201f, (float)5.262f, (float)0.1765f, (float)-0.036f, (float)0.214f));
        PartDefinition bone59_r2 = skirt.m_171599_("bone59_r2", CubeListBuilder.m_171558_().m_171514_(0, 59).m_171488_(-4.3605f, -3.9541f, 0.0311f, 3.0f, 9.0f, 0.0f, new CubeDeformation(0.0f)), PartPose.m_171423_((float)1.0f, (float)-6.1385f, (float)-3.238f, (float)-0.1601f, (float)0.0388f, (float)0.2135f));
        PartDefinition bone58_r2 = skirt.m_171599_("bone58_r2", CubeListBuilder.m_171558_().m_171514_(6, 59).m_171488_(-2.5f, -4.4173f, 0.0108f, 5.0f, 9.0f, 0.0f, new CubeDeformation(0.0f)), PartPose.m_171423_((float)1.0f, (float)-6.1385f, (float)-3.2224f, (float)-0.1644f, (float)0.0f, (float)0.0f));
        PartDefinition bone59_r3 = skirt.m_171599_("bone59_r3", CubeListBuilder.m_171558_().m_171514_(22, 56).m_171488_(0.0f, 0.2989f, -3.8614f, 0.0f, 9.0f, 3.0f, new CubeDeformation(0.0f)), PartPose.m_171423_((float)4.4375f, (float)-10.5578f, (float)1.408f, (float)-0.1745f, (float)0.0f, (float)-0.2182f));
        PartDefinition bone57_r1 = skirt.m_171599_("bone57_r1", CubeListBuilder.m_171558_().m_171514_(28, 54).m_171488_(0.0f, 0.0f, -2.5f, 0.0f, 9.0f, 5.0f, new CubeDeformation(0.0f)), PartPose.m_171423_((float)4.4531f, (float)-10.5578f, (float)0.9705f, (float)0.0f, (float)0.0f, (float)-0.2182f));
        PartDefinition bone58_r3 = skirt.m_171599_("bone58_r3", CubeListBuilder.m_171558_().m_171514_(38, 56).m_171488_(0.0f, 0.2716f, 0.8809f, 0.0f, 9.0f, 3.0f, new CubeDeformation(0.0f)), PartPose.m_171423_((float)4.4375f, (float)-10.5578f, (float)0.5955f, (float)0.1745f, (float)0.0f, (float)-0.2182f));
        PartDefinition bone58_r4 = skirt.m_171599_("bone58_r4", CubeListBuilder.m_171558_().m_171514_(50, 59).m_171488_(-2.5f, -4.4173f, 0.0108f, 5.0f, 9.0f, 0.0f, new CubeDeformation(0.0f)), PartPose.m_171423_((float)1.0f, (float)-6.201f, (float)5.3245f, (float)0.1847f, (float)0.0f, (float)0.0f));
        PartDefinition bone58_r5 = skirt.m_171599_("bone58_r5", CubeListBuilder.m_171558_().m_171514_(44, 59).m_171488_(1.3605f, -3.9541f, 0.0311f, 3.0f, 9.0f, 0.0f, new CubeDeformation(0.0f)), PartPose.m_171423_((float)1.0f, (float)-6.201f, (float)5.262f, (float)0.1765f, (float)0.036f, (float)-0.214f));
        PartDefinition bone59_r4 = skirt.m_171599_("bone59_r4", CubeListBuilder.m_171558_().m_171514_(82, 56).m_171488_(0.0f, 0.2989f, -3.8614f, 0.0f, 9.0f, 3.0f, new CubeDeformation(0.0f)), PartPose.m_171423_((float)-2.4375f, (float)-10.5578f, (float)1.408f, (float)-0.1745f, (float)0.0f, (float)0.2182f));
        PartDefinition bone58_r6 = skirt.m_171599_("bone58_r6", CubeListBuilder.m_171558_().m_171514_(66, 56).m_171488_(0.0f, 0.2716f, 0.8809f, 0.0f, 9.0f, 3.0f, new CubeDeformation(0.0f)), PartPose.m_171423_((float)-2.4375f, (float)-10.5578f, (float)0.5955f, (float)0.1745f, (float)0.0f, (float)0.2182f));
        PartDefinition bone57_r2 = skirt.m_171599_("bone57_r2", CubeListBuilder.m_171558_().m_171514_(72, 54).m_171488_(0.0f, 0.0f, -2.5f, 0.0f, 9.0f, 5.0f, new CubeDeformation(0.0f)), PartPose.m_171423_((float)-2.4531f, (float)-10.5578f, (float)0.9705f, (float)0.0f, (float)0.0f, (float)0.2182f));
        PartDefinition apron2 = skirt.m_171599_("apron2", CubeListBuilder.m_171558_(), PartPose.m_171423_((float)1.0f, (float)-11.0f, (float)-2.0f, (float)-0.5236f, (float)0.0f, (float)0.0f));
        PartDefinition legLeft = partdefinition.m_171599_("legLeft", CubeListBuilder.m_171558_().m_171514_(12, 46).m_171488_(-1.5f, 0.0f, -1.5f, 3.0f, 9.0f, 3.0f, new CubeDeformation(0.0f)).m_171514_(12, 39).m_171488_(-1.5f, 0.0f, -1.5f, 3.0f, 4.0f, 3.0f, new CubeDeformation(0.2f)), PartPose.m_171419_((float)2.0f, (float)15.0f, (float)0.0f));
        PartDefinition legRight = partdefinition.m_171599_("legRight", CubeListBuilder.m_171558_().m_171514_(0, 46).m_171488_(-1.5f, 0.0f, -1.5f, 3.0f, 9.0f, 3.0f, new CubeDeformation(0.0f)).m_171514_(0, 39).m_171488_(-1.5f, 0.0f, -1.5f, 3.0f, 4.0f, 3.0f, new CubeDeformation(0.2f)), PartPose.m_171419_((float)-2.0f, (float)15.0f, (float)0.0f));
        PartDefinition wingLeft = partdefinition.m_171599_("wingLeft", CubeListBuilder.m_171558_(), PartPose.m_171423_((float)1.0f, (float)10.0f, (float)5.0f, (float)0.0f, (float)1.2217f, (float)0.0f));
        PartDefinition wingLeftUp_r1 = wingLeft.m_171599_("wingLeftUp_r1", CubeListBuilder.m_171558_().m_171514_(0, 77).m_171488_(0.0f, -3.5858f, -1.4142f, 0.0f, 9.0f, 15.0f, new CubeDeformation(0.0f)), PartPose.m_171423_((float)0.0f, (float)-1.0607f, (float)1.7678f, (float)0.7854f, (float)0.0f, (float)0.0f));
        PartDefinition wingLeftDown_r1 = wingLeft.m_171599_("wingLeftDown_r1", CubeListBuilder.m_171558_().m_171514_(16, 69).m_171488_(0.0f, 1.4142f, -7.4142f, 0.0f, 15.0f, 8.0f, new CubeDeformation(0.0f)), PartPose.m_171423_((float)0.0f, (float)-1.4142f, (float)1.4142f, (float)0.7854f, (float)0.0f, (float)0.0f));
        PartDefinition wingRight = partdefinition.m_171599_("wingRight", CubeListBuilder.m_171558_(), PartPose.m_171423_((float)-1.0f, (float)10.0f, (float)5.0f, (float)0.0f, (float)-1.2217f, (float)0.0f));
        PartDefinition wingRightDown_r1 = wingRight.m_171599_("wingRightDown_r1", CubeListBuilder.m_171558_().m_171514_(0, 69).m_171488_(0.0f, 1.4142f, -7.4142f, 0.0f, 15.0f, 8.0f, new CubeDeformation(0.0f)), PartPose.m_171423_((float)0.0f, (float)-1.4142f, (float)1.4142f, (float)0.7854f, (float)0.0f, (float)0.0f));
        PartDefinition wingRightUp_r1 = wingRight.m_171599_("wingRightUp_r1", CubeListBuilder.m_171558_().m_171514_(0, 53).m_171488_(0.0f, -3.5858f, -1.4142f, 0.0f, 9.0f, 15.0f, new CubeDeformation(0.0f)), PartPose.m_171423_((float)0.0f, (float)-1.0607f, (float)1.7678f, (float)0.7854f, (float)0.0f, (float)0.0f));
        PartDefinition armRight = partdefinition.m_171599_("armRight", CubeListBuilder.m_171558_().m_171514_(48, 35).m_171488_(-2.2887f, -1.0469f, -1.5f, 3.0f, 8.0f, 3.0f, new CubeDeformation(-0.3f)).m_171514_(24, 40).m_171488_(-1.7887f, -0.0469f, -1.0f, 2.0f, 8.0f, 2.0f, new CubeDeformation(0.0f)).m_171514_(24, 33).m_171488_(-2.2887f, -1.0469f, -1.5f, 3.0f, 4.0f, 3.0f, new CubeDeformation(0.0f)), PartPose.m_171423_((float)-2.5341f, (float)7.7588f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.2618f));
        return LayerDefinition.m_171565_((MeshDefinition)meshdefinition, (int)128, (int)128);
    }
}

