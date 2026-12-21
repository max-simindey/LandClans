/*    */ package ru.landsproject.api.database.credentials.remote;
/*    */ 
/*    */ import com.j256.ormlite.jdbc.JdbcConnectionSource;
/*    */ import com.j256.ormlite.support.ConnectionSource;
/*    */ import java.sql.SQLException;
/*    */ import org.jetbrains.annotations.NotNull;
/*    */ import ru.landsproject.api.database.DatabaseType;
/*    */ import ru.landsproject.api.database.credentials.AbstractAuthDatabaseCredentials;
/*    */ import ru.landsproject.api.database.credentials.CredentialField;
/*    */ 
/*    */ public abstract class AbstractRemoteDatabaseCredentials
/*    */   extends AbstractAuthDatabaseCredentials
/*    */   implements RemoteDatabaseCredentials {
/*    */   @CredentialField("host")
/*    */   protected String hostname;
/*    */   
/*    */   public String getHostname() {
/* 18 */     return this.hostname; } @CredentialField("port")
/*    */   protected int port; @CredentialField("database")
/*    */   protected String databaseName; public int getPort() {
/* 21 */     return this.port;
/*    */   }
/*    */   public String getDatabaseName() {
/* 24 */     return this.databaseName;
/*    */   }
/*    */   protected AbstractRemoteDatabaseCredentials(@NotNull DatabaseType databaseType) {
/* 27 */     super(databaseType);
/*    */   }
/*    */   
/*    */   @NotNull
/*    */   public ConnectionSource getConnectionSource() throws SQLException {
/* 32 */     return (ConnectionSource)new JdbcConnectionSource(getConnectionUrl(), getUsername(), getPassword());
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/database/credentials/remote/AbstractRemoteDatabaseCredentials.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */