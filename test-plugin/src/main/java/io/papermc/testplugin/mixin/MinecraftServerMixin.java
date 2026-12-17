package io.papermc.testplugin.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(targets = "net.minecraft.server.MinecraftServer")
public abstract class MinecraftServerMixin {
    @Inject(method = "runServer", at = @At("HEAD"), remap = false)
    private void a(CallbackInfo ci) {
        System.out.println("Hello!! Hello!!");
    }
}
