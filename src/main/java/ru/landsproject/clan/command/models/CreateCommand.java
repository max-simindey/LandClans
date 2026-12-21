/*    */ package ru.landsproject.clan.command.models;
/*    */ import com.j256.ormlite.dao.CloseableIterator;
/*    */ import com.j256.ormlite.dao.Dao;
/*    */ import java.sql.SQLException;
/*    */ import java.util.regex.Matcher;
/*    */ import java.util.regex.Pattern;
/*    */ import org.bukkit.OfflinePlayer;
/*    */ import org.bukkit.entity.Player;
/*    */ import ru.landsproject.api.util.Money;
/*    */ import ru.landsproject.clan.LandsClans;
/*    */ import ru.landsproject.clan.api.CCommand;
/*    */ import ru.landsproject.clan.model.Clan;
/*    */ import ru.landsproject.clan.model.manager.ClanController;
/*    */ 
/*    */ public class CreateCommand implements CCommand {
/*    */   public String name() {
/* 17 */     return "create";
/*    */   }
/*    */ 
/*    */   
/*    */   public String addonName() {
/* 22 */     return " Название";
/*    */   }
/*    */ 
/*    */   
/*    */   public String description() {
/* 27 */     return "Создать клан";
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
/* 41 */     Money money = new Money((OfflinePlayer)player);
/* 42 */     if (!money.has(Double.valueOf(LandsClans.getInstance().getSettings().getDouble("create.minPrice")))) {
/* 43 */       LandsClans.getInstance().sendMessageWithPrefix(player, LandsClans.getInstance().getMessager().getString("create.absentMoney"));
/*    */       return;
/*    */     } 
/* 46 */     String clanName = args[0];
/* 47 */     Pattern pattern = Pattern.compile("^[a-zA-Zа-яА-Я0-9]+$");
/* 48 */     Matcher matcher = pattern.matcher(clanName);
/* 49 */     if (!matcher.matches()) {
/* 50 */       LandsClans.getInstance().sendMessageWithPrefix(player, LandsClans.getInstance().getMessager().getString("create.matches"));
/*    */       return;
/*    */     } 
/* 53 */     if (clanName.contains("&") || clanName.contains("§")) {
/* 54 */       LandsClans.getInstance().sendMessageWithPrefix(player, LandsClans.getInstance().getMessager().getString("create.color"));
/*    */       
/*    */       return;
/*    */     } 
/* 58 */     if (clanName.length() < LandsClans.getInstance().getSettings().getInt("create.minLength")) {
/* 59 */       LandsClans.getInstance().sendMessageWithPrefix(player, LandsClans.getInstance().getMessager().getString("create.minLength"));
/*    */       return;
/*    */     } 
/* 62 */     if (clanName.length() > LandsClans.getInstance().getSettings().getInt("create.maxLength")) {
/* 63 */       LandsClans.getInstance().sendMessageWithPrefix(player, LandsClans.getInstance().getMessager().getString("create.maxLength"));
/*    */       return;
/*    */     } 
/* 66 */     for (CloseableIterator<Clan> closeableIterator = ((Dao)LandsClans.getInstance().getBaseManager().supplyAsync(() -> LandsClans.getInstance().getBaseManager().getClanDao()).join()).iterator(); closeableIterator.hasNext(); ) { Clan clan = closeableIterator.next();
/* 67 */       if (clan.getClanName().equals(clanName)) {
/* 68 */         LandsClans.getInstance().sendMessageWithPrefix(player, LandsClans.getInstance().getMessager().getString("create.already"));
/*    */         return;
/*    */       }  }
/*    */     
/* 72 */     money.take(Double.valueOf(LandsClans.getConfiguration().getDouble("create.minPrice")));
/* 73 */     ClanController.createClan(player, clanName);
/* 74 */     LandsClans.getInstance().sendMessageWithPrefix(player, LandsClans.getInstance().getMessager().getString("create.success").replace("<name>", clanName));
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean show(Player player) {
/* 79 */     if (player.hasPermission("clan.command.create")) { LandsClans.getInstance().getClanManager(); if (!ClanController.hasClan(player)); }  return false;
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/clan/command/models/CreateCommand.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */