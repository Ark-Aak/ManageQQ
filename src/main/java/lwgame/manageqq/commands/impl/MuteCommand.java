package lwgame.manageqq.commands.impl;

import lwgame.manageqq.commands.model.CommandContext;
import lwgame.manageqq.commands.model.CommandResult;
import lwgame.manageqq.config.MessageConfig;
import lwgame.manageqq.mirai.MiraiBotManager;
import lwgame.manageqq.mirai.MiraiMember;

import java.util.List;

public class MuteCommand extends BaseCommand {

    @Override
    public CommandResult execute(CommandContext context) {
        List<String> args = context.getArgs();

        if (args.size() == 2) {
            // .禁言 [target] [seconds]
            if (!checkPermission(context, 1)) return context.getLastResult();

            try {
                MiraiMember member = new MiraiMember(
                        Long.parseLong(args.get(0)),
                        context.getMessage().getGroup()
                );

                if (!MiraiBotManager.hasPermission(
                        context.getMessage().getGroup(),
                        member
                )) {
                    return CommandResult.failure(MessageConfig.getBotNoPermission());
                }

                member.mute(Long.parseLong(args.get(1)));
                return CommandResult.success(MessageConfig.getOK());

            } catch (NumberFormatException e) {
                return CommandResult.failure(MessageConfig.getNotANumber());
            }
        }

        return CommandResult.failure(MessageConfig.getIncorrectParam());
    }
}