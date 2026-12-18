package br.edu.parasita.registry;
import br.edu.parasita.ParasitaMod;
import br.edu.parasita.item.InfectionSporeItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
public class ModItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, ParasitaMod.MODID);
    public static final RegistryObject<Item> SPORE = ITEMS.register("spore", () -> new InfectionSporeItem(new Item.Properties()));
    public static final RegistryObject<Item> CORE = ITEMS.register("core", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> JOURNAL = ITEMS.register("journal", () -> new Item(new Item.Properties().stacksTo(1)));
    public static void register(IEventBus bus) { ITEMS.register(bus); }
}
