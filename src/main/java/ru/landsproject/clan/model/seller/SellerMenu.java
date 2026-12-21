/*    */ package ru.landsproject.clan.model.seller;
/*    */ 
/*    */ import org.bukkit.Bukkit;
/*    */ import org.bukkit.entity.Player;
/*    */ import org.bukkit.inventory.Inventory;
/*    */ import org.bukkit.inventory.InventoryHolder;
/*    */ import org.bukkit.inventory.ItemStack;
/*    */ import org.bukkit.metadata.FixedMetadataValue;
/*    */ import org.bukkit.metadata.MetadataValue;
/*    */ import org.bukkit.plugin.Plugin;
/*    */ import org.bukkit.plugin.java.JavaPlugin;
/*    */ import ru.landsproject.api.configuration.ItemManager;
/*    */ import ru.landsproject.api.inventoryapi.bukkit.item.ItemBuilder;
/*    */ import ru.landsproject.clan.LandsClans;
/*    */ import ru.landsproject.clan.model.Clan;
/*    */ import ru.landsproject.clan.model.members.MembersManager;
/*    */ 
/*    */ public class SellerMenu
/*    */ {
/*    */   private Player player;
/*    */   
/*    */   public SellerMenu(Player player, Clan clan) {
/* 23 */     this.player = player;
/* 24 */     this.clan = clan;
/*    */   }
/*    */   private Clan clan; private Inventory inventory;
/*    */   public void open() {
/* 28 */     getPlayer().setMetadata("sellerMenu", (MetadataValue)new FixedMetadataValue((Plugin)LandsClans.getInstance(), this.player));
/* 29 */     SellerManager.PLAYER_MEMBERS_HASH_MAP.put(this.player, this);
/* 30 */     this.inventory = Bukkit.createInventory((InventoryHolder)this.player, 27, LandsClans.getSellerItems().getString("title"));
/* 31 */     Bukkit.getScheduler().runTaskAsynchronously((Plugin)LandsClans.getInstance(), () -> {
/*    */           int[] ints = { 
/*    */               0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 
/*    */               10, 16, 17, 18, 19, 20, 21, 22, 23, 24, 
/*    */               25, 26 };
/*    */           
/*    */           ItemStack itemStack = (new ItemBuilder(LandsClans.getItems(), "items.panel")).build();
/*    */           
/*    */           for (int i : ints) {
/*    */             this.inventory.setItem(i, itemStack);
/*    */           }
/*    */           
/*    */           ItemStack item = (new ItemBuilder(LandsClans.getSellerItems(), "items.item1")).build();
/*    */           
/*    */           item = ItemManager.setTag((JavaPlugin)LandsClans.getInstance(), item, "sellerItem", "" + LandsClans.getSellerItems().getString("items.item1.give"));
/*    */           
/*    */           this.inventory.setItem(11, item);
/*    */           
/*    */           item = (new ItemBuilder(LandsClans.getSellerItems(), "items.item2")).build();
/*    */           
/*    */           item = ItemManager.setTag((JavaPlugin)LandsClans.getInstance(), item, "sellerItem", "" + LandsClans.getSellerItems().getString("items.item2.give"));
/*    */           
/*    */           this.inventory.setItem(12, item);
/*    */           item = (new ItemBuilder(LandsClans.getSellerItems(), "items.item3")).build();
/*    */           item = ItemManager.setTag((JavaPlugin)LandsClans.getInstance(), item, "sellerItem", "" + LandsClans.getSellerItems().getString("items.item3.give"));
/*    */           this.inventory.setItem(13, item);
/*    */           item = (new ItemBuilder(LandsClans.getSellerItems(), "items.item4")).build();
/*    */           item = ItemManager.setTag((JavaPlugin)LandsClans.getInstance(), item, "sellerItem", "" + LandsClans.getSellerItems().getString("items.item4.give"));
/*    */           this.inventory.setItem(14, item);
/*    */           item = (new ItemBuilder(LandsClans.getSellerItems(), "items.item5")).build();
/*    */           item = ItemManager.setTag((JavaPlugin)LandsClans.getInstance(), item, "sellerItem", "" + LandsClans.getSellerItems().getString("items.item5.give"));
/*    */           this.inventory.setItem(15, item);
/*    */           this.inventory.setItem(4, (new ItemBuilder(LandsClans.getItems(), "items.back")).build());
/*    */         });
/* 65 */     this.player.openInventory(this.inventory);
/* 66 */     if (!getPlayer().hasMetadata("sellerMenu") || !MembersManager.PLAYER_MEMBERS_HASH_MAP.containsKey(this.player)) {
/* 67 */       getPlayer().setMetadata("sellerMenu", (MetadataValue)new FixedMetadataValue((Plugin)LandsClans.getInstance(), this.player));
/* 68 */       SellerManager.PLAYER_MEMBERS_HASH_MAP.put(this.player, this);
/*    */     } 
/*    */   }
/*    */   
/*    */   public Player getPlayer() {
/* 73 */     return this.player;
/*    */   }
/*    */   
/*    */   public void setPlayer(Player player) {
/* 77 */     this.player = player;
/*    */   }
/*    */   
/*    */   public Clan getClan() {
/* 81 */     return this.clan;
/*    */   }
/*    */   
/*    */   public void setClan(Clan clan) {
/* 85 */     this.clan = clan;
/*    */   }
/*    */   
/*    */   public Inventory getInventory() {
/* 89 */     return this.inventory;
/*    */   }
/*    */   
/*    */   public void setInventory(Inventory inventory) {
/* 93 */     this.inventory = inventory;
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/clan/model/seller/SellerMenu.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */