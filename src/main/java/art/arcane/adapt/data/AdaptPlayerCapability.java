package art.arcane.adapt.data;

import art.arcane.adapt.model.AdaptPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.CapabilityManager;
import net.minecraftforge.common.capabilities.CapabilityToken;

import java.util.Optional;

public final class AdaptPlayerCapability {
    public static final Capability<AdaptPlayer> ADAPT_PLAYER = CapabilityManager.get(new CapabilityToken<>() {});

    private AdaptPlayerCapability() {
    }

    public static Optional<AdaptPlayer> get(Player player) {
        return player.getCapability(ADAPT_PLAYER).resolve();
    }
}
