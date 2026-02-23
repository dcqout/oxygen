package dcq.oxy_mixin;

import dcq.oxy.Interfaces.FoodAccess;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(FoodProperties.class)
public abstract class foodRecord implements FoodAccess {
    private int oxygen = 0;
    @Inject(method = "onConsume", at = @At("TAIL"))
    public void eat(Level level, LivingEntity livingEntity, ItemStack itemStack, Consumable consumable, CallbackInfo info) {
        if (this.oxygen > 0 && livingEntity instanceof Player player && player.isUnderWater()) {
            if (player.getAirSupply()+this.oxygen>player.getMaxAirSupply()*3) {
                player.getFoodData().eat(1, 0.1F);
            } else {
                player.setAirSupply(Math.min(player.getAirSupply()+this.oxygen,player.getMaxAirSupply()*3));
            }
        }
    }
    @Override
    public void setOxy(int i) {
        this.oxygen = i;
    }
}
