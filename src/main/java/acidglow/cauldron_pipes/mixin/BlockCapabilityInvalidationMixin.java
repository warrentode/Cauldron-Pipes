package acidglow.cauldron_pipes.mixin;

import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Desc;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.AbstractCauldronBlock;
import net.minecraft.world.level.block.state.BlockState;

@Mixin(AbstractCauldronBlock.class)
public class BlockCapabilityInvalidationMixin {
    @Inject(target = @Desc(value = "onPlace", args = {
            BlockState.class,
            Level.class,
            BlockPos.class,
            BlockState.class,
            boolean.class
    }), at = @At("TAIL"))
    private void onPlace(BlockState state, @NotNull Level level, BlockPos pos, BlockState oldState, boolean movedByPiston, CallbackInfo ci) {
        level.invalidateCapabilities(pos);
    }

    @Inject(target = @Desc(value = "affectNeighborsAfterRemoval", args = {
            BlockState.class,
            ServerLevel.class,
            BlockPos.class,
            boolean.class
    }), at = @At("TAIL"))
    private void affectNeighborsAfterRemoval(BlockState state, @NotNull ServerLevel level, BlockPos pos, boolean movedByPiston, CallbackInfo ci) {
        level.invalidateCapabilities(pos);
    }
}