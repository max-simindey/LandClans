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
/*    */ public class KickCommand
/*    */   implements CCommand
/*    */ {
/*    */   public String name() {
/* 17 */     return "kick";
/*    */   }
/*    */ 
/*    */   
/*    */   public String addonName() {
/* 22 */     return " Игрок";
/*    */   }
/*    */ 
/*    */   
/*    */   public String description() {
/* 27 */     return "Выгнать игрока из клана";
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
/* 41 */     String playerArg = args[0];
/* 42 */     Clan clan = ClanController.getClan(ClanController.getClanPlayer(player).getClan());
/* 43 */     for (ClanPlayer clanPlayer : ClanController.getClanPlayers(clan)) {
/* 44 */       if (clanPlayer.getPlayer().equals(playerArg)) {
/* 45 */         if (ClanController.hasPermission(playerArg, ClanPermission.ALL)) {
/* 46 */           LandsClans.getInstance().sendMessageWithPrefix(player, LandsClans.getInstance().getMessager().getString("kick.owner").replace("<player>", playerArg));
/*    */           return;
/*    */         } 
/* 49 */         ClanController.removeMember(playerArg, clan);
/* 50 */         LandsClans.getInstance().sendMessageWithPrefix(player, LandsClans.getInstance().getMessager().getString("kick.success").replace("<player>", playerArg));
/*    */         return;
/*    */       } 
/*    */     } 
/* 54 */     LandsClans.getInstance().sendMessageWithPrefix(player, LandsClans.getInstance().getMessager().getString("kick.non"));
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean show(Player player) {
/* 59 */     return (player.hasPermission("clan.command.kick") && ClanController.hasClan(player) && ClanController.hasPermission(player, ClanPermission.KICK_PLAYERS));
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/clan/command/models/KickCommand.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */