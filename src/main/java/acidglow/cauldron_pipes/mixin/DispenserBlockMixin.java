package acidglow.cauldron_pipes.mixin;

import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Desc;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import acidglow.cauldron_pipes.common.CauldronFluidTransfom;
import net.minecraft.core.dispenser.DispenseItemBehavior;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.DispenserBlock;

@Mixin(DispenserBlock.class)
public abstract class DispenserBlockMixin {
    @Inject(target = @Desc(value = "getDispenseMethod", args = {
            Level.class,
            ItemStack.class
    }, ret = DispenseItemBehavior.class), at = @At("TAIL"), cancellable = true)
    private void getDispenseMethod(Level level, @NotNull ItemStack item, CallbackInfoReturnable<DispenseItemBehavior> cir) {
        if (item.getItem() instanceof BucketItem bucket) {
            DispenseItemBehavior internal = cir.getReturnValue();
            DispenseItemBehavior wrap = CauldronFluidTransfom.wrapDispenseItemBehavior(bucket, internal);
            cir.setReturnValue(wrap);
        }
    }
}