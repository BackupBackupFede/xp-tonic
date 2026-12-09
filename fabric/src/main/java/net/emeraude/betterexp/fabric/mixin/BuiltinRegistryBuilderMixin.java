package net.emeraude.betterexp.fabric.mixin;

import net.emeraude.betterexp.BetterEXPContent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * 26.4+ version of {@link BuiltInRegistriesMixin}: the static BuiltInRegistries.freeze() moved to the
 * instance method BuiltinRegistryBuilder.freeze(). Named by string so this compiles on lines where
 * that class does not exist; only the 26.4+ mixin list includes it (build.gradle, registry_mixin).
 *
 * <p>There are two builders on a client (common, then client registries). The common one freezes
 * first, and {@link BetterEXPContent#register()} is idempotent, so the second call is a no-op.
 */
@Mixin(targets = "net.minecraft.core.registries.BuiltinRegistryBuilder")
public abstract class BuiltinRegistryBuilderMixin {

    @Inject(method = "freeze", at = @At("HEAD"))
    private void betterexp$registerBeforeFreeze(CallbackInfo ci) {
        BetterEXPContent.register();
    }
}
