package net.shubham.swordmod.item;

import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.minecraft.item.Item;
import net.minecraft.item.SwordItem;
import net.minecraft.item.ToolMaterials;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.shubham.swordmod.SwordMod;

public class ModItems {
    // Creating the custom sword
    public static final Item IRON_SLAYER = registerItem("iron_slayer",
            new SwordItem(ToolMaterials.IRON, 5, -2.4f, new FabricItemSettings()));

    private static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM, new Identifier(SwordMod.MOD_ID, name), item);
    }

    public static void registerModItems() {
        SwordMod.LOGGER.info("Registering Mod Items for " + SwordMod.MOD_ID);
    }
}
