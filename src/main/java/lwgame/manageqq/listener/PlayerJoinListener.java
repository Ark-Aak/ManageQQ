package lwgame.manageqq.listener;

import lwgame.manageqq.config.MessageConfig;
import lwgame.manageqq.config.MiraiBotConfig;
import lwgame.manageqq.ManageQQ;
import lwgame.manageqq.runnable.PlayerKickTask;
import lwgame.manageqq.utils.BindingUtils;
import lwgame.manageqq.utils.ServerUtils;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.scheduler.BukkitTask;

import java.util.HashMap;

import static org.bukkit.event.EventPriority.LOWEST;

public class PlayerJoinListener implements Listener {

    public static HashMap<String, BukkitTask> mp = new HashMap<>();

    @EventHandler(priority = LOWEST)
    public void onPlayerJoin(PlayerJoinEvent event) {
        String name = event.getPlayer().getName();
        Player p = event.getPlayer();
        if (BindingUtils.getBindByName(name) == null && MiraiBotConfig.getForceBind()) {
            ServerUtils.sendMessageLater(MessageConfig.getBindNotice(), p, 20);
            mp.put(name, new PlayerKickTask(p, MessageConfig.getHasNoBinding()).runTaskLater(ManageQQ.instance, MiraiBotConfig.getBindTimeOut()));
        }
    }

    @EventHandler
    public void onPlayerLeave(PlayerQuitEvent event) {
        String name = event.getPlayer().getName();
        Player p = event.getPlayer();
        if (mp.containsKey(name)) {
            mp.get(name).cancel();
            mp.remove(name);
        }
    }
}
