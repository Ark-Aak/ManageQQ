package lwgame.manageqq.utils;

import com.mongodb.BasicDBObject;
import lwgame.manageqq.config.InviteConfig;
import lwgame.manageqq.config.MiraiBotConfig;
import lwgame.manageqq.database.MongoDBUtils;
import lwgame.manageqq.SystemLogger;
import org.bson.Document;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Objects;

public class PlayerUtils {

    public static boolean addCoin(long user, long amount) {
        addUser(user);
        BasicDBObject query = new BasicDBObject();
        query.put("username", user);
        List<Document> docs = MongoDBUtils.find("user", query);
        if (docs == null) {
            SystemLogger.warn("警告！数据库可能出现错误！找不到玩家数据！");
            return false;
        }
        if (docs.size() == 0) {
            SystemLogger.warn("警告！数据库可能出现错误！找不到玩家数据！");
            return false;
        }
        if (docs.size() != 1) {
            SystemLogger.warn("警告！数据库可能出现错误！用户名重复！");
        }
        Document from = docs.get(0);
        Document to = new Document("$set", new Document("balance",(long)from.get("balance")+amount));
        return MongoDBUtils.updateOne("user", from, to);
    }

    public static long getCoin(long user) {
        addUser(user);
        BasicDBObject query = new BasicDBObject();
        query.put("username", user);
        List<Document> docs = MongoDBUtils.find("user", query);
        if (docs == null) {
            SystemLogger.warn("警告！数据库可能出现错误！找不到玩家数据！");
            return 0;
        }
        if (docs.size() == 0) {
            SystemLogger.warn("警告！数据库可能出现错误！找不到玩家数据！");
            return 0;
        }
        if (docs.size() != 1) {
            SystemLogger.warn("警告！数据库可能出现错误！用户名重复！");
        }
        Document doc = docs.get(0);
        return (long) doc.get("balance");
    }

    public static boolean hasUser(long user) {
        BasicDBObject query = new BasicDBObject();
        query.put("username", user);
        return MongoDBUtils.find("user", query) != null && Objects.requireNonNull(MongoDBUtils.find("user", query)).size() != 0;
    }

    public static void addUser(long user) {
        if (hasUser(user)) {
            return;
        }
        SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd");
        long currentTime = System.currentTimeMillis();
        Date date = new Date(currentTime);
        String dt = df.format(date);
        Document doc = new Document();
        doc = doc.append("username", user)
                .append("date", dt)
                .append("balance", 0L)
                .append("score", 100)
                .append("lastSignIn", 0L)
                .append("invitationCode", StringUtils.getRandomString(InviteConfig.getCodeLength()))
                .append("invitationTime", 0L)
                .append("hasInvited", 1);
        MongoDBUtils.insertOne("user", doc);
    }

    public static void setSignInTime(long user) {
        addUser(user);
        BasicDBObject query = new BasicDBObject();
        query.put("username", user);
        List<Document> docs = MongoDBUtils.find("user", query);
        if (docs == null) {
            SystemLogger.warn("警告！数据库可能出现错误！找不到玩家数据！");
            return;
        }
        if (docs.size() == 0) {
            SystemLogger.warn("警告！数据库可能出现错误！找不到玩家数据！");
            return;
        }
        if (docs.size() != 1) {
            SystemLogger.warn("警告！数据库可能出现错误！用户名重复！");
        }
        Document from = docs.get(0);
        Document to = new Document("$set", new Document("lastSignIn", new Date().getTime()));
        MongoDBUtils.updateOne("user", from, to);
    }

    public static long getSignInTime(long user) {
        addUser(user);
        BasicDBObject query = new BasicDBObject();
        query.put("username", user);
        List<Document> docs = MongoDBUtils.find("user", query);
        if (docs == null) {
            SystemLogger.warn("警告！数据库可能出现错误！找不到玩家数据！");
            return 0;
        }
        if (docs.size() == 0) {
            SystemLogger.warn("警告！数据库可能出现错误！找不到玩家数据！");
            return 0;
        }
        if (docs.size() != 1) {
            SystemLogger.warn("警告！数据库可能出现错误！用户名重复！");
        }
        Document doc = docs.get(0);
        return (long) doc.get("lastSignIn");
    }

    public static boolean canSignIn(long user) {
        addUser(user);
        long now = new Date().getTime();
        long last = getSignInTime(user);
        return now - last >= MiraiBotConfig.getSignInTimeLimit();
    }

    public static void generateInvitationCode(long user) {
        addUser(user);
        BasicDBObject query = new BasicDBObject();
        query.put("username", user);
        List<Document> docs = MongoDBUtils.find("user", query);
        if (docs == null) {
            SystemLogger.warn("警告！数据库可能出现错误！找不到玩家数据！");
            return;
        }
        if (docs.size() == 0) {
            SystemLogger.warn("警告！数据库可能出现错误！找不到玩家数据！");
            return;
        }
        if (docs.size() != 1) {
            SystemLogger.warn("警告！数据库可能出现错误！用户名重复！");
        }
        Document from = docs.get(0);
        Document to = new Document("$set", new Document("invitationCode", StringUtils.getRandomString(InviteConfig.getCodeLength())));
        MongoDBUtils.updateOne("user", from, to);
    }

    public static String getInvitationCode(long user) {
        addUser(user);
        BasicDBObject query = new BasicDBObject();
        query.put("username", user);
        List<Document> docs = MongoDBUtils.find("user", query);
        if (docs == null) {
            SystemLogger.warn("警告！数据库可能出现错误！找不到玩家数据！");
            return null;
        }
        if (docs.size() == 0) {
            SystemLogger.warn("警告！数据库可能出现错误！找不到玩家数据！");
            return null;
        }
        if (docs.size() != 1) {
            SystemLogger.warn("警告！数据库可能出现错误！用户名重复！");
        }
        Document doc = docs.get(0);
        return (String) doc.get("invitationCode");
    }

    public static void setInvitationTime(long user, long val) {
        addUser(user);
        BasicDBObject query = new BasicDBObject();
        query.put("username", user);
        List<Document> docs = MongoDBUtils.find("user", query);
        if (docs == null) {
            SystemLogger.warn("警告！数据库可能出现错误！找不到玩家数据！");
            return;
        }
        if (docs.size() == 0) {
            SystemLogger.warn("警告！数据库可能出现错误！找不到玩家数据！");
            return;
        }
        if (docs.size() != 1) {
            SystemLogger.warn("警告！数据库可能出现错误！用户名重复！");
        }
        Document from = docs.get(0);
        Document to = new Document("$set", new Document("invitationTime", val));
        MongoDBUtils.updateOne("user", from, to);
    }

    public static void setHasInvited(long user, int val) {
        addUser(user);
        BasicDBObject query = new BasicDBObject();
        query.put("username", user);
        List<Document> docs = MongoDBUtils.find("user", query);
        if (docs == null) {
            SystemLogger.warn("警告！数据库可能出现错误！找不到玩家数据！");
            return;
        }
        if (docs.size() == 0) {
            SystemLogger.warn("警告！数据库可能出现错误！找不到玩家数据！");
            return;
        }
        if (docs.size() != 1) {
            SystemLogger.warn("警告！数据库可能出现错误！用户名重复！");
        }
        Document from = docs.get(0);
        Document to = new Document("$set", new Document("hasInvited", val));
        MongoDBUtils.updateOne("user", from, to);
    }

    public static long getInvitationTime(long user) {
        addUser(user);
        BasicDBObject query = new BasicDBObject();
        query.put("username", user);
        List<Document> docs = MongoDBUtils.find("user", query);
        if (docs == null) {
            SystemLogger.warn("警告！数据库可能出现错误！找不到玩家数据！");
            return 0;
        }
        if (docs.size() == 0) {
            SystemLogger.warn("警告！数据库可能出现错误！找不到玩家数据！");
            return 0;
        }
        if (docs.size() != 1) {
            SystemLogger.warn("警告！数据库可能出现错误！用户名重复！");
        }
        Document doc = docs.get(0);
        return (long) doc.get("invitationTime");
    }

    public static Document getUserByCode(String code) {
        BasicDBObject query = new BasicDBObject();
        query.put("invitationCode", code);
        List<Document> docs = MongoDBUtils.find("user", query);
        if (docs == null) {
            SystemLogger.warn("警告！数据库可能出现错误！找不到玩家数据！");
            return null;
        }
        if (docs.size() == 0) {
            SystemLogger.warn("警告！数据库可能出现错误！找不到玩家数据！");
            return null;
        }
        if (docs.size() != 1) {
            SystemLogger.warn("警告！数据库可能出现错误！用户名重复！");
        }
        return docs.get(0);
    }

    public static Document getUserByName(long id) {
        BasicDBObject query = new BasicDBObject();
        query.put("username", id);
        List<Document> docs = MongoDBUtils.find("user", query);
        if (docs == null) {
            SystemLogger.warn("警告！数据库可能出现错误！找不到玩家数据！");
            return null;
        }
        if (docs.size() == 0) {
            SystemLogger.warn("警告！数据库可能出现错误！找不到玩家数据！");
            return null;
        }
        if (docs.size() != 1) {
            SystemLogger.warn("警告！数据库可能出现错误！用户名重复！");
        }
        return docs.get(0);
    }

    public static boolean hasInvited(long userId) {
        BasicDBObject query = new BasicDBObject();
        query.put("username", userId);
        List<Document> docs = MongoDBUtils.find("user", query);
        if (docs == null) {
            return false;
        }
        if (docs.size() == 0) {
            return false;
        }
        if (docs.size() != 1) {
            SystemLogger.warn("警告！数据库可能出现错误！用户名重复！");
        }
        return docs.get(0).getInteger("hasInvited") == 1;
    }
}
