/*    */ package ru.landsproject.clan.command.models;
/*    */ 
/*    */ import java.util.List;
/*    */ import org.bukkit.entity.Player;
/*    */ import ru.landsproject.clan.LandsClans;
/*    */ import ru.landsproject.clan.api.CCommand;
/*    */ import ru.landsproject.clan.model.Clan;
/*    */ import ru.landsproject.clan.model.ClanPermission;
/*    */ import ru.landsproject.clan.model.manager.ClanController;
/*    */ import ru.landsproject.clan.model.storage.Storage;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class StorageCommand
/*    */   implements CCommand
/*    */ {
/*    */   public String name() {
/* 18 */     return "storage";
/*    */   }
/*    */ 
/*    */   
/*    */   public String description() {
/* 23 */     return "Хранилище клана";
/*    */   }
/*    */ 
/*    */   
/*    */   public List<String[]> tabComplete() {
/* 28 */     return null;
/*    */   }
/*    */ 
/*    */   
/*    */   public void init(Player player, String[] args) {
/* 33 */     Clan clan = ClanController.getClan(ClanController.getClanPlayer(player).getClan());
/* 34 */     Storage storage = new Storage(player, clan);
/* 35 */     storage.open();
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean show(Player player) {
/* 41 */     if (player.hasPermission("clan.command.storage")) { LandsClans.getInstance().getClanManager(); if (ClanController.hasClan(player) && ClanController.hasPermission(player, ClanPermission.USE_STORAGE)); }  return false;
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/clan/command/models/StorageCommand.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */