/*    */ package ru.landsproject.clan.command.models;
/*    */ 
/*    */ import java.util.List;
/*    */ import org.bukkit.entity.Player;
/*    */ import ru.landsproject.clan.LandsClans;
/*    */ import ru.landsproject.clan.api.CCommand;
/*    */ import ru.landsproject.clan.model.Clan;
/*    */ import ru.landsproject.clan.model.ClanHome;
/*    */ import ru.landsproject.clan.model.ClanPermission;
/*    */ import ru.landsproject.clan.model.manager.ClanController;
/*    */ 
/*    */ 
/*    */ public class SetHomeCommand
/*    */   implements CCommand
/*    */ {
/*    */   public String name() {
/* 17 */     return "sethome";
/*    */   }
/*    */ 
/*    */   
/*    */   public String addonName() {
/* 22 */     return " Название";
/*    */   }
/*    */ 
/*    */   
/*    */   public String description() {
/* 27 */     return "Установить клановый дом";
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
/* 41 */     String name = args[0].toLowerCase();
/* 42 */     Clan clan = ClanController.getClan(ClanController.getClanPlayer(player).getClan());
/*    */     
/* 44 */     for (ClanHome clanHome1 : ClanController.getClanHomes(clan)) {
/* 45 */       if (clanHome1.getName().equalsIgnoreCase(name)) {
/* 46 */         LandsClans.getInstance().sendMessageWithPrefix(player, LandsClans.getInstance().getMessager().getString("sethome.already"));
/*    */         return;
/*    */       } 
/*    */     } 
/* 50 */     if (clan.getLimitHomes().intValue() <= ClanController.getClanHomes(clan).size()) {
/* 51 */       LandsClans.getInstance().sendMessageWithPrefix(player, LandsClans.getInstance().getMessager().getString("sethome.limit"));
/*    */       return;
/*    */     } 
/* 54 */     ClanHome clanHome = new ClanHome(name, player.getWorld().getName(), player.getLocation());
/* 55 */     ClanController.addHome(clan, clanHome);
/* 56 */     LandsClans.getInstance().sendMessageWithPrefix(player, LandsClans.getInstance().getMessager().getString("sethome.success").replace("<name>", name));
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean show(Player player) {
/* 61 */     if (player.hasPermission("clan.command.sethome")) { LandsClans.getInstance().getClanManager(); if (ClanController.hasClan(player) && ClanController.hasPermission(player, ClanPermission.CLAN_SETHOME)); }  return false;
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/clan/command/models/SetHomeCommand.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */