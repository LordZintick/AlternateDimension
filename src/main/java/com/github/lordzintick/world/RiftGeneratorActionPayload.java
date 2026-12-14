package com.github.lordzintick.world;

import com.github.lordzintick.init.AlternateDimensionModComponents;
import com.github.lordzintick.init.AlternateDimensionModRegistries;
import com.lordkittycat.alternate_dimension.AlternateDimensionMod;
import com.github.lordzintick.world.SubworldPortalBlock;
import com.lordkittycat.alternate_dimension.block.entity.RiftGeneratorBlockEntity;
import com.lordkittycat.alternate_dimension.init.AlternateDimensionModBlocks;
import com.lordkittycat.alternate_dimension.init.AlternateDimensionModItems;
import io.netty.buffer.ByteBuf;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.ByIdMap;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.network.handling.IPayloadContext;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

public record RiftGeneratorActionPayload(Action action, BlockPos pos) implements CustomPacketPayload {
    public static final Type<RiftGeneratorActionPayload> TYPE =
            new Type<>(Identifier.fromNamespaceAndPath(AlternateDimensionMod.MODID, "rift_generator_action"));

    public static final StreamCodec<ByteBuf, RiftGeneratorActionPayload> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.idMapper(ByIdMap.continuous(Action::ordinal, Action.values(), ByIdMap.OutOfBoundsStrategy.ZERO), Action::ordinal), RiftGeneratorActionPayload::action,
            BlockPos.STREAM_CODEC, RiftGeneratorActionPayload::pos,
            RiftGeneratorActionPayload::new
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public enum Action {CREATE_LINK, TOGGLE_RIFT}

    public static void handleServer(RiftGeneratorActionPayload payload, IPayloadContext context) {
        context.enqueueWork(() -> {
            if (!(context.player() instanceof ServerPlayer player)) return;
            ServerLevel level = player.level();
            BlockPos pos = payload.pos;

            if (!(level.getBlockEntity(pos) instanceof RiftGeneratorBlockEntity be)) return;

            if (payload.action == Action.CREATE_LINK) {
                ArrayList<WorldFeature> features = new ArrayList<>();

                for (int i = 0; i < 9; i++) {
                    ItemStack stack = be.getItem(i);

                    WorldModifier modifier = stack.get(AlternateDimensionModComponents.WORLD_MODIFIER);
                    if (modifier != null) {
                        features.addAll(modifier.features().stream()
                                .map(Holder::value).toList());
                    }
                }

                if (features.isEmpty()) return;
                if (!features.stream()
                        .map(WorldFeature::transformer)
                        .filter(t -> t instanceof WorldTransformer.World)
                        .allMatch(new HashSet<>()::add)) return;
                if (features.stream()
                        .map(WorldFeature::transformer).noneMatch(t -> t instanceof WorldTransformer.World)) return;
                if (features.stream()
                        .map(WorldFeature::transformer).noneMatch(t -> t instanceof WorldTransformer.Biome)) return;

                for (int i = 0; i < 9; i++) {
                    ItemStack stack = be.getItem(i);

                    WorldModifier modifier = stack.get(AlternateDimensionModComponents.WORLD_MODIFIER);
                    if (modifier != null) {
                        be.removeItem(i, 1);
                    }
                }

                ItemStack link = AlternateDimensionModItems.SUBWORLD_LINK.toStack();
                link.set(AlternateDimensionModComponents.WORLD_LINK, new WorldLinkComponent(HolderSet.direct(features.stream()
                        .map(AlternateDimensionModRegistries.WORLD_FEATURES::wrapAsHolder).toList()), Optional.empty()));

                be.setItem(9, link);
                be.setChanged();

                level.playSound(null, pos, SoundEvents.ENCHANTMENT_TABLE_USE, SoundSource.BLOCKS);
            } else if (payload.action == Action.TOGGLE_RIFT) {
                ItemStack link = be.getItem(10);
                BlockPos riftPos = pos.above();

                if (level.isEmptyBlock(riftPos)) {
                    WorldLinkComponent comp = link.get(AlternateDimensionModComponents.WORLD_LINK);
                    if (comp == null) return;

                    if (!comp.tryCreateLinkedPortal(level, riftPos)) {
                        WorldLinkComponent newComp = comp.setLinkedWorld(link, SubworldManager.createNewSubworldKey());
                        SubworldManager.createSubworld(level.getServer(), newComp);

                        SubworldPortalBlock.createPortal(level, riftPos, newComp.linkedWorld().get());
                    }
                } else if (level.getBlockState(riftPos).is(AlternateDimensionModBlocks.SUBWORLD_PORTAL)) {
                    level.destroyBlock(riftPos, false);
                }
            }
        });
    }
}
