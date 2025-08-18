package lwgame.manageqq.config;

import lwgame.manageqq.ManageQQ;

import java.util.List;

public class AppConfig {

    public static void reloadConfig() {
        ManageQQ.instance.reloadConfig();
    }

    public static List<String> getIgnoreRegex() {
        return ManageQQ.instance.getConfig().getStringList("anticheat.ignore_regex");
    }

    public static List<String> getAllowedMods() {
        return ManageQQ.instance.getConfig().getStringList("anticheat.allowed_mods");
    }
}
