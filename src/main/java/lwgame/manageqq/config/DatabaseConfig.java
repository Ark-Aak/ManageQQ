package lwgame.manageqq.config;

import lwgame.manageqq.ManageQQ;

public class DatabaseConfig {

    public static boolean getEnabled() {
        return ManageQQ.instance.getConfig().getBoolean("database.enabled");
    }

    public static String getUrl() {
        return ManageQQ.instance.getConfig().getString("database.url");
    }

    public static String getDb() {
        return ManageQQ.instance.getConfig().getString("database.db");
    }
}
