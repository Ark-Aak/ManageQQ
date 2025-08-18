package lwgame.manageqq.mirai;

import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import lwgame.manageqq.mirai.enums.MiraiApiCode;
import lwgame.manageqq.network.http.MiraiApiResponse;
import lwgame.manageqq.mirai.message.MessageChain;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import lwgame.manageqq.config.MiraiBotConfig;
import lwgame.manageqq.exception.BotNotFoundException;
import lwgame.manageqq.exception.BotOfflineException;
import lwgame.manageqq.exception.MiraiApiException;
import lwgame.manageqq.exception.InvalidVerifyKeyException;
import lwgame.manageqq.SystemLogger;
import lwgame.manageqq.ManageQQ;

import java.util.ArrayList;
import java.util.List;

import static lwgame.manageqq.ManageQQ.session;

public class MiraiBotManager {

    private static List<Long> loginBot = new ArrayList<>();
    private static boolean initMark;

    public static void init(boolean isReload) {
        if (isReload) {
            try {
                session.releaseSession();
            } catch (BotNotFoundException e) {
                SystemLogger.info("session 已经被自动销毁...跳过");
            } catch (MiraiApiException e) {
                e.printStackTrace();
            }
        }
        SystemLogger.info("MiraiBot 模块正在初始化...");
        initMark = true;
        SystemLogger.info("获取登陆列表...");
        MiraiApiResponse response = NetworkUtils.getLoginBots();
        SystemLogger.info("解析登陆列表...");
        JSONArray data = response.getDataArray();
        loginBot.clear();
        for (Object botId : data) {
            long bid = Long.parseLong(String.valueOf(botId));
            if (bid < 0) {
                SystemLogger.info("奇怪的 Bug 出现了: BotId = " + bid);
                bid = 4294967296L + bid;
                SystemLogger.info("修正为 BotId = " + bid);
            }
            loginBot.add(bid);
        }
        SystemLogger.info("解析完成，登录 QQ 号数量: " + data.size());
        SystemLogger.info("登录的机器人: ");
        for (long val : loginBot) {
            SystemLogger.info(String.valueOf(val));
        }
        try {
            session = new MiraiSession(getSession(MiraiBotConfig.getVerifyKey()));
            SystemLogger.info("将 session 与 QQ " + MiraiBotConfig.getBotId() + " 绑定...");
            session.bindBotId(MiraiBotConfig.getBotId());
            SystemLogger.info(ChatColor.GOLD + "绑定成功，机器人 Id = "+ MiraiBotConfig.getBotId());
            SystemLogger.info("sessionKey = " + session.sessionKey);
        } catch (InvalidVerifyKeyException e) {
            SystemLogger.error("verifyKey 无效！");
            SystemLogger.error("开始禁用插件...");
            Bukkit.getPluginManager().disablePlugin(ManageQQ.instance);
        } catch (BotOfflineException e) {
            SystemLogger.error("指定的机器人未登录！");
            SystemLogger.error("开始禁用插件...");
            Bukkit.getPluginManager().disablePlugin(ManageQQ.instance);
        } catch (MiraiApiException e) {
            SystemLogger.error("出现未知错误 " + e.getErrorCode() + "！");
            SystemLogger.error("开始禁用插件...");
            Bukkit.getPluginManager().disablePlugin(ManageQQ.instance);
        }
    }

    public static boolean isBotLogin(long botId) {
        if (!initMark) {
            init(false);
        }
        for (long loginId : loginBot) {
            if (loginId == botId) {
                return true;
            }
        }
        return false;
    }

    public static List<Long> getLoginBots() {
        if (!initMark) {
            init(false);
        }
        return loginBot;
    }

    public static void sendMessage(long target, MessageChain chain) {
        if (!initMark) {
            init(false);
        }
        NetworkUtils.sendMessage(session, target, chain);
    }

    public static boolean hasPermission(MiraiGroup group, MiraiMember target) {
        MiraiMember bot = new MiraiMember(session.bindBot, group);
        return target.getPermission() < bot.getPermission();
    }

    public static String getSession(String verifyKey) throws InvalidVerifyKeyException, MiraiApiException {
        MiraiApiResponse response;
        response = NetworkUtils.verifySession(verifyKey);
        switch (MiraiApiCode.fromCode(response.getErrorCode())) {
            case OK:
                return response.response.getString("session");
            case INVALID_VERIFY_KEY:
                throw new InvalidVerifyKeyException(verifyKey);
        }
        throw new MiraiApiException(response.getErrorCode());
    }

    public static ArrayList<Long> getMemberList(MiraiSession session, long target) {
        MiraiApiResponse response = NetworkUtils.getMemberList(session, target);
        JSONArray data = response.getDataArray();
        ArrayList<Long> memberIds = new ArrayList<>();
        for (Object member : data) {
            JSONObject tmp = (JSONObject) member;
            memberIds.add(Long.parseLong(String.valueOf(tmp.get("id"))));
        }
        return memberIds;
    }
}
