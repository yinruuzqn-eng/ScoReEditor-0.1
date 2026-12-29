package com.example.textofalso.mixin;

import com.example.textofalso.modules.TextoFalso;
import meteordevelopment.meteorclient.systems.modules.Modules;
import net.minecraft.text.TextVisitFactory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(TextVisitFactory.class)
public class TextVisitFactoryMixin {
    @ModifyVariable(
        method = "visitFormatted(Ljava/lang/String;ILnet/minecraft/text/Style;Lnet/minecraft/text/Style;Lnet/minecraft/text/CharacterVisitor;)Z",
        at = @At("HEAD"), argsOnly = true, ordinal = 0
    )
    private static String textofalso$reemplazar(String texto) {
        Modules modules = Modules.get();
        if (modules == null) return texto;
        TextoFalso modulo = modules.get(TextoFalso.class);
        return modulo != null && modulo.isActive() ? modulo.reemplazar(texto) : texto;
    }
}
