package lwgame.manageqq.mirai;

import lwgame.manageqq.network.http.MiraiApiResponse;
import lwgame.manageqq.exception.BotNotFoundException;
import lwgame.manageqq.exception.BotOfflineException;
import lwgame.manageqq.exception.MiraiApiException;

public class MiraiSession {

    public String sessionKey;
    public long bindBot;

    public MiraiSession(String session) {
        this.sessionKey = session;
    }

    public void bindBotId(long botId) throws BotOfflineException, MiraiApiException {
        if (!MiraiBotManager.isBotLogin(botId)) {
            throw new BotOfflineException(botId);
        }
        this.bindBot = botId;
        int code = NetworkUtils.bindSession(this).getErrorCode();
        if (code != 0) {
            throw new MiraiApiException(code);
        }
    }

    public void releaseSession() throws BotNotFoundException, MiraiApiException {
        MiraiApiResponse response = NetworkUtils.releaseSession(this);
        if (response.getErrorCode() == 2) {
            throw new BotNotFoundException(sessionKey, bindBot);
        }
        else if (response.getErrorCode() != 0) {
            throw new MiraiApiException(response.getErrorCode());
        }
    }
}
