/*    */ package ru.landsproject.api.util;
/*    */ 
/*    */ import net.milkbowl.vault.economy.Economy;
/*    */ import org.bukkit.OfflinePlayer;
/*    */ 
/*    */ public class Money {
/*    */   private OfflinePlayer player;
/*    */   
/*    */   public Money(OfflinePlayer player) {
/* 10 */     this.player = player;
/*    */   }
/*    */   
/*    */   public void setPlayer(OfflinePlayer player) {
/* 14 */     this.player = player;
/*    */   }
/*    */   
/*    */   public OfflinePlayer getPlayer() {
/* 18 */     return this.player;
/*    */   }
/*    */   
/*    */   public Economy getEconomy() {
/* 22 */     return CoreEconomy.getSingleton().getEconomy();
/*    */   }
/*    */   
/*    */   public boolean has(Double amount) {
/* 26 */     return getEconomy().has(getPlayer(), amount.doubleValue());
/*    */   }
/*    */   
/*    */   public boolean has(Integer amount) {
/* 30 */     return getEconomy().has(getPlayer(), amount.intValue());
/*    */   }
/*    */   
/*    */   public Double get() {
/* 34 */     return Double.valueOf(getEconomy().getBalance(getPlayer()));
/*    */   }
/*    */   
/*    */   public void set(Double amount) {
/* 38 */     take(get());
/* 39 */     give(amount);
/*    */   }
/*    */   
/*    */   public void set(int amount) {
/* 43 */     take(get());
/* 44 */     give(Integer.valueOf(amount));
/*    */   }
/*    */   
/*    */   public void give(Double amount) {
/* 48 */     getEconomy().depositPlayer(getPlayer(), amount.doubleValue());
/*    */   }
/*    */   
/*    */   public void give(Integer amount) {
/* 52 */     getEconomy().depositPlayer(getPlayer(), amount.intValue());
/*    */   }
/*    */   
/*    */   public void take(Double amount) {
/* 56 */     getEconomy().withdrawPlayer(getPlayer(), amount.doubleValue());
/*    */   }
/*    */   
/*    */   public void take(int amount) {
/* 60 */     getEconomy().withdrawPlayer(getPlayer(), amount);
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/util/Money.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */