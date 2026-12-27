package com.imgto.lowercase.mixin;

import com.imgto.lowercase.ChatBypass;
import net.minecraft.client.gui.Font;
import net.minecraft.client.multiplayer.chat.GuiMessage;
import net.minecraft.util.FormattedCharSequence;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.List;

@Mixin(GuiMessage.class)
public abstract class GuiMessageMixin {
    @Inject(method = "splitLines", at = @At("HEAD"))
    private void lowercaseEverywhere$beginChatSplit(Font font, int maxWidth,
            CallbackInfoReturnable<List<FormattedCharSequence>> cir) {
        ChatBypass.enter();
    }

    @Inject(method = "splitLines", at = @At("RETURN"))
    private void lowercaseEverywhere$endChatSplit(Font font, int maxWidth,
            CallbackInfoReturnable<List<FormattedCharSequence>> cir) {
        ChatBypass.exit();
    }
}
