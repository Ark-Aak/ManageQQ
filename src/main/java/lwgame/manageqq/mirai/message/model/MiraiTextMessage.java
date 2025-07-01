package lwgame.manageqq.mirai.message.model;

import com.alibaba.fastjson2.JSONObject;
import org.jetbrains.annotations.NotNull;

public class MiraiTextMessage extends MiraiMessage {

    private final String text;

    public MiraiTextMessage(JSONObject resource) {
        super("Plain");
        text = resource.getString("text");
    }

    public MiraiTextMessage(String text) {
        super("Plain");
        this.text = text;
    }

    @Override
    public @NotNull String getText() {
        return text;
    }

    @Override
    public @NotNull JSONObject getAsJSONObject() {
        JSONObject res = new JSONObject();
        res.put("text", text);
        return res;
    }
}
