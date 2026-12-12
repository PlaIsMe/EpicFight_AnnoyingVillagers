package com.pla.epicfight_annoyingvillagers.init;

import com.pla.epicfight_annoyingvillagers.client.renderer.AvHumanoidRenderer;
import com.pla.annoyingvillagers.init.AnnoyingVillagersModEntities;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber.Bus;
import yesman.epicfight.api.client.forgeevent.PatchedRenderersEvent;
import yesman.epicfight.api.client.model.Meshes;

@EventBusSubscriber(bus = Bus.MOD, value = {Dist.CLIENT})
public class EpicFightAnnoyingVillagersModPatchedEntityRenderers {
    @SubscribeEvent
    public static void onPatchedRenderer(PatchedRenderersEvent.Add add) {
        add.addPatchedEntityRenderer(AnnoyingVillagersModEntities.VILLAGER_SCOUT.get(),
                (entitytype) -> (new AvHumanoidRenderer<>(Meshes.BIPED, add.getContext(), entitytype))
                        .initLayerLast(add.getContext(), entitytype));
        add.addPatchedEntityRenderer(AnnoyingVillagersModEntities.VILLAGER_SCOUT_CAPTAIN.get(),
                (entitytype) -> (new AvHumanoidRenderer<>(Meshes.BIPED, add.getContext(), entitytype))
                        .initLayerLast(add.getContext(), entitytype));
        add.addPatchedEntityRenderer(AnnoyingVillagersModEntities.RED_VILLAGER_KNIGHT.get(),
                (entitytype) -> (new AvHumanoidRenderer<>(Meshes.BIPED, add.getContext(), entitytype))
                        .initLayerLast(add.getContext(), entitytype));
        add.addPatchedEntityRenderer(AnnoyingVillagersModEntities.BLUE_VILLAGER_KNIGHT.get(),
                (entitytype) -> (new AvHumanoidRenderer<>(Meshes.BIPED, add.getContext(), entitytype))
                        .initLayerLast(add.getContext(), entitytype));
        add.addPatchedEntityRenderer(AnnoyingVillagersModEntities.GREEN_VILLAGER_KNIGHT.get(),
                (entitytype) -> (new AvHumanoidRenderer<>(Meshes.BIPED, add.getContext(), entitytype))
                        .initLayerLast(add.getContext(), entitytype));
        add.addPatchedEntityRenderer(AnnoyingVillagersModEntities.PURPLE_VILLAGER_KNIGHT.get(),
                (entitytype) -> (new AvHumanoidRenderer<>(Meshes.BIPED, add.getContext(), entitytype))
                        .initLayerLast(add.getContext(), entitytype));
        add.addPatchedEntityRenderer(AnnoyingVillagersModEntities.STEVE.get(),
                (entitytype) -> (new AvHumanoidRenderer<>(Meshes.BIPED, add.getContext(), entitytype))
                        .initLayerLast(add.getContext(), entitytype));
        add.addPatchedEntityRenderer(AnnoyingVillagersModEntities.ANGRY_STEVE.get(),
                (entitytype) -> (new AvHumanoidRenderer<>(Meshes.BIPED, add.getContext(), entitytype))
                        .initLayerLast(add.getContext(), entitytype));
        add.addPatchedEntityRenderer(AnnoyingVillagersModEntities.ALEX.get(),
                (entitytype) -> (new AvHumanoidRenderer<>(Meshes.ALEX, add.getContext(), entitytype))
                        .initLayerLast(add.getContext(), entitytype));
        add.addPatchedEntityRenderer(AnnoyingVillagersModEntities.JEV.get(),
                (entitytype) -> (new AvHumanoidRenderer<>(Meshes.ILLAGER, add.getContext(), entitytype))
                        .initLayerLast(add.getContext(), entitytype));
        add.addPatchedEntityRenderer(AnnoyingVillagersModEntities.CHRIS.get(),
                (entitytype) -> (new AvHumanoidRenderer<>(Meshes.BIPED, add.getContext(), entitytype))
                        .initLayerLast(add.getContext(), entitytype));
        add.addPatchedEntityRenderer(AnnoyingVillagersModEntities.BLUE_DEMON.get(),
                (entitytype) -> (new AvHumanoidRenderer<>(Meshes.BIPED, add.getContext(), entitytype))
                        .initLayerLast(add.getContext(), entitytype));
    }
}
