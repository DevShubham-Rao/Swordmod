package net.shubham.swordmod.item;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registry;
import net.minecraft.registry.Registries;
import net.minecraft.text.Text;
import net.shubham.swordmod.SwordMod;
import net.minecraft.util.Identifier;


public class ModItemGroups {
    public static final ItemGroup SWORD_GROUP = FabricItemGroup.builder()
            .displayName(Text.translatable("itemGroup.swordmod.combat"))
            .icon(() -> new ItemStack(net.shubham.swordmod.item.ModItems.IRON_SLAYER))
            .entries((context, entries) -> {
                entries.add(net.shubham.swordmod.item.ModItems.IRON_SLAYER);
            })
            .build();

    public static void registerItemGroups() {
        Registry.register(Registries.ITEM_GROUP, new Identifier(SwordMod.MOD_ID, "combat"), SWORD_GROUP);
    }
}
