package com.nazratv.tigerdungeons;

import com.mojang.brigadier.Command;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.entity.EntityType;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.item.SpawnEggItem;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

import static net.minecraft.server.command.CommandManager.literal;

public class TigerDungeons implements ModInitializer {
    public static final String MOD_ID = "tigerdungeons";

    public static final Item DUNGEON_KEY = registerItem("dungeon_key", new Item(new Item.Settings().maxCount(16)));
    public static final Item TIGER_CRYSTAL = registerItem("tiger_crystal", new Item(new Item.Settings().maxCount(64)));
    public static final Item ANCIENT_FRAGMENT = registerItem("ancient_fragment", new Item(new Item.Settings().maxCount(64)));

    // v0.2 catalog prototypes: these eggs currently summon the listed vanilla mob types.
    public static final Item DUNGEON_WOLF_EGG = registerItem("dungeon_wolf_spawn_egg",
        new SpawnEggItem(EntityType.WOLF, 0x3B3028, 0xB68B54, new Item.Settings()));
    public static final Item CAVE_STALKER_EGG = registerItem("cave_stalker_spawn_egg",
        new SpawnEggItem(EntityType.CAVE_SPIDER, 0x18252A, 0x54B56A, new Item.Settings()));
    public static final Item RUIN_GUARDIAN_EGG = registerItem("ruin_guardian_spawn_egg",
        new SpawnEggItem(EntityType.RAVAGER, 0x514638, 0xD2A64A, new Item.Settings()));

    // Catalog item for the planned Tiger Tree. Planting/world-generation is a later feature.
    public static final Item TIGER_SAPLING = registerItem("tiger_sapling",
        new Item(new Item.Settings().maxCount(64)));

    public static final RegistryKey<ItemGroup> TIGERDUNGEONS_GROUP_KEY =
        RegistryKey.of(RegistryKeys.ITEM_GROUP, Identifier.of(MOD_ID, "main"));
    public static final ItemGroup TIGERDUNGEONS_GROUP = FabricItemGroup.builder()
        .icon(() -> new ItemStack(TIGER_CRYSTAL))
        .displayName(Text.translatable("itemGroup.tigerdungeons.main"))
        .build();

    private static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM, Identifier.of(MOD_ID, name), item);
    }

    @Override
    public void onInitialize() {
        Registry.register(Registries.ITEM_GROUP, TIGERDUNGEONS_GROUP_KEY, TIGERDUNGEONS_GROUP);
        ItemGroupEvents.modifyEntriesEvent(TIGERDUNGEONS_GROUP_KEY).register(entries -> {
            entries.add(DUNGEON_KEY);
            entries.add(TIGER_CRYSTAL);
            entries.add(ANCIENT_FRAGMENT);
            entries.add(DUNGEON_WOLF_EGG);
            entries.add(CAVE_STALKER_EGG);
            entries.add(RUIN_GUARDIAN_EGG);
            entries.add(TIGER_SAPLING);
        });

        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) ->
            dispatcher.register(literal("tigerdungeons")
                .requires(source -> source.getEntity() instanceof ServerPlayerEntity)
                .executes(context -> {
                    ServerPlayerEntity player = context.getSource().getPlayerOrThrow();
                    player.giveItemStack(new ItemStack(DUNGEON_KEY, 1));
                    player.giveItemStack(new ItemStack(TIGER_CRYSTAL, 3));
                    player.giveItemStack(new ItemStack(ANCIENT_FRAGMENT, 5));
                    player.giveItemStack(new ItemStack(DUNGEON_WOLF_EGG, 1));
                    player.giveItemStack(new ItemStack(CAVE_STALKER_EGG, 1));
                    player.giveItemStack(new ItemStack(RUIN_GUARDIAN_EGG, 1));
                    player.giveItemStack(new ItemStack(TIGER_SAPLING, 1));
                    context.getSource().sendFeedback(() -> Text.literal("§6[TigerDungeons] §aV0.2 katalog eşyaları envanterine eklendi!"), false);
                    return Command.SINGLE_SUCCESS;
                })
            )
        );
    }
}
