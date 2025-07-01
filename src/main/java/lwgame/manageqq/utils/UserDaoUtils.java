package lwgame.manageqq.utils;

import lwgame.manageqq.database.MongoDBUtils;
import lwgame.manageqq.mirai.MiraiBotManager;

import java.util.ArrayList;

import static lwgame.manageqq.ManageQQ.session;

public class UserDaoUtils {
    public static void clear() {
        MongoDBUtils.dropCollection("user");
    }

    public static void rebuild(long groupId) {
        ArrayList<Long> memberIds = MiraiBotManager.getMemberList(session, groupId);
        for (long memberId : memberIds) {
            PlayerUtils.addUser(memberId);
        }
    }
}
