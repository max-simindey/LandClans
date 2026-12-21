/*    */ package ru.landsproject.api.exception;
/*    */ 
/*    */ import java.io.IOException;
/*    */ import ru.landsproject.api.database.DatabaseType;
/*    */ 
/*    */ public final class DriverLoadException
/*    */   extends Exception {
/*    */   private DatabaseType databaseType;
/*    */   
/*    */   public DatabaseType getDatabaseType() {
/* 11 */     return this.databaseType;
/*    */   }
/*    */   public DriverLoadException(String message, DatabaseType databaseType) {
/* 14 */     this(message, null, databaseType);
/*    */   }
/*    */   
/*    */   public DriverLoadException(Throwable cause, DatabaseType databaseType) {
/* 18 */     this(cause.getMessage(), cause, databaseType);
/*    */   }
/*    */   
/*    */   public DriverLoadException(String message, Throwable cause, DatabaseType databaseType) {
/* 22 */     super(message, cause, false, false);
/* 23 */     this.databaseType = databaseType;
/*    */   }
/*    */   
/*    */   public DriverLoadException(IOException ex, DatabaseType databaseType) {
/* 27 */     ex.printStackTrace();
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/exception/DriverLoadException.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */