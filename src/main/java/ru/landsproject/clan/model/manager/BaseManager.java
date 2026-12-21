/*     */ package ru.landsproject.clan.model.manager;
/*     */ 
/*     */ import com.j256.ormlite.dao.Dao;
/*     */ import java.sql.SQLException;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import java.util.concurrent.ExecutorService;
/*     */ import java.util.concurrent.Executors;
/*     */ import java.util.logging.Logger;
/*     */ import org.jetbrains.annotations.NotNull;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import ru.landsproject.api.configuration.Section;
/*     */ import ru.landsproject.api.database.DatabaseManager;
/*     */ import ru.landsproject.api.util.interfaces.Initable;
/*     */ import ru.landsproject.clan.LandsClans;
/*     */ import ru.landsproject.clan.database.DatabaseLibrary;
/*     */ import ru.landsproject.clan.database.model.Database;
/*     */ import ru.landsproject.clan.model.Clan;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class BaseManager
/*     */   implements Initable
/*     */ {
/*     */   private DatabaseLibrary databaseLibrary;
/*     */   private Database database;
/*     */   public Dao<Clan, String> clanDao;
/*  35 */   private final ExecutorService asyncExecutorService = Executors.newCachedThreadPool();
/*     */   
/*     */   private Section section;
/*     */   
/*     */   public void init() {
/*  40 */     this.section = new Section(LandsClans.getConfiguration(), "database");
/*  41 */     this.databaseLibrary = DatabaseLibrary.valueOf(this.section.getString("type"));
/*  42 */     start(this.databaseLibrary);
/*     */   }
    private void start(DatabaseLibrary databaseLibrary) {
        this.database = new Database(databaseLibrary, this.section.getString("database"));
        this.database.connect(
                LandsClans.getInstance().getDataFolder(),
                this.section.getString("address"),
                this.section.getString("user"),
                this.section.getString("password"),
                this.section.getString("database")
        );
        this.database.createTable(Clan.class);
        this.clanDao = this.database.createDao(Clan.class);
        this.database.reload(this.clanDao);
    }

    public void destruct() {
        if (this.asyncExecutorService != null) {
            this.asyncExecutorService.shutdown();
        }
        if (this.database != null) {
            this.database.close();
        }
    }

    public Database getDatabase() {
        return this.database;
    }

    public Dao<Clan, String> getClanDao() {
        return this.clanDao;
    }

    public ExecutorService getAsyncExecutorService() {
        return this.asyncExecutorService;
    }

    @NotNull
    public CompletableFuture<Void> runAsync(@NotNull DatabaseManager.ThrowableRunnable task) {
        if (task == null) {
            throw new NullPointerException("Argument cannot be null");
        }
        return CompletableFuture.runAsync(() -> {
            try {
                task.run();
            } catch (SQLException ex) {
                handleThrowable(ex);
            }
        }, this.asyncExecutorService);
    }

    @NotNull
    public <T> CompletableFuture<T> supplyAsync(@NotNull DatabaseManager.ThrowableSupplier<T> task) {
        if (task == null) {
            throw new NullPointerException("Argument cannot be null");
        }
        return CompletableFuture.supplyAsync(() -> {
            try {
                return task.supply();
            } catch (SQLException ex) {
                handleThrowable(ex);
                return null;
            }
        }, this.asyncExecutorService);
    }

    public void handleThrowable(@NotNull Throwable throwable) {
        if (throwable == null) {
            throw new NullPointerException("Argument cannot be null");
        }
        Logger logger = Logger.getLogger(getClass().getName());
        logger.severe("An error has occurred when this plugin tried to handle an SQL statement!");
        Throwable cause = throwable;
        while (cause != null) {
            logger.severe(cause.toString());
            cause = cause.getCause();
        }
    }
/*     */
/*     */   @FunctionalInterface
/*     */   public static interface ThrowableSupplier<T> {
/*     */     @Nullable
/*     */     T supply() throws SQLException;
/*     */   }
/*     */   
/*     */   @FunctionalInterface
/*     */   public static interface ThrowableRunnable {
/*     */     void run() throws SQLException;
/*     */   }
/*     */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/clan/model/manager/BaseManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */