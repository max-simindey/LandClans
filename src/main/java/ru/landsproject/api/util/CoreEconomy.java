/*    */ package ru.landsproject.api.util;
/*    */ 
/*    */ import net.milkbowl.vault.economy.Economy;
/*    */ import org.bukkit.Bukkit;
/*    */ import org.bukkit.plugin.RegisteredServiceProvider;
/*    */ 
/*    */ public class CoreEconomy {
/*  8 */   private final RegisteredServiceProvider<Economy> rsp = Bukkit.getServer().getServicesManager().getRegistration(Economy.class);
/*  9 */   private final Economy economy = (Economy)this.rsp.getProvider();
/*    */   
/* 11 */   private static final CoreEconomy singleton = new CoreEconomy();
/*    */   
/*    */   public static CoreEconomy getSingleton() {
/* 14 */     return singleton;
/*    */   }
/*    */   
/*    */   public RegisteredServiceProvider<Economy> getRsp() {
/* 18 */     return this.rsp;
/*    */   }
/*    */   
/*    */   public Economy getEconomy() {
/* 22 */     return this.economy;
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/util/CoreEconomy.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */