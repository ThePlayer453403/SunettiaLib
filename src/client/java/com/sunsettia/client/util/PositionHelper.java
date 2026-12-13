package com.sunsettia.client.util;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

import java.util.List;

public class PositionHelper {
    public static BlockPos getBlockLooking(Level level, Player player, double distance) {
        return rayCast(level, player.getEyePosition(), player.getLookAngle(), player, distance);
    }

    public static BlockPos rayCast(Level level, Vec3 position, Vec3 direction, Entity entity, double distance) {
        ClipContext context = new ClipContext(position, position.add(direction.normalize().scale(distance)), ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, entity);
        BlockHitResult hitResult = level.clip(context);
        if (hitResult.getType() == HitResult.Type.BLOCK) {
            return hitResult.getBlockPos().relative(hitResult.getDirection());
        }
        return null;
    }

    public static List<LivingEntity> getLivingEntitiesNearBy(Level level, BlockPos pos, double range, boolean includePlayer, LivingEntity exclude) {
        Vec3 center = Vec3.atCenterOf(pos);
        AABB box = AABB.ofSize(center, range * 2, range * 2, range * 2);
        double rangeSq = range * range;
        return level.getEntitiesOfClass(
                LivingEntity.class,
                box,
                entity -> {
                    if (entity == exclude) return false;
                    if (!includePlayer && entity instanceof net.minecraft.world.entity.player.Player) return false;
                    return entity.distanceToSqr(center) <= rangeSq;
                }
        );
    }
}
