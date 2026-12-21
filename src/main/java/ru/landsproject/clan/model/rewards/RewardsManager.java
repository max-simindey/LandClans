/*    */ package ru.landsproject.clan.model.rewards;
/*    */ 
/*    */ import java.util.HashMap;
/*    */ import org.bukkit.Bukkit;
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
/*    */ import ru.landsproject.clan.model.main.Menu;
/*    */ import ru.landsproject.clan.model.seller.SellerMenu;
/*    */ 
/*    */ public class RewardsManager implements Listener {
/* 22 */   public static final HashMap<Player, Rewards> PLAYER_REWARDS_HASH_MAP = new HashMap<>();
/*    */   
/*    */   @EventHandler
/*    */   public void onQuit(PlayerQuitEvent e) {
/* 26 */     Player player = e.getPlayer();
/* 27 */     if (player.hasMetadata("rewardsMenu")) {
/* 28 */       player.removeMetadata("rewardsMenu", (Plugin)LandsClans.getInstance());
/* 29 */       PLAYER_REWARDS_HASH_MAP.remove(player);
/*    */     } 
/*    */   }
/*    */   
/*    */   @EventHandler
/*    */   public void onKick(PlayerKickEvent e) {
/* 35 */     Player player = e.getPlayer();
/* 36 */     if (player.hasMetadata("rewardsMenu")) {
/* 37 */       player.removeMetadata("rewardsMenu", (Plugin)LandsClans.getInstance());
/* 38 */       PLAYER_REWARDS_HASH_MAP.remove(player);
/*    */     } 
/*    */   }
/*    */   
/*    */   @EventHandler
/*    */   public void onClose(InventoryCloseEvent e) {
/* 44 */     Player player = (Player)e.getPlayer();
/* 45 */     if (player.hasMetadata("rewardsMenu")) {
/* 46 */       player.removeMetadata("rewardsMenu", (Plugin)LandsClans.getInstance());
/* 47 */       PLAYER_REWARDS_HASH_MAP.remove(player);
/*    */     } 
/*    */   }
/*    */   
/*    */   @EventHandler
/*    */   public void onClick(InventoryClickEvent e) {
/* 53 */     if (!(e.getWhoClicked() instanceof Player))
/*    */       return; 
/* 55 */     Player player = (Player)e.getWhoClicked();
/* 56 */     if (!player.hasMetadata("rewardsMenu"))
/*    */       return; 
/* 58 */     e.setCancelled(true);
/* 59 */     if (e.getCurrentItem() == null) {
/*    */       return;
/*    */     }
/* 62 */     ItemStack itemStack = e.getCurrentItem();
/* 63 */     Rewards menu = PLAYER_REWARDS_HASH_MAP.get(player);
/* 64 */     if (ItemManager.hasTag((JavaPlugin)LandsClans.getInstance(), itemStack, "next")) {
/* 65 */       if (menu.getMap().containsKey(Integer.valueOf(menu.getPage().intValue() + 1)))
/* 66 */         menu.open(Integer.valueOf(menu.getPage().intValue() + 1)); 
/* 67 */     } else if (ItemManager.hasTag((JavaPlugin)LandsClans.getInstance(), itemStack, "back")) {
/* 68 */       menu.open(Integer.valueOf(menu.getPage().intValue() - 1));
/*    */     } 
/* 70 */     if (e.getSlot() == 2 && e.getClickedInventory().getType() == InventoryType.CHEST) {
/* 71 */       e.setCancelled(true);
/* 72 */       Bukkit.getScheduler().runTaskAsynchronously((Plugin)LandsClans.getInstance(), () -> {
/*    */             Menu m = new Menu(player, menu.getClan());
/*    */             m.open();
/*    */           });
/*    */     } 
/* 77 */     if (e.getSlot() == 5 && e.getClickedInventory().getType() == InventoryType.CHEST) {
/* 78 */       e.setCancelled(true);
/* 79 */       SellerMenu sellerMenu = new SellerMenu(player, menu.getClan());
/* 80 */       sellerMenu.open();
/*    */     } 
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/clan/model/rewards/RewardsManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */