package com.github.andrews54757.tweakfork.mixin;

import com.github.andrews54757.tweakfork.Options;
import com.google.gson.JsonObject;
import fi.dy.masa.tweakeroo.config.Configs;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

// MaLiLib merges entries in the same category. Use the same JSON object so
// existing Tweakfork settings and Tweakeroo's normal save/reload cycle work.
@Mixin(value = Configs.class, remap = false)
abstract class MixinConfigs {
    @ModifyArg(method = "loadFromFile", index = 0, at = @At(value = "INVOKE", ordinal = 0,
            target = "Lfi/dy/masa/malilib/config/ConfigUtils;readConfigBase(Lcom/google/gson/JsonObject;Ljava/lang/String;Ljava/util/List;)V"))
    private static JsonObject tweakfork$load(JsonObject root) {
        Options.read(root);
        return root;
    }

    @ModifyArg(method = "saveToFile", index = 0, at = @At(value = "INVOKE", ordinal = 0,
            target = "Lfi/dy/masa/malilib/config/ConfigUtils;writeConfigBase(Lcom/google/gson/JsonObject;Ljava/lang/String;Ljava/util/List;)V"))
    private static JsonObject tweakfork$save(JsonObject root) {
        Options.write(root);
        return root;
    }
}
