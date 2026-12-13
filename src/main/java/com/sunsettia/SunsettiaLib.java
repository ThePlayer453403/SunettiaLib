package com.sunsettia;

import net.fabricmc.api.ModInitializer;

import net.minecraft.resources.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class SunsettiaLib implements ModInitializer {
	public static final String MOD_ID = "sunsettia";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	public static final List<String> GREETINGS = new ArrayList<>();

	@Override
	public void onInitialize() {
		GREETINGS.add("「向着星辰与深渊，欢迎来到Minecraft」");
		GREETINGS.add("「」");
		LOGGER.info(GREETINGS.get(new Random().nextInt(GREETINGS.size())));
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
