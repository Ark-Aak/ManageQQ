package lwgame.manageqq.config;

import lwgame.manageqq.ManageQQ;

public class InviteConfig {

    public static long getCodeLength() {
        return ManageQQ.instance.getConfig().getLong("invitation.code_length");
    }
}
