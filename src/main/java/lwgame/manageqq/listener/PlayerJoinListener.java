package lwgame.manageqq.listener;

import lwgame.manageqq.GlobalDataManager;
import lwgame.manageqq.SystemLogger;
import lwgame.manageqq.config.MessageConfig;
import lwgame.manageqq.config.MiraiBotConfig;
import lwgame.manageqq.ManageQQ;
import lwgame.manageqq.runnable.PlayerKickTask;
import lwgame.manageqq.utils.BindingUtils;
import lwgame.manageqq.utils.ServerUtils;
import net.kyori.adventure.text.Component;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.*;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.scheduler.BukkitTask;

import java.util.HashMap;
import java.util.UUID;

import static org.bukkit.event.EventPriority.LOWEST;
import static org.bukkit.event.EventPriority.MONITOR;

public class PlayerJoinListener implements Listener {

    public static HashMap<String, BukkitTask> mp = new HashMap<>();

    @EventHandler(priority = MONITOR)
    public void onPlayerJoin(PlayerJoinEvent event) {
        String name = event.getPlayer().getName();
        Player p = event.getPlayer();
        if (BindingUtils.getBindByName(name) == null && MiraiBotConfig.getForceBind()) {
            ServerUtils.sendMessageLater(MessageConfig.getBindNotice(), p, 20);
            mp.put(name, new PlayerKickTask(p, MessageConfig.getHasNoBinding()).runTaskLater(ManageQQ.instance, MiraiBotConfig.getBindTimeOut()));
        }
        Player player = event.getPlayer();
        UUID playerId = player.getUniqueId();
        Bukkit.getScheduler().runTaskLater(ManageQQ.instance, () -> {
            if (!GlobalDataManager.Player.modListChecked.containsKey(playerId)) {
                SystemLogger.info("[Mod 检查] 玩家 " + player.getName() + " 未通过 Mod 检查，将被踢出");
                player.kick(Component.text("您没有正确安装 LWAntiCheat 模组或网络质量不佳！"));
            }
        }, 20L * 5);
    }

    @EventHandler
    public void onPlayerLeave(PlayerQuitEvent event) {
        String name = event.getPlayer().getName();
        Player p = event.getPlayer();
        if (mp.containsKey(name)) {
            mp.get(name).cancel();
            mp.remove(name);
        }
        GlobalDataManager.Player.modListChecked.remove(p.getUniqueId());
    }
}
