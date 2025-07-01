package lwgame.manageqq.config;

import lwgame.manageqq.ManageQQ;
import lwgame.manageqq.utils.StringUtils;

public class MessageConfig {

    public static String getHelp() {
        return ManageQQ.instance.getConfig().getString("messages.help");
    }

    public static String getNoPermission() {
        return ManageQQ.instance.getConfig().getString("messages.no_permission");
    }

    public static String getNoCommand() {
        return ManageQQ.instance.getConfig().getString("messages.no_command");
    }

    public static String getBotNoPermission() {
        return ManageQQ.instance.getConfig().getString("messages.bot_no_permission");
    }

    public static String getNotANumber() {
        return ManageQQ.instance.getConfig().getString("messages.not_a_number");
    }

    public static String getInDeveloping() {
        return ManageQQ.instance.getConfig().getString("messages.in_developing");
    }

    public static String getRecall() {
        return ManageQQ.instance.getConfig().getString("messages.recall");
    }

    public static String getOK() {
        return ManageQQ.instance.getConfig().getString("messages.ok");
    }

    public static String getDisabled() {
        return ManageQQ.instance.getConfig().getString("messages.disabled");
    }

    public static String getBindFailed() {
        return ManageQQ.instance.getConfig().getString("messages.bind_failed");
    }

    public static String getBindSuccessfully() {
        return ManageQQ.instance.getConfig().getString("messages.bind_successfully");
    }

    public static String getRequested() {
        return ManageQQ.instance.getConfig().getString("messages.requested");
    }

    public static String getHasBinding() {
        return ManageQQ.instance.getConfig().getString("messages.has_binding");
    }

    public static String getBalance() {
        return ManageQQ.instance.getConfig().getString("messages.balance");
    }

    public static String getFailed() {
        return ManageQQ.instance.getConfig().getString("messages.failed");
    }

    public static String getSignInSucceed() {
        return ManageQQ.instance.getConfig().getString("messages.sign_in_succeed");
    }

    public static String getSignInFailed() {
        return ManageQQ.instance.getConfig().getString("messages.sign_in_failed");
    }

    public static String getHasNoMoney() {
        return ManageQQ.instance.getConfig().getString("messages.has_no_money");
    }

    public static String getHasNoBinding() {
        return ManageQQ.instance.getConfig().getString("messages.has_no_binding");
    }

    public static String getNoBinding() {
        return ManageQQ.instance.getConfig().getString("messages.no_binding");
    }

    public static String getQueryBinding() {
        return ManageQQ.instance.getConfig().getString("messages.query_binding");
    }

    public static String getBindNotice() {
        return StringUtils.coloredString(ManageQQ.instance.getConfig().getString("messages.bind_notice"));
    }

    public static String getInvitationCode() {
        return StringUtils.coloredString(ManageQQ.instance.getConfig().getString("messages.invitation_code"));
    }

    public static String getInvitationInfo() {
        return StringUtils.coloredString(ManageQQ.instance.getConfig().getString("messages.invitation_info"));
    }

    public static String getInvitationAccept() {
        return StringUtils.coloredString(ManageQQ.instance.getConfig().getString("messages.invitation_accept"));
    }

    public static String getRewardDetail() {
        return StringUtils.coloredString(ManageQQ.instance.getConfig().getString("messages.reward_detail"));
    }

    public static String getIncorrectParam() {
        return ManageQQ.instance.getConfig().getString("messages.incorrect_param");
    }
}
