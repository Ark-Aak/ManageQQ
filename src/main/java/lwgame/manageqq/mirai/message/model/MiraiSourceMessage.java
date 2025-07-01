package lwgame.manageqq.mirai.message.model;

import com.alibaba.fastjson2.JSONObject;
import org.jetbrains.annotations.NotNull;

public class MiraiSourceMessage extends MiraiMessage {

    private final int id;
    private final int time;

    public MiraiSourceMessage(JSONObject resource) {
        super("Source");
        id = resource.getIntValue("id");
        time = resource.getIntValue("time");
    }

    public int getId() {
        return id;
    }

    public int getTime() {
        return time;
    }

    @Override
    public @NotNull JSONObject getAsJSONObject() {
        JSONObject res = new JSONObject();
        res.put("id", id);
        res.put("time", time);
        return res;
    }

    @Override
    public @NotNull String getText() {
        return "";
    }
}
