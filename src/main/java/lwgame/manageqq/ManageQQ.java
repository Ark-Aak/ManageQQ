package lwgame.manageqq;

import lwgame.manageqq.config.DatabaseConfig;
import lwgame.manageqq.config.MiraiBotConfig;
import lwgame.manageqq.database.MongoDBUtils;
import lwgame.manageqq.exception.MiraiApiException;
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
    public static BukkitTask getter;
    public static ConcurrentHashMap<Long, Long> SimTot = new ConcurrentHashMap<>();
    public static ConcurrentHashMap<Long, String> lastMsg = new ConcurrentHashMap<>();
    public static ConcurrentHashMap<Long, Long> lastTime = new ConcurrentHashMap<>();
    public static OfflinePlayer SYSTEM;

    @Override
    public void onEnable() {
        instance=this;
        log=getLogger();
        //Bukkit.getPluginManager().registerEvents(this, this);
        File f=new File("config.yml");
        if (!f.exists()) {
            saveDefaultConfig();
        }
        MiraiBotManager.init(false);
        log.info("注册监听器" + ChatColor.GREEN + " PlayerJoinListener...");
        Bukkit.getPluginManager().registerEvents(new PlayerJoinListener(), this);
        log.info("注册命令...");
        Objects.requireNonNull(Bukkit.getPluginCommand("mqq")).setExecutor(new ManageQQCommandExecutor());
        log.info("启动线程...");
        getter = new MessageFetchTask().runTaskTimerAsynchronously(this, MiraiBotConfig.getQueryDelay(), MiraiBotConfig.getQueryPeriod());
        if (DatabaseConfig.getEnabled()) {
            log.info("初始化 MongoDB...");
            MongoDBUtils.Initialization(DatabaseConfig.getUrl(), DatabaseConfig.getDb());
            MongoDBUtils.createCollection("bind");
            MongoDBUtils.createCollection("cave");
            MongoDBUtils.createCollection("user");
        }
        SYSTEM = Bukkit.getOfflinePlayer("SYSTEM");;
        log.info("插件已启动！感谢您的使用");
        log.info("===============================");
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
