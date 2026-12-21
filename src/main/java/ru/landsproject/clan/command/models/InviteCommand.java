/*    */ package ru.landsproject.clan.command.models;
/*    */ 
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import org.bukkit.Bukkit;
/*    */ import org.bukkit.entity.Player;
/*    */ import ru.landsproject.clan.LandsClans;
/*    */ import ru.landsproject.clan.api.CCommand;
/*    */ import ru.landsproject.clan.model.Clan;
/*    */ import ru.landsproject.clan.model.ClanPermission;
/*    */ import ru.landsproject.clan.model.ClanPlayer;
/*    */ import ru.landsproject.clan.model.manager.ClanController;
/*    */ import ru.landsproject.clan.model.manager.InviteController;
/*    */ 
/*    */ 
/*    */ public class InviteCommand
/*    */   implements CCommand
/*    */ {
/*    */   public String name() {
/* 20 */     return "invite";
/*    */   }
/*    */ 
/*    */   
/*    */   public String addonName() {
/* 25 */     return " Игрок";
/*    */   }
/*    */ 
/*    */   
/*    */   public String description() {
/* 30 */     return "Пригласить игрока в клан";
/*    */   }
/*    */ 
/*    */   
/*    */   public List<String[]> tabComplete() {
/* 35 */     List<String[]> list = (List)new ArrayList<>();
/* 36 */     List<String> players = new ArrayList<>();
/* 37 */     for (Player player : Bukkit.getOnlinePlayers()) {
/* 38 */       players.add(player.getName());
/*    */     }
/* 40 */     list.add(players.<String>toArray(players.<String>toArray(new String[0])));
/* 41 */     return list;
/*    */   }
/*    */ 
/*    */   
/*    */   public void init(Player player, String[] args) {
/* 46 */     if (args.length != 1) {
/* 47 */       LandsClans.getInstance().sendMessageWithPrefix(player, LandsClans.getInstance().getMessager().getString("absentArguments"));
/*    */       return;
/*    */     } 
/* 50 */     String playerArg = args[0];
/* 51 */     ClanPlayer clanPlayer = ClanController.getClanPlayer(playerArg);
/* 52 */     if (clanPlayer != null) {
/* 53 */       LandsClans.getInstance().sendMessageWithPrefix(player, LandsClans.getInstance().getMessager().getString("invite.alreadyInClan").replace("<player>", playerArg));
/*    */       return;
/*    */     } 
/* 56 */     Player rawPlayer = Bukkit.getPlayer(playerArg);
/* 57 */     if (rawPlayer == null || rawPlayer == player) {
/* 58 */       LandsClans.getInstance().sendMessageWithPrefix(player, LandsClans.getInstance().getMessager().getString("offline").replace("<player>", playerArg));
/*    */       return;
/*    */     } 
/* 61 */     Clan clan = ClanController.getClan(ClanController.getClanPlayer(player).getClan());
/* 62 */     if ((ClanController.getClanPlayers(clan).size() + 1) >= clan.getLimitMembers().longValue()) {
/* 63 */       LandsClans.getInstance().sendMessageWithPrefix(player, LandsClans.getInstance().getMessager().getString("invite.limitMembers").replace("<size>", clan.getLimitMembers() + ""));
/*    */       return;
/*    */     } 
/* 66 */     if (InviteController.waitAccept.getIfPresent(rawPlayer) != null) {
/* 67 */       LandsClans.getInstance().sendMessageWithPrefix(player, LandsClans.getInstance().getMessager().getString("invite.alreadyInvite").replace("<player>", playerArg));
/*    */       return;
/*    */     } 
/* 70 */     LandsClans.getInstance().sendMessageWithPrefix(player, LandsClans.getInstance().getMessager().getString("invite.success").replace("<player>", playerArg));
/* 71 */     InviteController.waitAccept.put(rawPlayer, clan);
/*    */     
/* 73 */     LandsClans.getInstance().sendMessageWithPrefix(rawPlayer, LandsClans.getInstance().getMessager().getString("invite.text").replace("<name>", clan.getClanName()).replace("<player>", player.getName()));
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean show(Player player) {
/* 78 */     if (player.hasPermission("clan.command.invite")) { LandsClans.getInstance().getClanManager(); if (ClanController.hasClan(player) && ClanController.hasPermission(player, ClanPermission.INVITE_PLAYERS)); }  return false;
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/clan/command/models/InviteCommand.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */