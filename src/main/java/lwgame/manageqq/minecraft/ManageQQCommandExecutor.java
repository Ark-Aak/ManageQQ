package lwgame.manageqq.minecraft;

import lwgame.manageqq.config.AppConfig;
import lwgame.manageqq.config.MessageConfig;
import lwgame.manageqq.listener.PlayerJoinListener;
import lwgame.manageqq.SystemLogger;
import lwgame.manageqq.mirai.MiraiBotManager;
import lwgame.manageqq.utils.BindingUtils;
import lwgame.manageqq.utils.StringUtils;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabExecutor;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ManageQQCommandExecutor implements TabExecutor {

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        switch (args.length) {
            case 1:
                if (args[0].equals("reload")) {
                    SystemLogger.info("重载配置...");
                    AppConfig.reloadConfig();
                    SystemLogger.info("重载 MiraiBot 模块...");
                    MiraiBotManager.init(true);
                    SystemLogger.info("重载完成！");
                    return true;
                }
                break;
            case 2:
                if (args[0].equals("bind")) {
                    if (!(sender instanceof Player)) {
                        sender.sendMessage(ChatColor.GOLD + "控制台无法使用此命令！");
                        return true;
                    }
                    if (BindingUtils.checkToken(sender.getName(), args[1])) {
                        BindingUtils.addBind(sender.getName());
                        sender.sendMessage(StringUtils.coloredString(MessageConfig.getBindSuccessfully()));
                        if (PlayerJoinListener.mp.containsKey(sender.getName())) {
                            PlayerJoinListener.mp.get(sender.getName()).cancel();
                            PlayerJoinListener.mp.remove(sender.getName());
                        }
                        return true;
                    }
                    else{
                        sender.sendMessage(StringUtils.coloredString(MessageConfig.getBindFailed()));
                        return true;
                    }
                }
        }
        sender.sendMessage(ChatColor.RED + "貌似输入的命令有点小问题QAQ...");
        return true;
    }

    @Override
    public @Nullable List<String> onTabComplete(@NotNull CommandSender sender, @NotNull Command command, @NotNull String alias, @NotNull String[] args) {
        List<String> commandList = new ArrayList<>();
        commandList.add("reload");
        commandList.add("bind");
        if (!(sender instanceof Player)) {
            // 控制台注册个鬼
            return null;
        }
        if (args.length > 2) {
            return null;
        }
        if (args.length == 0) {
            return commandList;
        }
        List<String> res = new ArrayList<>();
        if (args.length == 1) {
            if (args[0].equals("")) return commandList;
            for (String cmd : commandList) {
                if (cmd.startsWith(args[0])) {
                    res.add(cmd);
                }
            }
            return res;
        }
        if (args[0].equals("bind")) {
            return Collections.singletonList("<输入bindToken>");
        }
        return null;
    }
}
