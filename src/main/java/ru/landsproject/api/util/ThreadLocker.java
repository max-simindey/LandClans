/*    */ package ru.landsproject.api.util;
/*    */ 
/*    */ import java.util.concurrent.TimeUnit;
/*    */ import org.jetbrains.annotations.NotNull;
/*    */ 
/*    */ 
/*    */ public final class ThreadLocker
/*    */ {
/*    */   public static void lockUninterruptive(long duration, @NotNull TimeUnit timeUnit) {
/* 10 */     if (SYNTHETIC_LOCAL_VARIABLE_2 == null) $$$reportNull$$$0(0);  lockUninterruptive(SYNTHETIC_LOCAL_VARIABLE_2.toMillis(duration));
/*    */   }
/*    */   
/*    */   public static void lockUninterruptive(long timeInMillis) {
/*    */     try {
/* 15 */       Thread.sleep(timeInMillis);
/* 16 */     } catch (InterruptedException interruptedException) {}
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/util/ThreadLocker.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */