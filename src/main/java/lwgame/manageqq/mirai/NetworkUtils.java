package lwgame.manageqq.mirai;

import com.alibaba.fastjson2.JSONObject;
import lwgame.manageqq.mirai.enums.MiraiApiEndpoint;
import lwgame.manageqq.network.MiraiApiResponse;
import lwgame.manageqq.config.MiraiBotConfig;
import lwgame.manageqq.mirai.message.MessageChain;
import lwgame.manageqq.network.HttpUtils;

public class NetworkUtils {

    public static MiraiApiResponse verifySession(String verifyKey) {
        JSONObject json = new JSONObject();
        json.put("verifyKey", verifyKey);
        return new MiraiApiResponse(
                HttpUtils.sendPost(
                        MiraiBotConfig.getMiraiApi(MiraiApiEndpoint.VERIFY.getPath()),
                        json.toString(),
                        null
                )
        );
    }

    public static MiraiApiResponse getLoginBots() {
        return new MiraiApiResponse(
                HttpUtils.sendGet(
                        MiraiBotConfig.getMiraiApi(MiraiApiEndpoint.BOT_LIST.getPath()),
                        ""
                )
        );
    }

    public static MiraiApiResponse releaseSession(MiraiSession session) {
        JSONObject json = new JSONObject();
        json.put("sessionKey", session.sessionKey);
        json.put("qq", session.bindBot);
        return new MiraiApiResponse(
                HttpUtils.sendPost(
                        MiraiBotConfig.getMiraiApi(MiraiApiEndpoint.RELEASE.getPath()),
                        json.toString(),
                        null
                )
        );
    }

    public static MiraiApiResponse bindSession(MiraiSession session) {
        JSONObject json = new JSONObject();
        json.put("sessionKey", session.sessionKey);
        json.put("qq", session.bindBot);
        return new MiraiApiResponse(
                HttpUtils.sendPost(
                        MiraiBotConfig.getMiraiApi(MiraiApiEndpoint.BIND.getPath()),
                        json.toString(),
                        null
                )
        );
    }

    public static MiraiApiResponse getQueueMessageCount(MiraiSession session) {
        return new MiraiApiResponse(
                HttpUtils.sendGet(
                        MiraiBotConfig.getMiraiApi(MiraiApiEndpoint.COUNT_MESSAGE.getPath()),
                        "sessionKey=" + session.sessionKey
                )
        );
    }

    public static MiraiApiResponse getQueuedMessage(MiraiSession session, int count) {
        return new MiraiApiResponse(
                HttpUtils.sendGet(
                        MiraiBotConfig.getMiraiApi(MiraiApiEndpoint.FETCH_MESSAGE.getPath()),
                        "sessionKey=" + session.sessionKey
                        + "&count=" + count
                )
        );
    }

    public static MiraiApiResponse getAllQueueMessage(MiraiSession session) {
        return new MiraiApiResponse(
                HttpUtils.sendGet(
                        MiraiBotConfig.getMiraiApi(MiraiApiEndpoint.FETCH_MESSAGE.getPath()),
                        "sessionKey=" + session.sessionKey
                                + "&count=" + String.valueOf(getQueueMessageCount(session).getData())
                )
        );
    }

    public static void sendMessage(MiraiSession session, long target, MessageChain chain) {
        JSONObject json = new JSONObject();
        json.put("sessionKey", session.sessionKey);
        json.put("target", target);
        json.put("messageChain", chain.toJSONString());
        HttpUtils.sendPost(
                MiraiBotConfig.getMiraiApi(MiraiApiEndpoint.SEND_GROUP_MESSAGE.getPath()),
                json.toString(),
                null
        );
    }

    public static MiraiApiResponse getMemberInfo(MiraiSession session, long group, long target) {
        return new MiraiApiResponse(
                HttpUtils.sendGet(
                        MiraiBotConfig.getMiraiApi(MiraiApiEndpoint.GET_MEMBER_INFO.getPath()),
                        "sessionKey=" + session.sessionKey
                        + "&target=" + group
                        + "&memberId=" + target
                )
        );
    }

    public static void muteMember(MiraiSession session, long group, long target, long time) {
        JSONObject json = new JSONObject();
        json.put("sessionKey", session.sessionKey);
        json.put("target", group);
        json.put("memberId", target);
        json.put("time", time);
        new MiraiApiResponse(
                HttpUtils.sendPost(
                        MiraiBotConfig.getMiraiApi(MiraiApiEndpoint.MUTE_MEMBER.getPath()),
                        json.toString(),
                        null
                )
        );
    }

    public static void recall(MiraiSession session, long target, long id) {
        JSONObject json = new JSONObject();
        json.put("sessionKey", session.sessionKey);
        json.put("target", target);
        json.put("messageId", id);
        HttpUtils.sendPost(
                MiraiBotConfig.getMiraiApi(MiraiApiEndpoint.RECALL.getPath()),
                json.toString(),
                null
        );
    }

    public static MiraiApiResponse getMemberList(MiraiSession session, long target) {
        return new MiraiApiResponse(
                HttpUtils.sendGet(
                        MiraiBotConfig.getMiraiApi(MiraiApiEndpoint.MEMBER_LIST.getPath()),
                        "sessionKey=" + session.sessionKey + "&target=" + target
                )
        );
    }
}
