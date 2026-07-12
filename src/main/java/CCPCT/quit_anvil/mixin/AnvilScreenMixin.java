package CCPCT.quit_anvil.mixin;

import CCPCT.quit_anvil.modConfig.ModConfig;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.AnvilScreen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.NonNullList;
import net.minecraft.world.inventory.Slot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(AnvilScreen.class)
public class AnvilScreenMixin {

    @Inject(method = "keyPressed", at = @At("HEAD"), cancellable = true)
    private void onAnvilType(KeyEvent event, CallbackInfoReturnable<Boolean> cir) {
        if (!ModConfig.get().modEnabled) return;
//        System.out.println(event);
        Minecraft minecraft = Minecraft.getInstance();
        LocalPlayer player = minecraft.player;
        assert player != null;

        NonNullList<Slot> slots = player.containerMenu.slots;

//        System.out.println(slots.get(0).getItem().getItem().getDescriptionId());
//        System.out.println(slots.get(1).getItem().getItem().getDescriptionId());
//        System.out.println(slots.get(2).getItem().getItem().getDescriptionId());

        if (
                slots.get(0).getItem().isEmpty() &&
                slots.get(1).getItem().isEmpty() &&
                slots.get(2).getItem().isEmpty() &&
                minecraft.options.keyInventory.matches(event)
        ) {
            player.closeContainer();
            cir.setReturnValue(true);
        }
    }
}