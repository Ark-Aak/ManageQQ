package lwgame.manageqq.commands;

import lwgame.manageqq.GlobalDataManager;
import lwgame.manageqq.SystemLogger;
import lwgame.manageqq.commands.model.CommandContext;
import lwgame.manageqq.commands.model.CommandResult;
import lwgame.manageqq.config.MessageConfig;
import lwgame.manageqq.config.MiraiBotConfig;
import lwgame.manageqq.mirai.MiraiBotManager;
import lwgame.manageqq.mirai.message.MessageChain;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class CommandHandler {

    public static void handleMessages(List<MessageChain> messageChains, boolean isWarmUp) {
        GlobalDataManager.Chat.lastMessageTimestamp = System.currentTimeMillis();

        if (isWarmUp) {
            SystemLogger.debug("[命令处理] 接收到暖群请求");
            AIChatHandler.handleWarmUp();
            return;
        }

        SystemLogger.debug("[命令处理] 接收到原始消息链，长度为 " + messageChains.size());

        for (MessageChain msg : messageChains) {
            String text = msg.toPlain();
            SystemLogger.debug("[命令处理] 消息链转文本结果: " + text);

            // 在轮盘模式中，只响应“白子开枪”
            if (RouletteHandler.inShot) {
                if (text.trim().equals("白子开枪")) {
                    SystemLogger.debug("[轮盘模式] 玩家请求开枪");
                    RouletteHandler.handleGunShot(msg);
                }
                else if(text.trim().equals("白子收枪")) {
                    RouletteHandler.stop(msg);
                }
                else {
                    SystemLogger.debug("[轮盘模式] 忽略非开枪请求: " + text);
                }
                continue;
            }
            else {
                if (text.trim().equals("白子开枪")) {
                    MiraiBotManager.sendMessage(
                            msg.getGroup().getId(),
                            MessageChain.buildChain("❌ 你还没有启动轮盘。发送 「白子轮盘」 启动。")
                    );
                    continue;
                }
            }

            if (text.startsWith("白子轮盘")) {
                SystemLogger.debug("[命令处理] 启动俄罗斯轮盘模式");
                RouletteHandler.startRoulette(msg);
                continue;
            }

            if (text.startsWith("白子")) {
                SystemLogger.debug("[AI 聊天] 检测到 AI 聊天消息");
                AIChatHandler.handleAIChat(msg);
                continue;
            }

            if (text.startsWith(MiraiBotConfig.getCommandPrefix())) {
                SystemLogger.debug("[命令处理] 检测到命令消息");
                handleCommand(msg);
            }
        }
    }

    private static void handleCommand(MessageChain msg) {
        SystemLogger.debug("[命令处理] 开始处理命令消息");

        String text = msg.toPlain();
        SystemLogger.debug("[命令处理] 原始消息文本: " + text);

        String commandPrefix = MiraiBotConfig.getCommandPrefix();
        SystemLogger.debug("[命令处理] 命令前缀: " + commandPrefix);

        if (!text.startsWith(commandPrefix)) {
            SystemLogger.debug("[命令处理] 消息不以命令前缀开头，跳过处理");
            return;
        }

        String commandText = text.substring(commandPrefix.length());
        SystemLogger.debug("[命令处理] 去除前缀后命令文本: " + commandText);

        String[] parts = commandText.split("\\s+");
        String commandName = parts.length > 0 ? parts[0] : "";
        List<String> args = parts.length > 1
                ? Arrays.asList(parts).subList(1, parts.length)
                : Collections.emptyList();

        SystemLogger.debug(String.format(
                "[命令处理] 解析命令 - 名称: %s, 参数: %s, 参数数量: %d",
                commandName,
                args,
                args.size()
        ));

        CommandContext context = new CommandContext(
                msg.getSender(),
                msg.getGroup(),
                msg,
                commandName,
                args
        );
        SystemLogger.debug("[命令处理] 命令上下文创建完成");

        SystemLogger.debug("[命令处理] 开始执行命令: " + commandName);
        long startTime = System.currentTimeMillis();

        CommandResult result;
        try {
            result = CommandManager.execute(context);
        } catch (Exception e) {
            SystemLogger.error("[命令处理] 命令执行异常: " + commandName);
            result = CommandResult.failure(MessageConfig.getFailed());
        }

        long duration = System.currentTimeMillis() - startTime;
        SystemLogger.debug(String.format(
                "[命令处理] 命令执行完成 - 名称: %s, 耗时: %dms, 结果: %s",
                commandName,
                duration,
                result.isSuccess() ? "成功" : "失败"
        ));

        if (result.isSuccess()) {
            SystemLogger.debug("[命令处理] 发送成功响应");
            MiraiBotManager.sendMessage(context.getGroupId(), result.getResponse());
        } else {
            SystemLogger.debug("[命令处理] 发送错误响应: " + result.getErrorMessage());
            MiraiBotManager.sendMessage(
                    context.getGroupId(),
                    MessageChain.buildChain(result.getErrorMessage())
            );
        }
    }
}