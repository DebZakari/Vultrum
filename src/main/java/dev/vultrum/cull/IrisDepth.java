package dev.vultrum.cull;

import com.mojang.renderpearl.backend.vulkan.VulkanGpuTextureView;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/**
 * Iris's pre-translucent depth copy view, reached reflectively so Vultrum needs no compile dependency on Iris:
 * {@code Iris.getPipelineManager().getPipelineNullable().getWorldTargets()} then {@code RenderTargets.getDepthTextureView(1)}.
 * The copy is used because preparation runs after the main depth has been cleared for this frame, while the copy
 * still holds last frame's post-opaque depth. Returns null while no pack pipeline (or depth view) exists;
 * throws on a broken reflection chain.
 */
final class IrisDepth {
    private static Method pipelineManager, pipeline, worldTargets, framebuffer, depthView, depthTextureView;
    private static Field targetsField;
    private static Object opaquePhase;

    private IrisDepth() { }

    static VulkanGpuTextureView depth() {
        try {
            if (pipelineManager == null) resolve();
            Object manager = pipelineManager.invoke(null);
            if (manager == null) return null;
            Object current = pipeline.invoke(manager);
            if (current == null) return null;
            Object targets = worldTargets.invoke(current);
            Object view;
            if (targetsField != null) {
                view = depthTextureView.invoke(targetsField.get(targets), 1);
            } else {
                view = depthView.invoke(framebuffer.invoke(targets, opaquePhase));
            }
            if (view == null) return null;
            if (!(view instanceof VulkanGpuTextureView vulkan)) {
                throw new IllegalStateException("Iris depth view is not Vulkan: " + view.getClass().getName());
            }
            return vulkan;
        } catch (InvocationTargetException failure) {
            throw new IllegalStateException("Iris depth lookup failed: " + failure.getCause(), failure.getCause());
        } catch (ReflectiveOperationException failure) {
            throw new IllegalStateException("Iris depth lookup failed: " + failure, failure);
        }
    }

    private static void resolve() throws ReflectiveOperationException {
        Class<?> iris = Class.forName("net.irisshaders.iris.Iris");
        pipelineManager = iris.getMethod("getPipelineManager");
        pipeline = Class.forName("net.irisshaders.iris.pipeline.PipelineManager").getMethod("getPipelineNullable");
        worldTargets = Class.forName("net.irisshaders.iris.pipeline.IrisRenderingPipeline").getMethod("getWorldTargets");
        Class<?> targets = Class.forName("net.irisshaders.iris.targets.WorldRenderTargets");
        Class<?> phase = Class.forName("net.irisshaders.iris.targets.WorldRenderTargets$Phase");
        opaquePhase = phase.getField("OPAQUE").get(null);
        framebuffer = targets.getMethod("getFramebuffer", phase);
        depthView = Class.forName("net.irisshaders.iris.targets.RenderFramebuffer").getMethod("getDepthView");
        try {
            targetsField = targets.getDeclaredField("targets");
            targetsField.setAccessible(true);
            depthTextureView = Class.forName("net.irisshaders.iris.targets.RenderTargets")
                    .getMethod("getDepthTextureView", int.class);
        } catch (NoSuchFieldException | SecurityException absent) {
            targetsField = null;
        }
    }
}
