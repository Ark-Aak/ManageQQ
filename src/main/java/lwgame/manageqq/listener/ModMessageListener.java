package lwgame.manageqq.listener;

import lwgame.manageqq.GlobalDataManager;
import lwgame.manageqq.SystemLogger;
import lwgame.manageqq.config.AppConfig;
import lwgame.manageqq.network.channel.ModMessageUtils;
import lwgame.manageqq.utils.StringUtils;
import net.kyori.adventure.text.Component;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.plugin.messaging.PluginMessageListener;
import org.jetbrains.annotations.NotNull;

import java.io.File;
import java.io.FileOutputStream;
import java.nio.charset.StandardCharsets;
import java.util.*;

public class ModMessageListener implements PluginMessageListener {

    @Override
    public void onPluginMessageReceived(String channel, @NotNull Player player, byte[] message) {
        if (channel.equals("lw_anticheat:modlist")) {
            try {
                String data = new String(message, StandardCharsets.UTF_8);
                String[] tmp = data.split("@");
                String hash = tmp[0];
                String all = tmp[1];
                all = all.substring(2); // 鬼知道哪里来的两个神秘字符啊
                String[] parts = all.split("#");
                ModMessageUtils.updateHash(player.getUniqueId(), hash);
                ModMessageUtils.updateModList(player.getUniqueId(), all);
                SystemLogger.info("收到 " + player.getName() + " 发送的模组列表: ");
                final List<String> ignore_regex = AppConfig.getIgnoreRegex();
                final List<String> allowed_mods = AppConfig.getAllowedMods();
                boolean invalid_list = false;
                String first_disallowed_mod = "";
                for (String part : parts) {
                    StringBuilder builder = new StringBuilder();
                    String[] details = part.split("\\|");
                    boolean flag = true;
                    for (String regex: ignore_regex) {
                        if (details[0].matches(regex)) {
                            flag = false;
                            break;
                        }
                    }
                    if (!flag) continue;
                    if (!allowed_mods.contains(details[0])) {
                        if (!invalid_list) {
                            invalid_list = true;
                            first_disallowed_mod = details[0];
                        }
                        builder.append(ChatColor.RED);
                    }
                    builder.append("模组 ID: ").append(details[0])
                            .append(" | 模组名: ").append(details[1])
                            .append(" | 模组版本: ").append(details[2]);
                    SystemLogger.info(builder.toString());
                }
                if (invalid_list) {
                    SystemLogger.info("[Mod 检查] 玩家 " + player.getName() + " Mod 验证失败，第一个非法 Mod: " + first_disallowed_mod);
                    player.kick(Component.text("Mod 验证失败，不允许的 Mod: " + first_disallowed_mod));
                }
                else GlobalDataManager.Player.modListChecked.put(player.getUniqueId(), System.currentTimeMillis());
            } catch (Exception e) {
                SystemLogger.warn("非法的模组列表数据！正在踢出玩家 " + player.getName());
                player.kickPlayer(StringUtils.coloredString("&c非法的模组列表数据。请联系管理员！"));
            }
        } else if (channel.equals("lw_anticheat:screenshot")) {
            try {
                int offset = 0;
                while (message[offset] != 0) offset++;
                String hash = new String(Arrays.copyOfRange(message, 0, offset), StandardCharsets.UTF_8);
                offset++;
                int len = ((message[offset] & 0xFF) << 24) | ((message[offset + 1] & 0xFF) << 16) | ((message[offset + 2] & 0xFF) << 8) | (message[offset + 3] & 0xFF);
                offset += 4;
                byte[] img = Arrays.copyOfRange(message, offset, offset + len);
                File file = new File(GlobalDataManager.Plugin.dataFolder, "screenshots");
                if (!file.exists()) file.mkdirs();
                File imgFile = new File(file, "screenshot_" + System.currentTimeMillis() + ".png");
                try (FileOutputStream fos = new FileOutputStream(imgFile)) {
                    fos.write(img);
                    SystemLogger.info("Saved screenshot: " + imgFile.getAbsolutePath());
                }
            } catch (Exception e) {
                SystemLogger.warn("Failed to save screenshot: " + e.getMessage());
            }
        }
    }
}
