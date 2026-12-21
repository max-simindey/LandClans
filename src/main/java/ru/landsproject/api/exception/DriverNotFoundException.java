/*    */ package ru.landsproject.api.exception;
/*    */ 
/*    */ import ru.landsproject.api.database.DatabaseType;
/*    */ 
/*    */ public final class DriverNotFoundException
/*    */   extends Exception {
/*    */   private static final String MESSAGE_PATTERN = "Driver for the database type '%s' was not found!";
/*    */   private final DatabaseType databaseType;
/*    */   
/*    */   public DatabaseType getDatabaseType() {
/* 11 */     return this.databaseType;
/*    */   }
/*    */   public DriverNotFoundException(DatabaseType databaseType) {
/* 14 */     this(String.format("Driver for the database type '%s' was not found!", new Object[] { databaseType.getName() }), databaseType);
/*    */   }
/*    */   
/*    */   public DriverNotFoundException(String message, DatabaseType databaseType) {
/* 18 */     this(message, null, databaseType);
/*    */   }
/*    */   
/*    */   public DriverNotFoundException(Throwable cause, DatabaseType databaseType) {
/* 22 */     this(String.format("Driver for the database type '%s' was not found!", new Object[] { databaseType.getName() }), cause, databaseType);
/*    */   }
/*    */   
/*    */   public DriverNotFoundException(String message, Throwable cause, DatabaseType databaseType) {
/* 26 */     super(message, cause, false, false);
/* 27 */     this.databaseType = databaseType;
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/exception/DriverNotFoundException.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */