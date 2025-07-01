package lwgame.manageqq.commands.impl;

import lwgame.manageqq.commands.CommandExecutor;
import lwgame.manageqq.commands.model.CommandContext;
import lwgame.manageqq.commands.model.CommandResult;
import lwgame.manageqq.config.DatabaseConfig;
import lwgame.manageqq.config.MessageConfig;
import lwgame.manageqq.config.MiraiBotConfig;
import lwgame.manageqq.utils.PlayerUtils;
import lwgame.manageqq.utils.StringUtils;

import java.util.Random;

public class SignInCommand implements CommandExecutor {

    @Override
    public CommandResult execute(CommandContext context) {
        if (!DatabaseConfig.getEnabled()) {
            return CommandResult.failure(MessageConfig.getDisabled());
        }

        if (PlayerUtils.canSignIn(context.getSender().getId())) {
            Random rand = new Random();
            long rnd = Math.abs(rand.nextLong()) % MiraiBotConfig.getMaxSignInCoin() + 1;

            PlayerUtils.setSignInTime(context.getSender().getId());
            PlayerUtils.addCoin(context.getSender().getId(), rnd);

            return CommandResult.success(
                    StringUtils.replacePlaceholders(
                            MessageConfig.getSignInSucceed(),
                            "{eco}",
                            String.valueOf(rnd)
                    )
            );
        } else {
            return CommandResult.failure(MessageConfig.getSignInFailed());
        }
    }
}