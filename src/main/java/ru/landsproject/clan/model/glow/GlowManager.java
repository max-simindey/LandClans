/*     */ package ru.landsproject.clan.model.glow;
/*     */ 
/*     */ import com.google.common.cache.Cache;
/*     */ import com.google.common.cache.CacheBuilder;
/*     */ import java.util.concurrent.ConcurrentHashMap;
/*     */ import java.util.concurrent.TimeUnit;
/*     */ import org.bukkit.Bukkit;
/*     */ import org.bukkit.Color;
/*     */ import org.bukkit.entity.Player;
/*     */ import org.bukkit.event.EventHandler;
/*     */ import org.bukkit.event.Listener;
/*     */ import org.bukkit.event.inventory.InventoryClickEvent;
/*     */ import org.bukkit.event.inventory.InventoryCloseEvent;
/*     */ import org.bukkit.event.inventory.InventoryType;
/*     */ import org.bukkit.event.player.PlayerQuitEvent;
/*     */ import org.bukkit.inventory.ItemStack;
/*     */ import org.bukkit.inventory.meta.LeatherArmorMeta;
/*     */ import org.bukkit.plugin.Plugin;
/*     */ import org.bukkit.plugin.java.JavaPlugin;
/*     */ import ru.landsproject.api.configuration.ItemManager;
/*     */ import ru.landsproject.clan.LandsClans;
/*     */ import ru.landsproject.clan.model.Clan;
/*     */ import ru.landsproject.clan.model.ClanPermission;
/*     */ import ru.landsproject.clan.model.main.Menu;
/*     */ import ru.landsproject.clan.model.manager.ClanController;
/*     */ 
/*     */ public class GlowManager
/*     */   implements Listener {
/*  29 */   public static ConcurrentHashMap<Player, GlowMenu> glowMenuHashMap = new ConcurrentHashMap<>();
/*     */   
/*  31 */   private Cache<Player, Boolean> playerCooldownColor = CacheBuilder.newBuilder()
/*  32 */     .expireAfterWrite(3L, TimeUnit.SECONDS)
/*  33 */     .build();
/*  34 */   public static Cache<Player, Boolean> playerCooldownToggle = CacheBuilder.newBuilder()
/*  35 */     .expireAfterWrite(3L, TimeUnit.SECONDS)
/*  36 */     .build();
/*     */   
/*     */   @EventHandler
/*     */   private void onPlayerQuit(PlayerQuitEvent e) {
/*  40 */     glowMenuHashMap.remove(e.getPlayer());
/*     */   }
/*     */   @EventHandler
/*     */   private void onInventoryClose(InventoryCloseEvent e) {
/*  44 */     Player player = (Player)e.getPlayer();
/*  45 */     if (glowMenuHashMap.containsKey(player)) {
/*  46 */       GlowMenu glowMenu = glowMenuHashMap.get(player);
/*  47 */       glowMenu.destruct();
/*  48 */       glowMenuHashMap.remove(player);
/*     */     } 
/*     */   }
/*     */   @EventHandler
/*     */   private void onInventoryClick(InventoryClickEvent e) {
/*  53 */     Player player = (Player)e.getWhoClicked();
/*  54 */     if (glowMenuHashMap.containsKey(player)) {
/*  55 */       e.setCancelled(true);
/*  56 */       GlowMenu glowMenu = glowMenuHashMap.get(player);
/*  57 */       Clan clan = glowMenu.getClan();
/*     */       
/*  59 */       ItemStack itemStack = e.getCurrentItem();
/*  60 */       if (itemStack == null)
/*     */         return; 
/*  62 */       String tag = ItemManager.getTag((JavaPlugin)LandsClans.getInstance(), itemStack, "color");
/*  63 */       if (tag != null) {
/*  64 */         if (this.playerCooldownColor.getIfPresent(player) != null) {
/*  65 */           LandsClans.getInstance().sendMessageWithPrefix(player, LandsClans.getGlow().getString("waitColor"));
/*     */           return;
/*     */         } 
/*  68 */         this.playerCooldownColor.put(player, Boolean.valueOf(true));
/*  69 */         ClanController.notify(ClanController.getClanPlayers(clan), LandsClans.getInstance().getMessager().getString("glow.change").replace("<player>", player.getName()).replace("<color>", LandsClans.getGlow().getString("colors." + tag + ".addonName")), clan);
/*  70 */         StringBuilder tagBuilder = new StringBuilder();
/*     */         
/*  72 */         if (itemStack.getItemMeta() instanceof LeatherArmorMeta) {
/*  73 */           LeatherArmorMeta leatherArmorMeta = (LeatherArmorMeta)itemStack.getItemMeta();
/*  74 */           Color leatherColor = leatherArmorMeta.getColor();
/*  75 */           tagBuilder.append(String.valueOf(leatherColor.getRed())).append(";").append(String.valueOf(leatherColor.getGreen())).append(";").append(String.valueOf(leatherColor.getBlue()));
/*     */         } 
/*  77 */         clan.setClanGlowColor(tagBuilder.toString());
/*  78 */         ClanController.updateClan(clan);
/*     */ 
/*     */         
/*  81 */         if (clan.getClanGlow().booleanValue()) {
/*  82 */           ClanController.updateArmorPlayerVisible(clan);
/*     */         }
/*     */         return;
/*     */       } 
/*  86 */       if (e.getSlot() == 31 && e.getClickedInventory().getType() == InventoryType.CHEST) {
/*  87 */         Bukkit.getScheduler().runTaskAsynchronously((Plugin)LandsClans.getInstance(), () -> {
/*     */               Menu menu = new Menu(player, clan);
/*     */               menu.open();
/*     */             });
/*     */       }
/*  92 */       if (e.getSlot() == 4 && e.getClickedInventory().getType() == InventoryType.CHEST && ClanController.hasPermission(player, ClanPermission.CLAN_GLOW)) {
/*  93 */         if (playerCooldownToggle.getIfPresent(player) != null) {
/*  94 */           LandsClans.getInstance().sendMessageWithPrefix(player, LandsClans.getGlow().getString("waitToggle"));
/*     */           return;
/*     */         } 
/*  97 */         playerCooldownToggle.put(player, Boolean.valueOf(true));
/*     */         
/*  99 */         String state = "disable";
/* 100 */         if (!clan.getClanGlow().booleanValue()) {
/* 101 */           state = "enable";
/*     */         }
/* 103 */         glowMenu.setClan(ClanController.toggleGlow(clan, state, player));
/* 104 */         glowMenu.update();
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/clan/model/glow/GlowManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */