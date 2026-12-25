	package net.shubham.swordmod;

	import net.fabricmc.api.ModInitializer;
	import net.shubham.swordmod.item.ModItems;
	import org.slf4j.Logger;
	import org.slf4j.LoggerFactory;
	import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
	import net.shubham.swordmod.SwordMod;


	public class SwordMod implements ModInitializer {
		public static final String MOD_ID = "swordmod";
		public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

		@Override
		public void onInitialize() {
			LOGGER.info("Hello Fabric world!");
			ModItems.registerModItems();
			net.shubham.swordmod.item.ModItemGroups.registerItemGroups();

		}
	}
