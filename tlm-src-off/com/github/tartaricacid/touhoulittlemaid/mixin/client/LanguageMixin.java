/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.resources.language.ClientLanguage
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package com.github.tartaricacid.touhoulittlemaid.mixin.client;

import com.github.tartaricacid.touhoulittlemaid.client.resource.LanguageLoader;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.language.ClientLanguage;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={ClientLanguage.class}, priority=943)
public class LanguageMixin {
    @Inject(method={"getOrDefault(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;"}, at={@At(value="HEAD")}, cancellable=true)
    public void getCustomLanguage(String key, String defaultValue, CallbackInfoReturnable<String> call) {
        String code = Minecraft.getInstance().getLanguageManager().getSelected();
        Map<String, String> languages = LanguageLoader.getLanguages(code);
        Map<String, String> alternative = LanguageLoader.getLanguages("en_us");
        if (languages != null && languages.containsKey(key)) {
            call.setReturnValue((Object)languages.get(key));
        } else if (alternative != null && alternative.containsKey(key)) {
            call.setReturnValue((Object)alternative.get(key));
        }
    }

    @Inject(method={"has(Ljava/lang/String;)Z"}, at={@At(value="HEAD")}, cancellable=true)
    public void hasCustomLanguage(String key, CallbackInfoReturnable<Boolean> call) {
        String code = Minecraft.getInstance().getLanguageManager().getSelected();
        Map<String, String> languages = LanguageLoader.getLanguages(code);
        Map<String, String> alternative = LanguageLoader.getLanguages("en_us");
        if (languages != null && languages.containsKey(key)) {
            call.setReturnValue((Object)true);
        } else if (alternative != null && alternative.containsKey(key)) {
            call.setReturnValue((Object)true);
        }
    }
}

