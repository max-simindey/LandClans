/*     */ package ru.landsproject.api.inventoryapi.bukkit;
/*     */ 
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.Optional;
/*     */ import org.bukkit.entity.Player;
/*     */ import org.bukkit.event.Event;
/*     */ import org.bukkit.event.inventory.InventoryCloseEvent;
/*     */ import org.bukkit.event.inventory.InventoryType;
/*     */ import org.bukkit.inventory.Inventory;
/*     */ import ru.landsproject.api.inventoryapi.bukkit.content.InventoryContents;
/*     */ import ru.landsproject.api.inventoryapi.bukkit.content.InventoryProvider;
/*     */ import ru.landsproject.api.inventoryapi.bukkit.opener.InventoryOpener;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class BasicInventory
/*     */ {
/*     */   private String id;
/*     */   private String title;
/*     */   private InventoryType type;
/*     */   private int rows;
/*     */   private int columns;
/*     */   private boolean closeable;
/*     */   private InventoryProvider provider;
/*     */   private BasicInventory parent;
/*     */   private List<InventoryListener<? extends Event>> listeners;
/*     */   private InventoryManager manager;
/*     */   
/*     */   private BasicInventory(InventoryManager manager) {
/*  32 */     this.manager = manager;
/*     */   }
/*     */   public Inventory open(Player player) {
/*  35 */     return open(player, 0);
/*     */   } public Inventory open(Player player, int page) {
/*  37 */     Optional<BasicInventory> oldInv = this.manager.getInventory(player);
/*     */     
/*  39 */     oldInv.ifPresent(inv -> {
/*     */           inv.getListeners().stream().filter(()).forEach(());
/*     */ 
/*     */ 
/*     */           
/*     */           this.manager.setInventory(player, null);
/*     */         });
/*     */ 
/*     */     
/*  48 */     InventoryContents.Impl impl = new InventoryContents.Impl(this, player.getUniqueId());
/*  49 */     impl.pagination().page(page);
/*     */     
/*  51 */     this.manager.setContents(player, (InventoryContents)impl);
/*     */     
/*     */     try {
/*  54 */       this.provider.init(player, (InventoryContents)impl);
/*     */ 
/*     */       
/*  57 */       if (!this.manager.getContents(player).equals(Optional.of(impl))) {
/*  58 */         return null;
/*     */       }
/*     */ 
/*     */       
/*  62 */       InventoryOpener opener = this.manager.findOpener(this.type).<Throwable>orElseThrow(() -> new IllegalStateException("No opener found for the inventory type " + this.type.name()));
/*  63 */       Inventory handle = opener.open(this, player);
/*     */       
/*  65 */       this.manager.setInventory(player, this);
/*     */       
/*  67 */       return handle;
/*  68 */     } catch (Exception e) {
/*  69 */       this.manager.handleInventoryOpenError(this, player, e);
/*  70 */       return null;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void close(Player player) {
/*  76 */     this.listeners.stream()
/*  77 */       .filter(listener -> (listener.getType() == InventoryCloseEvent.class))
/*  78 */       .forEach(listener -> listener.accept(new InventoryCloseEvent(player.getOpenInventory())));
/*     */ 
/*     */     
/*  81 */     this.manager.setInventory(player, null);
/*  82 */     player.closeInventory();
/*     */     
/*  84 */     this.manager.setContents(player, null);
/*     */   }
/*     */   
/*  87 */   public String getId() { return this.id; }
/*  88 */   public String getTitle() { return this.title; }
/*  89 */   public InventoryType getType() { return this.type; }
/*  90 */   public int getRows() { return this.rows; } public int getColumns() {
/*  91 */     return this.columns;
/*     */   }
/*  93 */   public boolean isCloseable() { return this.closeable; } public void setCloseable(boolean closeable) {
/*  94 */     this.closeable = closeable;
/*     */   }
/*  96 */   public InventoryProvider getProvider() { return this.provider; } public Optional<BasicInventory> getParent() {
/*  97 */     return Optional.ofNullable(this.parent);
/*     */   } public InventoryManager getManager() {
/*  99 */     return this.manager;
/*     */   } List<InventoryListener<? extends Event>> getListeners() {
/* 101 */     return this.listeners;
/*     */   } public static Builder builder() {
/* 103 */     return new Builder();
/*     */   }
/*     */   
/*     */   public static final class Builder {
/* 107 */     private String id = "unknown";
/* 108 */     private String title = "";
/* 109 */     private InventoryType type = InventoryType.CHEST;
/* 110 */     private int rows = 6; private int columns = 9;
/*     */     
/*     */     private boolean closeable = true;
/*     */     
/*     */     private InventoryManager manager;
/*     */     private InventoryProvider provider;
/*     */     private BasicInventory parent;
/* 117 */     private List<InventoryListener<? extends Event>> listeners = new ArrayList<>();
/*     */ 
/*     */ 
/*     */     
/*     */     public Builder id(String id) {
/* 122 */       this.id = id;
/* 123 */       return this;
/*     */     }
/*     */     
/*     */     public Builder title(String title) {
/* 127 */       this.title = title;
/* 128 */       return this;
/*     */     }
/*     */     
/*     */     public Builder type(InventoryType type) {
/* 132 */       this.type = type;
/* 133 */       return this;
/*     */     }
/*     */     
/*     */     public Builder size(int rows, int columns) {
/* 137 */       this.rows = rows;
/* 138 */       this.columns = columns;
/* 139 */       return this;
/*     */     }
/*     */     
/*     */     public Builder closeable(boolean closeable) {
/* 143 */       this.closeable = closeable;
/* 144 */       return this;
/*     */     }
/*     */     
/*     */     public Builder provider(InventoryProvider provider) {
/* 148 */       this.provider = provider;
/* 149 */       return this;
/*     */     }
/*     */     
/*     */     public Builder parent(BasicInventory parent) {
/* 153 */       this.parent = parent;
/* 154 */       return this;
/*     */     }
/*     */     
/*     */     public Builder listener(InventoryListener<? extends Event> listener) {
/* 158 */       this.listeners.add(listener);
/* 159 */       return this;
/*     */     }
/*     */     
/*     */     public Builder manager(InventoryManager manager) {
/* 163 */       this.manager = manager;
/* 164 */       return this;
/*     */     }
/*     */     
/*     */     public BasicInventory build() {
/* 168 */       if (this.provider == null)
/* 169 */         throw new IllegalStateException("The provider of the BasicInventory.Builder must be set."); 
/* 170 */       if (this.manager == null)
/* 171 */         throw new IllegalStateException("The manager of the BasicInventory.Builder must be set."); 
/* 172 */       InventoryManager manager = this.manager;
/*     */       
/* 174 */       BasicInventory inv = new BasicInventory(manager);
/* 175 */       inv.id = this.id;
/* 176 */       inv.title = this.title;
/* 177 */       inv.type = this.type;
/* 178 */       inv.rows = this.rows;
/* 179 */       inv.columns = this.columns;
/* 180 */       inv.closeable = this.closeable;
/* 181 */       inv.provider = this.provider;
/* 182 */       inv.parent = this.parent;
/* 183 */       inv.listeners = this.listeners;
/*     */       
/* 185 */       return inv;
/*     */     }
/*     */   }
/*     */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/inventoryapi/bukkit/BasicInventory.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */