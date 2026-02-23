package dcq.oxy_mixin;

import dcq.oxy.Interfaces.FoodAccess;
import dcq.oxy.Interfaces.FoodBuilder;
import net.minecraft.world.food.FoodConstants;
import net.minecraft.world.food.FoodProperties;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@SuppressWarnings("UnreachableCode")
@Mixin(FoodProperties.Builder.class)
public abstract class foodBuilderMix<T> implements FoodBuilder {

    @Shadow private int nutrition;
    @Shadow private float saturationModifier;
    @Shadow private boolean canAlwaysEat;

    @Override
    public FoodProperties buildOxygenFood(int oxy) {
        float f = FoodConstants.saturationByModifier(this.nutrition, this.saturationModifier);
        T properties = (T) new FoodProperties(this.nutrition, f, this.canAlwaysEat);
        ((FoodAccess)properties).setOxy(oxy);
        return (FoodProperties) properties;
    }
}
