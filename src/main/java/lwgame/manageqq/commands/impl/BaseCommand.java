package lwgame.manageqq.commands.impl;

import lwgame.manageqq.commands.CommandExecutor;
import lwgame.manageqq.commands.model.CommandContext;
import lwgame.manageqq.commands.model.CommandResult;
import lwgame.manageqq.config.DatabaseConfig;
import lwgame.manageqq.config.MessageConfig;

public abstract class BaseCommand implements CommandExecutor {
    protected boolean checkDatabaseEnabled(CommandContext context) {
        if (!DatabaseConfig.getEnabled()) {
            context.setLastResult(CommandResult.failure(MessageConfig.getDisabled()));
            return false;
        }
        return true;
    }

    protected boolean checkPermission(CommandContext context, int requiredPermission) {
        if (context.getSender().getPermission() < requiredPermission) {
            context.setLastResult(CommandResult.failure(MessageConfig.getNoPermission()));
            return false;
        }
        return true;
    }
}