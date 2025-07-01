package lwgame.manageqq.network;

import com.alibaba.fastjson2.JSONArray;

public class MiraiApiResponse extends HttpResponse {

    public MiraiApiResponse(HttpResponse response) {
        super(response);
    }

    public int getErrorCode() {
        return response.getIntValue("code");
    }

    public String getMessage() {
        return response.getString("msg");
    }

    public Object getData() {
        return response.get("data");
    }

    public JSONArray getDataArray() {
        return response.getJSONArray("data");
    }
}
