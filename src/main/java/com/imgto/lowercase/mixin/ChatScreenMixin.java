package com.imgto.lowercase.mixin;

import com.imgto.lowercase.ChatBypass;
import net.minecraft.client.gui.screens.ChatScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ChatScreen.class)
public abstract class ChatScreenMixin {
    @Inject(method = "extractRenderState", at = @At("HEAD"))
    private void lowercaseEverywhere$beginChatScreen(CallbackInfo ci) {
        ChatBypass.enter();
    }

    @Inject(method = "extractRenderState", at = @At("RETURN"))
    private void lowercaseEverywhere$endChatScreen(CallbackInfo ci) {
        ChatBypass.exit();
    }
}
