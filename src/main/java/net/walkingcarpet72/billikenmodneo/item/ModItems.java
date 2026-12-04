package net.walkingcarpet72.billikenmodneo.item;




import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.walkingcarpet72.billikenmodneo.BillikenMod;
import net.walkingcarpet72.billikenmodneo.component.ModDataComponents;
import net.walkingcarpet72.billikenmodneo.item.custom.FrisbeeItem;
//import net.walkingcarpet72.billikenmodneo.item.custom.TomatoItem;

public class ModItems {

    public static final DeferredRegister.Items ITEMS =
            DeferredRegister.createItems(BillikenMod.MOD_ID);


    public static final DeferredItem<Item> TUITION = ITEMS.register("tuition",
            () -> new Item(new Item.Properties()));


    public static final DeferredItem<Item> FRISBEE = ITEMS.register("frisbee",
            () -> new FrisbeeItem(new Item.Properties().stacksTo(1).component(ModDataComponents.CURVE.get(), 0.0)
                    .component(ModDataComponents.POWER.get(), 0)
                    .component(ModDataComponents.Y_ANGLE.get(), 0.0)));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
