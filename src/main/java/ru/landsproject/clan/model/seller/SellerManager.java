/*    */ package ru.landsproject.clan.model.seller;
/*    */ 
/*    */ import java.util.HashMap;
/*    */ import org.bukkit.entity.Player;
/*    */ import org.bukkit.event.EventHandler;
/*    */ import org.bukkit.event.Listener;
/*    */ import org.bukkit.event.inventory.InventoryClickEvent;
/*    */ import org.bukkit.event.inventory.InventoryCloseEvent;
/*    */ import org.bukkit.event.inventory.InventoryType;
/*    */ import org.bukkit.event.player.PlayerKickEvent;
/*    */ import org.bukkit.event.player.PlayerQuitEvent;
/*    */ import org.bukkit.inventory.ItemStack;
/*    */ import org.bukkit.plugin.Plugin;
/*    */ import org.bukkit.plugin.java.JavaPlugin;
/*    */ import ru.landsproject.api.configuration.ItemManager;
/*    */ import ru.landsproject.clan.LandsClans;
/*    */ import ru.landsproject.clan.model.rewards.RewardController;
/*    */ import ru.landsproject.clan.model.rewards.Rewards;
/*    */ 
/*    */ public class SellerManager
/*    */   implements Listener
/*    */ {
/* 23 */   public static final HashMap<Player, SellerMenu> PLAYER_MEMBERS_HASH_MAP = new HashMap<>();
/*    */   
/*    */   @EventHandler
/*    */   public void onQuit(PlayerQuitEvent e) {
/* 27 */     Player player = e.getPlayer();
/* 28 */     if (player.hasMetadata("sellerMenu")) {
/* 29 */       player.removeMetadata("sellerMenu", (Plugin)LandsClans.getInstance());
/* 30 */       PLAYER_MEMBERS_HASH_MAP.remove(player);
/*    */     } 
/*    */   }
/*    */   
/*    */   @EventHandler
/*    */   public void onKick(PlayerKickEvent e) {
/* 36 */     Player player = e.getPlayer();
/* 37 */     if (player.hasMetadata("sellerMenu")) {
/* 38 */       player.removeMetadata("sellerMenu", (Plugin)LandsClans.getInstance());
/* 39 */       PLAYER_MEMBERS_HASH_MAP.remove(player);
/*    */     } 
/*    */   }
/*    */   
/*    */   @EventHandler
/*    */   public void onClose(InventoryCloseEvent e) {
/* 45 */     Player player = (Player)e.getPlayer();
/* 46 */     if (player.hasMetadata("sellerMenu")) {
/* 47 */       player.removeMetadata("sellerMenu", (Plugin)LandsClans.getInstance());
/* 48 */       PLAYER_MEMBERS_HASH_MAP.remove(player);
/*    */     } 
/*    */   }
/*    */   
/*    */   @EventHandler
/*    */   public void onClick(InventoryClickEvent e) {
/* 54 */     if (!(e.getWhoClicked() instanceof Player))
/*    */       return; 
/* 56 */     Player player = (Player)e.getWhoClicked();
/* 57 */     if (!player.hasMetadata("sellerMenu"))
/*    */       return; 
/* 59 */     e.setCancelled(true);
/* 60 */     if (e.getCurrentItem() == null) {
/*    */       return;
/*    */     }
/* 63 */     ItemStack itemStack = e.getCurrentItem();
/* 64 */     SellerMenu sellerMenu = PLAYER_MEMBERS_HASH_MAP.get(player);
/* 65 */     String tag = ItemManager.getTag((JavaPlugin)LandsClans.getInstance(), itemStack, "sellerItem");
/* 66 */     if (e.getSlot() == 4 && e.getClickedInventory().getType() == InventoryType.CHEST) {
/* 67 */       e.setCancelled(true);
/* 68 */       new Rewards(player, sellerMenu.getClan());
/*    */     } 
/* 70 */     if (tag != null) {
/* 71 */       int money = Integer.parseInt(tag);
/* 72 */       for (ItemStack item : player.getInventory().getContents()) {
/* 73 */         if (item != null && 
/* 74 */           item.getType().equals(itemStack.getType())) {
/* 75 */           LandsClans.getInstance().sendMessageWithPrefix(player, LandsClans.getSellerItems().getString("messages.success").replace("<name>", item.getType().name()).replace("<size>", money + ""));
/* 76 */           item.setAmount(item.getAmount() - 1);
/* 77 */           RewardController.addExp(sellerMenu.getClan(), Long.valueOf(money));
/*    */           return;
/*    */         } 
/*    */       } 
/* 81 */       LandsClans.getInstance().sendMessageWithPrefix(player, LandsClans.getSellerItems().getString("messages.absentItem"));
/*    */     } 
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/clan/model/seller/SellerManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */