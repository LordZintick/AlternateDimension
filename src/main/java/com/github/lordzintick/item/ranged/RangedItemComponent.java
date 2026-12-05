package com.github.lordzintick.item.ranged;

import com.github.lordzintick.util.SoundData;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import java.util.Optional;

public record RangedItemComponent(
        Item projectile, Optional<SoundData> sound,
        boolean automatic, int chargeTime, int cooldown,
        float power, double damage, int knockback, float inaccuracy
) {
    public static final Codec<RangedItemComponent> CODEC = RecordCodecBuilder.create(instance ->
            instance.group(
                    BuiltInRegistries.ITEM.byNameCodec().fieldOf("projectile_look").forGetter(RangedItemComponent::projectile),
                    SoundData.CODEC.optionalFieldOf("sound").forGetter(RangedItemComponent::sound),
                    Codec.BOOL.optionalFieldOf("auto_fire", false).forGetter(RangedItemComponent::automatic),
                    Codec.INT.optionalFieldOf("charge_time", 20).forGetter(RangedItemComponent::chargeTime),
                    Codec.INT.optionalFieldOf("cooldown", 0).forGetter(RangedItemComponent::cooldown),
                    Codec.FLOAT.optionalFieldOf("power", 3f).forGetter(RangedItemComponent::power),
                    Codec.DOUBLE.optionalFieldOf("damage", 2d).forGetter(RangedItemComponent::damage),
                    Codec.INT.optionalFieldOf("knockback", 0).forGetter(RangedItemComponent::knockback),
                    Codec.FLOAT.optionalFieldOf("inaccuracy", 1f).forGetter(RangedItemComponent::inaccuracy)
            ).apply(instance, RangedItemComponent::new)
    );

    public static final StreamCodec<RegistryFriendlyByteBuf, RangedItemComponent> STREAM_CODEC = ByteBufCodecs.fromCodecWithRegistries(CODEC);

    public void fireProjectile(LivingEntity shooter, ItemStack stack, float charge) {
        Level level = shooter.level();

        if (level instanceof ServerLevel serverLevel) {
            ItemProjectile projectile = new ItemProjectile(
                    shooter,
                    serverLevel,
                    this.projectile.getDefaultInstance()
            );

            projectile.configureStats(damage * charge, knockback);
            projectile.shootFromRotation(
                    shooter,
                    shooter.getXRot(),
                    shooter.getYRot(),
                    0.0F,
                    power * charge,
                    inaccuracy
            );

            serverLevel.addFreshEntity(projectile);

            sound.ifPresent(data ->
                    data.play(serverLevel, BlockPos.containing(shooter.getPosition(0)), SoundSource.PLAYERS, 0,
                            (serverLevel.getRandom().nextFloat() * 0.4f) + charge * 0.5f));
        }

        if (shooter instanceof Player player && cooldown > 0) {
            player.getCooldowns().addCooldown(stack, cooldown);
        }
    }
}
