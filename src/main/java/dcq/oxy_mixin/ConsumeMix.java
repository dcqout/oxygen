package dcq.oxy_mixin;

import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.component.Consumables;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(Consumables.class)
public abstract class ConsumeMix {
    @Shadow public static Consumable.Builder defaultFood() {return null;}
    @Shadow public static final Consumable DRIED_KELP = defaultFood().consumeSeconds(0.5F).build();

}
