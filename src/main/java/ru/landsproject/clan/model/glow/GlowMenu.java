/*     */ package ru.landsproject.clan.model.glow;
/*     */ 
/*     */ import java.util.ArrayList;
/*     */ import java.util.Comparator;
/*     */ import java.util.List;
/*     */ import org.bukkit.Bukkit;
/*     */ import org.bukkit.entity.Player;
/*     */ import org.bukkit.inventory.Inventory;
/*     */ import org.bukkit.inventory.InventoryHolder;
/*     */ import org.bukkit.inventory.ItemStack;
/*     */ import org.bukkit.plugin.Plugin;
/*     */ import org.bukkit.plugin.java.JavaPlugin;
/*     */ import ru.landsproject.api.configuration.ItemManager;
/*     */ import ru.landsproject.api.inventoryapi.bukkit.item.ItemBuilder;
/*     */ import ru.landsproject.api.util.interfaces.Initable;
/*     */ import ru.landsproject.clan.LandsClans;
/*     */ import ru.landsproject.clan.model.Clan;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class GlowMenu
/*     */   implements Initable
/*     */ {
/*     */   private final Player player;
/*     */   private Clan clan;
/*     */   private Inventory inventory;
/*     */   
/*     */   public GlowMenu(Player player, Clan clan) {
/*  29 */     this.player = player;
/*  30 */     this.clan = clan;
/*  31 */     GlowManager.glowMenuHashMap.put(player, this);
/*     */   }
/*     */   
/*     */   public Player getPlayer() {
/*  35 */     return this.player;
/*     */   }
/*     */   
/*     */   public Clan getClan() {
/*  39 */     return this.clan;
/*     */   }
/*     */   
/*     */   public Inventory getInventory() {
/*  43 */     return this.inventory;
/*     */   }
/*     */   
/*     */   public void setInventory(Inventory inventory) {
/*  47 */     this.inventory = inventory;
/*     */   }
/*     */   
/*     */   public void setClan(Clan clan) {
/*  51 */     this.clan = clan;
/*     */   }
/*     */ 
/*     */   
/*     */   public void init() {
/*  56 */     this.inventory = Bukkit.createInventory((InventoryHolder)this.player, 36, LandsClans.getGlow().getString("title"));
/*     */     
/*  58 */     update();
/*  59 */     this.player.openInventory(this.inventory);
/*  60 */     GlowManager.glowMenuHashMap.put(this.player, this);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void destruct() {}
/*     */ 
/*     */ 
/*     */   
/*     */   public void update() {
/*  70 */     Bukkit.getScheduler().runTaskAsynchronously((Plugin)LandsClans.getInstance(), () -> {
/*     */           List<ItemStack> itemStackList = new ArrayList<>();
/*     */           
/*     */           List<String> keys = new ArrayList<>(LandsClans.getGlow().getConfigurationSection("colors").getKeys(false));
/*     */           
/*     */           Comparator<String> categoryComparator = Comparator.comparingInt((o) -> o.length());
/*     */           
/*     */           keys.sort(categoryComparator);
/*     */           
/*     */           for (String color : keys) {
/*     */             ItemStack itemStack = (new ItemBuilder(LandsClans.getGlow(), "colors." + color)).build();
/*     */             itemStackList.add(ItemManager.setTag((JavaPlugin)LandsClans.getInstance(), itemStack, "color", color));
/*     */           } 
/*     */           for (String key : LandsClans.getGlow().getConfigurationSection("native-items").getKeys(false)) {
/*     */             ItemStack itemStack = (new ItemBuilder(LandsClans.getGlow(), "native-items." + key)).build();
/*     */             List<Integer> slots = LandsClans.getGlow().getIntegerList("native-items." + key + ".slots");
///*     */             slots.forEach(());
/*     */           } 
/*     */           int inner = 0;
/*     */           for (int i = 10; i < 26; i++) {
/*     */             if (i != 17 && i != 18) {
/*     */               if (itemStackList.size() > inner) {
/*     */                 ItemStack itemStack = itemStackList.get(inner);
/*     */                 if (itemStack != null) {
/*     */                   this.inventory.setItem(i, itemStack);
/*     */                 }
/*     */               } 
/*     */               inner++;
/*     */             } 
/*     */           } 
/*     */           ItemStack toggleItem = null;
/*     */           if (this.clan.getClanGlow().booleanValue()) {
/*     */             toggleItem = (new ItemBuilder(LandsClans.getGlow(), "items.enabled")).build();
/*     */           } else {
/*     */             toggleItem = (new ItemBuilder(LandsClans.getGlow(), "items.disabled")).build();
/*     */           } 
/*     */           this.inventory.setItem(4, ItemManager.setTag((JavaPlugin)LandsClans.getInstance(), toggleItem, "toggle", "true"));
/*     */         });
/* 108 */     GlowManager.glowMenuHashMap.put(this.player, this);
/*     */   }
/*     */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/clan/model/glow/GlowMenu.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */