/*    */ package ru.landsproject.clan.command.models;
/*    */ 
/*    */ import java.util.List;
/*    */ import org.bukkit.entity.Player;
/*    */ import ru.landsproject.clan.LandsClans;
/*    */ import ru.landsproject.clan.api.CCommand;
/*    */ import ru.landsproject.clan.model.Clan;
/*    */ import ru.landsproject.clan.model.manager.ClanController;
/*    */ import ru.landsproject.clan.model.manager.InviteController;
/*    */ 
/*    */ public class AcceptCommand
/*    */   implements CCommand
/*    */ {
/*    */   public String name() {
/* 15 */     return "accept";
/*    */   }
/*    */ 
/*    */   
/*    */   public String description() {
/* 20 */     return "Принять приглашение в клан";
/*    */   }
/*    */ 
/*    */   
/*    */   public List<String[]> tabComplete() {
/* 25 */     return null;
/*    */   }
/*    */ 
/*    */   
/*    */   public void init(Player player, String[] args) {
/* 30 */     Clan clan = (Clan)InviteController.waitAccept.getIfPresent(player);
/* 31 */     if (clan == null) {
/* 32 */       LandsClans.getInstance().sendMessageWithPrefix(player, LandsClans.getInstance().getMessager().getString("invite.nonInvite"));
/*    */       
/*    */       return;
/*    */     } 
/* 36 */     if ((ClanController.getClanPlayers(clan).size() + 1) >= clan.getLimitMembers().longValue()) {
/* 37 */       LandsClans.getInstance().sendMessageWithPrefix(player, LandsClans.getInstance().getMessager().getString("invite.limitMembers").replace("<size>", clan.getLimitMembers() + ""));
/*    */       
/*    */       return;
/*    */     } 
/* 41 */     LandsClans.getInstance().sendMessageWithPrefix(player, LandsClans.getInstance().getMessager().getString("invite.successAccept"));
/* 42 */     InviteController.waitAccept.invalidate(player);
/* 43 */     ClanController.addMember(player.getName(), clan);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean show(Player player) {
/* 48 */     if (player.hasPermission("clan.command.accept")) { LandsClans.getInstance().getClanManager(); if (!ClanController.hasClan(player)); }  return false;
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/clan/command/models/AcceptCommand.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */