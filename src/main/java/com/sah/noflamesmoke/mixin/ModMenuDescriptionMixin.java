package com.sah.noflamesmoke.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.sah.noflamesmoke.NoFlameSmokeMod;
import com.terraformersmc.modmenu.util.mod.Mod;
import net.minecraft.client.gui.Font;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.minecraft.util.FormattedCharSequence;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;

import java.util.List;

@Pseudo
@Mixin(targets = "com.terraformersmc.modmenu.gui.widget.DescriptionListWidget", remap = false)
abstract class ModMenuDescriptionMixin {
    @WrapOperation(
            method = "rebuildUI",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/gui/Font;split(Lnet/minecraft/network/chat/FormattedText;I)Ljava/util/List;"
            )
    )
    private List<FormattedCharSequence> nfs$omitCreditsHeading(
            Font font, FormattedText text, int width, Operation<List<FormattedCharSequence>> original,
            @Local(ordinal = 0) Mod mod
    ) {
        if (NoFlameSmokeMod.MOD_ID.equals(mod.getId()) && text instanceof Component heading
                && heading.getContents() instanceof TranslatableContents translation
                && "modmenu.credits".equals(translation.getKey())) {
            return List.of();
        }
        return original.call(font, text, width);
    }
}
