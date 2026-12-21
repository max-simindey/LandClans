/*     */ package ru.landsproject.api.inventoryapi.bukkit;
/*     */ 
/*     */ import java.util.ArrayList;
/*     */ import java.util.Arrays;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Optional;
/*     */ import java.util.UUID;
/*     */ import java.util.logging.Level;
/*     */ import org.bukkit.Bukkit;
/*     */ import org.bukkit.entity.Player;
/*     */ import org.bukkit.event.EventHandler;
/*     */ import org.bukkit.event.EventPriority;
/*     */ import org.bukkit.event.Listener;
/*     */ import org.bukkit.event.inventory.ClickType;
/*     */ import org.bukkit.event.inventory.InventoryAction;
/*     */ import org.bukkit.event.inventory.InventoryClickEvent;
/*     */ import org.bukkit.event.inventory.InventoryCloseEvent;
/*     */ import org.bukkit.event.inventory.InventoryDragEvent;
/*     */ import org.bukkit.event.inventory.InventoryOpenEvent;
/*     */ import org.bukkit.event.inventory.InventoryType;
/*     */ import org.bukkit.event.player.PlayerQuitEvent;
/*     */ import org.bukkit.event.server.PluginDisableEvent;
/*     */ import org.bukkit.inventory.Inventory;
/*     */ import org.bukkit.plugin.Plugin;
/*     */ import org.bukkit.plugin.PluginManager;
/*     */ import org.bukkit.plugin.java.JavaPlugin;
/*     */ import org.bukkit.scheduler.BukkitRunnable;
/*     */ import ru.landsproject.api.inventoryapi.bukkit.content.InventoryContents;
/*     */ import ru.landsproject.api.inventoryapi.bukkit.opener.ChestInventoryOpener;
/*     */ import ru.landsproject.api.inventoryapi.bukkit.opener.InventoryOpener;
/*     */ import ru.landsproject.api.inventoryapi.bukkit.opener.SpecialInventoryOpener;
/*     */ 
/*     */ 
/*     */ public class InventoryManager
/*     */ {
/*     */   private JavaPlugin plugin;
/*     */   private PluginManager pluginManager;
/*     */   private Map<UUID, BasicInventory> inventories;
/*     */   private Map<UUID, InventoryContents> contents;
/*     */   private List<InventoryOpener> defaultOpeners;
/*     */   private List<InventoryOpener> openers;
/*     */   
/*     */   public InventoryManager(JavaPlugin plugin) {
/*  47 */     this.plugin = plugin;
/*  48 */     this.pluginManager = Bukkit.getPluginManager();
/*     */     
/*  50 */     this.inventories = new HashMap<>();
/*  51 */     this.contents = new HashMap<>();
/*     */     
/*  53 */     this.defaultOpeners = Arrays.asList(new InventoryOpener[] { (InventoryOpener)new ChestInventoryOpener(), (InventoryOpener)new SpecialInventoryOpener() });
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  58 */     this.openers = new ArrayList<>();
/*     */   }
/*     */   
/*     */   public void init() {
/*  62 */     this.pluginManager.registerEvents(new InvListener(), (Plugin)this.plugin);
/*     */     
/*  64 */     (new InvTask()).runTaskTimer((Plugin)this.plugin, 1L, 1L);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Optional<InventoryOpener> findOpener(InventoryType type) {
/*  70 */     Optional<InventoryOpener> opInv = this.openers.stream().filter(opener -> opener.supports(type)).findAny();
/*     */     
/*  72 */     if (!opInv.isPresent())
/*     */     {
/*     */       
/*  75 */       opInv = this.defaultOpeners.stream().filter(opener -> opener.supports(type)).findAny();
/*     */     }
/*     */     
/*  78 */     return opInv;
/*     */   }
/*     */   
/*     */   public void registerOpeners(InventoryOpener... openers) {
/*  82 */     this.openers.addAll(Arrays.asList(openers));
/*     */   }
/*     */   
/*     */   public List<Player> getOpenedPlayers(BasicInventory inv) {
/*  86 */     List<Player> list = new ArrayList<>();
/*     */     
/*  88 */     this.inventories.forEach((player, playerInv) -> {
/*     */           if (inv.equals(playerInv)) {
/*     */             list.add(Bukkit.getPlayer(player));
/*     */           }
/*     */         });
/*  93 */     return list;
/*     */   }
/*     */   
/*     */   public Optional<BasicInventory> getInventory(Player p) {
/*  97 */     return Optional.ofNullable(this.inventories.get(p.getUniqueId()));
/*     */   }
/*     */   
/*     */   protected void setInventory(Player p, BasicInventory inv) {
/* 101 */     if (inv == null) {
/* 102 */       this.inventories.remove(p.getUniqueId());
/*     */     } else {
/* 104 */       this.inventories.put(p.getUniqueId(), inv);
/*     */     } 
/*     */   }
/*     */   public Optional<InventoryContents> getContents(Player p) {
/* 108 */     return Optional.ofNullable(this.contents.get(p.getUniqueId()));
/*     */   }
/*     */   
/*     */   protected void setContents(Player p, InventoryContents contents) {
/* 112 */     if (contents == null) {
/* 113 */       this.contents.remove(p.getUniqueId());
/*     */     } else {
/* 115 */       this.contents.put(p.getUniqueId(), contents);
/*     */     } 
/*     */   }
/*     */   public void handleInventoryOpenError(BasicInventory inventory, Player player, Exception exception) {
/* 119 */     inventory.close(player);
/*     */     
/* 121 */     Bukkit.getLogger().log(Level.SEVERE, "Error while opening BasicInventory:", exception);
/*     */   }
/*     */   
/*     */   public void handleInventoryUpdateError(BasicInventory inventory, Player player, Exception exception) {
/* 125 */     inventory.close(player);
/*     */     
/* 127 */     Bukkit.getLogger().log(Level.SEVERE, "Error while updating BasicInventory:", exception);
/*     */   }
/*     */   
/*     */   class InvListener
/*     */     implements Listener
/*     */   {
/*     */     @EventHandler(priority = EventPriority.LOW)
/*     */     public void onInventoryClick(InventoryClickEvent e) {
/* 135 */       Player p = (Player)e.getWhoClicked();
/*     */       
/* 137 */       if (!InventoryManager.this.inventories.containsKey(p.getUniqueId())) {
/*     */         return;
/*     */       }
/*     */       
/* 141 */       Inventory clickedInventory = e.getClickedInventory();
/* 142 */       if (clickedInventory == p.getOpenInventory().getBottomInventory()) {
/* 143 */         if (e.getAction() == InventoryAction.COLLECT_TO_CURSOR || e.getAction() == InventoryAction.MOVE_TO_OTHER_INVENTORY) {
/* 144 */           e.setCancelled(true);
/*     */           
/*     */           return;
/*     */         } 
/* 148 */         if (e.getAction() == InventoryAction.NOTHING && e.getClick() != ClickType.MIDDLE) {
/* 149 */           e.setCancelled(true);
/*     */           
/*     */           return;
/*     */         } 
/*     */       } 
/* 154 */       if (clickedInventory == p.getOpenInventory().getTopInventory()) {
/* 155 */         e.setCancelled(true);
/*     */         
/* 157 */         int row = e.getSlot() / 9;
/* 158 */         int column = e.getSlot() % 9;
/*     */         
/* 160 */         if (row < 0 || column < 0) {
/*     */           return;
/*     */         }
/* 163 */         BasicInventory inv = InventoryManager.this.inventories.get(p.getUniqueId());
/*     */         
/* 165 */         if (row >= inv.getRows() || column >= inv.getColumns()) {
/*     */           return;
/*     */         }
/* 168 */         inv.getListeners().stream()
/* 169 */           .filter(listener -> (listener.getType() == InventoryClickEvent.class))
/* 170 */           .forEach(listener -> listener.accept(e));
/*     */         
/* 172 */         ((InventoryContents)InventoryManager.this.contents.get(p.getUniqueId())).get(row, column).ifPresent(item -> item.run(e));
/*     */         
/* 174 */         p.updateInventory();
/*     */       } 
/*     */     }
/*     */     
/*     */     @EventHandler(priority = EventPriority.LOW)
/*     */     public void onInventoryDrag(InventoryDragEvent e) {
/* 180 */       Player p = (Player)e.getWhoClicked();
/*     */       
/* 182 */       if (!InventoryManager.this.inventories.containsKey(p.getUniqueId())) {
/*     */         return;
/*     */       }
/* 185 */       BasicInventory inv = InventoryManager.this.inventories.get(p.getUniqueId());
/*     */       
/* 187 */       for (Iterator<Integer> iterator = e.getRawSlots().iterator(); iterator.hasNext(); ) { int slot = ((Integer)iterator.next()).intValue();
/* 188 */         if (slot >= p.getOpenInventory().getTopInventory().getSize()) {
/*     */           continue;
/*     */         }
/* 191 */         e.setCancelled(true); }
/*     */ 
/*     */ 
/*     */       
/* 195 */       inv.getListeners().stream()
/* 196 */         .filter(listener -> (listener.getType() == InventoryDragEvent.class))
/* 197 */         .forEach(listener -> listener.accept(e));
/*     */     }
/*     */     
/*     */     @EventHandler(priority = EventPriority.LOW)
/*     */     public void onInventoryOpen(InventoryOpenEvent e) {
/* 202 */       Player p = (Player)e.getPlayer();
/*     */       
/* 204 */       if (!InventoryManager.this.inventories.containsKey(p.getUniqueId())) {
/*     */         return;
/*     */       }
/* 207 */       BasicInventory inv = InventoryManager.this.inventories.get(p.getUniqueId());
/*     */       
/* 209 */       inv.getListeners().stream()
/* 210 */         .filter(listener -> (listener.getType() == InventoryOpenEvent.class))
/* 211 */         .forEach(listener -> listener.accept(e));
/*     */     }
/*     */     
/*     */     @EventHandler(priority = EventPriority.LOW)
/*     */     public void onInventoryClose(InventoryCloseEvent e) {
/* 216 */       Player p = (Player)e.getPlayer();
/*     */       
/* 218 */       if (!InventoryManager.this.inventories.containsKey(p.getUniqueId())) {
/*     */         return;
/*     */       }
/* 221 */       BasicInventory inv = InventoryManager.this.inventories.get(p.getUniqueId());
/*     */       
/* 223 */       inv.getListeners().stream()
/* 224 */         .filter(listener -> (listener.getType() == InventoryCloseEvent.class))
/* 225 */         .forEach(listener -> listener.accept(e));
/*     */       
/* 227 */       if (inv.isCloseable()) {
/* 228 */         e.getInventory().clear();
/*     */         
/* 230 */         InventoryManager.this.inventories.remove(p.getUniqueId());
/* 231 */         InventoryManager.this.contents.remove(p.getUniqueId());
/*     */       } else {
/* 233 */         Bukkit.getScheduler().runTask((Plugin)InventoryManager.this.plugin, () -> p.openInventory(e.getInventory()));
/*     */       } 
/*     */     }
/*     */     @EventHandler(priority = EventPriority.LOW)
/*     */     public void onPlayerQuit(PlayerQuitEvent e) {
/* 238 */       Player p = e.getPlayer();
/*     */       
/* 240 */       if (!InventoryManager.this.inventories.containsKey(p.getUniqueId())) {
/*     */         return;
/*     */       }
/* 243 */       BasicInventory inv = InventoryManager.this.inventories.get(p.getUniqueId());
/*     */       
/* 245 */       inv.getListeners().stream()
/* 246 */         .filter(listener -> (listener.getType() == PlayerQuitEvent.class))
/* 247 */         .forEach(listener -> listener.accept(e));
/*     */       
/* 249 */       InventoryManager.this.inventories.remove(p.getUniqueId());
/* 250 */       InventoryManager.this.contents.remove(p.getUniqueId());
/*     */     }
/*     */     
/*     */     @EventHandler(priority = EventPriority.LOW)
/*     */     public void onPluginDisable(PluginDisableEvent e) {
/* 255 */       (new HashMap<>(InventoryManager.this.inventories)).forEach((player, inv) -> {
/*     */             inv.getListeners().stream().filter(()).forEach(());
/*     */ 
/*     */             
/*     */             inv.close(Bukkit.getPlayer(player));
/*     */           });
/*     */ 
/*     */       
/* 263 */       InventoryManager.this.inventories.clear();
/* 264 */       InventoryManager.this.contents.clear();
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   class InvTask
/*     */     extends BukkitRunnable
/*     */   {
/*     */     public void run() {
/* 273 */       (new HashMap<>(InventoryManager.this.inventories)).forEach((uuid, inv) -> {
/*     */             Player player = Bukkit.getPlayer(uuid);
/*     */             
/*     */             try {
/*     */               inv.getProvider().update(player, InventoryManager.this.contents.get(uuid));
/* 278 */             } catch (Exception e) {
/*     */               InventoryManager.this.handleInventoryUpdateError(inv, player, e);
/*     */             } 
/*     */           });
/*     */     }
/*     */   }
/*     */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/inventoryapi/bukkit/InventoryManager.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */