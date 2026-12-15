package com.github.lordzintick.item.ranged;

import com.github.lordzintick.init.AlternateDimensionCustomEntities;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageSources;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;

public class ItemProjectile extends ThrowableItemProjectile {
    private double damage = 2;
    private int knockback = 0;

    public ItemProjectile(EntityType<? extends ThrowableItemProjectile> type, Level level) {
        super(type, level);
    }

    public ItemProjectile(LivingEntity owner, Level level, ItemStack itemStack) {
        super(AlternateDimensionCustomEntities.ITEM_PROJ.get(), owner, level, itemStack);
    }

    @Override
    protected Item getDefaultItem() {
        return Items.SNOWBALL;
    }

    public void configureStats(double damage, int knockback) {
        this.damage = damage;
        this.knockback = knockback;
    }

    @Override
    protected void onHitEntity(EntityHitResult hitResult) {
        super.onHitEntity(hitResult);
        if (this.level() instanceof ServerLevel serverLevel) {
            Entity target = hitResult.getEntity();
            Entity owner = this.getOwner();
            DamageSource damageSource = this.damageSources().thrown(this, owner != null ? owner : this);

            if (target.hurtServer(serverLevel, damageSource, (float) this.damage) && this.knockback > 0) {
                if (target instanceof LivingEntity livingTarget) {
                    double horizontalSpeed = Math.hypot(this.getDeltaMovement().x, this.getDeltaMovement().z);
                    if (horizontalSpeed > 0.0) {
                        livingTarget.knockback(
                                this.knockback * 0.5,
                                -this.getDeltaMovement().x / horizontalSpeed,
                                -this.getDeltaMovement().z / horizontalSpeed,
                                serverLevel.damageSources().mobProjectile(target, owner == null ? null : (LivingEntity) owner), 0
                        );
                    }
                }
            }
        }
    }

    @Override
    protected void onHit(HitResult hitResult) {
        super.onHit(hitResult);
        if (!this.level().isClientSide()) {
            this.discard();
        }
    }

    @Override
    protected void addAdditionalSaveData(ValueOutput output) {
        super.addAdditionalSaveData(output);
        output.putDouble("Damage", damage);
        output.putInt("Knockback", knockback);
    }

    @Override
    protected void readAdditionalSaveData(ValueInput input) {
        super.readAdditionalSaveData(input);
        this.damage = input.getDoubleOr("Damage", 2);
        this.knockback = input.getIntOr("Knockback", 0);
    }
}
