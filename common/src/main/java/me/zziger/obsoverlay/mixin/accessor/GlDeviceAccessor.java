package me.zziger.obsoverlay.mixin.accessor;

import com.mojang.renderpearl.backend.opengl.GlStateManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

// The GL backend is package-private in Minecraft 26.4.
@Mixin(targets = "com.mojang.renderpearl.backend.opengl.GlDevice")
public interface GlDeviceAccessor {
    @Accessor("stateManager")
    GlStateManager obsOverlay$getStateManager();
}
