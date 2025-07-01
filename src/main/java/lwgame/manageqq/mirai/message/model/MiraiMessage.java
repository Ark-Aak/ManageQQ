package lwgame.manageqq.mirai.message.model;

import com.alibaba.fastjson2.JSONObject;
import org.jetbrains.annotations.NotNull;

public abstract class MiraiMessage {

    private final String messageType;

    public MiraiMessage(String messageType) {
        this.messageType = messageType;
    }

    public String getMessageType() {
        return messageType;
    }

    @NotNull
    public abstract JSONObject getAsJSONObject();

    @NotNull
    public abstract String getText();
}
