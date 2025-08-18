package lwgame.manageqq.config;

import lwgame.manageqq.ManageQQ;

import java.util.List;
import java.util.Objects;

public class MiraiBotConfig {

    public static String getMiraiUrl() {
        return ManageQQ.instance.getConfig().getString("mirai.url");
    }

    public static int getMiraiPort() {
        return ManageQQ.instance.getConfig().getInt("mirai.port");
    }

    public static String getVerifyKey() {
        return ManageQQ.instance.getConfig().getString("mirai.verify_key");
    }

    public static String getMiraiFullUrl() {
        return getMiraiUrl() + ":" + getMiraiPort();
    }

    public static long getBotId() {
        return ManageQQ.instance.getConfig().getLong("bot.bot_id");
    }

    public static long getGroupId() {
        return ManageQQ.instance.getConfig().getLong("bot.group_id");
    }

    public static List<Long> getGroups() {
        return ManageQQ.instance.getConfig().getLongList("bot.groups");
    }

    public static String getMiraiApi(String api) {
        return getMiraiFullUrl() + api;
    }

    public static boolean getDebug() {
        return Objects.equals(ManageQQ.instance.getConfig().getString("bot.debug"), "true");
    }

    public static long getQueryDelay() {
        return ManageQQ.instance.getConfig().getLong("mirai.query_delay");
    }

    public static long getQueryPeriod() {
        return ManageQQ.instance.getConfig().getLong("mirai.query_period");
    }

    public static long getSignInTimeLimit() {
        return ManageQQ.instance.getConfig().getLong("bot.sign_in_time_limit");
    }

    public static String getCommandPrefix() {
        return ManageQQ.instance.getConfig().getString("bot.command_prefix");
    }

    public static long getMaxSignInCoin() {
        return ManageQQ.instance.getConfig().getLong("bot.max_sign_in_coin");
    }

    public static long getPutCaveCost() {
        return ManageQQ.instance.getConfig().getLong("bot.put_cave_cost");
    }

    public static boolean getEnable() {
        return ManageQQ.instance.getConfig().getBoolean("bot.enable");
    }

    public static long getBindTimeOut() {
        return ManageQQ.instance.getConfig().getLong("bot.bind_time_out");
    }

    public static boolean getForceBind() {
        return ManageQQ.instance.getConfig().getBoolean("bot.force_bind");
    }

    public static String getApiKey() {
        return ManageQQ.instance.getConfig().getString("bot.api_key");
    }

    public static double getRewardMultiplier() {
        return ManageQQ.instance.getConfig().getDouble("bot.reward_multiplier");
    }

    public static long getWarmUp() {
        return ManageQQ.instance.getConfig().getLong("bot.warm_up");
    }

    public static int getShotTime() {
        return ManageQQ.instance.getConfig().getInt("bot.shot_time");
    }

    public static int getShotMuteTimeMin() {
        return ManageQQ.instance.getConfig().getInt("bot.shot_mute_time_min");
    }

    public static int getShotMuteTimeMax() {
        return ManageQQ.instance.getConfig().getInt("bot.shot_mute_time_max");
    }

    public static long getShotMoney() {
        return ManageQQ.instance.getConfig().getLong("bot.shot_money");
    }

    public static double getShotMoneyMultiplier() {
        return ManageQQ.instance.getConfig().getDouble("bot.shot_money_multiplier");
    }
}
