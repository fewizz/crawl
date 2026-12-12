package ru.fewizz.crawl.compat.invmove.mixin;

import java.util.Optional;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;

import me.pieking1215.invmove.module.VanillaModule;
import net.minecraft.client.KeyMapping;
import ru.fewizz.crawl.client.CrawlClient;

@Mixin(VanillaModule.class)
public class VanillaModuleMixin {

    @ModifyReturnValue(method = "allowKeyDefault", at = @At("RETURN"))
    Optional<Boolean> onAllowKeyDefault(Optional<Boolean> value, @Local KeyMapping key) {
        if (key == CrawlClient.key) {
            value = Optional.of(true);
        }
        return value;
    }

}
