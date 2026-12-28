// SPDX-License-Identifier: LGPL-3.0-only

package net.chimera.mixin;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ChimeraMixinPluginTest {
    @Test
    void detectsWindowsFromOsName() {
        assertTrue(ChimeraMixinPlugin.isWindows("Windows 11"));
        assertTrue(ChimeraMixinPlugin.isWindows("Windows 10"));
        assertFalse(ChimeraMixinPlugin.isWindows("Mac OS X"));
        assertFalse(ChimeraMixinPlugin.isWindows("Linux"));
        assertFalse(ChimeraMixinPlugin.isWindows(null));
    }

    @Test
    void gatesFrameGenerationMixinsToWindows() {
        String fgMixin = "net.chimera.mixin.ChimeraFrameGenerationSwapChainMixin";
        String rendererMixin = "net.chimera.mixin.RendererInitMixin";

        assertTrue(ChimeraMixinPlugin.shouldApply(fgMixin, true));
        assertFalse(ChimeraMixinPlugin.shouldApply(fgMixin, false));
        assertTrue(ChimeraMixinPlugin.shouldApply(rendererMixin, true));
        assertTrue(ChimeraMixinPlugin.shouldApply(rendererMixin, false));
    }
}
