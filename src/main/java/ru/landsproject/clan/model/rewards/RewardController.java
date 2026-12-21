/*    */ package ru.landsproject.clan.model.rewards;
/*    */ 
/*    */ import java.util.ArrayList;
/*    */ import java.util.Comparator;
/*    */ import java.util.List;
/*    */ import ru.landsproject.clan.LandsClans;
/*    */ import ru.landsproject.clan.model.Clan;
/*    */ import ru.landsproject.clan.model.manager.ClanController;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class RewardController
/*    */ {
/*    */   public static void addExp(Clan clan, Long reward) {
/* 17 */     List<String> strs = rewards();
/* 18 */     strs.add(0, "");
/* 19 */     if (strs.size() <= clan.getLevel().intValue()) {
/* 20 */       clan.setClanRating(Long.valueOf(clan.getClanRating().longValue() + reward.longValue()));
/* 21 */       ClanController.updateClan(clan);
/*    */       return;
/*    */     } 
/* 24 */     String level = strs.get(clan.getLevel().intValue());
/* 25 */     long need = LandsClans.getRewards().getInt("items." + level + ".need");
/* 26 */     long setRating = reward.longValue() + clan.getClanRating().longValue();
/* 27 */     if (setRating > need) {
/* 28 */       clan.setLevel(Integer.valueOf(clan.getLevel().intValue() + 1));
/*    */       
/* 30 */       for (String str : LandsClans.getRewards().getStringList("items." + level + ".reward")) {
/* 31 */         reward(clan, str);
/*    */       }
/* 33 */       ClanController.notify(ClanController.getClanPlayers(clan), LandsClans.getInstance().getMessager().getString("reward.notifyAll").replace("<size>", clan.getLevel() + ""), clan);
/*    */     } 
/*    */     
/* 36 */     clan.setClanRating(Long.valueOf(setRating));
/* 37 */     ClanController.updateClan(clan);
/*    */   }
/*    */   public static void reward(Clan clan, String raw) {
/* 40 */     raw = raw.trim();
/* 41 */     if (raw.startsWith("[upgradeBank]")) {
/* 42 */       raw = raw.replace("[upgradeBank] ", "");
/* 43 */       int count = Integer.parseInt(raw);
/* 44 */       clan.setClanMoneyLimit(Long.valueOf(clan.getClanMoneyLimit().longValue() + count));
/* 45 */     } else if (raw.startsWith("[upgradePlayers]")) {
/* 46 */       raw = raw.replace("[upgradePlayers] ", "");
/* 47 */       int count = Integer.parseInt(raw);
/* 48 */       clan.setLimitMembers(Long.valueOf(clan.getLimitMembers().longValue() + count));
/* 49 */     } else if (raw.startsWith("[upgradeSlots]")) {
/* 50 */       raw = raw.replace("[upgradeSlots] ", "");
/* 51 */       int count = Integer.parseInt(raw);
/* 52 */       clan.setLimitSlots(Integer.valueOf(clan.getLimitSlots().intValue() + count));
/* 53 */     } else if (raw.startsWith("[upgradeHome]")) {
/* 54 */       raw = raw.replace("[upgradeHome] ", "");
/* 55 */       int count = Integer.parseInt(raw);
/* 56 */       clan.setLimitHomes(Integer.valueOf(clan.getLimitHomes().intValue() + count));
/* 57 */     } else if (raw.startsWith("[upgradeName]")) {
/* 58 */       raw = raw.replace("[upgradeName] ", "");
/* 59 */       int count = Integer.parseInt(raw);
/* 60 */       clan.setLengthLimit(Long.valueOf(clan.getLengthLimit().longValue() + count));
/* 61 */     } else if (raw.startsWith("[upgradeColor]")) {
/* 62 */       raw = raw.replace("[upgradeColor] ", "");
/* 63 */       ClanController.addColor(clan, raw);
/*    */     } 
/*    */     
/* 66 */     ClanController.updateClan(clan);
/*    */   }
/*    */   public static List<String> rewards() {
/* 69 */     List<String> categoryKeys = new ArrayList<>(LandsClans.getRewards().getConfigurationSection("items").getKeys(false));
/*    */     
/* 71 */     Comparator<String> categoryComparator = Comparator.comparingInt(key -> LandsClans.getRewards().getInt("items." + key + ".level"));
/*    */     
/* 73 */     categoryKeys.sort(categoryComparator);
/* 74 */     return categoryKeys;
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/clan/model/rewards/RewardController.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */