package lwgame.manageqq.runnable;

import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

public class PlayerKickTask extends BukkitRunnable {

    private String message;
    private Player p;

    public PlayerKickTask(Player p, String Message) {
        this.message=Message;
        this.p=p;
    }
    @Override
    public void run() {
        p.kickPlayer(message);
    }
}
