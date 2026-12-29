package renethan.enhancedminecraft.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseFireBlock;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import org.jspecify.annotations.NullMarked;
import renethan.enhancedminecraft.item.ModItemsIngredients;


@NullMarked
public class PineConeEntity extends ThrowableItemProjectile {
    public PineConeEntity(EntityType<? extends ThrowableItemProjectile> type, Level level) {
        super(type, level);
    }

    public PineConeEntity(Level level, LivingEntity owner, ItemStack itemStack) {
        super(ModEntityTypes.PINE_CONE, owner, level, itemStack);
    }

    public PineConeEntity(Level level, double x, double y, double z, ItemStack itemStack) {
        super(ModEntityTypes.PINE_CONE, x, y, z, level, itemStack);
    }

    @Override
    protected Item getDefaultItem() {
        return ModItemsIngredients.PINE_CONE;
    }

    @Override
    protected void onHitBlock(BlockHitResult hitResult) {
        // Ne fait rien
    }

    @Override
    protected void onHitEntity(EntityHitResult hitResult) {
        super.onHitEntity(hitResult);

        // Only modify the world on the server.
        if (!level().isClientSide()) {
            hitResult.getEntity().hurtServer((ServerLevel) level(),damageSources().thrown(this,getOwner()),1F); // Dégats (1 PV)
        }
    }

    @Override
    protected void onHit(HitResult hitResult) {
        super.onHit(hitResult);

        // Discard the projectile on any hit, or it sinks into the ground forever.
        if (!level().isClientSide()) {
            this.discard();
        }
    }
}