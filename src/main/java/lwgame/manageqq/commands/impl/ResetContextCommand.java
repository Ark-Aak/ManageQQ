package lwgame.manageqq.commands.impl;

import lwgame.manageqq.ManageQQ;
import lwgame.manageqq.commands.AIChatHandler;
import lwgame.manageqq.commands.CommandHandler;
import lwgame.manageqq.commands.model.CommandContext;
import lwgame.manageqq.commands.model.CommandResult;
import lwgame.manageqq.config.MessageConfig;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;

public class ResetContextCommand extends BaseCommand {

    @Override
    public CommandResult execute(CommandContext context) {
        AIChatHandler.initContext();
        return CommandResult.success(MessageConfig.getOK());
    }
}