package lwgame.manageqq.mirai.message;

import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import lwgame.manageqq.SystemLogger;
import lwgame.manageqq.mirai.message.model.MiraiMessage;
import lwgame.manageqq.mirai.message.model.MiraiTextMessage;
import lwgame.manageqq.mirai.message.model.MiraiSourceMessage;
import lwgame.manageqq.mirai.MiraiGroup;
import lwgame.manageqq.mirai.MiraiMember;

import java.util.ArrayList;
import java.util.List;

public class MessageChain {

    private final List<MiraiMessage> chain = new ArrayList<>();
    private MiraiMember sender;
    private MiraiGroup group;
    private int msgId = -1;

    public MessageChain() {}

    public MessageChain(MiraiMember sender) {
        this.sender = sender;
        this.group = sender.getMiraiGroup();
    }

    public void append(MiraiMessage miraiMessage) {
        chain.add(miraiMessage);
        if (miraiMessage.getMessageType().equals(MessageType.SOURCE)) {
            MiraiSourceMessage source = (MiraiSourceMessage) miraiMessage;
            msgId = source.getId();
        }
    }

    public List<MiraiMessage> getMessageList() {
        return chain;
    }

    public int getMessageCount() {
        return chain.size();
    }

    public synchronized JSONArray toJSONString() {
        JSONArray res = new JSONArray();
        for (MiraiMessage msg : chain) {
            JSONObject obj = msg.getAsJSONObject();
            obj.put("type", msg.getMessageType());
            res.add(obj);
        }
        return res;
    }

    public MiraiMember getSender() {
        return sender;
    }

    public MiraiGroup getGroup() {
        return group;
    }

    public synchronized String toPlain() {
        StringBuilder str = new StringBuilder();
        SystemLogger.debug("[消息链] 消息链转文本被调用");
        for (int i = 0; i < chain.size(); i++) {
            SystemLogger.debug("[消息链] 当前处理消息链成员: " + i + "，类型 " + chain.get(i).getMessageType());
            str.append(chain.get(i).getText());
        }
        return String.valueOf(str);
    }

    public static MessageChain buildChain(String text) {
        MessageChain res = new MessageChain();
        res.append(new MiraiTextMessage(text));
        return res;
    }

    public int getMsgId() {
        return msgId;
    }
}
