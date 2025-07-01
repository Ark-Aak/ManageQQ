package lwgame.manageqq.utils;

import lwgame.manageqq.SystemLogger;
import org.bson.Document;
import lwgame.manageqq.database.MongoDBUtils;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Objects;
import java.util.Random;

public class CaveUtils {
    public static void addCave(String content, String user, long id) {
        SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd");
        long currentTime = System.currentTimeMillis();
        Date date = new Date(currentTime);
        String dt = df.format(date);
        if (!MongoDBUtils.insertOne("cave", new Document("sender", user).append("content", content).append("senderId", id).append("date", dt))) {
            SystemLogger.warn("警告！数据库出现错误！");
        }
    }

    public static Document getCave() {
        Random rd = new Random();
        if (Objects.requireNonNull(MongoDBUtils.find("cave")).size() == 0) return null;
        return Objects.requireNonNull(MongoDBUtils.find("cave")).get(rd.nextInt(Objects.requireNonNull(MongoDBUtils.find("cave")).size()));
    }
}
