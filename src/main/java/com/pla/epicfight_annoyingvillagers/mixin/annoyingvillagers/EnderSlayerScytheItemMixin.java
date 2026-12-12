package com.pla.epicfight_annoyingvillagers.mixin.annoyingvillagers;

import com.pla.herobrine_vessels.item.EnderSlayerScytheItem;
import com.pla.herobrine_vessels.entity.HerobrineDragonEntity;
import com.pla.annoyinglib.util.VanillaWeaponAbilityUtil;
import com.pla.epicfight_annoyingvillagers.gameasset.AVAnimations;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import org.spongepowered.asm.mixin.gen.Invoker;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import com.pla.herobrine_vessels.util.HerobrineUtil;
import com.pla.epicfight_annoyingvillagers.gameasset.AVSkills;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import yesman.epicfight.skill.SkillContainer;
import yesman.epicfight.world.capabilities.EpicFightCapabilities;
import yesman.epicfight.world.capabilities.entitypatch.player.PlayerPatch;
import yesman.epicfight.world.capabilities.entitypatch.player.ServerPlayerPatch;

@Mixin(value = EnderSlayerScytheItem.class, remap = false)
public abstract class EnderSlayerScytheItemMixin {
    @Invoker("commandThunder")
    static void invokeCommandThunder(Player player, HerobrineDragonEntity dragon) {
        throw new AssertionError();
    }

    @Inject(method = "use", remap = true, at = @At("HEAD"), cancellable = true)
    private void commandWithScythe(Level level, Player player, InteractionHand hand, CallbackInfoReturnable<InteractionResultHolder<ItemStack>> callback) {
        if (hand != InteractionHand.MAIN_HAND) return;
        PlayerPatch<?> patch = EpicFightCapabilities.getEntityPatch(player, PlayerPatch.class);
        SkillContainer container = patch == null ? null : patch.getSkill(AVSkills.ENDER_SLAYER_SCYTHE);
        if (container == null || !container.isActivated()) return;
        if (level instanceof ServerLevel) {
            HerobrineDragonEntity dragon = EnderSlayerScytheItem.getTrackedDragon(player);
            if (dragon == null) return;
            String cooldown = EnderSlayerScytheItem.COMMAND_COOLDOWN_TAG;
            boolean ready = VanillaWeaponAbilityUtil.isInternalCooldownReady(player, cooldown);
            invokeCommandThunder(player, dragon);
            if (ready && !VanillaWeaponAbilityUtil.isInternalCooldownReady(player, cooldown)) {
                patch.playAnimationSynchronized(AVAnimations.POINT_LEFT_HAND_TOWARD, 0.0F);
            }
        }
        callback.setReturnValue(InteractionResultHolder.consume(player.getItemInHand(hand)));
    }

    @Inject(method = "inventoryTick", remap = true, at = @At("HEAD"))
    private void inventoryTick(ItemStack stack, Level level, Entity entity, int slot, boolean selected, CallbackInfo ci) {
        if (!selected || !(entity instanceof Player player) || !(level instanceof ServerLevel serverLevel)) return;

        PlayerPatch<?> playerPatch = EpicFightCapabilities.getEntityPatch(player, PlayerPatch.class);
        if (!(playerPatch instanceof ServerPlayerPatch serverPlayerPatch)) return;

        SkillContainer skillContainer = serverPlayerPatch.getSkill(AVSkills.ENDER_SLAYER_SCYTHE);
        if (skillContainer != null && skillContainer.isActivated()) {
            HerobrineUtil.spawnEliteEffect(serverLevel, entity.getX(), entity.getY(), entity.getZ(), entity);
        }
    }
}
