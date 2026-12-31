package com.example.bloodmace;

import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

public class BloodMaceItem extends Item {
    private static final float BLOOD_DAMAGE = 12.0f;
    private static final double RANGE = 32.0;
    private static final int COOLDOWN_TICKS = 20;

    public BloodMaceItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (!level.isClientSide() && level instanceof ServerLevel server) {
            Vec3 eye = player.getEyePosition();
            Vec3 dir = player.getViewVector(1.0f);
            HitResult hit = player.pick(RANGE, 1.0f, false);
            Vec3 end = hit.getLocation();
            double dist = eye.distanceTo(end);

            for (double d = 1.0; d < dist; d += 0.75) {
                Vec3 p = eye.add(dir.scale(d));
                server.sendParticles(ParticleTypes.DAMAGE_INDICATOR, p.x, p.y, p.z, 2, 0.1, 0.1, 0.1, 0.01);
            }

            Vec3 impact = end.add(dir.scale(1.0));
            AABB box = new AABB(impact.x - 1.0, impact.y - 1.0, impact.z - 1.0,
                    impact.x + 1.0, impact.y + 1.0, impact.z + 1.0);
            for (Entity e : server.getEntities(player, box)) {
                if (e instanceof LivingEntity le) {
                    le.hurtServer(server, server.damageSources().playerAttack(player), BLOOD_DAMAGE);
                }
            }
            server.sendParticles(ParticleTypes.DAMAGE_INDICATOR, impact.x, impact.y, impact.z, 20, 0.5, 0.5, 0.5, 0.1);

            server.playSound(null, player.blockPosition(), SoundEvents.WITHER_HURT, SoundSource.PLAYERS, 1.0f, 0.5f);
            player.getCooldowns().addCooldown(stack, COOLDOWN_TICKS);
        }
        return InteractionResult.SUCCESS;
    }
}
