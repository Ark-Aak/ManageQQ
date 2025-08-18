package lwgame.manageqq.commands;

import lwgame.manageqq.SystemLogger;
import lwgame.manageqq.config.MiraiBotConfig;
import lwgame.manageqq.mirai.MiraiBotManager;
import lwgame.manageqq.mirai.MiraiMember;
import lwgame.manageqq.mirai.message.MessageChain;
import lwgame.manageqq.utils.PlayerUtils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public class RouletteHandler {

    public static boolean inShot = false;
    private static int bulletPosition = -1;
    private static int currentChamber = 0;
    private static double currentReward = 0;
    private static ScheduledFuture<?> shotTimeoutTask = null;
    private static final ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor();
    private static List<String> remainingPhrases = new ArrayList<>();

    public static void startRoulette(MessageChain msg) {
        if (inShot) return;

        inShot = true;
        currentChamber = 0;
        bulletPosition = new Random().nextInt(6);
        currentReward = MiraiBotConfig.getShotMoney();

        // 初始化不重复短语
        remainingPhrases = new ArrayList<>(List.of(
                "祈祷是不必要的。",
                "我会确保条律的正确。",
                "毁灭是最常见的结果。",
                "你的诉求非常合理。",
                "需要制定新的行动计划。"
        ));
        Collections.shuffle(remainingPhrases); // 随机打乱顺序

        MiraiBotManager.sendMessage(
                msg.getGroup().getId(),
                MessageChain.buildChain("🔫 任务开始，请确认本次任务目标。\n")
        );

        MiraiBotManager.sendMessage(
                msg.getGroup().getId(),
                MessageChain.buildChain("发送 「白子开枪」 来开枪，「白子收枪」 来提前结束。\n6 颗子弹中只有 1 颗是实弹。\n如果是空枪你将获得 "+
                        MiraiBotConfig.getShotMoney() + " W 币，每开一枪奖励会乘以 " + MiraiBotConfig.getShotMoneyMultiplier() + "。\n" +
                        "如果你被击中，你将被禁言。"
                )
        );

        if (shotTimeoutTask != null && !shotTimeoutTask.isDone()) {
            shotTimeoutTask.cancel(true);
        }

        shotTimeoutTask = scheduler.schedule(() -> {
            inShot = false;
            MiraiBotManager.sendMessage(
                    msg.getGroup().getId(),
                    MessageChain.buildChain("⏱ 行动结束。")
            );
            SystemLogger.debug("[轮盘模式] 超时退出");
        }, MiraiBotConfig.getShotTime(), TimeUnit.SECONDS);
    }


    public static void handleGunShot(MessageChain msg) {
        if (!inShot) return;

        SystemLogger.debug("[轮盘模式] 当前弹巢位置: " + currentChamber + "，实弹位置: " + bulletPosition);

        if (currentChamber == bulletPosition) {
            inShot = false;
            if (shotTimeoutTask != null) shotTimeoutTask.cancel(true);

            MiraiBotManager.sendMessage(
                    msg.getGroup().getId(),
                    MessageChain.buildChain("💥 目标已确认。")
            );

            int muteSeconds = MiraiBotConfig.getShotMuteTimeMin() +
                    new Random().nextInt(MiraiBotConfig.getShotMuteTimeMax() - MiraiBotConfig.getShotMuteTimeMin() + 1);

            MiraiMember member = msg.getSender();
            member.mute(muteSeconds);
        } else {
            String phrase = remainingPhrases.isEmpty() ? "......" : remainingPhrases.remove(0);

            int reward = (int) Math.round(currentReward);
            PlayerUtils.addCoin(msg.getSender().getId(), reward);
            MiraiBotManager.sendMessage(
                    msg.getGroup().getId(),
                    MessageChain.buildChain("☁ " + phrase + "\n💰 你获得了 " + reward + " W 币奖励。")
            );

            currentReward *= MiraiBotConfig.getShotMoneyMultiplier();
            currentChamber++;

            if (currentChamber >= 6) {
                inShot = false;
                if (shotTimeoutTask != null && !shotTimeoutTask.isDone()) shotTimeoutTask.cancel(true);
            }
        }
    }

    public static void stop(MessageChain msg) {
        inShot = false;
        if (shotTimeoutTask != null && !shotTimeoutTask.isDone()) shotTimeoutTask.cancel(true);
        MiraiBotManager.sendMessage(
                msg.getGroup().getId(),
                MessageChain.buildChain("❌ 行动结束。")
        );
    }
}
