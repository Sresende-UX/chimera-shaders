// SPDX-License-Identifier: LGPL-3.0-only

package net.chimera.mixin;

import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

import java.util.List;
import java.util.Locale;
import java.util.Set;

/**
 * Skips the Windows-only Streamline frame-generation mixins on non-Windows platforms so their
 * VulkanMod {@code @Redirect} hooks do not conflict with macOS/Linux Vulkan mods (such as MetalFX For MC).
 */
public final class ChimeraMixinPlugin implements IMixinConfigPlugin {
    private static final String FRAME_GENERATION_PREFIX = "net.chimera.mixin.ChimeraFrameGeneration";

    static boolean isWindows(String osName) {
        return osName != null && osName.toLowerCase(Locale.ROOT).contains("win");
    }

    static boolean shouldApply(String mixinClassName, boolean windows) {
        return windows || !mixinClassName.startsWith(FRAME_GENERATION_PREFIX);
    }

    private final boolean windows = isWindows(System.getProperty("os.name"));

    @Override
    public void onLoad(String mixinPackage) {
    }

    @Override
    public String getRefMapperConfig() {
        return null;
    }

    @Override
    public boolean shouldApplyMixin(String targetClassName, String mixinClassName) {
        return shouldApply(mixinClassName, this.windows);
    }

    @Override
    public void acceptTargets(Set<String> myTargets, Set<String> otherTargets) {
    }

    @Override
    public List<String> getMixins() {
        return null;
    }

    @Override
    public void preApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo info) {
    }

    @Override
    public void postApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo info) {
    }
}
