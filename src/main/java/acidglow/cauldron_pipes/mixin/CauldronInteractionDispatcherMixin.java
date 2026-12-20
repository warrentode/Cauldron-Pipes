package acidglow.cauldron_pipes.mixin;

import acidglow.cauldron_pipes.CauldronInteractionDispatcherAccessor;
import net.minecraft.core.cauldron.CauldronInteraction;
import net.minecraft.world.item.Item;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

import java.util.Map;

@Mixin(CauldronInteraction.Dispatcher.class)
public abstract class CauldronInteractionDispatcherMixin implements CauldronInteractionDispatcherAccessor {
    @Shadow
    @Final
    private Map<Item, CauldronInteraction> items;

    @Override
    public Map<Item, CauldronInteraction> cauldron_pipes$getItems() {
        return items;
    }
}