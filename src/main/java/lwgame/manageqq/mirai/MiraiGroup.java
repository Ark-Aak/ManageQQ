package lwgame.manageqq.mirai;

import com.alibaba.fastjson2.JSONObject;

public class MiraiGroup {

    private final long id;
    private final String name;

    public MiraiGroup(JSONObject group) {
        id = group.getLong("id");
        name = group.getString("id");
    }

    public long getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
