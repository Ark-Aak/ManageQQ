package lwgame.manageqq.listener;

import lwgame.manageqq.GlobalDataManager;
import lwgame.manageqq.config.MessageConfig;
import lwgame.manageqq.config.MiraiBotConfig;
import lwgame.manageqq.utils.BindingUtils;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;

public class PlayerInteractListener implements Listener {

    @EventHandler(priority = EventPriority.LOWEST)
    public void onPlayerInteract(PlayerInteractEvent event) {
        Player player = event.getPlayer();
        String name = player.getName();
        if (BindingUtils.getBindByName(name) == null && MiraiBotConfig.getForceBind()) {
            event.setCancelled(true);
            if (event.getAction() == Action.LEFT_CLICK_AIR ||
                    event.getAction() == Action.LEFT_CLICK_BLOCK ||
                    event.getAction() == Action.RIGHT_CLICK_AIR ||
                    event.getAction() == Action.RIGHT_CLICK_BLOCK) {
                player.sendMessage(MessageConfig.getBindNotice());
            }
        }
        if (!GlobalDataManager.Player.modListChecked.containsKey(player.getUniqueId())) {
            event.setCancelled(true);
            if (event.getAction() == Action.LEFT_CLICK_AIR ||
                    event.getAction() == Action.LEFT_CLICK_BLOCK ||
                    event.getAction() == Action.RIGHT_CLICK_AIR ||
                    event.getAction() == Action.RIGHT_CLICK_BLOCK) {
                player.sendMessage("正在等待 Mod 列表消息...");
            }
        }
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onPlayerCommand(PlayerCommandPreprocessEvent event) {
        Player player = event.getPlayer();
        String name = player.getName();
        if ((BindingUtils.getBindByName(name) == null && MiraiBotConfig.getForceBind())) {
            event.setCancelled(true);
            player.sendMessage(MessageConfig.getBindNotice());
        }
        if (!GlobalDataManager.Player.modListChecked.containsKey(player.getUniqueId())) {
            event.setCancelled(true);
            player.sendMessage("正在等待 Mod 列表消息...");
        }
    }
}