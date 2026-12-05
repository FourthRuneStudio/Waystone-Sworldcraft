package com.sworldcraft.waystones;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.LootTable;
import net.neoforged.testframework.junit.EphemeralTestServerProvider;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(EphemeralTestServerProvider.class)
class RegistrationTest {
    @Test void allDesignsUseOneNetworkAndLoadTheirRecipes(MinecraftServer server) {
        String[] ids = {"waystone", "waystone_roots", "waystone_raven", "waystone_crescent"};
        WaystoneBlock[] blocks = {SworldWaystones.WAYSTONE.get(), SworldWaystones.ROOTS.get(),
            SworldWaystones.RAVEN.get(), SworldWaystones.CRESCENT.get()};
        for (int i = 0; i < ids.length; i++) {
            String id = ids[i];
            var identifier = Identifier.parse("sworldwaystones:" + id);
            var block = blocks[i];
            assertInstanceOf(WaystoneBlock.class, block);
            assertTrue(SworldWaystones.isWaystone(block.defaultBlockState()), id);
            assertTrue(SworldWaystones.isWaystone(block.defaultBlockState().setValue(
                net.minecraft.world.level.block.state.properties.BlockStateProperties.DOUBLE_BLOCK_HALF,
                net.minecraft.world.level.block.state.properties.DoubleBlockHalf.UPPER)), id);
            assertTrue(server.getRecipeManager().byKey(ResourceKey.create(Registries.RECIPE, identifier)).isPresent(), id);
            var loot = server.reloadableRegistries().getLootTable(ResourceKey.create(Registries.LOOT_TABLE,
                Identifier.parse("sworldwaystones:blocks/" + id)));
            assertNotSame(LootTable.EMPTY, loot, id);
        }
        assertFalse(SworldWaystones.isWaystone(net.minecraft.world.level.block.Blocks.STONE.defaultBlockState()));
    }
    @Test void recipeAndBlockLootLoadOnServer(MinecraftServer server) {
        assertTrue(server.getRecipeManager().byKey(ResourceKey.create(Registries.RECIPE,
            Identifier.parse("sworldwaystones:waystone"))).isPresent(),"Crafting recipe must load");
        var table=server.reloadableRegistries().getLootTable(ResourceKey.create(Registries.LOOT_TABLE,
            Identifier.parse("sworldwaystones:blocks/waystone")));
        assertNotSame(LootTable.EMPTY,table,"Block loot table must load");
        assertSame(LootContextParamSets.BLOCK,table.getParamSet());
        assertSame(SworldWaystones.WAYSTONE.get(),SworldWaystones.WAYSTONE_ITEM.get().getBlock());
    }
}
