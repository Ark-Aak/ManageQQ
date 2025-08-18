package lwgame.manageqq.runnable;

import lwgame.manageqq.commands.CommandHandler;
import lwgame.manageqq.mirai.message.MessageChain;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.ArrayList;
import java.util.List;

public class MessageParseTask extends BukkitRunnable {

    private final List<MessageChain> messageChains;
    private boolean isWarmUp = false;

    public MessageParseTask(List<MessageChain> messageChains) {
        this.messageChains = messageChains;
    }
    public MessageParseTask() { this.isWarmUp = true; messageChains = new ArrayList<>(); }

    @Override
    public void run() {
        CommandHandler.handleMessages(messageChains, isWarmUp);
    }
}
