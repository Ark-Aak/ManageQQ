package lwgame.manageqq.utils;

import org.bukkit.ChatColor;

import java.nio.charset.StandardCharsets;
import java.util.Random;

public class StringUtils {

    public static String getRandomString(long length) {
        String str="abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        Random random=new Random();
        StringBuilder sb=new StringBuilder();
        for (int i=0;i<length;i++) {
            int number=random.nextInt(62);
            sb.append(str.charAt(number));
        }
        return sb.toString();
    }

    public static String coloredString(String res) {
        return ChatColor.translateAlternateColorCodes('&', res);
    }

    public static String replacePlaceholders(String str, String placeholder, String replacement) {
        while(str.contains(placeholder)) {
            str = str.replace(placeholder, replacement);
        }
        return str;
    }

    public static String truncateFromStart(String input, int maxBytes) {
        if (input == null || input.isEmpty()) {
            return input;
        }
        byte[] bytes = input.getBytes(StandardCharsets.UTF_8);
        if (bytes.length <= maxBytes) {
            return input;
        }
        int maxAllowedBytes = maxBytes - 3;
        if (maxAllowedBytes <= 0) {
            return "...";
        }
        int truncateEndIndex = findTruncateIndex(bytes, maxAllowedBytes);
        String truncatedStr = new String(
                bytes, bytes.length - truncateEndIndex, truncateEndIndex,
                StandardCharsets.UTF_8
        );
        return "..." + truncatedStr;
    }

    private static int findTruncateIndex(byte[] bytes, int maxAllowedBytes) {
        int endIndex = Math.min(maxAllowedBytes, bytes.length);
        while (endIndex > 0 && (bytes[bytes.length - endIndex] & 0xC0) == 0x80) {
            endIndex--;
        }
        return endIndex;
    }
}
