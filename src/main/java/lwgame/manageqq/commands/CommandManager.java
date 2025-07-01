package lwgame.manageqq.commands;

import lwgame.manageqq.commands.impl.*;
import lwgame.manageqq.commands.model.CommandContext;
import lwgame.manageqq.commands.model.CommandResult;
import lwgame.manageqq.config.MessageConfig;

import java.util.HashMap;
import java.util.Map;

public class CommandManager {

    private static final Map <String, CommandExecutor> commands = new HashMap<>();

    static {
        // 注册所有命令
        registerCommand("绑定", new BindCommand());
        registerCommand("余额", new BalanceCommand());
        registerCommand("签到", new SignInCommand());
        registerCommand("邀请", new InvitationCommand());
        registerCommand("回声洞", new CaveCommand());
        registerCommand("禁言", new MuteCommand());
        registerCommand("帮助", new HelpCommand());
        registerCommand("你好", new HelloCommand());
        registerCommand("一言", new HitokotoCommand());
        registerCommand("重置上下文", new ResetContextCommand());
        registerCommand("抽奖", new LotteryCommand());
        registerCommand("数据库", new DatabaseCommand());
    }

    public static void registerCommand(String name, CommandExecutor executor) {
        commands.put(name.toLowerCase(), executor);
    }

    public static CommandResult execute(CommandContext context) {
        String commandName = context.getCommandName().toLowerCase();
        CommandExecutor executor = commands.get(commandName);

        if (executor == null) {
            return CommandResult.failure(MessageConfig.getNoCommand());
        }

        try {
            return executor.execute(context);
        } catch (Exception e) {
            e.printStackTrace();
            return CommandResult.failure(MessageConfig.getFailed());
        }
    }
}