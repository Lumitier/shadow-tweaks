package com.lumitier.shadowtweaks.client;

import com.lumitier.shadowtweaks.ShadowTweaks;

/**
 * Client-Entrypoint. Laedt die Config, mehr passiert hier nicht -
 * die eigentliche Arbeit macht die Mixin.
 */
@net.neoforged.fml.common.Mod(value = "shadowtweaks", dist = net.neoforged.api.distmarker.Dist.CLIENT)
public class ShadowTweaksClient {

	public ShadowTweaksClient(net.neoforged.bus.api.IEventBus modBus, net.neoforged.fml.ModContainer container) {
		container.registerExtensionPoint(net.neoforged.neoforge.client.gui.IConfigScreenFactory.class,
			(net.neoforged.neoforge.client.gui.IConfigScreenFactory) (mod, parent) -> com.lumitier.shadowtweaks.config.ModMenuIntegration.create(parent));

		ShadowTweaks.load();
		ShadowTweaks.LOGGER.info("[Shadow Tweaks] Client-Init ok. (Phase 1: Geruest, Config, Groesse.)");

	}
}
