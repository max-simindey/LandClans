/*     */ package ru.landsproject.clan.model.members;
/*     */ 
/*     */ import com.google.common.cache.Cache;
/*     */ import com.google.common.cache.CacheBuilder;
/*     */ import java.util.HashMap;
/*     */ import java.util.concurrent.TimeUnit;
/*     */ import org.bukkit.Bukkit;
/*     */ import org.bukkit.Material;
/*     */ import org.bukkit.entity.Player;
/*     */ import org.bukkit.event.EventHandler;
/*     */ import org.bukkit.event.Listener;
/*     */ import org.bukkit.event.inventory.ClickType;
/*     */ import org.bukkit.event.inventory.InventoryClickEvent;
/*     */ import org.bukkit.event.inventory.InventoryCloseEvent;
/*     */ import org.bukkit.event.inventory.InventoryType;
/*     */ import org.bukkit.event.player.PlayerKickEvent;
/*     */ import org.bukkit.event.player.PlayerQuitEvent;
/*     */ import org.bukkit.inventory.ItemStack;
/*     */ import org.bukkit.plugin.Plugin;
/*     */ import org.bukkit.plugin.java.JavaPlugin;
/*     */ import ru.landsproject.api.configuration.ItemManager;
/*     */ import ru.landsproject.clan.LandsClans;
/*     */ import ru.landsproject.clan.model.ClanPermission;
/*     */ import ru.landsproject.clan.model.main.Menu;
/*     */ import ru.landsproject.clan.model.manager.ClanController;
/*     */ 
/*     */ public class MembersManager
/*     */   implements Listener {
/*  29 */   public static final HashMap<Player, Members> PLAYER_MEMBERS_HASH_MAP = new HashMap<>();
/*     */   
/*     */   @EventHandler
/*     */   public void onQuit(PlayerQuitEvent e) {
/*  33 */     Player player = e.getPlayer();
/*  34 */     if (player.hasMetadata("membersEditor")) {
/*  35 */       player.removeMetadata("membersEditor", (Plugin)LandsClans.getInstance());
/*  36 */       PLAYER_MEMBERS_HASH_MAP.remove(player);
/*     */     } 
/*     */   }
/*     */   
/*     */   @EventHandler
/*     */   public void onKick(PlayerKickEvent e) {
/*  42 */     Player player = e.getPlayer();
/*  43 */     if (player.hasMetadata("membersEditor")) {
/*  44 */       player.removeMetadata("membersEditor", (Plugin)LandsClans.getInstance());
/*  45 */       PLAYER_MEMBERS_HASH_MAP.remove(player);
/*     */     } 
/*     */   }
/*     */   
/*     */   @EventHandler
/*     */   public void onClose(InventoryCloseEvent e) {
/*  51 */     Player player = (Player)e.getPlayer();
/*  52 */     if (player.hasMetadata("membersEditor")) {
/*  53 */       player.removeMetadata("membersEditor", (Plugin)LandsClans.getInstance());
/*  54 */       PLAYER_MEMBERS_HASH_MAP.remove(player);
/*     */     } 
/*     */   }
/*     */   
/*     */   @EventHandler
/*     */   public void onClick(InventoryClickEvent e) {
/*  60 */     if (!(e.getWhoClicked() instanceof Player)) {
/*     */       return;
/*     */     }
/*  63 */     Player player = (Player)e.getWhoClicked();
/*     */     
/*  65 */     if (!player.hasMetadata("membersEditor")) {
/*     */       return;
/*     */     }
/*  68 */     e.setCancelled(true);
/*     */     
/*  70 */     if (e.getCurrentItem() == null) {
/*     */       return;
/*     */     }
/*  73 */     Bukkit.getScheduler().runTaskAsynchronously((Plugin)LandsClans.getInstance(), () -> {
/*     */           ItemStack itemStack = e.getCurrentItem();
/*     */           if (itemStack == null) {
/*     */             return;
/*     */           }
/*     */           if (itemStack.getType() == Material.AIR) {
/*     */             return;
/*     */           }
/*     */           Members menu = PLAYER_MEMBERS_HASH_MAP.get(player);
/*     */           if (menu == null) {
/*     */             return;
/*     */           }
/*     */           if (ItemManager.hasTag((JavaPlugin)LandsClans.getInstance(), itemStack, "next")) {
/*     */             if (menu.getMap().containsKey(Integer.valueOf(menu.getPage().intValue() + 1))) {
/*     */               menu.open(Integer.valueOf(menu.getPage().intValue() + 1));
/*     */             }
/*     */           } else if (ItemManager.hasTag((JavaPlugin)LandsClans.getInstance(), itemStack, "back")) {
/*     */             menu.open(Integer.valueOf(menu.getPage().intValue() - 1));
/*     */           } 
/*     */           if (e.getSlot() == 4 && e.getClickedInventory().getType() == InventoryType.CHEST) {
/*     */             e.setCancelled(true);
/*     */             Bukkit.getScheduler().runTaskAsynchronously((Plugin)LandsClans.getInstance(), () -> {});
/*     */           } 
/*     */           String tag = ItemManager.getTag((JavaPlugin)LandsClans.getInstance(), itemStack, "memberPlayer");
/*     */           if (tag != null)
/*     */             switch (e.getClick()) {
/*     */               case RIGHT:
/*     */                 menu.setSelected(menu.getSelected() + 1);
/*     */                 if (menu.getSelected() > (ClanPermission.values()).length)
/*     */                   menu.setSelected(1); 
/*     */                 menu.update();
/*     */                 break;
/*     */               case LEFT:
/*     */                 if (menu.getClan() == null)
/*     */                   return; 
/*     */                 if (playerCooldownToggle.getIfPresent(player) != null) {
/*     */                   LandsClans.getInstance().sendMessageWithPrefix(player, LandsClans.getInstance().getMessager().getString("cooldown.members"));
/*     */                   return;
/*     */                 } 
/*     */                 playerCooldownToggle.put(player, Boolean.valueOf(true));
/*     */                 if (ClanController.getClanOwner(menu.getClan()).getPlayer().equals(tag))
/*     */                   return; 
/*     */                 if (ClanController.hasPermission(player, ClanPermission.EDIT_PERMISSIONS)) {
/*     */                   ClanPermission clanPermission = ClanPermission.values()[menu.getSelected() - 1];
/*     */                   if (ClanController.hasPermission(tag, clanPermission)) {
/*     */                     ClanController.removePermission(menu.getClan(), tag, clanPermission);
/*     */                   } else {
/*     */                     ClanController.addPermission(menu.getClan(), tag, clanPermission);
/*     */                   } 
/*     */                   menu.update();
/*     */                 } 
/*     */                 break;
/*     */             }  
/*     */         });
/*     */   }
/*     */   
/* 129 */   public static Cache<Player, Boolean> playerCooldownToggle = CacheBuilder.newBuilder()
/* 130 */     .expireAfterWrite(3L, TimeUnit.SECONDS)
/* 131 */     .build();
/*     */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/clan/model/members/MembersManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */