package art.arcane.adapt;

import art.arcane.adapt.data.AdaptPlayerCapability;
import art.arcane.adapt.data.AdaptPlayerDataEvents;
import com.mojang.logging.LogUtils;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.entity.Entity;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.*;
import org.slf4j.Logger;
 
@Mod(Adapt.MODID)
public class Adapt {
    public static final String MODID = "adapt";
    private static final Logger LOGGER = LogUtils.getLogger();
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, MODID);
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, MODID);
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES = DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, MODID);
    public static final DeferredRegister<CreativeModeTab> CREATIVE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);

    public static final RegistryObject<CreativeModeTab> TAB = CREATIVE_TABS.register(MODID+"_tab", () -> CreativeModeTab.builder()
            .title(Component.literal("Adapt"))
            //.icon(() -> new ItemStack(ICON.get()))
            .displayItems((params, output) -> {
                //output.accept(ITEM.get());
            })
            .build());


    public Adapt(FMLJavaModLoadingContext context) {
        IEventBus modEventBus = context.getModEventBus();
        BLOCKS.register(modEventBus);
        ITEMS.register(modEventBus);
        BLOCK_ENTITIES.register(modEventBus);
        CREATIVE_TABS.register(modEventBus);
        modEventBus.addListener(AdaptPlayerDataEvents::onRegisterCapabilities);
        MinecraftForge.EVENT_BUS.addGenericListener(Entity.class, AdaptPlayerDataEvents::onAttachCapabilities);
        MinecraftForge.EVENT_BUS.addListener(AdaptPlayerDataEvents::onPlayerClone);
        modEventBus.register(this);
    }
    
    void go() {
        AdaptPlayerCapability.get(player).ifPresent(data -> {
            data.xp += 100;
        });
    }
}
