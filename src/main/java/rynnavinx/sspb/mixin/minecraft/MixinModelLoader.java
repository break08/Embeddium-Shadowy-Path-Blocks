package rynnavinx.sspb.mixin.minecraft;

import net.fabricmc.fabric.api.renderer.v1.model.FabricBakedModel;
import net.minecraft.client.renderer.texture.atlas.sources.LazyLoadedImage;
import net.minecraft.client.resources.model.*;
import net.minecraft.resources.ResourceLocation;

import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import rynnavinx.sspb.client.SSPBClientMod;
import rynnavinx.sspb.client.gui.SSPBGameOptionPages;
import rynnavinx.sspb.client.render.model.SSPBBakedModel;

import java.util.Map;
import java.util.function.BiFunction;

import static rynnavinx.sspb.client.SSPBClientMod.LOGGER;


@Mixin(ModelBakery.class)
public class MixinModelLoader {

    @Final @Shadow
    private Map<ResourceLocation, BakedModel> bakedTopLevelModels;


    @Unique
    private void embeddium_shadowy_path_blocks$wrapDirtPathModel(){
        ModelResourceLocation id = new ModelResourceLocation("minecraft", "dirt_path", "");
        BakedModel originalBakedModel = bakedTopLevelModels.get(id);
        if(originalBakedModel != null){
            // wrap if not using frapi
            if(!(originalBakedModel instanceof FabricBakedModel) || ((FabricBakedModel) originalBakedModel).isVanillaAdapter()){
                bakedTopLevelModels.replace(id, new SSPBBakedModel(originalBakedModel, SSPBClientMod.options().vanillaPathBlockLighting));
                SSPBGameOptionPages.setVanillaPathBlockLightingOptEnabled(true);
                LOGGER.info("[SSPB] Option to toggle vanilla path block lighting is enabled");
            }
            else{
                SSPBGameOptionPages.setVanillaPathBlockLightingOptEnabled(false);
                LOGGER.info("[SSPB] Modded dirt path rendering detected. Option to toggle vanilla path block lighting is disabled.");
            }
        }
        else{
            SSPBGameOptionPages.setVanillaPathBlockLightingOptEnabled(false);
            LOGGER.error("[SSPB] Something went wrong and the dirt path model was not found. Option to toggle vanilla path block lighting is disabled.");
        }
    }

    @Inject(method = "bakeModels", at = @At(value = "INVOKE", target = "Ljava/util/Set;forEach(Ljava/util/function/Consumer;)V", shift = At.Shift.AFTER), require = 0)
    private void wrapDirtPathModel1_19_3(BiFunction<ResourceLocation, Material, LazyLoadedImage> spriteLoader, CallbackInfo ci){
        embeddium_shadowy_path_blocks$wrapDirtPathModel();
    }
}
