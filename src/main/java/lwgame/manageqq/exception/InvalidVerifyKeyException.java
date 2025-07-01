package lwgame.manageqq.exception;

public class InvalidVerifyKeyException extends Exception{

    private final String verifyKey;

    public InvalidVerifyKeyException(String verifyKey) {
        super("The verify key is invalid");
        this.verifyKey = verifyKey;
    }

    public String getVerifyKey() {
        return verifyKey;
    }
}
