/*    */ package ru.landsproject.clan.command.models;
/*    */ 
/*    */ import java.util.List;
/*    */ import org.bukkit.Bukkit;
/*    */ import org.bukkit.entity.Player;
/*    */ import ru.landsproject.clan.LandsClans;
/*    */ import ru.landsproject.clan.api.CCommand;
/*    */ import ru.landsproject.clan.model.Clan;
/*    */ import ru.landsproject.clan.model.manager.ClanController;
/*    */ import ru.landsproject.clan.model.manager.InviteController;
/*    */ 
/*    */ public class CancelCommand
/*    */   implements CCommand {
/*    */   public String name() {
/* 15 */     return "cancel";
/*    */   }
/*    */ 
/*    */   
/*    */   public String description() {
/* 20 */     return "Отказаться от приглашения в клан";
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
/*    */       return;
/*    */     } 
/* 35 */     LandsClans.getInstance().sendMessageWithPrefix(player, LandsClans.getInstance().getMessager().getString("invite.successCancel"));
/* 36 */     InviteController.waitAccept.invalidate(player);
/* 37 */     Player owner = Bukkit.getPlayer(clan.getClanOwner());
/* 38 */     if (owner != null) {
/* 39 */       LandsClans.getInstance().sendMessageWithPrefix(player, LandsClans.getInstance().getMessager().getString("invite.canceled").replace("<player>", player.getName()));
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean show(Player player) {
/* 45 */     if (player.hasPermission("clan.command.cancel")) { LandsClans.getInstance().getClanManager(); if (!ClanController.hasClan(player)); }  return false;
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/clan/command/models/CancelCommand.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */