package com.simplekillcommand.fabric.mixin;

import com.mojang.brigadier.CommandDispatcher;
import com.simplekillcommand.fabric.SimpleKillCommandFabricMod;
import com.simplekillcommand.minecraft.KillCommands;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Commands.class)
public abstract class CommandsMixin {
    // Register before Minecraft builds separate trees for parsing and suggestions.
    @Inject(method = "registerVanillaCommands", at = @At("TAIL"))
    private static void simplekillcommand$register(CommandDispatcher<CommandSourceStack> dispatcher,
                                                   Commands.CommandSelection selection, CommandBuildContext context,
                                                   CallbackInfo info) {
        KillCommands.register(dispatcher, SimpleKillCommandFabricMod.settings());
    }
}
