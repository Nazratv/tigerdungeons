package com.nazratv.tigerdungeons;

import com.mojang.brigadier.Command;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.entity.EntityType;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.entity.SpawnLocationTypes;
import net.minecraft.entity.SpawnRestriction;
import net.minecraft.entity.mob.CaveSpiderEntity;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.mob.RavagerEntity;
import net.minecraft.entity.passive.WolfEntity;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.world.biome.Biome;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.block.PillarBlock;
import net.minecraft.block.LeavesBlock;
import net.minecraft.item.BlockItem;
import net.minecraft.world.Heightmap;
import net.minecraft.util.math.BlockPos;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.item.SpawnEggItem;
import net.minecraft.sound.SoundEvent;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

import static net.minecraft.server.command.CommandManager.literal;
import static net.minecraft.server.command.CommandManager.argument;
import com.mojang.brigadier.arguments.StringArgumentType;
import net.minecraft.server.world.ServerWorld;
import com.mojang.datafixers.util.Pair;

public class TigerDungeons implements ModInitializer {
    public static final String MOD_ID = "tigerdungeons";

    public static final SoundEvent CURSED_AMBIENCE = registerSound("cursed_forest_ambience");
    public static final SoundEvent TIGER_AMBIENCE = registerSound("tiger_forest_ambience");
    public static final SoundEvent RUINS_AMBIENCE = registerSound("ancient_ruins_ambience");
    public static final SoundEvent CAVES_AMBIENCE = registerSound("dark_caves_ambience");

    private static SoundEvent registerSound(String name) {
        Identifier id = Identifier.of(MOD_ID, name);
        return Registry.register(Registries.SOUND_EVENT, id, SoundEvent.of(id));
    }

    public static final Item DUNGEON_KEY = registerItem("dungeon_key", new Item(new Item.Settings().maxCount(16)));
    public static final Item TIGER_CRYSTAL = registerItem("tiger_crystal", new Item(new Item.Settings().maxCount(64)));
    public static final Item ANCIENT_FRAGMENT = registerItem("ancient_fragment", new Item(new Item.Settings().maxCount(64)));

    // Custom biome tree blocks and cave crystal. Registered before item-group setup.
    public static final Block CURSED_LOG = registerBlock("cursed_log",
        new PillarBlock(AbstractBlock.Settings.copy(Blocks.OAK_LOG)));
    public static final Block CURSED_LEAVES = registerBlock("cursed_leaves",
        new LeavesBlock(AbstractBlock.Settings.copy(Blocks.OAK_LEAVES)));
    public static final Block TIGER_LOG = registerBlock("tiger_log",
        new PillarBlock(AbstractBlock.Settings.copy(Blocks.OAK_LOG)));
    public static final Block TIGER_LEAVES = registerBlock("tiger_leaves",
        new LeavesBlock(AbstractBlock.Settings.copy(Blocks.OAK_LEAVES)));
    public static final Block ANCIENT_LOG = registerBlock("ancient_log",
        new PillarBlock(AbstractBlock.Settings.copy(Blocks.OAK_LOG)));
    public static final Block ANCIENT_LEAVES = registerBlock("ancient_leaves",
        new LeavesBlock(AbstractBlock.Settings.copy(Blocks.OAK_LEAVES)));
    public static final Block DARK_CRYSTAL_BLOCK = registerBlock("dark_crystal_block",
        new Block(AbstractBlock.Settings.copy(Blocks.AMETHYST_BLOCK).luminance(state -> 7)));

    public static final Block CURSED_GRASS = registerBlock("cursed_grass_block",
        new Block(AbstractBlock.Settings.copy(Blocks.GRASS_BLOCK)));
    public static final Block TIGER_GRASS = registerBlock("tiger_grass_block",
        new Block(AbstractBlock.Settings.copy(Blocks.GRASS_BLOCK)));
    public static final Block ANCIENT_GRASS = registerBlock("ancient_grass_block",
        new Block(AbstractBlock.Settings.copy(Blocks.GRASS_BLOCK)));
    public static final Block DARK_STONE = registerBlock("dark_stone",
        new Block(AbstractBlock.Settings.copy(Blocks.DEEPSLATE)));

    public static final EntityType<DungeonWolfEntity> DUNGEON_WOLF = Registry.register(
        Registries.ENTITY_TYPE, Identifier.of(MOD_ID, "dungeon_wolf"),
        EntityType.Builder.create(DungeonWolfEntity::new, SpawnGroup.CREATURE).dimensions(0.7f, 0.9f).build("dungeon_wolf"));

