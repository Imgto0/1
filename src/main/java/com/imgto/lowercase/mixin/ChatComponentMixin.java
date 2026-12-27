package com.imgto.lowercase.mixin;

import com.imgto.lowercase.ChatBypass;
import net.minecraft.client.gui.components.ChatComponent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ChatComponent.class)
public abstract class ChatComponentMixin {
    @Inject(method = "extractRenderState", at = @At("HEAD"))
    private void lowercaseEverywhere$beginChatRender(CallbackInfo ci) {
        ChatBypass.enter();
    }

    @Inject(method = "extractRenderState", at = @At("RETURN"))
    private void lowercaseEverywhere$endChatRender(CallbackInfo ci) {
        ChatBypass.exit();
    }
}
