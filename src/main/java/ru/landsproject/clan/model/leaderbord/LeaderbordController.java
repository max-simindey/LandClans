/*    */ package ru.landsproject.clan.model.leaderbord;
/*    */ 
/*    */ import com.j256.ormlite.stmt.QueryBuilder;
/*    */ import java.sql.SQLException;
/*    */ import java.util.List;
/*    */ import java.util.Map;
/*    */ import java.util.concurrent.ConcurrentHashMap;
/*    */ import java.util.concurrent.Executors;
/*    */ import java.util.concurrent.ScheduledExecutorService;
/*    */ import java.util.concurrent.TimeUnit;
/*    */ import ru.landsproject.clan.LandsClans;
/*    */ import ru.landsproject.clan.model.Clan;
/*    */ 
/*    */ public class LeaderbordController {
/* 15 */   private static final LeaderbordController singleton = new LeaderbordController();
/* 16 */   private final ConcurrentHashMap<Integer, Clan> topBalance = new ConcurrentHashMap<>();
/* 17 */   private int seconds = 30;
/*    */   
/*    */   public void init() {
/* 20 */     updateTopBalance();
/* 21 */     ScheduledExecutorService executorService = Executors.newScheduledThreadPool(1);
/* 22 */     executorService.scheduleAtFixedRate(() -> { if (this.seconds <= 1) { this.seconds = 30; updateTopBalance(); } else { this.seconds--; }  }, 1L, 1L, TimeUnit.SECONDS);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void updateTopBalance() {
/* 33 */     QueryBuilder<Clan, String> queryBuilder = LandsClans.getInstance().getBaseManager().supplyAsync(() -> LandsClans.getInstance().getBaseManager().getClanDao().queryBuilder()).join();
/* 34 */     queryBuilder.orderBy("clanRating", false);
/* 35 */     List<Clan> sortedClans = null;
/*    */     try {
/* 37 */       sortedClans = queryBuilder.query();
/* 38 */     } catch (SQLException e) {
/* 39 */       e.printStackTrace();
/*    */     } 
/*    */     
/* 42 */     this.topBalance.clear();
/* 43 */     for (int i = 0; i < sortedClans.size(); i++) {
/* 44 */       Clan clan = sortedClans.get(i);
/* 45 */       this.topBalance.put(Integer.valueOf(i), clan);
/*    */     } 
/*    */   }
/*    */   
/*    */   public int getClanPosition(Clan clan) {
/* 50 */     for (Map.Entry<Integer, Clan> entry : this.topBalance.entrySet()) {
/* 51 */       if (((Clan)entry.getValue()).getClanName().equals(clan.getClanName())) {
/* 52 */         return ((Integer)entry.getKey()).intValue() + 1;
/*    */       }
/*    */     } 
/* 55 */     return this.topBalance.size();
/*    */   }
/*    */   
/*    */   public ConcurrentHashMap<Integer, Clan> getTopBalance() {
/* 59 */     return this.topBalance;
/*    */   }
/*    */   
/*    */   public int getSeconds() {
/* 63 */     return this.seconds;
/*    */   }
/*    */   
/*    */   public static LeaderbordController getSingleton() {
/* 67 */     return singleton;
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/clan/model/leaderbord/LeaderbordController.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */