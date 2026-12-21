/*    */ package ru.landsproject.api.database.credentials.local;
/*    */ 
/*    */ import org.bukkit.plugin.Plugin;
/*    */ import org.jetbrains.annotations.NotNull;
/*    */ import ru.landsproject.api.database.DatabaseType;
/*    */ import ru.landsproject.api.exception.DriverLoadException;
/*    */ import ru.landsproject.api.exception.DriverNotFoundException;
/*    */ 
/*    */ public class H2DatabaseCredentials
/*    */   extends AbstractLocalDatabaseCredentials
/*    */ {
/*    */   public static final String DRIVER_DOWNLOAD_URL = "https://repo1.maven.org/maven2/com/h2database/h2/2.1.210/h2-2.1.210.jar";
/*    */   public static final String DRIVER_FILE_CHECKSUM = "af4adae008b4f91819f078c55dbef025";
/*    */   public static final String DRIVER_OUTPUT_FILE = "h2.jar";
/*    */   public static final String DRIVER_CLASS = "org.h2.Driver";
/*    */   public static final String URL_PATTERN = "jdbc:h2:%s%s";
/*    */   
/*    */   public H2DatabaseCredentials(@NotNull Plugin plugin) {
/* 19 */     super(plugin, DatabaseType.H2);
/*    */   }
/*    */   
/*    */   @NotNull
/*    */   public String getConnectionUrl() {
/* 24 */     if (String.format("jdbc:h2:%s%s", new Object[] { getFilePath(), formatParameters() }) == null) $$$reportNull$$$0(1);  return String.format("jdbc:h2:%s%s", new Object[] { getFilePath(), formatParameters() });
/*    */   }
/*    */ 
/*    */   
/*    */   public void loadDriver(@NotNull Plugin plugin) throws DriverNotFoundException, DriverLoadException {
/* 29 */     if (plugin == null) $$$reportNull$$$0(2);  checkDriver(plugin, true);
/*    */   }
/*    */   
/*    */   @NotNull
/*    */   public DatabaseType getDatabaseType() {
/* 34 */     if (DatabaseType.H2 == null) $$$reportNull$$$0(3);  return DatabaseType.H2;
/*    */   }
/*    */   
/*    */   @NotNull
/*    */   protected String getDriverDownloadURL() {
/* 39 */     return "https://repo1.maven.org/maven2/com/h2database/h2/2.1.210/h2-2.1.210.jar";
/*    */   }
/*    */   
/*    */   @NotNull
/*    */   protected String getDriverFileChecksum() {
/* 44 */     return "af4adae008b4f91819f078c55dbef025";
/*    */   }
/*    */   
/*    */   @NotNull
/*    */   protected String getDriverOutputFile() {
/* 49 */     return "h2.jar";
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected void checkDriver(@NotNull Plugin plugin, boolean tryDownloadDriver) throws DriverNotFoundException, DriverLoadException {
/* 55 */     if (plugin == null) $$$reportNull$$$0(4);  try { checkDriver(plugin, "org.h2.Driver");
/* 56 */       if (tryDownloadDriver) {
/* 57 */         plugin.getLogger().info("H2 JDBC Driver is already loaded in the JVM Runtime.");
/*    */       } }
/* 59 */     catch (DriverNotFoundException ex)
/* 60 */     { if (tryDownloadDriver) {
/* 61 */         tryDownloadDriver(plugin);
/*    */       } else {
/* 63 */         throw ex;
/*    */       }  }
/*    */   
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/database/credentials/local/H2DatabaseCredentials.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */