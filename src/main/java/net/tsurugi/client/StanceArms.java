package net.tsurugi.client;

import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.player.Player;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RenderLivingEvent;
import net.tsurugi.ModItems;
import net.tsurugi.TsurugiMod;

/**
 * Poses the sword arm for each stance with vanilla arm poses (the sword itself keeps its normal hold):
 * Jodan = arm bent with the sword raised, Chudan = arm extended towards where the player looks,
 * Gedan = arm raised so the sword hangs reversed with the tip slanting down.
 */
@EventBusSubscriber(modid = TsurugiMod.MOD_ID, value = Dist.CLIENT)
public final class StanceArms {
    private StanceArms() {}

    @SubscribeEvent
    public static void onPre(RenderLivingEvent.Pre<?, ?> e) {
        if (!(e.getEntity() instanceof Player p)) return;
        if (!(e.getRenderer().getModel() instanceof HumanoidModel<?> m)) return;
        if (p.getMainHandItem().getItem() != ModItems.BLADE.get()) return;
        int stance = ClientStances.get(p);
        if (stance == Stance.FREESTYLE) return;
        HumanoidModel.ArmPose pose = stance == Stance.JODAN ? HumanoidModel.ArmPose.BLOCK
                : stance == Stance.CHUDAN ? HumanoidModel.ArmPose.BOW_AND_ARROW : HumanoidModel.ArmPose.THROW_SPEAR;
        if (p.getMainArm() == HumanoidArm.RIGHT) m.rightArmPose = pose;
        else m.leftArmPose = pose;
    }
}
