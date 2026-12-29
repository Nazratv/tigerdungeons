package com.nazratv.tigerdungeons;

import com.mojang.brigadier.Command;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

import static net.minecraft.server.command.CommandManager.literal;

public class TigerDungeons implements ModInitializer {
    public static final String MOD_ID = "tigerdungeons";

    public static final Item DUNGEON_KEY = registerItem("dungeon_key", new Item(new Item.Settings().maxCount(16)));
    public static final Item TIGER_CRYSTAL = registerItem("tiger_crystal", new Item(new Item.Settings().maxCount(64)));
    public static final Item ANCIENT_FRAGMENT = registerItem("ancient_fragment", new Item(new Item.Settings().maxCount(64)));

    private static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM, Identifier.of(MOD_ID, name), item);
    }

    @Override
    public void onInitialize() {
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(entries -> {
            entries.add(DUNGEON_KEY);
            entries.add(TIGER_CRYSTAL);
            entries.add(ANCIENT_FRAGMENT);
        });

        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) ->
            dispatcher.register(literal("tigerdungeons")
                .requires(source -> source.getEntity() instanceof ServerPlayerEntity)
                .executes(context -> {
                    ServerPlayerEntity player = context.getSource().getPlayerOrThrow();
                    player.giveItemStack(new ItemStack(DUNGEON_KEY, 1));
                    player.giveItemStack(new ItemStack(TIGER_CRYSTAL, 3));
                    player.giveItemStack(new ItemStack(ANCIENT_FRAGMENT, 5));
                    context.getSource().sendFeedback(() -> Text.literal("§6[TigerDungeons] §aİlk sürüm eşyaları envanterine eklendi!"), false);
                    return Command.SINGLE_SUCCESS;
                })
            )
        );
    }
}
