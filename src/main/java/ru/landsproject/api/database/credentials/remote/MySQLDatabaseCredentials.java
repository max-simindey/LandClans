/*    */ package ru.landsproject.api.database.credentials.remote;
/*    */ 
/*    */ import org.bukkit.plugin.Plugin;
/*    */ import org.jetbrains.annotations.NotNull;
/*    */ import ru.landsproject.api.database.DatabaseType;
/*    */ import ru.landsproject.api.exception.DriverNotFoundException;
/*    */ 
/*    */ public class MySQLDatabaseCredentials
/*    */   extends AbstractRemoteDatabaseCredentials {
/*    */   public static final String LEGACY_DRIVER_CLASS = "com.mysql.jdbc.Driver";
/*    */   public static final String DRIVER_CLASS = "com.mysql.cj.jdbc.Driver";
/*    */   public static final String URL_PATTERN = "jdbc:mysql://%s:%d/%s%s";
/*    */   
/*    */   public MySQLDatabaseCredentials() {
/* 15 */     super(DatabaseType.MYSQL);
/*    */   }
/*    */   
/*    */   @NotNull
/*    */   public String getConnectionUrl() {
/* 20 */     if (String.format("jdbc:mysql://%s:%d/%s%s", new Object[] { this.hostname, Integer.valueOf(this.port), this.databaseName, formatParameters() }) == null) $$$reportNull$$$0(0);  return String.format("jdbc:mysql://%s:%d/%s%s", new Object[] { this.hostname, Integer.valueOf(this.port), this.databaseName, formatParameters() });
/*    */   }
/*    */   @NotNull
/*    */   public DatabaseType getDatabaseType() {
/* 24 */     if (DatabaseType.MYSQL == null) $$$reportNull$$$0(1);  return DatabaseType.MYSQL;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void loadDriver(@NotNull Plugin plugin) throws DriverNotFoundException {
/* 30 */     if (plugin == null) $$$reportNull$$$0(2);  try { checkDriver(plugin, "com.mysql.cj.jdbc.Driver"); }
/* 31 */     catch (DriverNotFoundException ignored)
/* 32 */     { checkDriver(plugin, "com.mysql.jdbc.Driver"); }
/*    */   
/*    */   }
/*    */ 
/*    */   
/*    */   public String getPassword() {
/* 38 */     return this.password;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getUsername() {
/* 43 */     return this.username;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getHostname() {
/* 48 */     return this.hostname;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getPort() {
/* 53 */     return this.port;
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/database/credentials/remote/MySQLDatabaseCredentials.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */