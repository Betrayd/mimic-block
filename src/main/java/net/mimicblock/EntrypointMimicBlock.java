package net.mimicblock;

import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.mimicblock.command.MimicCommand;
import net.minecraft.util.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class EntrypointMimicBlock implements ModInitializer {
	public static final String MOD_ID = "mimic-block";

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		// This code runs as soon as Minecraft is in a mod-load-ready state.
		// However, some things (like resources) may still be uninitialized.
		// Proceed with mild caution.

		LOGGER.info("MimicBlock initialized");
		MimicBlockBlocks.register();
		MimicBlockBlockEntities.register();

		CommandRegistrationCallback.EVENT.register(MimicCommand::register);
	}

	public static Identifier id(String path) {
		return new Identifier(MOD_ID, path);
	}
}
