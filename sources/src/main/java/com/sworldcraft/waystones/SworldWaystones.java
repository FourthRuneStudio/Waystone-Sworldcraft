package com.sworldcraft.waystones;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.server.ServerStoppedEvent;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;

@Mod(SworldWaystones.ID)
public final class SworldWaystones {
    public static final String ID = "sworldwaystones";
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(ID);
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(ID);
    public static final DeferredBlock<WaystoneBlock> WAYSTONE = BLOCKS.registerBlock("waystone", WaystoneBlock::new,
        properties -> properties.mapColor(MapColor.COLOR_PURPLE).strength(3.5F, 1200F).noOcclusion()
            .pushReaction(net.minecraft.world.level.material.PushReaction.IMMOVEABLE).lightLevel(state -> 10));
    public static final DeferredItem<BlockItem> WAYSTONE_ITEM = ITEMS.registerSimpleBlockItem("waystone", WAYSTONE);
    public static final DeferredBlock<WaystoneBlock> ROOTS = variant("waystone_roots");
    public static final DeferredBlock<WaystoneBlock> RAVEN = variant("waystone_raven");
    public static final DeferredBlock<WaystoneBlock> CRESCENT = variant("waystone_crescent");
    public static final DeferredItem<BlockItem> ROOTS_ITEM = ITEMS.registerSimpleBlockItem("waystone_roots", ROOTS);
    public static final DeferredItem<BlockItem> RAVEN_ITEM = ITEMS.registerSimpleBlockItem("waystone_raven", RAVEN);
    public static final DeferredItem<BlockItem> CRESCENT_ITEM = ITEMS.registerSimpleBlockItem("waystone_crescent", CRESCENT);

    private static DeferredBlock<WaystoneBlock> variant(String name) {
        return BLOCKS.registerBlock(name, WaystoneBlock::new,
            properties -> properties.mapColor(MapColor.COLOR_PURPLE).strength(3.5F, 1200F).noOcclusion()
                .pushReaction(net.minecraft.world.level.material.PushReaction.IMMOVEABLE).lightLevel(state -> 10));
    }

    /** All registered designs share the same discovery store and teleportation network. */
    static boolean isWaystone(net.minecraft.world.level.block.state.BlockState state) {
        return state.getBlock() instanceof WaystoneBlock;
    }

    public static final DeferredRegister<net.minecraft.world.inventory.MenuType<?>> MENUS = DeferredRegister.create(net.minecraft.core.registries.Registries.MENU, ID);
    public static final net.neoforged.neoforge.registries.DeferredHolder<net.minecraft.world.inventory.MenuType<?>, net.minecraft.world.inventory.MenuType<ArcaneMenu>> ARCANE_MENU =
        MENUS.register("arcane_waystone", () -> net.neoforged.neoforge.common.extensions.IMenuTypeExtension.create(ArcaneMenu::new));

    public SworldWaystones(IEventBus bus) {
        MENUS.register(bus);
        bus.addListener(ArcaneAction::register);
        BLOCKS.register(bus);
        ITEMS.register(bus);
        bus.addListener(this::creative);
        NeoForge.EVENT_BUS.addListener((ServerStoppedEvent event) -> WaystoneStore.release(event.getServer()));
    }
    private void creative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.FUNCTIONAL_BLOCKS) {
            event.accept(WAYSTONE_ITEM);
            event.accept(ROOTS_ITEM);
            event.accept(RAVEN_ITEM);
            event.accept(CRESCENT_ITEM);
        }
    }
}