    public static final EntityType<CaveStalkerEntity> CAVE_STALKER = Registry.register(
        Registries.ENTITY_TYPE, Identifier.of(MOD_ID, "cave_stalker"),
        EntityType.Builder.create(CaveStalkerEntity::new, SpawnGroup.MONSTER).dimensions(0.9f, 0.7f).build("cave_stalker"));

    public static final EntityType<RuinGuardianEntity> RUIN_GUARDIAN = Registry.register(
        Registries.ENTITY_TYPE, Identifier.of(MOD_ID, "ruin_guardian"),
        EntityType.Builder.create(RuinGuardianEntity::new, SpawnGroup.MONSTER).dimensions(1.95f, 2.2f).build("ruin_guardian"));

    public static final Item DUNGEON_WOLF_EGG = registerItem("dungeon_wolf_spawn_egg",
        new SpawnEggItem(DUNGEON_WOLF, 0x3B3028, 0xB68B54, new Item.Settings()));
    public static final Item CAVE_STALKER_EGG = registerItem("cave_stalker_spawn_egg",
        new SpawnEggItem(CAVE_STALKER, 0x18252A, 0x54B56A, new Item.Settings()));
    public static final Item RUIN_GUARDIAN_EGG = registerItem("ruin_guardian_spawn_egg",
        new SpawnEggItem(RUIN_GUARDIAN, 0x514638, 0xD2A64A, new Item.Settings()));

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

    private static Block registerBlock(String name, Block block) {
        Identifier id = Identifier.of(MOD_ID, name);
        Registry.register(Registries.BLOCK, id, block);
        Registry.register(Registries.ITEM, id, new BlockItem(block, new Item.Settings()));
        return block;
    }

