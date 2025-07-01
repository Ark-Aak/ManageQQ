package lwgame.manageqq.exception;

public class MiraiApiException extends Exception{

    private final int code;

    public MiraiApiException(int code) {
        super("Unknown Error:" + code);
        this.code = code;
    }

    public int getErrorCode() {
        return code;
    }
}
