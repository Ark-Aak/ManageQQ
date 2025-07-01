package lwgame.manageqq.commands.impl;

import lwgame.manageqq.commands.model.CommandContext;
import lwgame.manageqq.commands.model.CommandResult;
import lwgame.manageqq.config.MiraiBotConfig;
import lwgame.manageqq.config.MessageConfig;
import lwgame.manageqq.utils.PlayerUtils;
import lwgame.manageqq.utils.StringUtils;

import java.util.List;
import java.util.Random;

public class LotteryCommand extends BaseCommand {

    @Override
    public CommandResult execute(CommandContext context) {
        List<String> args = context.getArgs();

        if (args.size() == 1) {
            // .抽奖 [amount]
            if (!checkDatabaseEnabled(context)) return context.getLastResult();

            double multiplier = MiraiBotConfig.getRewardMultiplier() / 100;
            long coins;

            try {
                coins = Long.parseLong(args.get(0));
                if (coins <= 0) throw new RuntimeException();
            } catch (Exception e) {
                return CommandResult.failure(MessageConfig.getNotANumber());
            }

            Random rand = new Random();
            long result = Math.abs(rand.nextLong()) % ((long)(coins * multiplier)) + 1;

            if (PlayerUtils.getCoin(context.getSender().getId()) < coins) {
                return CommandResult.failure(MessageConfig.getHasNoMoney());
            }

            PlayerUtils.addCoin(context.getSender().getId(), -1 * coins);
            PlayerUtils.addCoin(context.getSender().getId(), result);

            return CommandResult.success(
                    StringUtils.replacePlaceholders(
                            MessageConfig.getRewardDetail(),
                            "{reward}",
                            String.valueOf(result)
                    )
            );
        }

        return CommandResult.failure(MessageConfig.getIncorrectParam());
    }
}