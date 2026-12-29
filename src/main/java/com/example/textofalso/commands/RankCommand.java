package com.example.textofalso.commands;

import com.example.textofalso.modules.TextoFalso;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import meteordevelopment.meteorclient.commands.Command;
import meteordevelopment.meteorclient.systems.modules.Modules;
import net.minecraft.command.CommandSource;

public class RankCommand extends Command {
    public RankCommand() {
        super("rank", "Cambia tu rango solo visualmente.");
    }

    @Override
    public void build(LiteralArgumentBuilder<CommandSource> builder) {
        builder.then(literal("set")
            .then(argument("regla", StringArgumentType.greedyString()).executes(ctx -> {
                String regla = StringArgumentType.getString(ctx, "regla");
                if (regla.indexOf('=') < 1) {
                    error("Usa: .rank set original=nuevo");
                    return SINGLE_SUCCESS;
                }
                Modules.get().get(TextoFalso.class).poner(regla);
                info("Texto cambiado.");
                return SINGLE_SUCCESS;
            })));

        builder.then(literal("reset").executes(ctx -> {
            Modules.get().get(TextoFalso.class).limpiar();
            info("Reglas borradas.");
            return SINGLE_SUCCESS;
        }));
    }
}
