/*    */ package ru.landsproject.api.database;
/*    */ 
/*    */ import com.j256.ormlite.field.DataPersister;
/*    */ import com.j256.ormlite.field.DataPersisterManager;
/*    */ import com.j256.ormlite.support.ConnectionSource;
/*    */ import com.j256.ormlite.table.TableUtils;
/*    */ import java.sql.SQLException;
/*    */ import java.util.LinkedHashSet;
/*    */ import java.util.Set;
/*    */ import org.bukkit.plugin.Plugin;
/*    */ import org.jetbrains.annotations.NotNull;
/*    */ import ru.landsproject.api.configuration.Configuration;
/*    */ import ru.landsproject.api.configuration.ConfigurationSection;
/*    */ import ru.landsproject.api.database.credentials.DatabaseCredentials;
/*    */ import ru.landsproject.api.database.credentials.DatabaseCredentialsParser;
/*    */ import ru.landsproject.api.exception.CredentialsParseException;
/*    */ import ru.landsproject.api.exception.DriverLoadException;
/*    */ import ru.landsproject.api.exception.DriverNotFoundException;
/*    */ 
/*    */ public final class Database
/*    */ {
/*    */   private final DatabaseType databaseType;
/*    */   private final DatabaseCredentials databaseCredentials;
/*    */   
/*    */   public DatabaseCredentials getDatabaseCredentials() {
/* 26 */     return this.databaseCredentials;
/*    */   } private final ConnectionSource bootstrapConnection; private final Set<Class<?>> registeredTables;
/*    */   public Set<Class<?>> getRegisteredTables() {
/* 29 */     return this.registeredTables;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Database(@NotNull Plugin plugin, @NotNull Configuration config) throws CredentialsParseException, DriverNotFoundException, DriverLoadException, SQLException {
/* 37 */     this(plugin, config, parseDatabaseType(config));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Database(@NotNull Plugin plugin, @NotNull Configuration config, @NotNull DatabaseType databaseType) throws CredentialsParseException, DriverNotFoundException, DriverLoadException, SQLException {
/* 46 */     this.registeredTables = new LinkedHashSet<>();
/* 47 */     this.databaseType = databaseType;
/*    */     
/* 49 */     ConfigurationSection credentialsConfig = config.getConfigurationSection("database." + databaseType.getKey());
/* 50 */     this.databaseCredentials = DatabaseCredentialsParser.parse(plugin, credentialsConfig, databaseType);
/* 51 */     this.databaseCredentials.loadDriver(plugin);
/*    */     
/* 53 */     this.bootstrapConnection = establishConnection();
/*    */   }
/*    */   @NotNull
/*    */   private static DatabaseType parseDatabaseType(@NotNull Configuration config) throws IllegalArgumentException {
/* 57 */     if (config == null) $$$reportNull$$$0(5);  String rawType = config.getString("database.type", "");
/* 58 */     DatabaseType databaseType = DatabaseType.getByKey(rawType);
/*    */     
/* 60 */     if (databaseType.isUnknown()) {
/* 61 */       throw new IllegalArgumentException(String.format("Unknown database type '%s'!", new Object[] { rawType }));
/*    */     }
/* 63 */     if (databaseType == null) $$$reportNull$$$0(6);  return databaseType;
/*    */   }
/*    */   @NotNull
/*    */   public DatabaseType getDatabaseType() {
/* 67 */     if (this.databaseType == null) $$$reportNull$$$0(7);  return this.databaseType;
/*    */   }
/*    */   @NotNull
/*    */   public ConnectionSource getBootstrapConnection() {
/* 71 */     if (this.bootstrapConnection == null) {
/* 72 */       throw new IllegalStateException("The database instance wasn't initialized correctly!");
/*    */     }
/* 74 */     if (this.bootstrapConnection == null) $$$reportNull$$$0(8);  return this.bootstrapConnection;
/*    */   }
/*    */   @NotNull
/*    */   public ConnectionSource establishConnection() throws SQLException {
/* 78 */     if (this.databaseCredentials.getConnectionSource() == null) $$$reportNull$$$0(9);  return this.databaseCredentials.getConnectionSource();
/*    */   }
/*    */   @NotNull
/*    */   public Database complete() throws SQLException {
/* 82 */     ConnectionSource bootstrapConnection = getBootstrapConnection();
/* 83 */     if (!this.registeredTables.isEmpty())
/* 84 */       for (Class<?> registeredTable : this.registeredTables) {
/* 85 */         TableUtils.createTableIfNotExists(bootstrapConnection, registeredTable);
/*    */       } 
/* 87 */     bootstrapConnection.closeQuietly();
/* 88 */     if (this == null) $$$reportNull$$$0(10);  return this;
/*    */   }
/*    */   @NotNull
/*    */   public Database registerTable(@NotNull Class<?> tableClass) {
/* 92 */     if (tableClass == null) $$$reportNull$$$0(11);  this.registeredTables.add(tableClass);
/* 93 */     if (this == null) $$$reportNull$$$0(12);  return this;
/*    */   }
/*    */   @NotNull
/*    */   public Database registerPersister(@NotNull DataPersister dataPersister) {
/* 97 */     if (dataPersister == null) $$$reportNull$$$0(13);  DataPersisterManager.registerDataPersisters(new DataPersister[] { dataPersister });
/* 98 */     if (this == null) $$$reportNull$$$0(14);  return this;
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/database/Database.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */