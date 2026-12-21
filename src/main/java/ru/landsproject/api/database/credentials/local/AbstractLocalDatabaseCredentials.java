/*    */ package ru.landsproject.api.database.credentials.local;
/*    */ 
/*    */ import com.j256.ormlite.jdbc.JdbcConnectionSource;
/*    */ import com.j256.ormlite.support.ConnectionSource;
/*    */ import java.sql.SQLException;
/*    */ import org.bukkit.plugin.Plugin;
/*    */ import org.jetbrains.annotations.NotNull;
/*    */ import ru.landsproject.api.database.DatabaseType;
/*    */ import ru.landsproject.api.database.credentials.AbstractDatabaseCredentials;
/*    */ import ru.landsproject.api.database.credentials.CredentialField;
/*    */ 
/*    */ 
/*    */ public abstract class AbstractLocalDatabaseCredentials
/*    */   extends AbstractDatabaseCredentials
/*    */   implements LocalDatabaseCredentials
/*    */ {
/*    */   protected final Plugin plugin;
/*    */   @CredentialField("file")
/*    */   protected String filePath;
/*    */   
/*    */   protected AbstractLocalDatabaseCredentials(@NotNull Plugin plugin, @NotNull DatabaseType databaseType) {
/* 22 */     super(databaseType);
/* 23 */     this.plugin = plugin;
/*    */   }
/*    */   @NotNull
/*    */   public String getFilePath() {
/* 27 */     if (this.plugin.getDataFolder().toPath().resolve(this.filePath).toAbsolutePath().toString() == null) $$$reportNull$$$0(2);  return this.plugin.getDataFolder().toPath().resolve(this.filePath).toAbsolutePath().toString();
/*    */   }
/*    */   
/*    */   @NotNull
/*    */   public ConnectionSource getConnectionSource() throws SQLException {
/* 32 */     return (ConnectionSource)new JdbcConnectionSource(getConnectionUrl());
/*    */   }
/*    */   
/*    */   public Plugin getPlugin() {
/* 36 */     return this.plugin;
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/database/credentials/local/AbstractLocalDatabaseCredentials.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */