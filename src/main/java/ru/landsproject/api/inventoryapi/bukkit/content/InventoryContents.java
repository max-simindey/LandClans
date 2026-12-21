/*     */ package ru.landsproject.api.inventoryapi.bukkit.content;
/*     */ import java.util.HashMap;
/*     */ import java.util.Optional;
/*     */ import java.util.UUID;
/*     */ import org.bukkit.entity.Player;
/*     */ import org.bukkit.inventory.Inventory;
/*     */ import org.bukkit.inventory.ItemStack;
/*     */ import ru.landsproject.api.inventoryapi.bukkit.BasicInventory;
/*     */ import ru.landsproject.api.inventoryapi.bukkit.ClickableItem;
/*     */ 
/*     */ public interface InventoryContents {
/*     */   BasicInventory inventory();
/*     */   
/*     */   Pagination pagination();
/*     */   
/*     */   Optional<SlotIterator> iterator(String paramString);
/*     */   
/*     */   SlotIterator newIterator(String paramString, SlotIterator.Type paramType, int paramInt1, int paramInt2);
/*     */   
/*     */   SlotIterator newIterator(SlotIterator.Type paramType, int paramInt1, int paramInt2);
/*     */   
/*     */   SlotIterator newIterator(String paramString, SlotIterator.Type paramType, SlotPos paramSlotPos);
/*     */   
/*     */   SlotIterator newIterator(SlotIterator.Type paramType, SlotPos paramSlotPos);
/*     */   
/*     */   ClickableItem[][] all();
/*     */   
/*     */   Optional<SlotPos> firstEmpty();
/*     */   
/*     */   Optional<ClickableItem> get(int paramInt1, int paramInt2);
/*     */   
/*     */   Optional<ClickableItem> get(SlotPos paramSlotPos);
/*     */   
/*     */   InventoryContents set(int paramInt1, int paramInt2, ClickableItem paramClickableItem);
/*     */   
/*     */   InventoryContents set(SlotPos paramSlotPos, ClickableItem paramClickableItem);
/*     */   
/*     */   InventoryContents set(int paramInt, ClickableItem paramClickableItem);
/*     */   
/*     */   InventoryContents add(ClickableItem paramClickableItem);
/*     */   
/*     */   InventoryContents fill(ClickableItem paramClickableItem);
/*     */   
/*     */   InventoryContents fillRow(int paramInt, ClickableItem paramClickableItem);
/*     */   
/*     */   InventoryContents fillColumn(int paramInt, ClickableItem paramClickableItem);
/*     */   
/*     */   InventoryContents fillBorders(ClickableItem paramClickableItem);
/*     */   
/*     */   InventoryContents fillRect(int paramInt1, int paramInt2, int paramInt3, int paramInt4, ClickableItem paramClickableItem);
/*     */   
/*     */   InventoryContents fillRect(SlotPos paramSlotPos1, SlotPos paramSlotPos2, ClickableItem paramClickableItem);
/*     */   
/*     */   <T> T property(String paramString);
/*     */   
/*     */   <T> T property(String paramString, T paramT);
/*     */   
/*     */   InventoryContents setProperty(String paramString, Object paramObject);
/*     */   
/*     */   public static class Impl implements InventoryContents {
/*     */     private BasicInventory inv;
/*  62 */     private Pagination pagination = new Pagination.Impl(); private UUID player; private ClickableItem[][] contents;
/*  63 */     private Map<String, SlotIterator> iterators = new HashMap<>();
/*  64 */     private Map<String, Object> properties = new HashMap<>();
/*     */     
/*     */     public Impl(BasicInventory inv, UUID player) {
/*  67 */       this.inv = inv;
/*  68 */       this.player = player;
/*  69 */       this.contents = new ClickableItem[inv.getRows()][inv.getColumns()];
/*     */     }
/*     */ 
/*     */     
/*     */     public InventoryContents set(int slot, ClickableItem item) {
/*  74 */       int row = slot / 9;
/*  75 */       int column = slot % 9;
/*  76 */       if (row >= this.contents.length) {
/*  77 */         return this;
/*     */       }
/*  79 */       if (column >= (this.contents[row]).length) {
/*  80 */         return this;
/*     */       }
/*  82 */       this.contents[row][column] = item;
/*  83 */       update(row, column, (item != null) ? item.getItem() : null);
/*  84 */       return this;
/*     */     }
/*     */     
/*     */     public BasicInventory inventory() {
/*  88 */       return this.inv;
/*     */     }
/*     */     public Pagination pagination() {
/*  91 */       return this.pagination;
/*     */     }
/*     */     
/*     */     public Optional<SlotIterator> iterator(String id) {
/*  95 */       return Optional.ofNullable(this.iterators.get(id));
/*     */     }
/*     */ 
/*     */     
/*     */     public SlotIterator newIterator(String id, SlotIterator.Type type, int startRow, int startColumn) {
/* 100 */       SlotIterator iterator = new SlotIterator.Impl(this, this.inv, type, startRow, startColumn);
/*     */ 
/*     */       
/* 103 */       this.iterators.put(id, iterator);
/* 104 */       return iterator;
/*     */     }
/*     */ 
/*     */     
/*     */     public SlotIterator newIterator(String id, SlotIterator.Type type, SlotPos startPos) {
/* 109 */       return newIterator(id, type, startPos.getRow(), startPos.getColumn());
/*     */     }
/*     */ 
/*     */     
/*     */     public SlotIterator newIterator(SlotIterator.Type type, int startRow, int startColumn) {
/* 114 */       return new SlotIterator.Impl(this, this.inv, type, startRow, startColumn);
/*     */     }
/*     */ 
/*     */     
/*     */     public SlotIterator newIterator(SlotIterator.Type type, SlotPos startPos) {
/* 119 */       return newIterator(type, startPos.getRow(), startPos.getColumn());
/*     */     }
/*     */     
/*     */     public ClickableItem[][] all() {
/* 123 */       return this.contents;
/*     */     }
/*     */     
/*     */     public Optional<SlotPos> firstEmpty() {
/* 127 */       for (int row = 0; row < this.contents.length; row++) {
/* 128 */         for (int column = 0; column < (this.contents[0]).length; column++) {
/* 129 */           if (!get(row, column).isPresent()) {
/* 130 */             return Optional.of(new SlotPos(row, column));
/*     */           }
/*     */         } 
/*     */       } 
/* 134 */       return Optional.empty();
/*     */     }
/*     */ 
/*     */     
/*     */     public Optional<ClickableItem> get(int row, int column) {
/* 139 */       if (row >= this.contents.length)
/* 140 */         return Optional.empty(); 
/* 141 */       if (column >= (this.contents[row]).length) {
/* 142 */         return Optional.empty();
/*     */       }
/* 144 */       return Optional.ofNullable(this.contents[row][column]);
/*     */     }
/*     */ 
/*     */     
/*     */     public Optional<ClickableItem> get(SlotPos slotPos) {
/* 149 */       return get(slotPos.getRow(), slotPos.getColumn());
/*     */     }
/*     */ 
/*     */     
/*     */     public InventoryContents set(int row, int column, ClickableItem item) {
/* 154 */       if (row >= this.contents.length)
/* 155 */         return this; 
/* 156 */       if (column >= (this.contents[row]).length) {
/* 157 */         return this;
/*     */       }
/* 159 */       this.contents[row][column] = item;
/* 160 */       update(row, column, (item != null) ? item.getItem() : null);
/* 161 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public InventoryContents set(SlotPos slotPos, ClickableItem item) {
/* 166 */       return set(slotPos.getRow(), slotPos.getColumn(), item);
/*     */     }
/*     */ 
/*     */     
/*     */     public InventoryContents add(ClickableItem item) {
/* 171 */       for (int row = 0; row < this.contents.length; row++) {
/* 172 */         for (int column = 0; column < (this.contents[0]).length; column++) {
/* 173 */           if (this.contents[row][column] == null) {
/* 174 */             set(row, column, item);
/* 175 */             return this;
/*     */           } 
/*     */         } 
/*     */       } 
/*     */       
/* 180 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public InventoryContents fill(ClickableItem item) {
/* 185 */       for (int row = 0; row < this.contents.length; row++) {
/* 186 */         for (int column = 0; column < (this.contents[row]).length; column++)
/* 187 */           set(row, column, item); 
/*     */       } 
/* 189 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public InventoryContents fillRow(int row, ClickableItem item) {
/* 194 */       if (row >= this.contents.length) {
/* 195 */         return this;
/*     */       }
/* 197 */       for (int column = 0; column < (this.contents[row]).length; column++) {
/* 198 */         set(row, column, item);
/*     */       }
/* 200 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public InventoryContents fillColumn(int column, ClickableItem item) {
/* 205 */       for (int row = 0; row < this.contents.length; row++) {
/* 206 */         set(row, column, item);
/*     */       }
/* 208 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public InventoryContents fillBorders(ClickableItem item) {
/* 213 */       fillRect(0, 0, this.inv.getRows() - 1, this.inv.getColumns() - 1, item);
/* 214 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public InventoryContents fillRect(int fromRow, int fromColumn, int toRow, int toColumn, ClickableItem item) {
/* 219 */       for (int row = fromRow; row <= toRow; row++) {
/* 220 */         for (int column = fromColumn; column <= toColumn; column++) {
/* 221 */           if (row == fromRow || row == toRow || column == fromColumn || column == toColumn)
/*     */           {
/*     */             
/* 224 */             set(row, column, item);
/*     */           }
/*     */         } 
/*     */       } 
/* 228 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public InventoryContents fillRect(SlotPos fromPos, SlotPos toPos, ClickableItem item) {
/* 233 */       return fillRect(fromPos.getRow(), fromPos.getColumn(), toPos.getRow(), toPos.getColumn(), item);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public <T> T property(String name) {
/* 239 */       return (T)this.properties.get(name);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public <T> T property(String name, T def) {
/* 245 */       return this.properties.containsKey(name) ? (T)this.properties.get(name) : def;
/*     */     }
/*     */ 
/*     */     
/*     */     public InventoryContents setProperty(String name, Object value) {
/* 250 */       this.properties.put(name, value);
/* 251 */       return this;
/*     */     }
/*     */     
/*     */     private void update(int row, int column, ItemStack item) {
/* 255 */       Player currentPlayer = Bukkit.getPlayer(this.player);
/* 256 */       if (!this.inv.getManager().getOpenedPlayers(this.inv).contains(currentPlayer)) {
/*     */         return;
/*     */       }
/* 259 */       Inventory topInventory = currentPlayer.getOpenInventory().getTopInventory();
/* 260 */       topInventory.setItem(this.inv.getColumns() * row + column, item);
/*     */     }
/*     */   }
/*     */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/inventoryapi/bukkit/content/InventoryContents.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */