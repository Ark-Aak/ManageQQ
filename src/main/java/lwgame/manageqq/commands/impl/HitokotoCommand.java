package lwgame.manageqq.commands.impl;

import lwgame.manageqq.commands.model.CommandContext;
import lwgame.manageqq.commands.model.CommandResult;
import lwgame.manageqq.network.http.HttpResponse;
import lwgame.manageqq.network.http.HttpUtils;

public class HitokotoCommand extends BaseCommand {

    @Override
    public CommandResult execute(CommandContext context) {
        HttpResponse response = HttpUtils.sendGet(
                "https://v1.hitokoto.cn",
                "c=a&c=b&c=c&c=e&c=l&max_length=999"
        );
        return CommandResult.success(response.response.getString("hitokoto"));
    }
}