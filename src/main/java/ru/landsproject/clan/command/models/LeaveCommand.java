/*    */ package ru.landsproject.clan.command.models;
/*    */ 
/*    */ import java.util.List;
/*    */ import org.bukkit.entity.Player;
/*    */ import ru.landsproject.clan.LandsClans;
/*    */ import ru.landsproject.clan.api.CCommand;
/*    */ import ru.landsproject.clan.model.Clan;
/*    */ import ru.landsproject.clan.model.ClanPermission;
/*    */ import ru.landsproject.clan.model.ClanPlayer;
/*    */ import ru.landsproject.clan.model.manager.ClanController;
/*    */ 
/*    */ 
/*    */ public class LeaveCommand
/*    */   implements CCommand
/*    */ {
/*    */   public String name() {
/* 17 */     return "leave";
/*    */   }
/*    */ 
/*    */   
/*    */   public String description() {
/* 22 */     return "Покинуть клан";
/*    */   }
/*    */ 
/*    */   
/*    */   public List<String[]> tabComplete() {
/* 27 */     return null;
/*    */   }
/*    */ 
/*    */   
/*    */   public void init(Player player, String[] args) {
/* 32 */     ClanPlayer clanPlayer = ClanController.getClanPlayer(player);
/* 33 */     if (clanPlayer == null)
/* 34 */       return;  Clan clan = ClanController.getClan(ClanController.getClanPlayer(player).getClan());
/* 35 */     if (clanPlayer.getClanPermissionList().contains(ClanPermission.ALL)) {
/* 36 */       LandsClans.getInstance().sendMessageWithPrefix(player, LandsClans.getInstance().getMessager().getString("leave.owner"));
/*    */       return;
/*    */     } 
/* 39 */     LandsClans.getInstance().sendMessageWithPrefix(player, LandsClans.getInstance().getMessager().getString("leave.success").replace("<name>", clan.getClanName()));
/* 40 */     ClanController.removeMember(player.getName(), clan);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean show(Player player) {
/* 45 */     if (player.hasPermission("clan.command.leave")) { LandsClans.getInstance().getClanManager(); if (ClanController.hasClan(player)); }  return false;
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/clan/command/models/LeaveCommand.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */