package lwgame.manageqq.network.channel;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class ModMessageUtils {

    private static final Map<UUID, String> playerHashes = new HashMap<>();
    private static final Map<UUID, String> modLists = new HashMap<>();

    public static void updateHash(UUID player, String hash) {
        playerHashes.put(player, hash);
    }

    public static void updateModList(UUID player, String list) {
        modLists.put(player, list);
    }
}
