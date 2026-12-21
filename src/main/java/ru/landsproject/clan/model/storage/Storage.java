/*     */ package ru.landsproject.clan.model.storage;
/*     */ 
/*     */ import java.util.Iterator;
/*     */ import org.bukkit.Bukkit;
/*     */ import org.bukkit.Material;
/*     */ import org.bukkit.entity.Player;
/*     */ import org.bukkit.inventory.Inventory;
/*     */ import org.bukkit.inventory.ItemStack;
/*     */ import org.bukkit.metadata.FixedMetadataValue;
/*     */ import org.bukkit.metadata.MetadataValue;
/*     */ import org.bukkit.plugin.Plugin;
/*     */ import org.bukkit.plugin.java.JavaPlugin;
/*     */ import ru.landsproject.api.configuration.ItemManager;
/*     */ import ru.landsproject.api.inventoryapi.bukkit.item.ItemBuilder;
/*     */ import ru.landsproject.clan.LandsClans;
/*     */ import ru.landsproject.clan.model.Clan;
/*     */ import ru.landsproject.clan.model.ClanPermission;
/*     */ import ru.landsproject.clan.model.Container;
/*     */ import ru.landsproject.clan.model.manager.ClanController;
/*     */ 
/*     */ public class Storage
/*     */ {
/*     */   private Player player;
/*     */   private Clan clan;
/*     */   
/*     */   public Storage(Player player, Clan clan) {
/*  27 */     this.player = player;
/*  28 */     this.clan = clan;
/*  29 */     setContainer(ClanController.getStorage(clan));
/*     */   }
/*     */   private Inventory inventory; private Container container;
/*     */   public void fill() {
/*  33 */     int[] ints = { 0, 1, 2, 3, 4, 5, 6, 7, 8, 17, 26, 35, 9, 18, 27, 36, 37, 38, 39, 40, 41, 42, 43, 44 };
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  41 */     ItemStack itemStack = (new ItemBuilder(LandsClans.getItems(), "items.panel")).build();
/*  42 */     itemStack = ItemManager.setTag((JavaPlugin)LandsClans.getInstance(), itemStack, "customItem", "true");
/*  43 */     for (int k : ints) {
/*  44 */       this.inventory.setItem(k, itemStack);
/*     */     }
/*  46 */     ItemStack itemStack1 = (new ItemBuilder(LandsClans.getItems(), "items.dye")).build();
/*  47 */     itemStack1 = ItemManager.setTag((JavaPlugin)LandsClans.getInstance(), itemStack1, "customItem", "true");
/*  48 */     for (int i = 0; i < this.inventory.getSize(); i++) {
/*  49 */       if (this.inventory.getItem(i) == null) {
/*  50 */         this.inventory.setItem(i, itemStack1);
/*     */       }
/*     */     } 
/*  53 */     int inner = 1; int j;
/*  54 */     for (j = 0; j < this.inventory.getSize(); j++) {
/*  55 */       ItemStack item = this.inventory.getItem(j);
/*  56 */       if (item != null && 
/*  57 */         !item.equals(itemStack)) {
/*  58 */         if (inner <= this.clan.getLimitSlots().intValue()) {
/*  59 */           this.inventory.setItem(j, new ItemStack(Material.AIR));
/*     */         }
/*  61 */         inner++;
/*     */       } 
/*     */     } 
/*  64 */     j = 1;
/*  65 */     for (Iterator<Integer> iterator = this.container.getContainerHashMap().keySet().iterator(); iterator.hasNext(); ) { int slot = ((Integer)iterator.next()).intValue();
/*     */       
/*  67 */       ItemStack item = (ItemStack)this.container.containerHashMap.get(Integer.valueOf(slot));
/*  68 */       this.inventory.setItem(slot, item);
/*  69 */       j++; }
/*     */ 
/*     */ 
/*     */     
/*  73 */     this.inventory.setItem(4, ItemManager.setTag((JavaPlugin)LandsClans.getInstance(), (new ItemBuilder(LandsClans.getItems(), "items.back")).build(), "customItem", "true"));
/*     */   }
/*     */   
/*     */   public void open() {
/*  77 */     if (!ClanController.hasPermission(this.player, ClanPermission.USE_STORAGE))
/*  78 */       return;  if (StorageManager.INVENTORY_HASH_MAP.containsKey(this.clan.getClanName())) {
/*  79 */       this.inventory = StorageManager.INVENTORY_HASH_MAP.get(this.clan.getClanName());
/*     */     } else {
/*  81 */       this.inventory = Bukkit.createInventory(null, 45, LandsClans.getConfiguration().getString("interface.storage.title"));
/*  82 */       StorageManager.INVENTORY_HASH_MAP.put(this.clan.getClanName(), this.inventory);
/*     */     } 
/*  84 */     fill();
/*  85 */     Bukkit.getScheduler().runTask((Plugin)LandsClans.getInstance(), () -> {
/*     */           set();
/*     */           this.player.openInventory(this.inventory);
/*     */           set();
/*     */         });
/*     */   }
/*     */ 
/*     */   
/*     */   private void set() {
/*  94 */     this.player.setMetadata("storageEditor", (MetadataValue)new FixedMetadataValue((Plugin)LandsClans.getInstance(), "storageEditor"));
/*  95 */     StorageManager.STORAGE_HASH_MAP.put(this.player, this);
/*     */   }
/*     */   
/*     */   public Player getPlayer() {
/*  99 */     return this.player;
/*     */   }
/*     */   
/*     */   public void setPlayer(Player player) {
/* 103 */     this.player = player;
/*     */   }
/*     */   
/*     */   public Clan getClan() {
/* 107 */     return this.clan;
/*     */   }
/*     */   
/*     */   public void setClan(Clan clan) {
/* 111 */     this.clan = clan;
/*     */   }
/*     */   
/*     */   public Inventory getInventory() {
/* 115 */     return this.inventory;
/*     */   }
/*     */   
/*     */   public void setInventory(Inventory inventory) {
/* 119 */     this.inventory = inventory;
/*     */   }
/*     */   
/*     */   public Container getContainer() {
/* 123 */     return this.container;
/*     */   }
/*     */   
/*     */   public void setContainer(Container container) {
/* 127 */     this.container = container;
/*     */   }
/*     */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/clan/model/storage/Storage.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */