/*    */ package ru.landsproject.api.database.credentials.local;
/*    */ 
/*    */ import org.bukkit.plugin.Plugin;
/*    */ import org.jetbrains.annotations.NotNull;
/*    */ import ru.landsproject.api.database.DatabaseType;
/*    */ import ru.landsproject.api.exception.DriverNotFoundException;
/*    */ 
/*    */ public final class SQLiteDatabaseCredentials
/*    */   extends AbstractLocalDatabaseCredentials {
/*    */   public static final String DRIVER_CLASS = "org.sqlite.JDBC";
/*    */   public static final String URL_PATTERN = "jdbc:sqlite:%s%s";
/*    */   
/*    */   public SQLiteDatabaseCredentials(@NotNull Plugin plugin) {
/* 14 */     super(plugin, DatabaseType.SQLITE);
/*    */   }
/*    */   @NotNull
/*    */   public DatabaseType getDatabaseType() {
/* 18 */     if (DatabaseType.SQLITE == null) $$$reportNull$$$0(1);  return DatabaseType.SQLITE;
/*    */   }
/*    */   @NotNull
/*    */   public String getConnectionUrl() {
/* 22 */     if (String.format("jdbc:sqlite:%s%s", new Object[] { getFilePath(), formatParameters() }) == null) $$$reportNull$$$0(2);  return String.format("jdbc:sqlite:%s%s", new Object[] { getFilePath(), formatParameters() });
/*    */   }
/*    */   
/*    */   public void loadDriver(@NotNull Plugin plugin) throws DriverNotFoundException {
/* 26 */     if (plugin == null) $$$reportNull$$$0(3);  checkDriver(plugin, "org.sqlite.JDBC");
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/database/credentials/local/SQLiteDatabaseCredentials.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */