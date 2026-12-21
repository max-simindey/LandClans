/*    */ package ru.landsproject.clan.database.model;
/*    */ 
/*    */ import com.j256.ormlite.dao.Dao;
/*    */ import com.j256.ormlite.dao.DaoManager;
/*    */ import com.j256.ormlite.table.TableUtils;
/*    */ import java.io.File;
/*    */ import java.sql.SQLException;
/*    */ import ru.landsproject.clan.database.BaseContainer;
/*    */ import ru.landsproject.clan.database.DatabaseLibrary;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class Database
/*    */ {
/*    */   private BaseContainer connectionSource;
/*    */   private DatabaseLibrary databaseLibrary;
/*    */   private String database;
/*    */   
/*    */   public Database(DatabaseLibrary databaseLibrary, String database) {
/* 21 */     this.databaseLibrary = databaseLibrary;
/* 22 */     this.database = database;
/*    */   }
/*    */   
/*    */   public void createTable(Class<?> clazz) {
/*    */     try {
/* 27 */       TableUtils.createTableIfNotExists(this.connectionSource.getConnectionSource(), clazz);
/* 28 */     } catch (SQLException e) {
/* 29 */       throw new RuntimeException(e);
/*    */     } 
/*    */   }
/*    */   public Dao<?, ?> createDao(Class<?> clazz) {
/*    */     try {
/* 34 */       return DaoManager.createDao(this.connectionSource.getConnectionSource(), clazz);
/* 35 */     } catch (SQLException e) {
/* 36 */       throw new RuntimeException(e);
/*    */     } 
/*    */   }
/*    */   public void reload(Dao<?, ?> dao) {
/* 40 */     DatabaseManager.migrateDb(dao, this.databaseLibrary, this.database);
/*    */   }
/*    */   public void connect(File folder, String address, String user, String password, String database) {
/*    */     try {
/* 44 */       this.connectionSource = this.databaseLibrary.connectToORM(folder
/* 45 */           .toPath().toAbsolutePath(), address, database, user, password);
/*    */ 
/*    */ 
/*    */ 
/*    */     
/*    */     }
/* 51 */     catch (ReflectiveOperationException|java.io.IOException|SQLException|java.net.URISyntaxException e) {
/* 52 */       throw new RuntimeException(e);
/*    */     } 
/*    */   }
/*    */   public void close() {
/*    */     try {
/* 57 */       this.connectionSource.getConnection().close();
/* 58 */       this.connectionSource.getConnectionSource().close();
/* 59 */     } catch (Exception e) {
/* 60 */       throw new RuntimeException(e);
/*    */     } 
/*    */   }
/*    */   
/*    */   public BaseContainer getConnectionSource() {
/* 65 */     return this.connectionSource;
/*    */   }
/*    */   
/*    */   public DatabaseLibrary getDatabaseLibrary() {
/* 69 */     return this.databaseLibrary;
/*    */   }
/*    */   
/*    */   public String getDatabase() {
/* 73 */     return this.database;
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/clan/database/model/Database.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */