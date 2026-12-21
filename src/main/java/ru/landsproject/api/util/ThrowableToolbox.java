/*    */ package ru.landsproject.api.util;
/*    */ 
/*    */ import org.jetbrains.annotations.NotNull;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public final class ThrowableToolbox {
/*    */   @Nullable
/*    */   public static Throwable findLastCause(@NotNull Throwable source) {
/*  9 */     if (source == null) $$$reportNull$$$0(0);  Throwable cause = source;
/* 10 */     while (cause != null && cause.getCause() != null) {
/* 11 */       cause = cause.getCause();
/*    */     }
/* 13 */     return cause;
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/util/ThrowableToolbox.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */