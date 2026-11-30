package rynnavinx.sspb.common.client;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import rynnavinx.sspb.common.client.options.SSPBOptions;


@Mod(value = SSPBClientMod.MOD_ID, dist = Dist.CLIENT)
public class SSPBClientMod {

	public static final String MOD_ID = "sspb";
	public static final Logger LOGGER = LoggerFactory.getLogger("SSPB");
	private static SSPBOptions CONFIG;

	public static SSPBOptions options() {
		return CONFIG;
	}

	public SSPBClientMod(IEventBus modEventBus) {
		modEventBus.addListener(this::onInitializeClient);
	}

	private void onInitializeClient(final FMLClientSetupEvent event) {
		try {
			/*
			ReflectionAoFaceData.InitReflectionAoFaceData();
			ReflectionSmoothLightPipeline.InitReflectionSmoothLightPipeline();

			 */

			CONFIG = SSPBOptions.load();
			CONFIG.updateShadowyness(CONFIG.shadowynessPercent);

			LOGGER.info("[SSPB] Broken dirt path lighting is best dirt path lighting lol");
		} catch (Exception e) {
			LOGGER.error("[SSPB] Failed to initialize", e);
		}
	}
}