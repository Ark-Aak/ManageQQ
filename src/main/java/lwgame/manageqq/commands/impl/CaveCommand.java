package lwgame.manageqq.commands.impl;

import lwgame.manageqq.commands.model.CommandContext;
import lwgame.manageqq.commands.model.CommandResult;
import lwgame.manageqq.config.MessageConfig;
import lwgame.manageqq.config.MiraiBotConfig;
import lwgame.manageqq.utils.CaveUtils;
import lwgame.manageqq.utils.PlayerUtils;
import org.bson.Document;

import java.util.List;

public class CaveCommand extends BaseCommand {

    @Override
    public CommandResult execute(CommandContext context) {
        List<String> args = context.getArgs();

        if (args.isEmpty()) {
            // .回声洞
            if (!checkDatabaseEnabled(context)) return context.getLastResult();

            Document doc = CaveUtils.getCave();
            if (doc == null) {
                return CommandResult.failure(MessageConfig.getFailed());
            }
            return CommandResult.success(
                    doc.get("content") + "\n——" + doc.get("sender")
            );

        } else if (args.size() == 2 && args.get(0).equals("投稿")) {
            // .回声洞 投稿 [content]
            if (!checkDatabaseEnabled(context)) return context.getLastResult();

            if (PlayerUtils.getCoin(context.getSender().getId()) < MiraiBotConfig.getPutCaveCost()) {
                return CommandResult.failure(MessageConfig.getHasNoMoney());
            }

            PlayerUtils.addCoin(context.getSender().getId(), -1L * MiraiBotConfig.getPutCaveCost());
            CaveUtils.addCave(args.get(1), context.getSender().getMemberName(), context.getSender().getId());
            return CommandResult.success(MessageConfig.getOK());
        }

        return CommandResult.failure(MessageConfig.getIncorrectParam());
    }
}