/*    */ package ru.landsproject.api.exception;
/*    */ 
/*    */ import org.jetbrains.annotations.NotNull;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public final class StorageLoadException
/*    */   extends Exception {
/*    */   public StorageLoadException(@NotNull String message) {
/*  9 */     this(message, null);
/*    */   }
/*    */   
/*    */   public StorageLoadException(@NotNull Throwable cause) {
/* 13 */     this(cause.getMessage(), cause);
/*    */   }
/*    */   
/*    */   public StorageLoadException(@NotNull String message, @Nullable Throwable cause) {
/* 17 */     super(message, cause);
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/exception/StorageLoadException.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */