package lwgame.manageqq.runnable;

import lwgame.manageqq.commands.CommandHandler;
import lwgame.manageqq.mirai.message.MessageChain;
import org.bukkit.scheduler.BukkitRunnable;
import java.util.List;

public class MessageParseTask extends BukkitRunnable {

    private final List<MessageChain> messageChains;

    public MessageParseTask(List<MessageChain> messageChains) {
        this.messageChains = messageChains;
    }

    @Override
    public void run() {
        CommandHandler.handleMessages(messageChains);
    }
}
