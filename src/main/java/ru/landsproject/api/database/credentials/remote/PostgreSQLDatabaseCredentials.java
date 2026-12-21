/*    */ package ru.landsproject.api.database.credentials.remote;
/*    */ 
/*    */ import org.bukkit.plugin.Plugin;
/*    */ import org.jetbrains.annotations.NotNull;
/*    */ import ru.landsproject.api.database.DatabaseType;
/*    */ import ru.landsproject.api.exception.DriverLoadException;
/*    */ import ru.landsproject.api.exception.DriverNotFoundException;
/*    */ 
/*    */ public final class PostgreSQLDatabaseCredentials
/*    */   extends AbstractRemoteDatabaseCredentials
/*    */ {
/*    */   public static final String DRIVER_DOWNLOAD_URL = "https://repo1.maven.org/maven2/org/postgresql/postgresql/42.3.3/postgresql-42.3.3.jar";
/*    */   public static final String DRIVER_FILE_CHECKSUM = "bef0b2e1c6edcd8647c24bed31e1a4ac";
/*    */   public static final String DRIVER_OUTPUT_FILE = "postgresql.jar";
/*    */   public static final String DRIVER_CLASS = "org.postgresql.Driver";
/*    */   public static final String URL_PATTERN = "jdbc:postgresql://%s:%d/%s%s";
/*    */   
/*    */   public PostgreSQLDatabaseCredentials() {
/* 19 */     super(DatabaseType.POSTGRESQL);
/*    */   }
/*    */   
/*    */   @NotNull
/*    */   public String getConnectionUrl() {
/* 24 */     if (String.format("jdbc:postgresql://%s:%d/%s%s", new Object[] { this.hostname, Integer.valueOf(this.port), this.databaseName, formatParameters() }) == null) $$$reportNull$$$0(0);  return String.format("jdbc:postgresql://%s:%d/%s%s", new Object[] { this.hostname, Integer.valueOf(this.port), this.databaseName, formatParameters() });
/*    */   }
/*    */ 
/*    */   
/*    */   public void loadDriver(@NotNull Plugin plugin) throws DriverNotFoundException, DriverLoadException {
/* 29 */     if (plugin == null) $$$reportNull$$$0(1);  checkDriver(plugin, true);
/*    */   }
/*    */   
/*    */   @NotNull
/*    */   protected String getDriverDownloadURL() {
/* 34 */     return "https://repo1.maven.org/maven2/org/postgresql/postgresql/42.3.3/postgresql-42.3.3.jar";
/*    */   }
/*    */   
/*    */   @NotNull
/*    */   protected String getDriverFileChecksum() {
/* 39 */     return "bef0b2e1c6edcd8647c24bed31e1a4ac";
/*    */   }
/*    */   
/*    */   @NotNull
/*    */   protected String getDriverOutputFile() {
/* 44 */     return "postgresql.jar";
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected void checkDriver(@NotNull Plugin plugin, boolean tryDownloadDriver) throws DriverNotFoundException, DriverLoadException {
/* 50 */     if (plugin == null) $$$reportNull$$$0(2);  try { checkDriver(plugin, "org.postgresql.Driver");
/* 51 */       if (tryDownloadDriver) {
/* 52 */         plugin.getLogger().info("PostgreSQL JDBC Driver is already loaded in the JVM Runtime.");
/*    */       } }
/* 54 */     catch (DriverNotFoundException ex)
/* 55 */     { if (tryDownloadDriver) {
/* 56 */         tryDownloadDriver(plugin);
/*    */       } else {
/* 58 */         throw ex;
/*    */       }  }
/*    */   
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public String getPassword() {
/* 66 */     return this.password;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getUsername() {
/* 71 */     return this.username;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getPort() {
/* 76 */     return this.port;
/*    */   }
/*    */   
/*    */   public String getHostname() {
/* 80 */     return this.hostname;
/*    */   }
/*    */   
/*    */   @NotNull
/*    */   public DatabaseType getDatabaseType() {
/* 85 */     if (DatabaseType.POSTGRESQL == null) $$$reportNull$$$0(3);  return DatabaseType.POSTGRESQL;
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/database/credentials/remote/PostgreSQLDatabaseCredentials.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */