package com.simplekillcommand.minecraft;

import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.server.permissions.Permission;
import net.minecraft.server.permissions.PermissionCheck;
import net.minecraft.server.permissions.PermissionLevel;

import java.util.function.Predicate;

public final class PermissionChecks {
    private PermissionChecks() {
    }

    public static Predicate<CommandSourceStack> requireLevel(int level) {
        Permission permission = new Permission.HasCommandLevel(PermissionLevel.byId(level));
        return Commands.hasPermission(new PermissionCheck.Require(permission));
    }
}
