/*    */ package ru.landsproject.clan.model.main;
/*    */ 
/*    */ import java.util.HashMap;
/*    */ import org.bukkit.entity.Player;
/*    */ import org.bukkit.event.EventHandler;
/*    */ import org.bukkit.event.EventPriority;
/*    */ import org.bukkit.event.Listener;
/*    */ import org.bukkit.event.inventory.InventoryClickEvent;
/*    */ import org.bukkit.event.inventory.InventoryCloseEvent;
/*    */ import org.bukkit.event.inventory.InventoryType;
/*    */ import org.bukkit.event.player.PlayerKickEvent;
/*    */ import org.bukkit.event.player.PlayerQuitEvent;
/*    */ import org.bukkit.plugin.Plugin;
/*    */ import ru.landsproject.clan.LandsClans;
/*    */ import ru.landsproject.clan.model.ClanPermission;
/*    */ import ru.landsproject.clan.model.glow.GlowMenu;
/*    */ import ru.landsproject.clan.model.manager.ClanController;
/*    */ import ru.landsproject.clan.model.members.Members;
/*    */ import ru.landsproject.clan.model.rewards.Rewards;
/*    */ import ru.landsproject.clan.model.storage.Storage;
/*    */ 
/*    */ 
/*    */ public class MenuManager
/*    */   implements Listener
/*    */ {
/* 26 */   public static final HashMap<Player, Menu> MENU_HASH_MAP = new HashMap<>();
/*    */   
/*    */   @EventHandler
/*    */   private void onQuit(PlayerQuitEvent e) {
/* 30 */     Player player = e.getPlayer();
/* 31 */     if (player.hasMetadata("mainMenu")) {
/* 32 */       player.removeMetadata("mainMenu", (Plugin)LandsClans.getInstance());
/* 33 */       MENU_HASH_MAP.remove(player);
/*    */     } 
/*    */   }
/*    */   
/*    */   @EventHandler
/*    */   private void onKick(PlayerKickEvent e) {
/* 39 */     Player player = e.getPlayer();
/* 40 */     if (player.hasMetadata("mainMenu")) {
/* 41 */       player.removeMetadata("mainMenu", (Plugin)LandsClans.getInstance());
/* 42 */       MENU_HASH_MAP.remove(player);
/*    */     } 
/*    */   }
/*    */   
/*    */   @EventHandler
/*    */   private void onClose(InventoryCloseEvent e) {
/* 48 */     Player player = (Player)e.getPlayer();
/* 49 */     if (player.hasMetadata("mainMenu")) {
/* 50 */       player.removeMetadata("mainMenu", (Plugin)LandsClans.getInstance());
/* 51 */       MENU_HASH_MAP.remove(player);
/*    */     } 
/*    */   }
/*    */   
/*    */   @EventHandler(priority = EventPriority.LOWEST)
/*    */   public void onClick(InventoryClickEvent e) {
/* 57 */     if (!(e.getWhoClicked() instanceof Player))
/*    */       return; 
/* 59 */     Player player = (Player)e.getWhoClicked();
/* 60 */     if (!player.hasMetadata("mainMenu"))
/*    */       return; 
/* 62 */     e.setCancelled(true);
/* 63 */     if (e.getCurrentItem() == null)
/*    */       return; 
/* 65 */     Menu menu = MENU_HASH_MAP.get(player);
/* 66 */     int slot = e.getSlot();
/* 67 */     if (slot == 34 && e.getClickedInventory().getType() == InventoryType.CHEST) {
/* 68 */       Storage storage = new Storage(player, menu.getClan());
/* 69 */       storage.open();
/*    */     } 
/* 71 */     if (slot == 11 && e.getClickedInventory().getType() == InventoryType.CHEST) {
/* 72 */       Members members = new Members(player, menu.getClan());
/*    */     }
/* 74 */     if (slot == 12 && e.getClickedInventory().getType() == InventoryType.CHEST) {
/* 75 */       new Rewards(player, menu.getClan());
/*    */     }
/* 77 */     if (slot == 14 && e.getClickedInventory().getType() == InventoryType.CHEST) {
/* 78 */       if (player.hasPermission("clan.command.glow")) { LandsClans.getInstance().getClanManager(); if (ClanController.hasClan(player) && ClanController.hasPermission(player, ClanPermission.CLAN_GLOW)) {
/*    */           
/* 80 */           GlowMenu glowMenu = new GlowMenu(player, menu.getClan());
/* 81 */           glowMenu.init(); return;
/*    */         }  }
/*    */       
/* 84 */       LandsClans.getInstance().sendMessageWithPrefix(player, LandsClans.getInstance().getMessager().getString("noPermission"));
/*    */     } 
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/clan/model/main/MenuManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */