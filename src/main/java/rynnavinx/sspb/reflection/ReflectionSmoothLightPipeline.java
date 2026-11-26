package rynnavinx.sspb.reflection;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;

import java.lang.reflect.Method;


public class ReflectionSmoothLightPipeline {

    public static Method getCachedFaceData;

    public static void InitReflectionSmoothLightPipeline() throws Exception{
        Class<?> rSmoothLightPipeline = Class.forName("me.jellysquid.mods.sodium.client.model.light.smooth.SmoothLightPipeline");

        getCachedFaceData = rSmoothLightPipeline.getDeclaredMethod("getCachedFaceData", BlockPos.class, Direction.class, boolean.class);
    }
}
