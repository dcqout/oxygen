package dcq.oxy_mixin;

import dcq.oxy.Interfaces.FoodBuilder;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.food.Foods;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(Foods.class)
public abstract class foodMix {
    @Shadow public static final FoodProperties DRIED_KELP = ((FoodBuilder)new FoodProperties.Builder().alwaysEdible().nutrition(0).saturationModifier(0.0F)).buildOxygenFood(35);
}
