package Me.D3rp.arglebargle.event;

import Me.D3rp.arglebargle.Main;
import Me.D3rp.arglebargle.block.ModBlocks;
import net.minecraft.world.entity.npc.VillagerTrades;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.trading.MerchantOffer;
import net.minecraftforge.event.village.WandererTradesEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.List;

@Mod.EventBusSubscriber(modid = Main.MOD_ID)
public class ModEvents {

    @SubscribeEvent
    public static void addCustomWanderingTrades(WandererTradesEvent event) {
        List<VillagerTrades.ItemListing> genericTrades = event.getGenericTrades();
        List<VillagerTrades.ItemListing> rareTrades = event.getRareTrades();


//        rareTrades.add((pTrader, pRandom) -> new MerchantOffer(
//                new ItemStack(Items.EMERALD, 24),
//                new ItemStack(ModItems.METAL_DETECTOR.get(), 1),
//                2, 12, 0.15f));
    }
}