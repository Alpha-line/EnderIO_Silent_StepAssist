package xyz.alphaline.eio_shutup.mixins;

import net.minecraft.entity.player.EntityPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = crazypants.enderio.base.handler.darksteel.DarkSteelController.class)
public abstract class MixinsDarkSteelController {

    @Inject(
            method = "updateStepHeight(Lnet/minecraft/entity/player/EntityPlayer;)V",
            at = @At("HEAD"),
            cancellable = true,
            remap = false
            )
    private static void onUpdateStepHeight(EntityPlayer player, CallbackInfo ci) {
        setStepHeightWarner(-1000);
    }

    @Accessor("stepHeightWarner")
    private static void setStepHeightWarner(int val) {
        throw new AssertionError();
    }

    @Accessor("stepHeightWarner")
    private static int getStepHeightWarner() {
        throw new AssertionError();
    }
}
