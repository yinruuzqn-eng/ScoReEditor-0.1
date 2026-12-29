package com.example.textofalso.modules;

import com.example.textofalso.Addon;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.StringListSetting;
import meteordevelopment.meteorclient.systems.modules.Module;

import java.util.ArrayList;
import java.util.List;

public class TextoFalso extends Module {
    private final Setting<List<String>> reemplazos = settings.getDefaultGroup().add(
        new StringListSetting.Builder()
            .name("reemplazos")
            .description("Formato: original=nuevo (usa & para colores)")
            .build()
    );

    public TextoFalso() {
        super(Addon.CATEGORY, "texto-falso", "Cambia textos solo en tu pantalla.");
    }

    public String reemplazar(String texto) {
        for (String regla : reemplazos.get()) {
            String[] p = regla.split("=", 2);
            if (p.length == 2 && !p[0].isEmpty()) {
                texto = texto.replace(p[0], p[1].replace('&', '\u00a7'));
            }
        }
        return texto;
    }

    public void poner(String regla) {
        String original = regla.split("=", 2)[0];
        List<String> lista = new ArrayList<>(reemplazos.get());
        lista.removeIf(r -> r.startsWith(original + "="));
        lista.add(regla);
        reemplazos.set(lista);
        if (!isActive()) toggle();
    }

    public void limpiar() {
        reemplazos.set(new ArrayList<>());
    }
}
