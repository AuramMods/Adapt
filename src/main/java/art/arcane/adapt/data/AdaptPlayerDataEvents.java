package art.arcane.adapt.data;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.common.capabilities.RegisterCapabilitiesEvent;
import net.minecraftforge.common.util.FakePlayer;
import net.minecraftforge.event.AttachCapabilitiesEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;

public final class AdaptPlayerDataEvents {
    private AdaptPlayerDataEvents() {
    }

    public static void onRegisterCapabilities(RegisterCapabilitiesEvent event) {
        event.register(art.arcane.adapt.model.AdaptPlayer.class);
    }

    public static void onAttachCapabilities(AttachCapabilitiesEvent<Entity> event) {
        if (!(event.getObject() instanceof Player player) || player instanceof FakePlayer) {
            return;
        }

        AdaptPlayerProvider provider = new AdaptPlayerProvider();
        event.addCapability(AdaptPlayerProvider.ID, provider);
        event.addListener(provider::invalidate);
    }

    public static void onPlayerClone(PlayerEvent.Clone event) {
        event.getOriginal().reviveCaps();
        try {
            event.getOriginal().getCapability(AdaptPlayerCapability.ADAPT_PLAYER).ifPresent(oldData ->
                    event.getEntity().getCapability(AdaptPlayerCapability.ADAPT_PLAYER).ifPresent(newData ->
                            GsonNbtSerializer.copyFields(oldData, newData)
                    )
            );
        } finally {
            event.getOriginal().invalidateCaps();
        }
    }
}
