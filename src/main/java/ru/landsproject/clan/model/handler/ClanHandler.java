/*     */ package ru.landsproject.clan.model.handler;
/*     */ 
/*     */ import com.google.common.cache.Cache;
/*     */ import com.google.common.cache.CacheBuilder;
/*     */ import dev.espi.protectionstones.ProtectionStones;
/*     */ import java.util.concurrent.TimeUnit;
/*     */ import org.bukkit.Bukkit;
/*     */ import org.bukkit.Chunk;
/*     */ import org.bukkit.Material;
/*     */ import org.bukkit.block.Block;
/*     */ import org.bukkit.entity.EntityType;
/*     */ import org.bukkit.entity.LivingEntity;
/*     */ import org.bukkit.entity.Player;
/*     */ import org.bukkit.event.EventHandler;
/*     */ import org.bukkit.event.EventPriority;
/*     */ import org.bukkit.event.Listener;
/*     */ import org.bukkit.event.block.BlockBreakEvent;
/*     */ import org.bukkit.event.block.BlockPlaceEvent;
/*     */ import org.bukkit.event.entity.EntityDamageByEntityEvent;
/*     */ import org.bukkit.event.entity.EntityDeathEvent;
/*     */ import org.bukkit.event.player.PlayerJoinEvent;
/*     */ import org.bukkit.plugin.Plugin;
/*     */ import ru.landsproject.api.util.interfaces.Initable;
/*     */ import ru.landsproject.clan.LandsClans;
/*     */ import ru.landsproject.clan.model.Clan;
/*     */ import ru.landsproject.clan.model.ClanPlayer;
/*     */ import ru.landsproject.clan.model.exp.ExpController;
/*     */ import ru.landsproject.clan.model.manager.ClanController;
/*     */ import ru.landsproject.clan.model.protocol.ProtocolService;
/*     */ import ru.landsproject.clan.model.rewards.RewardController;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ClanHandler
/*     */   implements Listener, Initable
/*     */ {
/*     */   @EventHandler
/*     */   private void onJoin(PlayerJoinEvent e) {
/*  40 */     Bukkit.getScheduler().runTaskAsynchronously((Plugin)LandsClans.getInstance(), () -> {
/*     */           Player player = e.getPlayer();
/*     */           ClanPlayer clanPlayer = ClanController.getClanPlayer(player);
/*     */           if (clanPlayer == null) {
/*     */             return;
/*     */           }
/*     */           Clan clan = ClanController.getClan(clanPlayer.getClan());
/*     */           ClanController.clanHashMap.put(player, clan);
/*     */           if (clan.getClanGlow().booleanValue()) {
/*     */             if (clan.getClanGlow().booleanValue()) {
/*     */               ProtocolService.showPlayers.add(player);
/*     */             }
/*     */             ClanController.updateArmorPlayerVisible(clan);
/*     */           } 
/*     */         });
/*     */   }
/*     */   
/*     */   @EventHandler
/*     */   private void onQuit(PlayerJoinEvent e) {
/*  59 */     Player player = e.getPlayer();
/*  60 */     ProtocolService.showPlayers.remove(player);
/*  61 */     ClanController.clanHashMap.remove(player);
/*     */   }
/*     */   
/*  64 */   private Cache<Player, Player> playerPlayerCache = CacheBuilder.newBuilder()
/*  65 */     .expireAfterWrite(1L, TimeUnit.SECONDS)
/*  66 */     .build();
/*     */   
/*     */   @EventHandler(priority = EventPriority.LOWEST)
/*     */   private void onDamage(EntityDamageByEntityEvent e) {
/*  70 */     if (e.isCancelled() || e.getEntity().getType() != EntityType.PLAYER || e.getDamager().getType() != EntityType.PLAYER) {
/*     */       return;
/*     */     }
/*     */     
/*  74 */     Player damager = (Player)e.getDamager();
/*  75 */     Player entity = (Player)e.getEntity();
/*     */ 
/*     */     
/*  78 */     Clan clanDamager = (Clan)ClanController.clanHashMap.get(damager);
/*  79 */     Clan clanEntity = (Clan)ClanController.clanHashMap.get(entity);
/*     */     
/*  81 */     if (clanDamager == null || clanEntity == null || !clanDamager.getClanName().equals(clanEntity.getClanName())) {
/*     */       return;
/*     */     }
/*     */     
/*  85 */     if (clanDamager.getClanGlow().booleanValue()) {
/*  86 */       Bukkit.getScheduler().runTaskLater((Plugin)LandsClans.getInstance(), () -> ClanController.updateArmorPlayerVisible(clanDamager, entity, damager), 1L);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*  91 */     if (clanDamager.getClanPvp().booleanValue()) {
/*  92 */       e.setCancelled(true);
/*  93 */       this.playerPlayerCache.put(damager, entity);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   @EventHandler(priority = EventPriority.MONITOR)
/*     */   private void onBlockBreak(BlockBreakEvent e) {
/* 100 */     if (!e.isCancelled()) {
/* 101 */       Material material = e.getBlock().getType();
/* 102 */       Bukkit.getScheduler().runTaskAsynchronously((Plugin)LandsClans.getInstance(), () -> handleBlockBreakEvent(e, material));
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @EventHandler(priority = EventPriority.MONITOR)
/*     */   private void onBlockPlace(BlockPlaceEvent e) {
/* 110 */     if (!e.isCancelled()) {
/* 111 */       Bukkit.getScheduler().runTaskAsynchronously((Plugin)LandsClans.getInstance(), () -> handleBlockPlaceEvent(e));
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @EventHandler
/*     */   private void onDeath(EntityDeathEvent e) {
/* 119 */     Bukkit.getScheduler().runTaskAsynchronously((Plugin)LandsClans.getInstance(), () -> handleDeathEvent(e));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/* 124 */   private Cache<Chunk, Boolean> chunkCache = CacheBuilder.newBuilder()
/* 125 */     .expireAfterWrite(3L, TimeUnit.SECONDS)
/* 126 */     .build();
/*     */   
/*     */   private void handleBlockBreakEvent(BlockBreakEvent e, Material material) {
/* 129 */     Player player = e.getPlayer();
/* 130 */     Block block = e.getBlock();
/*     */     
/* 132 */     Chunk chunk = block.getChunk();
/* 133 */     if (this.chunkCache.getIfPresent(chunk) != null) {
/*     */       return;
/*     */     }
/*     */ 
/*     */     
/* 138 */     Integer price = ExpController.getBlockBreak(material);
/* 139 */     if (LandsClans.isHasProtectionStones() && 
/* 140 */       ProtectionStones.isProtectBlock(block))
/*     */       return; 
/* 142 */     if (price.intValue() == 0) {
/*     */       return;
/*     */     }
/* 145 */     ClanPlayer clanPlayer = ClanController.getClanPlayer(player);
/* 146 */     if (clanPlayer == null)
/*     */       return; 
/* 148 */     this.chunkCache.put(chunk, Boolean.valueOf(true));
/* 149 */     Clan clan = ClanController.getClan(clanPlayer.getClan());
/* 150 */     if (clan != null)
/* 151 */       RewardController.addExp(clan, Long.valueOf(price.longValue())); 
/*     */   }
/*     */   
/*     */   private void handleBlockPlaceEvent(BlockPlaceEvent e) {
/* 155 */     Player player = e.getPlayer();
/* 156 */     Material material = e.getBlock().getType();
/* 157 */     Integer price = ExpController.getBlockPlace(material);
/* 158 */     if (price.intValue() == 0) {
/*     */       return;
/*     */     }
/* 161 */     ClanPlayer clanPlayer = ClanController.getClanPlayer(player);
/* 162 */     if (clanPlayer == null) {
/*     */       return;
/*     */     }
/* 165 */     Clan clan = ClanController.getClan(clanPlayer.getClan());
/* 166 */     if (clan != null)
/* 167 */       RewardController.addExp(clan, Long.valueOf(price.longValue())); 
/*     */   }
/*     */   
/*     */   private void handleDeathEvent(EntityDeathEvent e) {
/* 171 */     LivingEntity livingEntity = e.getEntity();
/* 172 */     Player player = e.getEntity().getKiller();
/* 173 */     if (player != null) {
/* 174 */       ClanPlayer clanPlayer = ClanController.getClanPlayer(player);
/* 175 */       if (clanPlayer == null)
/*     */         return; 
/* 177 */       Clan clan = ClanController.getClan(clanPlayer.getClan());
/* 178 */       if (clan != null) {
/*     */         
/* 180 */         LandsClans.getInstance();
/* 181 */         LandsClans.getInstance(); long expToAdd = (livingEntity instanceof Player) ? LandsClans.getExpController().getSettings().getInt("playerKill") : LandsClans.getExpController().getSettings().getInt("mobKill");
/*     */         
/* 183 */         RewardController.addExp(clan, Long.valueOf(expToAdd));
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/clan/model/handler/ClanHandler.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */