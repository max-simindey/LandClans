/*    */ package ru.landsproject.clan.command.models;
/*    */ 
/*    */ import org.bukkit.entity.Player;
/*    */ import ru.landsproject.clan.LandsClans;
/*    */ import ru.landsproject.clan.api.CCommand;
/*    */ import ru.landsproject.clan.model.Clan;
/*    */ import ru.landsproject.clan.model.ClanPermission;
/*    */ import ru.landsproject.clan.model.glow.GlowManager;
/*    */ import ru.landsproject.clan.model.manager.ClanController;
/*    */ 
/*    */ public class GlowCommand
/*    */   implements CCommand
/*    */ {
/*    */   public String name() {
/* 15 */     return "glow";
/*    */   }
/*    */ 
/*    */   
/*    */   public String description() {
/* 20 */     return "Подсветка клановых игроков";
/*    */   }
/*    */   
/*    */   public void init(Player player, String[] args) {
/* 24 */     Clan clan = ClanController.getClan(ClanController.getClanPlayer(player).getClan());
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 34 */     if (GlowManager.playerCooldownToggle.getIfPresent(player) != null) {
/* 35 */       LandsClans.getInstance().sendMessageWithPrefix(player, LandsClans.getGlow().getString("waitToggle"));
/*    */       return;
/*    */     } 
/* 38 */     GlowManager.playerCooldownToggle.put(player, Boolean.valueOf(true));
/*    */     
/* 40 */     String state = "disable";
/* 41 */     if (!clan.getClanGlow().booleanValue()) {
/* 42 */       state = "enable";
/*    */     }
/*    */     
/* 45 */     ClanController.toggleGlow(clan, state, player);
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean show(Player player) {
/* 50 */     if (player.hasPermission("clan.command.glow")) { LandsClans.getInstance().getClanManager(); if (ClanController.hasClan(player) && ClanController.hasPermission(player, ClanPermission.CLAN_GLOW)); }  return false;
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/clan/command/models/GlowCommand.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */