/*     */ package ru.landsproject.api.database;
/*     */ 
/*     */ import com.j256.ormlite.dao.Dao;
/*     */ import com.j256.ormlite.dao.DaoManager;
/*     */ import com.j256.ormlite.support.ConnectionSource;
/*     */ import com.j256.ormlite.table.TableUtils;
/*     */ import java.sql.SQLException;
/*     */ import java.util.List;
/*     */ import java.util.concurrent.CompletableFuture;
/*     */ import java.util.concurrent.ExecutorService;
/*     */ import java.util.concurrent.Executors;
/*     */ import java.util.function.Function;
/*     */ import java.util.logging.Logger;
/*     */ import org.bukkit.plugin.Plugin;
/*     */ import org.jetbrains.annotations.NotNull;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import ru.landsproject.api.configuration.Configuration;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class DatabaseManager
/*     */ {
/*     */   private final Logger logger;
/*     */   private final Configuration config;
/*     */   private final Database database;
/*     */   private final ConnectionSource connectionSource;
/*     */   private final ExecutorService asyncExecutorService;
/*     */   
/*     */   public DatabaseManager(@NotNull Plugin plugin, @NotNull Configuration config, @NotNull Database database) throws SQLException {
/*  32 */     this.logger = plugin.getLogger();
/*  33 */     this.config = config;
/*  34 */     this.database = database;
/*     */     
/*  36 */     this.connectionSource = database.establishConnection();
/*  37 */     this.asyncExecutorService = Executors.newCachedThreadPool();
/*     */   }
/*     */   
/*     */   public Dao<?, ?> createDao(Class<?> clazz) throws SQLException {
/*  41 */     return DaoManager.createDao(this.connectionSource, clazz);
/*     */   }
/*     */   public void createTable(Class<?> clazz) {
/*     */     try {
/*  45 */       TableUtils.createTableIfNotExists(this.connectionSource, clazz);
/*  46 */     } catch (SQLException e) {
/*  47 */       throw new RuntimeException(e);
/*     */     } 
/*     */   }
/*     */   public void shutdown() {
/*  51 */     if (this.asyncExecutorService != null) {
/*  52 */       this.asyncExecutorService.shutdown();
/*     */     }
/*  54 */     if (this.connectionSource != null)
/*  55 */       this.connectionSource.closeQuietly(); 
/*     */   }
/*     */   @NotNull
/*     */   public DatabaseType getDatabaseType() {
/*  59 */     if (this.database.getDatabaseType() == null) $$$reportNull$$$0(3);  return this.database.getDatabaseType();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NotNull
/*     */   public <T, ID> CompletableFuture<Integer> transferDataFrom(@NotNull DatabaseManager sourceStorage, @NotNull Function<DatabaseManager, Dao<T, ID>> daoExtractor) {
/*  67 */     if (sourceStorage == null) $$$reportNull$$$0(4);  if (daoExtractor == null) $$$reportNull$$$0(5);  if (supplyAsync(() -> { Dao<T, ID> sourceDao = daoExtractor.apply(sourceStorage); Dao<T, ID> destinationDao = daoExtractor.apply(this); List<T> entries = sourceDao.queryForAll(); for (T entry : entries) destinationDao.createIfNotExists(entry);  return Integer.valueOf(entries.size()); }) == null) $$$reportNull$$$0(6);  return (CompletableFuture)supplyAsync(() -> {
/*     */           Dao<T, ID> sourceDao = daoExtractor.apply(sourceStorage);
/*     */           Dao<T, ID> destinationDao = daoExtractor.apply(this);
/*     */           List<T> entries = sourceDao.queryForAll();
/*     */           for (T entry : entries) {
/*     */             destinationDao.createIfNotExists(entry);
/*     */           }
/*     */           return Integer.valueOf(entries.size());
/*     */         });
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @NotNull
/*     */   public CompletableFuture<Void> runAsync(@NotNull ThrowableRunnable task) {
/*  82 */     if (task == null) $$$reportNull$$$0(7);  if (CompletableFuture.runAsync(() -> {
/*     */           
/*     */           try { task.run(); }
/*  85 */           catch (SQLException ex) { handleThrowable(ex); }  }this.asyncExecutorService) == null) $$$reportNull$$$0(8);  return CompletableFuture.runAsync(() -> { try { task.run(); } catch (SQLException ex)
/*     */           { handleThrowable(ex); }
/*     */         
/*     */         }this.asyncExecutorService);
/*     */   }
/*     */   @NotNull
/*     */   public <T> CompletableFuture<T> supplyAsync(@NotNull ThrowableSupplier<T> task) {
/*  92 */     if (task == null) $$$reportNull$$$0(9);  if (CompletableFuture.supplyAsync(() -> {
/*     */           
/*     */           try { return task.supply(); }
/*  95 */           catch (SQLException ex) { handleThrowable(ex); return null; }  }this.asyncExecutorService) == null) $$$reportNull$$$0(10);  return (CompletableFuture)CompletableFuture.supplyAsync(() -> { try { return task.supply(); } catch (SQLException ex)
/*     */           { handleThrowable(ex);
/*     */             return null; }
/*     */         
/*     */         }this.asyncExecutorService);
/*     */   }
/*     */   
/*     */   public void handleThrowable(@NotNull Throwable throwable) {
/* 103 */     if (throwable == null) $$$reportNull$$$0(11);  this.logger.severe("An error has occurred when this plugin tried to handle an SQL statement!");
/* 104 */     Throwable cause = throwable;
/* 105 */     while (cause != null) {
/* 106 */       this.logger.severe(cause.toString());
/* 107 */       cause = cause.getCause();
/*     */     } 
/*     */   }
/*     */   
/*     */   public Database getDatabase() {
/* 112 */     return this.database;
/*     */   }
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


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/database/DatabaseManager.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */