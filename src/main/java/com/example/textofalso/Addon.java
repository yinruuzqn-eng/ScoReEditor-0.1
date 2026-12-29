package com.example.textofalso;

import com.example.textofalso.commands.RankCommand;
import com.example.textofalso.modules.TextoFalso;
import meteordevelopment.meteorclient.addons.MeteorAddon;
import meteordevelopment.meteorclient.commands.Commands;
import meteordevelopment.meteorclient.systems.modules.Category;
import meteordevelopment.meteorclient.systems.modules.Modules;

public class Addon extends MeteorAddon {
    public static final Category CATEGORY = new Category("Extras");

    @Override
    public void onInitialize() {
        Modules.get().add(new TextoFalso());
        Commands.add(new RankCommand());
    }

    @Override
    public void onRegisterCategories() {
        Modules.registerCategory(CATEGORY);
    }

    @Override
    public String getPackage() {
        return "com.example.textofalso";
    }
}
