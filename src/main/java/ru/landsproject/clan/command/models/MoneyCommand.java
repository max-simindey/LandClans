/*    */ package ru.landsproject.clan.command.models;
/*    */ 
/*    */ import java.util.List;
/*    */ import org.bukkit.entity.Player;
/*    */ import ru.landsproject.clan.LandsClans;
/*    */ import ru.landsproject.clan.api.CCommand;
/*    */ import ru.landsproject.clan.model.Clan;
/*    */ import ru.landsproject.clan.model.ClanPermission;
/*    */ import ru.landsproject.clan.model.manager.ClanController;
/*    */ 
/*    */ 
/*    */ public class MoneyCommand
/*    */   implements CCommand
/*    */ {
/*    */   public String name() {
/* 16 */     return "money";
/*    */   }
/*    */ 
/*    */   
/*    */   public String description() {
/* 21 */     return "Посмотреть клановый баланс";
/*    */   }
/*    */ 
/*    */   
/*    */   public List<String[]> tabComplete() {
/* 26 */     return null;
/*    */   }
/*    */ 
/*    */   
/*    */   public void init(Player player, String[] args) {
/* 31 */     Clan clan = ClanController.getClan(ClanController.getClanPlayer(player).getClan());
/*    */     
/* 33 */     LandsClans.getInstance().sendMessageWithPrefix(player, LandsClans.getInstance().getMessager().getString("money").replace("<size>", clan.getClanMoney() + ""));
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean show(Player player) {
/* 38 */     if (player.hasPermission("clan.command.money")) { LandsClans.getInstance().getClanManager(); if (ClanController.hasClan(player) && ClanController.hasPermission(player, ClanPermission.SHOW_MONEY)); }  return false;
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/clan/command/models/MoneyCommand.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */