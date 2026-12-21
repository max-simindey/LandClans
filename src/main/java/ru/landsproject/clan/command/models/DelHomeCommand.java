/*     */ package ru.landsproject.clan.command.models;
/*     */ 
/*     */ import com.google.common.cache.Cache;
/*     */ import com.google.common.cache.CacheBuilder;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.concurrent.TimeUnit;
/*     */ import org.bukkit.entity.Player;
/*     */ import ru.landsproject.clan.LandsClans;
/*     */ import ru.landsproject.clan.api.CCommand;
/*     */ import ru.landsproject.clan.model.Clan;
/*     */ import ru.landsproject.clan.model.ClanHome;
/*     */ import ru.landsproject.clan.model.ClanPermission;
/*     */ import ru.landsproject.clan.model.ClanPlayer;
/*     */ import ru.landsproject.clan.model.manager.ClanController;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class DelHomeCommand
/*     */   implements CCommand
/*     */ {
/*     */   public String name() {
/*  24 */     return "delhome";
/*     */   }
/*     */ 
/*     */   
/*     */   public String addonName() {
/*  29 */     return " Название";
/*     */   }
/*     */ 
/*     */   
/*     */   public String description() {
/*  34 */     return "Удалить клановый дом";
/*     */   }
/*     */ 
/*     */   
/*     */   public List<String[]> tabComplete(Player player) {
/*  39 */     List<String[]> list = (List)new ArrayList<>();
/*  40 */     List<String> homes = new ArrayList<>();
/*  41 */     ClanPlayer clanPlayer = getClanPlayerFromCache(player);
/*  42 */     if (clanPlayer == null) return null; 
/*  43 */     Clan clan = getClanFromCache(clanPlayer.getClan());
/*     */     
/*  45 */     for (ClanHome clanHome : getClanHome(clan)) {
/*  46 */       homes.add(clanHome.getName());
/*     */     }
/*     */ 
/*     */     
/*  50 */     list.add(homes.<String>toArray(homes.<String>toArray(new String[0])));
/*  51 */     return list;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<String[]> tabComplete() {
/*  56 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public void init(Player player, String[] args) {
/*  61 */     if (args.length != 1) {
/*  62 */       LandsClans.getInstance().sendMessageWithPrefix(player, LandsClans.getInstance().getMessager().getString("absentArguments"));
/*     */       return;
/*     */     } 
/*  65 */     String name = args[0].toLowerCase();
/*  66 */     Clan clan = ClanController.getClan(ClanController.getClanPlayer(player).getClan());
/*  67 */     ClanHome clanHome = ClanController.getClanHome(name, clan);
/*  68 */     if (clanHome == null) {
/*  69 */       LandsClans.getInstance().sendMessageWithPrefix(player, LandsClans.getInstance().getMessager().getString("delhome.absentHome").replace("<name>", name));
/*     */       return;
/*     */     } 
/*  72 */     ClanController.removeHome(clan, name);
/*  73 */     LandsClans.getInstance().sendMessageWithPrefix(player, LandsClans.getInstance().getMessager().getString("delhome.success").replace("<name>", name));
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean show(Player player) {
/*  78 */     if (player.hasPermission("clan.command.delhome")) { LandsClans.getInstance().getClanManager(); if (ClanController.hasClan(player) && ClanController.hasPermission(player, ClanPermission.CLAN_DELHOME)); }  return false;
/*     */   }
/*     */   
/*  81 */   private Cache<String, Clan> clanCache = CacheBuilder.newBuilder()
/*  82 */     .expireAfterWrite(5L, TimeUnit.SECONDS)
/*  83 */     .build();
/*     */   
/*  85 */   private Cache<String, ClanPlayer> clanPlayerCache = CacheBuilder.newBuilder()
/*  86 */     .expireAfterWrite(5L, TimeUnit.SECONDS)
/*  87 */     .build();
/*  88 */   private Cache<Clan, List<ClanHome>> clanHomesCache = CacheBuilder.newBuilder()
/*  89 */     .expireAfterWrite(5L, TimeUnit.SECONDS)
/*  90 */     .build();
/*     */   
/*     */   private List<ClanHome> getClanHome(Clan clan) {
/*  93 */     if (this.clanHomesCache.getIfPresent(clan) != null) {
/*  94 */       return (List<ClanHome>)this.clanHomesCache.getIfPresent(clan);
/*     */     }
/*  96 */     List<ClanHome> clanHomes = new ArrayList<>(ClanController.getClanHomes(clan));
/*  97 */     this.clanHomesCache.put(clan, clanHomes);
/*  98 */     return clanHomes;
/*     */   }
/*     */   private Clan getClanFromCache(String clanName) {
/* 101 */     Clan cachedClan = (Clan)this.clanCache.getIfPresent(clanName);
/*     */     
/* 103 */     if (cachedClan != null) {
/* 104 */       return cachedClan;
/*     */     }
/* 106 */     Clan clan = ClanController.getClan(clanName);
/*     */     
/* 108 */     this.clanCache.put(clanName, clan);
/*     */     
/* 110 */     return clan;
/*     */   }
/*     */ 
/*     */   
/*     */   private ClanPlayer getClanPlayerFromCache(Player player) {
/* 115 */     String playerName = player.getName();
/*     */     
/* 117 */     ClanPlayer cachedClanPlayer = (ClanPlayer)this.clanPlayerCache.getIfPresent(playerName);
/*     */     
/* 119 */     if (cachedClanPlayer != null) {
/* 120 */       return cachedClanPlayer;
/*     */     }
/* 122 */     ClanPlayer clanPlayer = ClanController.getClanPlayer(player);
/*     */     
/* 124 */     if (clanPlayer != null) {
/* 125 */       this.clanPlayerCache.put(playerName, clanPlayer);
/*     */     }
/*     */     
/* 128 */     return clanPlayer;
/*     */   }
/*     */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/clan/command/models/DelHomeCommand.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */