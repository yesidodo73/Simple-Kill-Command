package com.simplekillcommand.minecraft;

import net.minecraft.commands.CommandSourceStack;

import java.util.function.Predicate;

public final class PermissionChecks {
    private PermissionChecks() {
    }

    public static Predicate<CommandSourceStack> requireLevel(int level) {
        return source -> source.hasPermission(level);
    }
}
