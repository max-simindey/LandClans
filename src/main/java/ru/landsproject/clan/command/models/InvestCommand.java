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
/*    */ public class InvestCommand
/*    */   implements CCommand
/*    */ {
/*    */   public String name() {
/* 17 */     return "invest";
/*    */   }
/*    */ 
/*    */   
/*    */   public String addonName() {
/* 22 */     return " Сумма";
/*    */   }
/*    */ 
/*    */   
/*    */   public String description() {
/* 27 */     return "Вложить деньги";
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
/* 54 */     if (clan.getClanMoney().longValue() + i > clan.getClanMoneyLimit().longValue()) {
/* 55 */       LandsClans.getInstance().sendMessageWithPrefix(player, "Вы превышаете лимит казны!");
/*    */       return;
/*    */     } 
/* 58 */     Money money = new Money((OfflinePlayer)player);
/* 59 */     if (!money.has(Integer.valueOf(i))) {
/* 60 */       LandsClans.getInstance().sendMessageWithPrefix(player, LandsClans.getInstance().getMessager().getString("invest.absentMoney"));
/*    */       return;
/*    */     } 
/* 63 */     money.take(i);
/* 64 */     LandsClans.getInstance().sendMessageWithPrefix(player, LandsClans.getInstance().getMessager().getString("invest.invested").replace("<size>", i + ""));
/* 65 */     ClanController.addMoney(player.getName(), clan, Long.valueOf(i));
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean show(Player player) {
/* 70 */     if (player.hasPermission("clan.command.invest")) { LandsClans.getInstance().getClanManager(); if (ClanController.hasClan(player) && ClanController.hasPermission(player, ClanPermission.INVEST_MONEY)); }  return false;
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/clan/command/models/InvestCommand.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */