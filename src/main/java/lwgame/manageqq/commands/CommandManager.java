package lwgame.manageqq.commands;

import lwgame.manageqq.commands.impl.*;
import lwgame.manageqq.commands.model.CommandContext;
import lwgame.manageqq.commands.model.CommandResult;
import lwgame.manageqq.config.MessageConfig;

import java.util.HashMap;
import java.util.Map;

public class CommandManager {

    private static final Map <String, CommandExecutor> commands = new HashMap<>();
    private static final Map <String, String> alias = new HashMap<>();

    static {
        // 注册所有命令
        registerCommand("绑定", new BindCommand());
        registerAlias("绑定", "bind");
        registerCommand("余额", new BalanceCommand());
        registerAlias("余额", "bal");
        registerCommand("签到", new SignInCommand());
        registerAlias("签到", "qd");
        registerCommand("邀请", new InvitationCommand());
        registerAlias("邀请", "yq");
        registerCommand("回声洞", new CaveCommand());
        registerAlias("回声洞", "cave");
        registerCommand("禁言", new MuteCommand());
        registerAlias("禁言", "mute");
        registerCommand("帮助", new HelpCommand());
        registerAlias("帮助", "help");
        registerCommand("你好", new HelloCommand());
        registerAlias("你好", "hello");
        registerCommand("一言", new HitokotoCommand());
        registerAlias("一言", "yy");
        registerCommand("重置上下文", new ResetContextCommand());
        registerAlias("重置上下文", "rc");
        registerCommand("抽奖", new LotteryCommand());
        registerAlias("抽奖", "cj");
        registerCommand("数据库", new DatabaseCommand());
        registerAlias("数据库", "db");
    }

    public static void registerCommand(String name, CommandExecutor executor) {
        commands.put(name.toLowerCase(), executor);
    }

    public static void registerAlias(String realName, String newAlias) {
        alias.put(newAlias, realName);
    }

    public static CommandResult execute(CommandContext context) {
        String commandName = context.getCommandName().toLowerCase();
        if (alias.containsKey(commandName)) commandName = alias.get(commandName);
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