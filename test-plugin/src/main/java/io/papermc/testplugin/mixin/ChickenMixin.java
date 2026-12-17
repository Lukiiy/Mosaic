package io.papermc.testplugin.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin(targets = "net.minecraft.world.entity.animal.chicken.Chicken")
public abstract class ChickenMixin {
    @ModifyConstant(method = "aiStep", constant = @Constant(intValue = 6000), remap = false)
    private int test$a(int original) {
        System.out.println("uuu!");
        return 20;
    }

    @ModifyConstant(method = "<init>", constant = @Constant(intValue = 6000), remap = false)
    private int test$b(int original) {
        return 20;
    }
}
