/*    */ package ru.landsproject.api.database.credentials;
/*    */ 
/*    */ import com.j256.ormlite.support.ConnectionSource;
/*    */ import java.sql.SQLException;
/*    */ import org.bukkit.plugin.Plugin;
/*    */ import org.jetbrains.annotations.NotNull;
/*    */ import ru.landsproject.api.configuration.ConfigurationSection;
/*    */ import ru.landsproject.api.database.DatabaseType;
/*    */ import ru.landsproject.api.exception.CredentialsParseException;
/*    */ import ru.landsproject.api.exception.DriverLoadException;
/*    */ import ru.landsproject.api.exception.DriverNotFoundException;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public interface DatabaseCredentials
/*    */ {
/*    */   @NotNull
/*    */   static DatabaseCredentials parse(@NotNull Plugin plugin, @NotNull ConfigurationSection config, @NotNull DatabaseType databaseType) throws CredentialsParseException {
/* 23 */     if (plugin == null) $$$reportNull$$$0(0);  if (config == null) $$$reportNull$$$0(1);  if (databaseType == null) $$$reportNull$$$0(2);  if (DatabaseCredentialsParser.parse(plugin, config, databaseType) == null) $$$reportNull$$$0(3);  return DatabaseCredentialsParser.parse(plugin, config, databaseType);
/*    */   }
/*    */ 
/*    */   
/*    */   @NotNull
/*    */   DatabaseType getDatabaseType();
/*    */ 
/*    */   
/*    */   @NotNull
/*    */   String getConnectionUrl();
/*    */   
/*    */   default boolean isAuthRequired() {
/* 35 */     return this instanceof AuthDatabaseCredentials;
/*    */   } @NotNull
/*    */   ConnectionSource getConnectionSource() throws SQLException; void loadDriver(@NotNull Plugin paramPlugin) throws DriverNotFoundException, DriverLoadException;
/*    */   default boolean isLocalDatabase() {
/* 39 */     return this instanceof ru.landsproject.api.database.credentials.local.LocalDatabaseCredentials;
/*    */   }
/*    */   
/*    */   default boolean isRemoteDatabase() {
/* 43 */     return this instanceof ru.landsproject.api.database.credentials.remote.RemoteDatabaseCredentials;
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/database/credentials/DatabaseCredentials.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */