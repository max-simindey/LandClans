/*    */ package ru.landsproject.clan.command.models;
/*    */ 
/*    */ import java.util.List;
/*    */ import org.bukkit.entity.Player;
/*    */ import ru.landsproject.api.configuration.Messager;
/*    */ import ru.landsproject.clan.LandsClans;
/*    */ import ru.landsproject.clan.api.CCommand;
/*    */ import ru.landsproject.clan.model.Clan;
/*    */ import ru.landsproject.clan.model.ClanPermission;
/*    */ import ru.landsproject.clan.model.ClanPlayer;
/*    */ import ru.landsproject.clan.model.manager.ClanController;
/*    */ 
/*    */ 
/*    */ public class PrefixCommand
/*    */   implements CCommand
/*    */ {
/*    */   public String name() {
/* 18 */     return "prefix";
/*    */   }
/*    */ 
/*    */   
/*    */   public String addonName() {
/* 23 */     return " Ник Префикс";
/*    */   }
/*    */ 
/*    */   
/*    */   public String description() {
/* 28 */     return "Изменить префикс соклановцу";
/*    */   }
/*    */ 
/*    */   
/*    */   public List<String[]> tabComplete() {
/* 33 */     return null;
/*    */   }
/*    */ 
/*    */   
/*    */   public void init(Player player, String[] args) {
/* 38 */     if (args.length != 2) {
/* 39 */       LandsClans.getInstance().sendMessageWithPrefix(player, LandsClans.getInstance().getMessager().getString("absentArguments"));
/*    */       return;
/*    */     } 
/* 42 */     String playerArg = args[0];
/* 43 */     String prefix = Messager.color(args[1]);
/* 44 */     Clan clan = ClanController.getClan(ClanController.getClanPlayer(player).getClan());
/* 45 */     if (ClanController.getClanOwner(clan).getPlayer().equals(playerArg)) {
/* 46 */       ClanController.prefix(playerArg, clan, prefix);
/* 47 */       LandsClans.getInstance().sendMessageWithPrefix(player, LandsClans.getInstance().getMessager().getString("prefixPlayer.renamed").replace("<player>", playerArg).replace("<name>", prefix));
/*    */       return;
/*    */     } 
/* 50 */     for (ClanPlayer clanPlayer : ClanController.getClanPlayers(clan)) {
/* 51 */       if (clanPlayer.getPlayer().equals(playerArg)) {
/* 52 */         ClanController.prefix(playerArg, clan, prefix);
/* 53 */         LandsClans.getInstance().sendMessageWithPrefix(player, LandsClans.getInstance().getMessager().getString("prefixPlayer.renamed").replace("<player>", playerArg).replace("<name>", prefix));
/*    */         return;
/*    */       } 
/*    */     } 
/* 57 */     LandsClans.getInstance().sendMessageWithPrefix(player, LandsClans.getInstance().getMessager().getString("prefixPlayer.non"));
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean show(Player player) {
/* 62 */     return (player.hasPermission("clan.command.prefix") && ClanController.hasClan(player) && ClanController.hasPermission(player, ClanPermission.ALL));
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/clan/command/models/PrefixCommand.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */