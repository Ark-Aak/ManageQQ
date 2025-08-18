package lwgame.manageqq.network.http;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONObject;

public class HttpResponse {

    public JSONObject response;

    public HttpResponse(String resource) {
        response = JSON.parseObject(resource);
    }

    public HttpResponse(HttpResponse response) {
        this.response = response.response;
    }

}