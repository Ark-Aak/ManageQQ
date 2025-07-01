package lwgame.manageqq.commands.impl;

import lwgame.manageqq.commands.model.CommandContext;
import lwgame.manageqq.commands.model.CommandResult;
import lwgame.manageqq.config.MessageConfig;
import lwgame.manageqq.utils.UserDaoUtils;

import java.util.List;

public class DatabaseCommand extends BaseCommand {

    @Override
    public CommandResult execute(CommandContext context) {
        List<String> args = context.getArgs();

        if (args.size() == 1) {
            if (!checkDatabaseEnabled(context)) return context.getLastResult();
            if (!checkPermission(context, 1)) return context.getLastResult();

            if (args.get(0).equals("清空")) {
                UserDaoUtils.clear();
                return CommandResult.success(MessageConfig.getOK());
            } else if (args.get(0).equals("重建")) {
                UserDaoUtils.rebuild(context.getGroupId());
                return CommandResult.success(MessageConfig.getOK());
            }
        }

        return CommandResult.failure(MessageConfig.getIncorrectParam());
    }
}