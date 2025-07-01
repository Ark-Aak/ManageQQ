package lwgame.manageqq.exception;

public class BotOfflineException extends Exception{

    private final long botId;

    public BotOfflineException(long botId) {
        super("Bot is offline");
        this.botId = botId;
    }

    public long getBotId() {
        return botId;
    }
}