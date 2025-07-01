package lwgame.manageqq.mirai.enums;

public enum MiraiApiEndpoint {
    VERIFY("/verify"),
    BOT_LIST("/botList"),
    RELEASE("/release"),
    BIND("/bind"),
    COUNT_MESSAGE("/countMessage"),
    FETCH_MESSAGE("/fetchMessage"),
    SEND_GROUP_MESSAGE("/sendGroupMessage"),
    GET_MEMBER_INFO("/memberInfo"),
    MUTE_MEMBER("/mute"),
    UNMUTE_MEMBER("/unmute"),
    ANNO_LIST("/anno/list"),
    ANNO_PUBLISH("/anno/publish"),
    ANNO_DELETE("/anno/delete"),
    RECALL("/recall"),
    MEMBER_LIST("/memberList");

    private final String path;

    MiraiApiEndpoint(String path) {
        this.path = path;
    }

    public String getPath() {
        return path;
    }

    @Override
    public String toString() {
        return path;
    }
}