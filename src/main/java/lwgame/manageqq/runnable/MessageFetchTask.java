package lwgame.manageqq.runnable;

import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import lwgame.manageqq.GlobalDataManager;
import lwgame.manageqq.config.MiraiBotConfig;
import lwgame.manageqq.SystemLogger;
import lwgame.manageqq.ManageQQ;
import lwgame.manageqq.mirai.message.MessageChain;
import lwgame.manageqq.mirai.message.model.MiraiTextMessage;
import lwgame.manageqq.mirai.message.model.MiraiSourceMessage;
import lwgame.manageqq.mirai.message.MessageType;
import lwgame.manageqq.mirai.MiraiGroup;
import lwgame.manageqq.mirai.MiraiMember;
import lwgame.manageqq.network.http.MiraiApiResponse;
import lwgame.manageqq.mirai.NetworkUtils;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.ArrayList;
import java.util.List;

public class MessageFetchTask extends BukkitRunnable {

    @Override
    public void run() {
        if (!MiraiBotConfig.getEnable()) {
            return;
        }
        List<MessageChain> messageChains = new ArrayList<>();
        if ((int) NetworkUtils.getQueueMessageCount(ManageQQ.session).getData() == 0) {
            if (System.currentTimeMillis() - GlobalDataManager.Chat.lastMessageTimestamp > MiraiBotConfig.getWarmUp()) {
                new MessageParseTask().runTaskAsynchronously(ManageQQ.instance);
            }
            return;
        }
        MiraiApiResponse response = NetworkUtils.getAllQueuedMessage(ManageQQ.session);
        JSONArray data = response.getDataArray();
        for (int i = 0; i < data.size(); i++) {
            JSONObject object = data.getJSONObject(i);
            if (!object.getString("type").equals(MessageType.GROUP_MESSAGE)) {
                //暂时还没写好友消息处理模块，先跳过了XD
                continue;
            }
            MessageChain messageChain = new MessageChain(
                    new MiraiMember(
                            data.getJSONObject(i).getJSONObject("sender"),
                            new MiraiGroup(data.getJSONObject(i).getJSONObject("sender").getJSONObject("group"))
                    )
            );
            if (messageChain.getGroup().getId() != MiraiBotConfig.getGroupId()) continue;
            JSONArray array = object.getJSONArray("messageChain");
            SystemLogger.debug("消息链: " + array.toJSONString());
            for (int j = 0; j < array.size(); j++) {
                JSONObject json = array.getJSONObject(j);
                SystemLogger.debug("处理消息链 JSON 元素" + j);
                SystemLogger.debug("类型 " + json.toString());
                switch (json.getString("type")) {
                    case MessageType.SOURCE:
                        messageChain.append(new MiraiSourceMessage(json));
                        break;
                    case MessageType.PLAIN:
                        messageChain.append(new MiraiTextMessage(json));
                        break;
                }
            }
            messageChains.add(messageChain);
        }
        new MessageParseTask(messageChains).runTaskAsynchronously(ManageQQ.instance);
    }
}
