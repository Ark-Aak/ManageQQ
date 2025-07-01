package lwgame.manageqq.commands.impl;

import lwgame.manageqq.commands.model.CommandContext;
import lwgame.manageqq.commands.model.CommandResult;
import lwgame.manageqq.config.MessageConfig;
import lwgame.manageqq.utils.BindingUtils;
import lwgame.manageqq.utils.StringUtils;
import org.bson.Document;

import java.util.List;

public class BindCommand extends BaseCommand {

    @Override
    public CommandResult execute(CommandContext context) {
        List<String> args = context.getArgs();

        if (args.size() == 1) {
            // .绑定 [playerName]
            if (!checkDatabaseEnabled(context)) return context.getLastResult();

            Document doc = BindingUtils.getBindById(context.getSender().getId());
            if (doc != null) {
                String message = StringUtils.replacePlaceholders(
                        MessageConfig.getHasBinding(),
                        "{player}",
                        doc.getString("playerName")
                );
                return CommandResult.success(message);
            }

            String token = BindingUtils.genNewToken(context.getSender().getId(), args.get(0));
            String message = StringUtils.replacePlaceholders(
                    MessageConfig.getRequested(),
                    "{command}",
                    "/mqq bind " + token
            );
            return CommandResult.success(message);

        } else if (args.size() == 2 && args.get(0).equals("查询")) {
            // .绑定 查询 [target]
            return handleQueryBind(args.get(1));

        } else if (args.size() == 2 && args.get(0).equals("清除")) {
            // .绑定 清除 [target]
            if (!checkPermission(context, 1)) return context.getLastResult();
            return handleClearBind(args.get(1));
        }

        return CommandResult.failure(MessageConfig.getIncorrectParam());
    }

    private CommandResult handleQueryBind(String target) {
        try {
            long targetId = Long.parseLong(target);
            Document doc = BindingUtils.getBindById(targetId);
            if (doc == null) {
                doc = BindingUtils.getBindByName(target);
                if (doc == null) {
                    return CommandResult.failure(MessageConfig.getNoBinding());
                } else {
                    String message = StringUtils.replacePlaceholders(
                            MessageConfig.getQueryBinding(),
                            "{player}",
                            String.valueOf(doc.getLong("bindId"))
                    );
                    return CommandResult.success(message);
                }
            } else {
                String message = StringUtils.replacePlaceholders(
                        MessageConfig.getQueryBinding(),
                        "{player}",
                        doc.getString("playerName")
                );
                return CommandResult.success(message);
            }
        } catch (NumberFormatException e) {
            Document doc = BindingUtils.getBindByName(target);
            if (doc == null) {
                return CommandResult.failure(MessageConfig.getNoBinding());
            } else {
                String message = StringUtils.replacePlaceholders(
                        MessageConfig.getQueryBinding(),
                        "{player}",
                        String.valueOf(doc.getLong("bindId"))
                );
                return CommandResult.success(message);
            }
        }
    }

    private CommandResult handleClearBind(String target) {
        try {
            long targetId = Long.parseLong(target);
            Document doc = BindingUtils.getBindById(targetId);
            if (doc == null) {
                doc = BindingUtils.getBindByName(target);
                if (doc == null) {
                    return CommandResult.failure(MessageConfig.getNoBinding());
                } else {
                    if (!BindingUtils.deleteBindById(doc.getLong("bindId"))) {
                        return CommandResult.failure(MessageConfig.getFailed());
                    } else {
                        return CommandResult.success(MessageConfig.getOK());
                    }
                }
            } else {
                if (!BindingUtils.deleteBindByName(doc.getString("playerName"))) {
                    return CommandResult.failure(MessageConfig.getFailed());
                } else {
                    return CommandResult.success(MessageConfig.getOK());
                }
            }
        } catch (NumberFormatException e) {
            Document doc = BindingUtils.getBindByName(target);
            if (doc == null) {
                return CommandResult.failure(MessageConfig.getNoBinding());
            } else {
                if (!BindingUtils.deleteBindByName(doc.getString("playerName"))) {
                    return CommandResult.failure(MessageConfig.getFailed());
                } else {
                    return CommandResult.success(MessageConfig.getOK());
                }
            }
        }
    }
}