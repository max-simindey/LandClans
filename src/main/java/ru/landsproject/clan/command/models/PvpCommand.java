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
/*    */ public class PvpCommand
/*    */   implements CCommand
/*    */ {
/*    */   public String name() {
/* 16 */     return "pvp";
/*    */   }
/*    */ 
/*    */   
/*    */   public String description() {
/* 21 */     return "Переключить статус PVP-режима";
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
/* 33 */     String state = "disable";
/* 34 */     if (clan.getClanPvp().booleanValue()) {
/* 35 */       state = "enable";
/*    */     }
/*    */     
/* 38 */     ClanController.togglePvp(player.getName(), clan, state);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean show(Player player) {
/* 43 */     if (player.hasPermission("clan.command.pvp")) { LandsClans.getInstance().getClanManager(); if (ClanController.hasClan(player) && ClanController.hasPermission(player, ClanPermission.PVP_TOGGLE)); }  return false;
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/clan/command/models/PvpCommand.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */