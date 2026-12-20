package acidglow.cauldron_pipes;

import java.util.Map;
import java.util.Objects;

import net.minecraft.core.cauldron.CauldronInteraction;
import net.minecraft.world.item.Item;

public interface CauldronInteractionDispatcherAccessor {
    static CauldronInteractionDispatcherAccessor cauldron_pipes$cast(Object object) {
        return (CauldronInteractionDispatcherAccessor) Objects.requireNonNull(object);
    }

    Map<Item, CauldronInteraction> cauldron_pipes$getItems();
}