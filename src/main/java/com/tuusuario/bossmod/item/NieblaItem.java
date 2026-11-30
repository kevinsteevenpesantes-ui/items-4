package com.tuusuario.bossmod.item;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.math.Box;
import net.minecraft.world.World;

import java.util.List;

public class NieblaItem extends Item {
    public NieblaItem(Settings settings) {
        super(settings);
    }

    @Override
    public ActionResult use(World world, PlayerEntity user, Hand hand) {
        ItemStack stack = user.getStackInHand(hand);

        if (!world.isClient) {
            world.playSound(null, user.getX(), user.getY(), user.getZ(),
                    SoundEvents.ENTITY_ENDER_DRAGON_FLAP, SoundCategory.PLAYERS, 0.8f, 0.6f);

            if (world instanceof ServerWorld serverWorld) {
                serverWorld.spawnParticles(ParticleTypes.CAMPFIRE_COSY_SMOKE,
                        user.getX(), user.getY() + 0.5, user.getZ(),
                        90, 2.5, 1.0, 2.5, 0.02);
                serverWorld.spawnParticles(ParticleTypes.CLOUD,
                        user.getX(), user.getY() + 0.8, user.getZ(),
                        60, 2.2, 0.8, 2.2, 0.03);
            }

            Box zona = user.getBoundingBox().expand(6.0);
            List<LivingEntity> objetivos = world.getEntitiesByClass(LivingEntity.class, zona, e -> e != user);
            for (LivingEntity objetivo : objetivos) {
                objetivo.addStatusEffect(new StatusEffectInstance(StatusEffects.BLINDNESS, 100, 0));
                objetivo.addStatusEffect(new StatusEffectInstance(StatusEffects.SLOWNESS, 100, 1));
            }
            user.addStatusEffect(new StatusEffectInstance(StatusEffects.INVISIBILITY, 100, 0));
            user.getItemCooldownManager().set(stack, 60);

            if (!user.getAbilities().creativeMode) {
                stack.decrement(1);
            }
        }

        return ActionResult.SUCCESS;
    }
}
