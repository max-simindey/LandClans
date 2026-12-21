/*    */ package ru.landsproject.clan.command.models;
/*    */ 
/*    */ import java.util.List;
/*    */ import org.bukkit.OfflinePlayer;
/*    */ import org.bukkit.entity.Player;
/*    */ import ru.landsproject.api.util.Money;
/*    */ import ru.landsproject.clan.LandsClans;
/*    */ import ru.landsproject.clan.api.CCommand;
/*    */ import ru.landsproject.clan.model.Clan;
/*    */ import ru.landsproject.clan.model.ClanPermission;
/*    */ import ru.landsproject.clan.model.manager.ClanController;
/*    */ 
/*    */ public class WithdrawCommand
/*    */   implements CCommand
/*    */ {
/*    */   public String name() {
/* 17 */     return "withdraw";
/*    */   }
/*    */ 
/*    */   
/*    */   public String description() {
/* 22 */     return "Снять деньги";
/*    */   }
/*    */ 
/*    */   
/*    */   public String addonName() {
/* 27 */     return " Сумма";
/*    */   }
/*    */ 
/*    */   
/*    */   public List<String[]> tabComplete() {
/* 32 */     return null;
/*    */   }
/*    */ 
/*    */   
/*    */   public void init(Player player, String[] args) {
/* 37 */     if (args.length != 1) {
/* 38 */       LandsClans.getInstance().sendMessageWithPrefix(player, LandsClans.getInstance().getMessager().getString("absentArguments"));
/*    */       return;
/*    */     } 
/* 41 */     String moneyArg = args[0];
/* 42 */     int i = 0;
/*    */     try {
/* 44 */       i = Integer.parseInt(moneyArg);
/* 45 */     } catch (Throwable e) {
/* 46 */       LandsClans.getInstance().sendMessageWithPrefix(player, "Число указано не верно!");
/*    */       return;
/*    */     } 
/* 49 */     if (i <= 0) {
/* 50 */       LandsClans.getInstance().sendMessageWithPrefix(player, "Число указано не верно!");
/*    */       return;
/*    */     } 
/* 53 */     Clan clan = ClanController.getClan(ClanController.getClanPlayer(player).getClan());
/* 54 */     Money money = new Money((OfflinePlayer)player);
/*    */     try {
/* 56 */       if (clan.getClanMoney().longValue() < i) {
/* 57 */         LandsClans.getInstance().sendMessageWithPrefix(player, LandsClans.getInstance().getMessager().getString("withdraw.absentMoney"));
/*    */         return;
/*    */       } 
/* 60 */     } catch (Throwable e) {
/* 61 */       e.printStackTrace();
/*    */       return;
/*    */     } 
/* 64 */     money.give(Integer.valueOf(i));
/* 65 */     LandsClans.getInstance().sendMessageWithPrefix(player, LandsClans.getInstance().getMessager().getString("withdraw.withdrawed").replace("<size>", i + ""));
/* 66 */     ClanController.takeMoney(player.getName(), clan, Long.valueOf(i));
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean show(Player player) {
/* 71 */     if (player.hasPermission("clan.command.withdraw")) { LandsClans.getInstance().getClanManager(); if (ClanController.hasClan(player) && ClanController.hasPermission(player, ClanPermission.WITHDRAW_MONEY)); }  return false;
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/clan/command/models/WithdrawCommand.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */