package lwgame.manageqq;

import java.io.File;
import java.util.HashMap;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class GlobalDataManager {

    public static class Chat {

        public static long lastMessageTimestamp = 2147483647000L;
    }

    public static class Plugin {

        public static File dataFolder = null;
    }

    public static class Player {

        public static ConcurrentHashMap<UUID, Long> modListChecked = new ConcurrentHashMap<UUID, Long>();
    }
}
