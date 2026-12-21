/*     */ package ru.landsproject.clan.command.models;
/*     */ 
/*     */ import com.google.common.cache.Cache;
/*     */ import com.google.common.cache.CacheBuilder;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.concurrent.TimeUnit;
/*     */ import org.bukkit.Bukkit;
/*     */ import org.bukkit.entity.Player;
/*     */ import org.bukkit.plugin.Plugin;
/*     */ import ru.landsproject.clan.LandsClans;
/*     */ import ru.landsproject.clan.api.CCommand;
/*     */ import ru.landsproject.clan.model.Clan;
/*     */ import ru.landsproject.clan.model.ClanHome;
/*     */ import ru.landsproject.clan.model.ClanPlayer;
/*     */ import ru.landsproject.clan.model.manager.ClanController;
/*     */ 
/*     */ public class HomeCommand
/*     */   implements CCommand
/*     */ {
/*     */   public String name() {
/*  22 */     return "home";
/*     */   }
/*     */ 
/*     */   
/*     */   public String addonName() {
/*  27 */     return " Название";
/*     */   }
/*     */ 
/*     */   
/*     */   public String description() {
/*  32 */     return "Телепортироваться в дом клана";
/*     */   }
/*     */ 
/*     */   
/*     */   public List<String[]> tabComplete(Player player) {
/*  37 */     List<String[]> list = (List)new ArrayList<>();
/*  38 */     List<String> homes = new ArrayList<>();
/*  39 */     ClanPlayer clanPlayer = getClanPlayerFromCache(player);
/*  40 */     if (clanPlayer == null) return null; 
/*  41 */     Clan clan = getClanFromCache(clanPlayer.getClan());
/*     */     
/*  43 */     for (ClanHome clanHome : getClanHome(clan)) {
/*  44 */       homes.add(clanHome.getName());
/*     */     }
/*     */ 
/*     */     
/*  48 */     list.add(homes.<String>toArray(homes.<String>toArray(new String[0])));
/*  49 */     return list;
/*     */   }
/*     */ 
/*     */   
/*     */   public void init(Player player, String[] args) {
/*  54 */     if (args.length != 1) {
/*  55 */       LandsClans.getInstance().sendMessageWithPrefix(player, LandsClans.getInstance().getMessager().getString("absentArguments"));
/*     */       return;
/*     */     } 
/*  58 */     String name = args[0].toLowerCase();
/*  59 */     Clan clan = ClanController.getClan(ClanController.getClanPlayer(player).getClan());
/*  60 */     ClanHome clanHome = ClanController.getClanHome(name, clan);
/*  61 */     if (clanHome == null) {
/*  62 */       LandsClans.getInstance().sendMessageWithPrefix(player, LandsClans.getInstance().getMessager().getString("home.absentHome").replace("<name>", name));
/*     */       return;
/*     */     } 
/*  65 */     Bukkit.getScheduler().runTask((Plugin)LandsClans.getInstance(), () -> player.teleport(clanHome.getLocation()));
/*     */ 
/*     */     
/*  68 */     LandsClans.getInstance().sendMessageWithPrefix(player, LandsClans.getInstance().getMessager().getString("home.success").replace("<name>", name));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean show(Player player) {
/*  73 */     if (player.hasPermission("clan.command.home")) { LandsClans.getInstance().getClanManager(); if (ClanController.hasClan(player)); }  return false;
/*     */   }
/*  75 */   private Cache<String, Clan> clanCache = CacheBuilder.newBuilder()
/*  76 */     .expireAfterWrite(5L, TimeUnit.SECONDS)
/*  77 */     .build();
/*     */   
/*  79 */   private Cache<String, ClanPlayer> clanPlayerCache = CacheBuilder.newBuilder()
/*  80 */     .expireAfterWrite(5L, TimeUnit.SECONDS)
/*  81 */     .build();
/*  82 */   private Cache<Clan, List<ClanHome>> clanHomesCache = CacheBuilder.newBuilder()
/*  83 */     .expireAfterWrite(5L, TimeUnit.SECONDS)
/*  84 */     .build();
/*     */   
/*     */   private List<ClanHome> getClanHome(Clan clan) {
/*  87 */     if (this.clanHomesCache.getIfPresent(clan) != null) {
/*  88 */       return (List<ClanHome>)this.clanHomesCache.getIfPresent(clan);
/*     */     }
/*  90 */     List<ClanHome> clanHomes = new ArrayList<>(ClanController.getClanHomes(clan));
/*  91 */     this.clanHomesCache.put(clan, clanHomes);
/*  92 */     return clanHomes;
/*     */   }
/*     */   private Clan getClanFromCache(String clanName) {
/*  95 */     Clan cachedClan = (Clan)this.clanCache.getIfPresent(clanName);
/*     */     
/*  97 */     if (cachedClan != null) {
/*  98 */       return cachedClan;
/*     */     }
/* 100 */     Clan clan = ClanController.getClan(clanName);
/*     */     
/* 102 */     this.clanCache.put(clanName, clan);
/*     */     
/* 104 */     return clan;
/*     */   }
/*     */ 
/*     */   
/*     */   private ClanPlayer getClanPlayerFromCache(Player player) {
/* 109 */     String playerName = player.getName();
/*     */     
/* 111 */     ClanPlayer cachedClanPlayer = (ClanPlayer)this.clanPlayerCache.getIfPresent(playerName);
/*     */     
/* 113 */     if (cachedClanPlayer != null) {
/* 114 */       return cachedClanPlayer;
/*     */     }
/* 116 */     ClanPlayer clanPlayer = ClanController.getClanPlayer(player);
/*     */     
/* 118 */     if (clanPlayer != null) {
/* 119 */       this.clanPlayerCache.put(playerName, clanPlayer);
/*     */     }
/*     */     
/* 122 */     return clanPlayer;
/*     */   }
/*     */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/clan/command/models/HomeCommand.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */