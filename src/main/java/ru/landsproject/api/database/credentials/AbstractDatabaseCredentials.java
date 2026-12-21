/*     */ package ru.landsproject.api.database.credentials;
/*     */ import java.io.File;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.io.UnsupportedEncodingException;
/*     */ import java.lang.reflect.Constructor;
/*     */ import java.net.URL;
/*     */ import java.net.URLEncoder;
/*     */ import java.nio.file.CopyOption;
/*     */ import java.nio.file.Files;
/*     */ import java.nio.file.StandardCopyOption;
/*     */ import java.util.List;
/*     */ import java.util.stream.Collectors;
/*     */ import org.bukkit.plugin.Plugin;
/*     */ import org.jetbrains.annotations.NotNull;
/*     */ import ru.landsproject.api.database.DatabaseType;
/*     */ import ru.landsproject.api.exception.DriverLoadException;
/*     */ import ru.landsproject.api.exception.DriverNotFoundException;
/*     */ import ru.landsproject.api.util.crypto.MD5Checksum;
/*     */ import ru.landsproject.api.util.dependency.DependencyLoader;
/*     */ import ru.landsproject.api.util.dependency.PluginDependencyLoader;
/*     */ 
/*     */ public abstract class AbstractDatabaseCredentials implements DatabaseCredentials {
/*     */   @NotNull
/*     */   protected final DatabaseType databaseType;
/*     */   @CredentialField(value = "params", optional = true)
/*     */   protected List<String> parameters;
/*     */   
/*     */   @NotNull
/*     */   public DatabaseType getDatabaseType() {
/*  31 */     if (this.databaseType == null) $$$reportNull$$$0(9);  return this.databaseType;
/*     */   }
/*     */   public AbstractDatabaseCredentials(@NotNull DatabaseType databaseType) {
/*  34 */     this.databaseType = databaseType;
/*     */   }
/*     */   
/*     */   public List<String> getParameters() {
/*  38 */     return this.parameters;
/*     */   }
/*     */   protected String formatParameters() {
/*  41 */     if (this.parameters == null || this.parameters.isEmpty()) {
/*  42 */       return "";
/*     */     }
/*     */ 
/*     */     
/*  46 */     String joined = this.parameters.stream().map(this::urlEncode).collect(Collectors.joining("&"));
/*     */     
/*  48 */     return "?" + joined;
/*     */   }
/*     */   @NotNull
/*     */   protected String getDriverDownloadURL() {
/*  52 */     throw new UnsupportedOperationException("Not implemented by this credentials implementation!");
/*     */   }
/*     */   @NotNull
/*     */   protected String getDriverFileChecksum() {
/*  56 */     throw new UnsupportedOperationException("Not implemented by this credentials implementation!");
/*     */   }
/*     */   @NotNull
/*     */   protected String getDriverOutputFile() {
/*  60 */     throw new UnsupportedOperationException("Not implemented by this credentials implementation!");
/*     */   }
/*     */   
/*     */   protected void checkDriver(@NotNull Plugin plugin, boolean tryDownloadDriver) throws DriverNotFoundException, DriverLoadException {
/*  64 */     if (plugin == null) $$$reportNull$$$0(1);  throw new UnsupportedOperationException("Not implemented by this credentials implementation!");
/*     */   }
/*     */ 
/*     */   
/*     */   protected void checkDriver(@NotNull Plugin plugin, @NotNull String driverClass) throws DriverNotFoundException {
/*  69 */     if (plugin == null) $$$reportNull$$$0(2);  if (driverClass == null) $$$reportNull$$$0(3);  try { Constructor<?> constructor = Class.forName(driverClass).getConstructor(new Class[0]);
/*  70 */       constructor.newInstance(new Object[0]); }
/*  71 */     catch (Exception ex)
/*  72 */     { throw new DriverNotFoundException(ex, this.databaseType); }
/*     */   
/*     */   }
/*     */   protected void tryDownloadDriver(@NotNull Plugin plugin) throws DriverNotFoundException, DriverLoadException {
/*     */     boolean loaded;
/*  77 */     if (plugin == null) $$$reportNull$$$0(4);  DependencyLoader dependencyLoader = PluginDependencyLoader.forPlugin(plugin);
/*     */ 
/*     */     
/*     */     try {
/*  81 */       File driverFile = downloadDriver(plugin);
/*  82 */       loaded = dependencyLoader.load(driverFile);
/*     */       
/*  84 */       if (loaded) {
/*  85 */         checkDriver(plugin, false);
/*  86 */         plugin.getLogger().info(this.databaseType.getName() + " JDBC Driver has been loaded into the JVM Runtime.");
/*     */       } 
/*  88 */     } catch (DriverNotFoundException|DriverLoadException ex) {
/*  89 */       throw ex;
/*  90 */     } catch (IOException ex) {
/*  91 */       throw new DriverLoadException(ex, this.databaseType);
/*  92 */     } catch (Exception ex) {
/*  93 */       throw new DriverNotFoundException(ex, this.databaseType);
/*     */     } 
/*     */     
/*  96 */     if (!loaded)
/*  97 */       throw new DriverLoadException("Couldn't download the " + this.databaseType.getName() + " JDBC Driver!", this.databaseType); 
/*     */   }
/*     */   @NotNull
/*     */   protected File downloadDriver(@NotNull Plugin plugin) throws IOException, DriverLoadException {
/* 101 */     if (plugin == null) $$$reportNull$$$0(5);  File driverFolder = new File(plugin.getDataFolder(), "driver");
/* 102 */     driverFolder.mkdirs();
/*     */     
/* 104 */     DatabaseType databaseType = getDatabaseType();
/* 105 */     String driverDownloadURL = getDriverDownloadURL();
/* 106 */     String driverOutputFile = getDriverOutputFile();
/*     */     
/* 108 */     File destination = new File(driverFolder, driverOutputFile);
/* 109 */     if (destination.exists()) {
/* 110 */       if (!verifyMD5Hashsum(destination)) {
/* 111 */         throw new DriverLoadException("Failed to verify MD5 checksum! Please, try again.", databaseType);
/*     */       }
/* 113 */       if (destination == null) $$$reportNull$$$0(6);  return destination;
/*     */     } 
/* 115 */     destination.delete();
/*     */ 
/*     */     
/* 118 */     InputStream externalResource = (new URL(driverDownloadURL)).openConnection().getInputStream();
/* 119 */     if (externalResource == null) {
/* 120 */       throw new DriverLoadException("External driver resource was not found!", databaseType);
/*     */     }
/* 122 */     plugin.getLogger().info("Downloading " + databaseType.getName() + " JDBC driver...");
/* 123 */     plugin.getLogger().info("URL: " + driverDownloadURL);
/*     */     
/* 125 */     Files.copy(externalResource, destination.toPath(), new CopyOption[] { StandardCopyOption.REPLACE_EXISTING });
/* 126 */     if (destination == null) $$$reportNull$$$0(7);  return destination;
/*     */   }
/*     */ 
/*     */   
/*     */   private boolean verifyMD5Hashsum(@NotNull File downloadedFile) {
/* 131 */     if (downloadedFile == null) $$$reportNull$$$0(8);  try { String checksum = MD5Checksum.getMD5Checksum(downloadedFile);
/* 132 */       return checksum.equalsIgnoreCase(getDriverFileChecksum()); }
/* 133 */     catch (Exception ignored)
/* 134 */     { return false; }
/*     */   
/*     */   }
/*     */ 
/*     */   
/*     */   private String urlEncode(String source) {
/*     */     try {
/* 141 */       return URLEncoder.encode(source, "UTF-8");
/* 142 */     } catch (UnsupportedEncodingException e) {
/* 143 */       throw new RuntimeException(e);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/database/credentials/AbstractDatabaseCredentials.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */