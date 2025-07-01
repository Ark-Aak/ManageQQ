package lwgame.manageqq.commands.impl;

import lwgame.manageqq.commands.model.CommandContext;
import lwgame.manageqq.commands.model.CommandResult;
import lwgame.manageqq.config.MessageConfig;

public class HelpCommand extends BaseCommand {

    @Override
    public CommandResult execute(CommandContext context) {
        return CommandResult.success(MessageConfig.getHelp());
    }
}