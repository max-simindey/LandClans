/*    */ package ru.landsproject.api.database.credentials;
/*    */ 
/*    */ import org.jetbrains.annotations.NotNull;
/*    */ import ru.landsproject.api.database.DatabaseType;
/*    */ 
/*    */ public abstract class AbstractAuthDatabaseCredentials extends AbstractDatabaseCredentials implements AuthDatabaseCredentials {
/*    */   @CredentialField("username")
/*    */   protected String username;
/*    */   
/*    */   public String getUsername() {
/* 11 */     return this.username;
/*    */   } @CredentialField("password")
/*    */   protected String password; public String getPassword() {
/* 14 */     return this.password;
/*    */   }
/*    */   protected AbstractAuthDatabaseCredentials(@NotNull DatabaseType databaseType) {
/* 17 */     super(databaseType);
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/database/credentials/AbstractAuthDatabaseCredentials.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */