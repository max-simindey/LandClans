/*    */ package ru.landsproject.api.util.scheduler;
/*    */ 
/*    */ import java.util.concurrent.ScheduledThreadPoolExecutor;
/*    */ import java.util.concurrent.TimeUnit;
/*    */ import ru.landsproject.api.util.interfaces.Initable;
/*    */ 
/*    */ public final class SchedulerTask
/*    */   implements Initable {
/*  9 */   private static final int MAX_THREADS = Runtime.getRuntime().availableProcessors();
/* 10 */   private final ScheduledThreadPoolExecutor asyncTaskExecutor = new ScheduledThreadPoolExecutor(MAX_THREADS);
/*    */   private volatile boolean destructed;
/*    */   
/*    */   public void scheduleTask(Runnable task, long delay, TimeUnit timeUnit) {
/* 14 */     this.asyncTaskExecutor.schedule(task, delay, timeUnit);
/*    */   }
/*    */   public boolean isDestructed() {
/* 17 */     return this.destructed;
/*    */   }
/*    */ 
/*    */   
/*    */   public void init() {
/* 22 */     this.destructed = false;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void destruct() {
/* 28 */     this.asyncTaskExecutor.shutdown();
/* 29 */     this.destructed = true;
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/util/scheduler/SchedulerTask.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */