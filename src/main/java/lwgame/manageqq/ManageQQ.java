package lwgame.manageqq;

import lwgame.manageqq.config.DatabaseConfig;
import lwgame.manageqq.config.MiraiBotConfig;
import lwgame.manageqq.database.MongoDBUtils;
import lwgame.manageqq.exception.MiraiApiException;
import lwgame.manageqq.listener.ModMessageListener;
import lwgame.manageqq.listener.PlayerInteractListener;
import lwgame.manageqq.mirai.MiraiBotManager;
import lwgame.manageqq.mirai.MiraiSession;
import lwgame.manageqq.runnable.MessageFetchTask;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.OfflinePlayer;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.File;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Logger;

import lwgame.manageqq.minecraft.ManageQQCommandExecutor;
import lwgame.manageqq.listener.PlayerJoinListener;
import lwgame.manageqq.exception.BotNotFoundException;
import org.bukkit.scheduler.BukkitTask;

public final class ManageQQ extends JavaPlugin{

    public static Logger log;
    public static JavaPlugin instance;
    public static MiraiSession session;
    public static BukkitTask fetch_thread;

    @Override
    public void onEnable() {
        instance = this;
        log = getLogger();
        GlobalDataManager.Plugin.dataFolder = getDataFolder();
        File f = new File("config.yml");
        if (!f.exists()) {
            saveDefaultConfig();
        }
        MiraiBotManager.init(false);
        log.info("注册监听器" + ChatColor.GREEN + " PlayerJoinListener...");
        Bukkit.getPluginManager().registerEvents(new PlayerJoinListener(), this);
        log.info("注册监听器" + ChatColor.GREEN + " PlayerInteractListener...");
        Bukkit.getPluginManager().registerEvents(new PlayerInteractListener(), this);
        log.info("注册插件消息隧道...");
        getServer().getMessenger().registerIncomingPluginChannel(this, "lw_anticheat:modlist", new ModMessageListener());
        getServer().getMessenger().registerIncomingPluginChannel(this, "lw_anticheat:screenshot", new ModMessageListener());
        getServer().getMessenger().registerOutgoingPluginChannel(this, "lw_anticheat:screenshot");
        log.info("注册命令...");
        Objects.requireNonNull(Bukkit.getPluginCommand("mqq")).setExecutor(new ManageQQCommandExecutor());
        log.info("启动线程...");
        fetch_thread = new MessageFetchTask().runTaskTimerAsynchronously(this, MiraiBotConfig.getQueryDelay(), MiraiBotConfig.getQueryPeriod());
        if (DatabaseConfig.getEnabled()) {
            log.info("初始化 MongoDB...");
            MongoDBUtils.Initialization(DatabaseConfig.getUrl(), DatabaseConfig.getDb());
            MongoDBUtils.createCollection("bind");
            MongoDBUtils.createCollection("cave");
            MongoDBUtils.createCollection("user");
        }
        log.info("插件已启动！感谢您的使用");
    }

    @Override
    public void onDisable() {
        log.info("正在停止线程...");
        Bukkit.getScheduler().cancelTasks(this);
        log.info("释放 sessionKey...");
        try {
            session.releaseSession();
        } catch (BotNotFoundException e) {
            log.info("session 已经被自动销毁...跳过");
        } catch (MiraiApiException e) {
            e.printStackTrace();
        }
        log.info("插件已禁用！感谢您的使用！");
    }
}
