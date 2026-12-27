package com.imgto.lowercase.mixin;

import com.imgto.lowercase.ChatBypass;
import net.minecraft.network.chat.Style;
import net.minecraft.util.FormattedCharSink;
import net.minecraft.util.StringDecomposer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

import java.util.Locale;

@Mixin(StringDecomposer.class)
public abstract class StringDecomposerMixin {
    @ModifyVariable(
        method = "iterate(Ljava/lang/String;Lnet/minecraft/network/chat/Style;Lnet/minecraft/util/FormattedCharSink;)Z",
        at = @At("HEAD"), argsOnly = true, ordinal = 0
    )
    private static String lowercasePlainText(String text) {
        return ChatBypass.isActive() ? text : text.toLowerCase(Locale.ROOT);
    }

    @ModifyVariable(
        method = "iterateBackwards(Ljava/lang/String;Lnet/minecraft/network/chat/Style;Lnet/minecraft/util/FormattedCharSink;)Z",
        at = @At("HEAD"), argsOnly = true, ordinal = 0
    )
    private static String lowercaseBackwardsText(String text) {
        return ChatBypass.isActive() ? text : text.toLowerCase(Locale.ROOT);
    }

    @ModifyVariable(
        method = "iterateFormatted(Ljava/lang/String;Lnet/minecraft/network/chat/Style;Lnet/minecraft/util/FormattedCharSink;)Z",
        at = @At("HEAD"), argsOnly = true, ordinal = 0
    )
    private static String lowercaseFormattedText(String text) {
        return ChatBypass.isActive() ? text : text.toLowerCase(Locale.ROOT);
    }

    @ModifyVariable(
        method = "iterateFormatted(Ljava/lang/String;ILnet/minecraft/network/chat/Style;Lnet/minecraft/network/chat/Style;Lnet/minecraft/util/FormattedCharSink;)Z",
        at = @At("HEAD"), argsOnly = true, ordinal = 0
    )
    private static String lowercaseLegacyFormattedText(String text) {
        return ChatBypass.isActive() ? text : text.toLowerCase(Locale.ROOT);
    }
}
