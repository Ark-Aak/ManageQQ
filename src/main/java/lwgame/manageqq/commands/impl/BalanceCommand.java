package lwgame.manageqq.commands.impl;

import lwgame.manageqq.commands.model.CommandContext;
import lwgame.manageqq.commands.model.CommandResult;
import lwgame.manageqq.config.MessageConfig;
import lwgame.manageqq.utils.PlayerUtils;
import lwgame.manageqq.utils.StringUtils;

import java.util.List;

public class BalanceCommand extends BaseCommand {

    @Override
    public CommandResult execute(CommandContext context) {
        List<String> args = context.getArgs();

        if (args.isEmpty()) {
            // .余额
            if (!checkDatabaseEnabled(context)) return context.getLastResult();

            String message = StringUtils.replacePlaceholders(
                    MessageConfig.getBalance(),
                    "{eco}",
                    String.valueOf(PlayerUtils.getCoin(context.getSender().getId()))
            );
            return CommandResult.success(message);
        } else if (args.size() == 3 && args.get(0).equals("增加")) {
            // .余额 增加 [target] [amount]
            if (!checkDatabaseEnabled(context)) return context.getLastResult();
            if (!checkPermission(context, 1)) return context.getLastResult();

            try {
                long target = Long.parseLong(args.get(1));
                long amount = Long.parseLong(args.get(2));

                if (PlayerUtils.addCoin(target, amount)) {
                    return CommandResult.success(MessageConfig.getOK());
                } else {
                    return CommandResult.failure(MessageConfig.getFailed());
                }
            } catch (NumberFormatException e) {
                return CommandResult.failure(MessageConfig.getNotANumber());
            }
        }

        return CommandResult.failure(MessageConfig.getIncorrectParam());
    }
}