package com.example;

import net.fabricmc.api.ModInitializer;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ExampleMod implements ModInitializer {
	public static final String MOD_ID = "my-mod";

	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	// Items need a registry key in their properties (required since 1.21.2)
	public static final ResourceKey<Item> RUBY_KEY =
			ResourceKey.create(Registries.ITEM, id("ruby"));

	public static final Item RUBY = Registry.register(
			BuiltInRegistries.ITEM,
			RUBY_KEY,
			new Item(new Item.Properties().setId(RUBY_KEY))
	);

	@Override
	public void onInitialize() {
		LOGGER.info("My Mod loaded! Ruby item registered.");
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