    @Override
    public void onInitialize() {
        Registry.register(Registries.FEATURE, Identifier.of(MOD_ID, "surface_paint"), new SurfacePaintFeature());
        Registry.register(Registries.FEATURE, Identifier.of(MOD_ID, "mob_lair"), new MobLairFeature());

        FabricDefaultAttributeRegistry.register(DUNGEON_WOLF, WolfEntity.createWolfAttributes());
        FabricDefaultAttributeRegistry.register(CAVE_STALKER, CaveSpiderEntity.createCaveSpiderAttributes());
        FabricDefaultAttributeRegistry.register(RUIN_GUARDIAN, RavagerEntity.createRavagerAttributes());
        SpawnRestriction.register(DUNGEON_WOLF, SpawnLocationTypes.ON_GROUND,
            Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, MobEntity::canMobSpawn);
        SpawnRestriction.register(CAVE_STALKER, SpawnLocationTypes.ON_GROUND,
            Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, HostileEntity::canSpawnInDark);
        SpawnRestriction.register(RUIN_GUARDIAN, SpawnLocationTypes.ON_GROUND,
            Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, HostileEntity::canSpawnInDark);

        Registry.register(Registries.ITEM_GROUP, TIGERDUNGEONS_GROUP_KEY, TIGERDUNGEONS_GROUP);
        ItemGroupEvents.modifyEntriesEvent(TIGERDUNGEONS_GROUP_KEY).register(entries -> {
            entries.add(DUNGEON_KEY);
            entries.add(TIGER_CRYSTAL);
            entries.add(ANCIENT_FRAGMENT);
            entries.add(DUNGEON_WOLF_EGG);
            entries.add(CAVE_STALKER_EGG);
            entries.add(RUIN_GUARDIAN_EGG);
            entries.add(TIGER_SAPLING);
            entries.add(CURSED_LOG);
            entries.add(CURSED_LEAVES);
            entries.add(TIGER_LOG);
            entries.add(TIGER_LEAVES);
            entries.add(ANCIENT_LOG);
            entries.add(ANCIENT_LEAVES);
            entries.add(DARK_CRYSTAL_BLOCK);
            entries.add(CURSED_GRASS);
            entries.add(TIGER_GRASS);
            entries.add(ANCIENT_GRASS);
            entries.add(DARK_STONE);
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
                    context.getSource().sendFeedback(() -> Text.literal("§6[TigerDungeons] §aKatalog eşyaları envanterine eklendi!"), false);
                    return Command.SINGLE_SUCCESS;
                })
                .then(literal("git")
                    .requires(source -> source.hasPermissionLevel(2))
                    .then(argument("biome", StringArgumentType.word())
                        .suggests((context, builder) -> {
                            builder.suggest("cursed_forest");
                            builder.suggest("tiger_forest");
                            builder.suggest("ancient_ruins");
                            builder.suggest("dark_caves");
                            return builder.buildFuture();
                        })
                        .executes(context -> {
                            ServerPlayerEntity player = context.getSource().getPlayerOrThrow();
                            String biomeName = StringArgumentType.getString(context, "biome");
                            Identifier biomeId = biomeName.contains(":")
                                ? Identifier.tryParse(biomeName)
                                : Identifier.of(MOD_ID, biomeName);
                            if (biomeId == null || !biomeId.getNamespace().equals(MOD_ID)) {
                                context.getSource().sendError(Text.literal(
                                    "Gecersiz biyom adi. Ornek: tiger_forest"));
                                return 0;
                            }
                            RegistryKey<Biome> biomeKey = RegistryKey.of(RegistryKeys.BIOME, biomeId);
                            ServerWorld world = player.getServerWorld();
                            boolean underground = biomeId.getPath().equals("dark_caves");
                            BlockPos destination = locateCustomBiome(world, biomeKey,
                                player.getBlockPos(), underground);
                            if (destination == null) {
                                context.getSource().sendError(Text.literal(
                                    "TigerDungeons: " + biomeId.getPath()
                                    + " biyomu bu dunyada aranilan alanda bulunamadi. "
                                    + "TigerDungeons World presetinde yeni bir dunya kullan."
                                ));
                                return 0;
                            }
                            player.teleport(world, destination.getX() + 0.5, destination.getY(),
                                destination.getZ() + 0.5, player.getYaw(), player.getPitch());
                            context.getSource().sendFeedback(() -> Text.literal(
                                "§6[TigerDungeons] §a" + biomeId.getPath()
                                + " biyomuna isinlandin!"), false);
                            return Command.SINGLE_SUCCESS;
                        })
                    )
                )
                .then(literal("biyom")
                    .executes(context -> {
                        ServerPlayerEntity player = context.getSource().getPlayerOrThrow();
                        RegistryEntry<Biome> current = player.getServerWorld().getBiome(player.getBlockPos());
                        String id = current.getKey()
                            .map(key -> key.getValue().toString())
                            .orElse("kayitsiz");
                        context.getSource().sendFeedback(
                            () -> Text.literal("§6[TigerDungeons] §eBulundugun biyom: §f" + id), false);
                        return Command.SINGLE_SUCCESS;
                    })
                )
            )
        );
    }

    private static BlockPos locateCustomBiome(ServerWorld world, RegistryKey<Biome> biomeKey,
                                                BlockPos origin, boolean underground) {
        int[] yLevels = underground
            ? new int[] {-32, -48, -16}
            : new int[] {origin.getY(), 64, 0};

        for (int y : yLevels) {
            Pair<BlockPos, RegistryEntry<Biome>> found = world.locateBiome(
                entry -> entry.matchesKey(biomeKey),
                new BlockPos(origin.getX(), y, origin.getZ()),
                8000, 32, underground ? 16 : 64
            );
            if (found == null) {
                continue;
            }

            BlockPos foundPos = found.getFirst();
            if (underground) {
                // Search nearby for a two-block-high cave air pocket with a solid floor.
                for (int dx = -8; dx <= 8; dx += 2) {
                    for (int dz = -8; dz <= 8; dz += 2) {
                        for (int dy = 24; dy >= -24; dy--) {
                            BlockPos candidate = foundPos.add(dx, dy, dz);
                            BlockPos floor = candidate.down();
                            if (world.getBiome(candidate).matchesKey(biomeKey)
                                && world.getBlockState(candidate).isAir()
                                && world.getBlockState(candidate.up()).isAir()
                                && world.getBlockState(floor).isSolidBlock(world, floor)) {
                                return candidate;
                            }
                        }
                    }
                }
            } else {
                world.getChunk(foundPos.getX() >> 4, foundPos.getZ() >> 4);
                int surfaceY = world.getTopY(
                    Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, foundPos.getX(), foundPos.getZ());
                BlockPos surfaceFloor = new BlockPos(foundPos.getX(), surfaceY - 1, foundPos.getZ());
                if (world.getBiome(surfaceFloor).matchesKey(biomeKey)) {
                    return surfaceFloor.up();
                }
                if (world.getBiome(foundPos).matchesKey(biomeKey)
                    && world.getBlockState(foundPos).isAir()
                    && world.getBlockState(foundPos.up()).isAir()) {
                    return foundPos;
                }
            }
        }
        return null;
    }
}
