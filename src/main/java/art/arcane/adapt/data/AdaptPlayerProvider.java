package art.arcane.adapt.data;

import art.arcane.adapt.Adapt;
import art.arcane.adapt.model.AdaptPlayer;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ICapabilitySerializable;
import net.minecraftforge.common.util.LazyOptional;

public class AdaptPlayerProvider implements ICapabilitySerializable<CompoundTag> {
    public static final ResourceLocation ID = ResourceLocation.fromNamespaceAndPath(Adapt.MODID, "player_data");

    private final AdaptPlayer data = new AdaptPlayer();
    private final LazyOptional<AdaptPlayer> holder = LazyOptional.of(() -> data);

    @Override
    public <T> LazyOptional<T> getCapability(Capability<T> capability, Direction side) {
        return capability == AdaptPlayerCapability.ADAPT_PLAYER ? holder.cast() : LazyOptional.empty();
    }

    @Override
    public CompoundTag serializeNBT() {
        return GsonNbtSerializer.write(data);
    }

    @Override
    public void deserializeNBT(CompoundTag nbt) {
        GsonNbtSerializer.readInto(nbt, data, AdaptPlayer.class);
    }

    public void invalidate() {
        holder.invalidate();
    }
}
