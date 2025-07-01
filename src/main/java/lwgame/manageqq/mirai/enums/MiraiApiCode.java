package lwgame.manageqq.mirai.enums;

public enum MiraiApiCode {
    OK(0),
    INVALID_VERIFY_KEY(1),
    BOT_DOES_NOT_EXIST(2),
    INVALID_SESSION(3),
    UNAUTHENTICATED_SESSION(4),
    OBJECT_DOES_NOT_EXIST(5),
    FILE_DOES_NOT_EXIST(6),
    PERMISSION_DENIED(10),
    BOT_MUTED(20),
    MESSAGE_TOO_LONG(30),
    BAD_REQUEST(400);

    private final int code;

    MiraiApiCode(int code) {
        this.code = code;
    }

    public int getCode() {
        return code;
    }

    public static MiraiApiCode fromCode(int code) {
        for (MiraiApiCode miraiApiCode : values()) {
            if (miraiApiCode.code == code) {
                return miraiApiCode;
            }
        }
        throw new IllegalArgumentException("Unknown MiraiApiCode: " + code);
    }
}