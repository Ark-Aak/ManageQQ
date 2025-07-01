package lwgame.manageqq.commands;

import lwgame.manageqq.commands.model.CommandContext;
import lwgame.manageqq.commands.model.CommandResult;

public interface CommandExecutor {
    CommandResult execute(CommandContext context);
}