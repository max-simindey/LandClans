/*    */ package ru.landsproject.api.exception;
/*    */ 
/*    */ import ru.landsproject.api.database.DatabaseType;
/*    */ 
/*    */ public final class CredentialsParseException extends Exception {
/*    */   private final DatabaseType databaseType;
/*    */   
/*    */   public DatabaseType getDatabaseType() {
/*  9 */     return this.databaseType;
/*    */   }
/*    */   public CredentialsParseException(String message, DatabaseType databaseType) {
/* 12 */     this(message, null, databaseType);
/*    */   }
/*    */   
/*    */   public CredentialsParseException(Throwable cause, DatabaseType databaseType) {
/* 16 */     this(cause.getMessage(), cause, databaseType);
/*    */   }
/*    */   
/*    */   public CredentialsParseException(String message, Throwable cause, DatabaseType databaseType) {
/* 20 */     super(message, cause, false, true);
/* 21 */     this.databaseType = databaseType;
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/exception/CredentialsParseException.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */