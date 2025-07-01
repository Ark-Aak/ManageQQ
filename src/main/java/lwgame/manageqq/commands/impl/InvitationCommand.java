package lwgame.manageqq.commands.impl;

import lwgame.manageqq.commands.model.CommandContext;
import lwgame.manageqq.commands.model.CommandResult;
import lwgame.manageqq.config.MessageConfig;
import lwgame.manageqq.utils.PlayerUtils;
import lwgame.manageqq.utils.StringUtils;
import org.bson.Document;

import java.util.List;

public class InvitationCommand extends BaseCommand {

    @Override
    public CommandResult execute(CommandContext context) {
        List<String> args = context.getArgs();

        if (args.isEmpty()) {
            // .邀请
            if (!checkDatabaseEnabled(context)) return context.getLastResult();

            return CommandResult.success(
                    StringUtils.replacePlaceholders(
                            MessageConfig.getInvitationCode(),
                            "{code}",
                            PlayerUtils.getInvitationCode(context.getSender().getId())
                    )
            );

        } else if (args.size() == 2 && args.get(0).equals("接受")) {
            // .邀请 接受 [code]
            if (!checkDatabaseEnabled(context)) return context.getLastResult();

            Document user = PlayerUtils.getUserByCode(args.get(1));
            Document sender = PlayerUtils.getUserByName(context.getSender().getId());

            if (user == null || sender == null) {
                return CommandResult.failure(MessageConfig.getFailed());
            }

            long userId = user.getLong("username");
            if (userId == context.getSender().getId()) {
                return CommandResult.failure(MessageConfig.getFailed());
            }

            if (sender.getDouble("hasInvited") != 0) {
                return CommandResult.failure(MessageConfig.getFailed());
            }

            PlayerUtils.setHasInvited(context.getSender().getId(), 1);
            long times = PlayerUtils.getInvitationTime(userId) + 1;
            PlayerUtils.setInvitationTime(userId, times);

            String finalMsg = MessageConfig.getInvitationAccept();
            finalMsg = StringUtils.replacePlaceholders(finalMsg, "{inviter}", String.valueOf(userId));
            finalMsg = StringUtils.replacePlaceholders(finalMsg, "{player}", String.valueOf(context.getSender().getId()));
            finalMsg = StringUtils.replacePlaceholders(finalMsg, "{times}", String.valueOf(times));

            return CommandResult.success(finalMsg);
        }

        return CommandResult.failure(MessageConfig.getIncorrectParam());
    }
}