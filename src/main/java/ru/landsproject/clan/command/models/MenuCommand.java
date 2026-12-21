/*    */ package ru.landsproject.clan.command.models;
/*    */ 
/*    */ import java.util.List;
/*    */ import org.bukkit.Bukkit;
/*    */ import org.bukkit.entity.Player;
/*    */ import org.bukkit.plugin.Plugin;
/*    */ import ru.landsproject.clan.LandsClans;
/*    */ import ru.landsproject.clan.api.CCommand;
/*    */ import ru.landsproject.clan.model.Clan;
/*    */ import ru.landsproject.clan.model.main.Menu;
/*    */ import ru.landsproject.clan.model.manager.ClanController;
/*    */ 
/*    */ public class MenuCommand
/*    */   implements CCommand {
/*    */   public String name() {
/* 16 */     return "menu";
/*    */   }
/*    */ 
/*    */   
/*    */   public String description() {
/* 21 */     return "Информация о клане";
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
/* 32 */     Bukkit.getScheduler().runTaskAsynchronously((Plugin)LandsClans.getInstance(), () -> {
/*    */           Menu menu = new Menu(player, clan);
/*    */           menu.open();
/*    */         });
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean show(Player player) {
/* 40 */     if (player.hasPermission("clan.command.menu")) { LandsClans.getInstance().getClanManager(); if (ClanController.hasClan(player)); }  return false;
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/clan/command/models/MenuCommand.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */