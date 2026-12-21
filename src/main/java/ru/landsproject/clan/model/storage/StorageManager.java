/*     */ package ru.landsproject.clan.model.storage;
/*     */ 
/*     */ import java.util.HashMap;
/*     */ import org.bukkit.Bukkit;
/*     */ import org.bukkit.entity.Player;
/*     */ import org.bukkit.event.EventHandler;
/*     */ import org.bukkit.event.Listener;
/*     */ import org.bukkit.event.inventory.InventoryClickEvent;
/*     */ import org.bukkit.event.inventory.InventoryCloseEvent;
/*     */ import org.bukkit.event.player.PlayerKickEvent;
/*     */ import org.bukkit.event.player.PlayerQuitEvent;
/*     */ import org.bukkit.inventory.Inventory;
/*     */ import org.bukkit.inventory.ItemStack;
/*     */ import org.bukkit.plugin.Plugin;
/*     */ import org.bukkit.plugin.java.JavaPlugin;
/*     */ import ru.landsproject.api.configuration.ItemManager;
/*     */ import ru.landsproject.clan.LandsClans;
/*     */ import ru.landsproject.clan.model.Clan;
/*     */ import ru.landsproject.clan.model.main.Menu;
/*     */ import ru.landsproject.clan.model.manager.ClanController;
/*     */ 
/*     */ public class StorageManager
/*     */   implements Listener
/*     */ {
/*  25 */   public static final HashMap<Player, Storage> STORAGE_HASH_MAP = new HashMap<>();
/*  26 */   public static final HashMap<String, Inventory> INVENTORY_HASH_MAP = new HashMap<>();
/*     */ 
/*     */   
/*     */   @EventHandler
/*     */   private void onQuit(PlayerQuitEvent e) {
/*  31 */     Player player = e.getPlayer();
/*  32 */     if (player.hasMetadata("storageEditor")) {
/*  33 */       player.removeMetadata("storageEditor", (Plugin)LandsClans.getInstance());
/*  34 */       Storage storage = STORAGE_HASH_MAP.get(player);
/*  35 */       for (int i = 0; i < storage.getInventory().getSize(); i++) {
/*  36 */         ItemStack itemStack = storage.getInventory().getItem(i);
/*  37 */         if (itemStack == null) {
/*  38 */           ClanController.addItem(storage.getClan(), i, storage.getInventory().getItem(i));
/*     */         
/*     */         }
/*  41 */         else if (!ItemManager.hasTag((JavaPlugin)LandsClans.getInstance(), itemStack, "customItem")) {
/*  42 */           ClanController.addItem(storage.getClan(), i, storage.getInventory().getItem(i));
/*     */         } 
/*     */       } 
/*  45 */       STORAGE_HASH_MAP.remove(player);
/*     */     } 
/*     */   }
/*     */   
/*     */   @EventHandler
/*     */   private void onKick(PlayerKickEvent e) {
/*  51 */     Player player = e.getPlayer();
/*  52 */     if (player.hasMetadata("storageEditor")) {
/*  53 */       player.removeMetadata("storageEditor", (Plugin)LandsClans.getInstance());
/*  54 */       Storage storage = STORAGE_HASH_MAP.get(player);
/*  55 */       for (int i = 0; i < storage.getInventory().getSize(); i++) {
/*  56 */         ItemStack itemStack = storage.getInventory().getItem(i);
/*  57 */         if (itemStack == null) {
/*  58 */           ClanController.addItem(storage.getClan(), i, storage.getInventory().getItem(i));
/*     */         
/*     */         }
/*  61 */         else if (!ItemManager.hasTag((JavaPlugin)LandsClans.getInstance(), itemStack, "customItem")) {
/*  62 */           ClanController.addItem(storage.getClan(), i, storage.getInventory().getItem(i));
/*     */         } 
/*     */       } 
/*  65 */       STORAGE_HASH_MAP.remove(player);
/*     */     } 
/*     */   }
/*     */   
/*     */   @EventHandler
/*     */   private void onClose(InventoryCloseEvent e) {
/*  71 */     Player player = (Player)e.getPlayer();
/*  72 */     if (player.hasMetadata("storageEditor")) {
/*  73 */       player.removeMetadata("storageEditor", (Plugin)LandsClans.getInstance());
/*  74 */       Storage storage = STORAGE_HASH_MAP.get(player);
/*  75 */       Bukkit.getScheduler().runTaskAsynchronously((Plugin)LandsClans.getInstance(), () -> {
/*     */             for (int i = 0; i < storage.getInventory().getSize(); i++) {
/*     */               ItemStack itemStack = storage.getInventory().getItem(i);
/*     */               
/*     */               if (itemStack == null) {
/*     */                 ClanController.addItem(storage.getClan(), i, storage.getInventory().getItem(i));
/*     */               } else if (!ItemManager.hasTag((JavaPlugin)LandsClans.getInstance(), itemStack, "customItem")) {
/*     */                 ClanController.addItem(storage.getClan(), i, storage.getInventory().getItem(i));
/*     */               } 
/*     */             } 
/*     */           });
/*     */       
/*  87 */       STORAGE_HASH_MAP.remove(player);
/*     */     } 
/*     */   }
/*     */   
/*     */   @EventHandler
/*     */   public void onClick(InventoryClickEvent e) {
/*  93 */     if (!(e.getWhoClicked() instanceof Player))
/*     */       return; 
/*  95 */     Player player = (Player)e.getWhoClicked();
/*  96 */     if (!player.hasMetadata("storageEditor"))
/*     */       return; 
/*  98 */     if (e.getCurrentItem() == null) {
/*     */       return;
/*     */     }
/* 101 */     ItemStack itemStack = e.getCurrentItem();
/* 102 */     String tag = ItemManager.getTag((JavaPlugin)LandsClans.getInstance(), itemStack, "customItem");
/* 103 */     if (tag != null) {
/* 104 */       e.setCancelled(true);
/* 105 */       if (e.getSlot() == 4) {
/* 106 */         Storage storage = STORAGE_HASH_MAP.get(player);
/* 107 */         if (storage == null)
/* 108 */           return;  Clan clan = storage.getClan();
/* 109 */         if (clan != null)
/* 110 */           Bukkit.getScheduler().runTaskAsynchronously((Plugin)LandsClans.getInstance(), () -> {
/*     */                 Menu menu = new Menu(player, clan);
/*     */                 menu.open();
/*     */               }); 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/clan/model/storage/StorageManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */