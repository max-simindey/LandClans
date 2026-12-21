/*    */ package ru.landsproject.clan.command.models;
/*    */ 
/*    */ import com.j256.ormlite.dao.CloseableIterator;
/*    */ import com.j256.ormlite.dao.Dao;
/*    */ import java.sql.SQLException;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import java.util.regex.Matcher;
/*    */ import java.util.regex.Pattern;
/*    */ import org.bukkit.entity.Player;
/*    */ import ru.landsproject.api.configuration.Messager;
/*    */ import ru.landsproject.clan.LandsClans;
/*    */ import ru.landsproject.clan.api.CCommand;
/*    */ import ru.landsproject.clan.model.Clan;
/*    */ import ru.landsproject.clan.model.ClanPermission;
/*    */ import ru.landsproject.clan.model.manager.ClanController;
/*    */ 
/*    */ public class RenameCommand implements CCommand {
/*    */   public String name() {
/* 20 */     return "rename";
/*    */   }
/*    */ 
/*    */   
/*    */   public String addonName() {
/* 25 */     return " Название";
/*    */   }
/*    */ 
/*    */   
/*    */   public String description() {
/* 30 */     return "Изменить название клана";
/*    */   }
/*    */ 
/*    */   
/*    */   public List<String[]> tabComplete() {
/* 35 */     return null;
/*    */   }
/*    */ 
/*    */   
/*    */   public void init(Player player, String[] args) {
/* 40 */     if (args.length != 1) {
/* 41 */       LandsClans.getInstance().sendMessageWithPrefix(player, LandsClans.getInstance().getMessager().getString("absentArguments"));
/*    */       return;
/*    */     } 
/* 44 */     String clanName = args[0];
/* 45 */     if (removeColorCodes(clanName).length() > LandsClans.getInstance().getSettings().getInt("create.maxLength")) {
/* 46 */       LandsClans.getInstance().sendMessageWithPrefix(player, LandsClans.getInstance().getMessager().getString("create.maxLength"));
/*    */       return;
/*    */     } 
/* 49 */     Clan clan = ClanController.getClan(ClanController.getClanPlayer(player).getClan());
/* 50 */     if (removeColorCodes(clanName).length() > clan.getLengthLimit().longValue()) {
/* 51 */       LandsClans.getInstance().sendMessageWithPrefix(player, LandsClans.getInstance().getMessager().getString("rename.maxLength")
/* 52 */           .replace("<size>", "" + clan.getLengthLimit()));
/*    */       return;
/*    */     } 
/* 55 */     List<String> colorCodes = new ArrayList<>();
/* 56 */     int index = 0;
/* 57 */     while (index < clanName.length()) {
/* 58 */       if (clanName.charAt(index) == '&') {
/* 59 */         if (index + 1 < clanName.length())
/* 60 */           colorCodes.add(String.valueOf(clanName.charAt(index + 1))); 
/* 61 */         index += 2;
/*    */         continue;
/*    */       } 
/* 64 */       index++;
/*    */     } 
/* 66 */     for (String color : colorCodes) {
/* 67 */       if (!ClanController.hasColor(clan, color)) {
/* 68 */         LandsClans.getInstance().sendMessageWithPrefix(player, LandsClans.getInstance().getMessager().getString("rename.absentColor").replace("<color>", color.replace("&", "")));
/*    */         return;
/*    */       } 
/*    */     } 
/* 72 */     clanName = Messager.color(clanName);
/* 73 */     for (CloseableIterator<Clan> closeableIterator = ((Dao)LandsClans.getInstance().getBaseManager().supplyAsync(() -> LandsClans.getInstance().getBaseManager().getClanDao()).join()).iterator(); closeableIterator.hasNext(); ) { Clan c = closeableIterator.next();
/* 74 */       if (c.getClanName().equals(clanName)) {
/* 75 */         LandsClans.getInstance().sendMessageWithPrefix(player, LandsClans.getInstance().getMessager().getString("create.already"));
/*    */         return;
/*    */       }  }
/*    */     
/* 79 */     ClanController.setName(clan, clanName, player.getName());
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean show(Player player) {
/* 84 */     if (player.hasPermission("clan.command.rename")) { LandsClans.getInstance().getClanManager(); if (ClanController.hasClan(player) && ClanController.hasPermission(player, ClanPermission.CLAN_RENAME)); }  return false;
/*    */   }
/*    */   
/*    */   public static String removeColorCodes(String input) {
/* 88 */     Pattern pattern = Pattern.compile("&[0-9a-fA-Fk-oK-OrR]");
/* 89 */     Matcher matcher = pattern.matcher(input);
/* 90 */     String result = matcher.replaceAll("");
/* 91 */     result = result.replaceAll("&#([0-9a-fA-F]{6})", "");
/* 92 */     return result;
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/clan/command/models/RenameCommand.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */