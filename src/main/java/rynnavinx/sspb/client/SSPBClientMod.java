package rynnavinx.sspb.client;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import rynnavinx.sspb.client.gui.SSPBGameOptions;
import rynnavinx.sspb.reflection.ReflectionAoFaceData;
import rynnavinx.sspb.reflection.ReflectionSmoothLightPipeline;


@Mod(SSPBClientMod.MOD_ID)
public class SSPBClientMod {

	public static final String MOD_ID = "sspb";
	public static final Logger LOGGER = LoggerFactory.getLogger("SSPB");
	private static SSPBGameOptions CONFIG;


	public static SSPBGameOptions options() {
		return CONFIG;
	}

	public SSPBClientMod() {
		FMLJavaModLoadingContext.get().getModEventBus().addListener(this::onInitializeClient);
	}

	private void onInitializeClient(final FMLClientSetupEvent event) {
		try {
			ReflectionAoFaceData.InitReflectionAoFaceData();
			ReflectionSmoothLightPipeline.InitReflectionSmoothLightPipeline();

			CONFIG = SSPBGameOptions.load();
			CONFIG.updateShadowyness(CONFIG.shadowynessPercent);

			LOGGER.info("[SSPB] Broken dirt path lighting is best dirt path lighting lol");
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}
}