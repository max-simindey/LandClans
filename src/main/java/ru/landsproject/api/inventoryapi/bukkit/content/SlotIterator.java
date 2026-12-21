/*     */ package ru.landsproject.api.inventoryapi.bukkit.content;public interface SlotIterator { Optional<ClickableItem> get(); SlotIterator set(ClickableItem paramClickableItem); SlotIterator previous();
/*     */   SlotIterator next();
/*     */   SlotIterator blacklist(int paramInt1, int paramInt2);
/*     */   SlotIterator blacklist(SlotPos paramSlotPos);
/*     */   int row();
/*     */   SlotIterator row(int paramInt);
/*     */   int column();
/*     */   SlotIterator column(int paramInt);
/*     */   boolean started();
/*     */   boolean ended();
/*     */   boolean doesAllowOverride();
/*     */   SlotIterator allowOverride(boolean paramBoolean);
/*  13 */   public enum Type { HORIZONTAL,
/*  14 */     VERTICAL; }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static class Impl
/*     */     implements SlotIterator
/*     */   {
/*     */     private InventoryContents contents;
/*     */ 
/*     */ 
/*     */     
/*     */     private BasicInventory inv;
/*     */ 
/*     */ 
/*     */     
/*     */     private Type type;
/*     */ 
/*     */ 
/*     */     
/*     */     private boolean started = false;
/*     */ 
/*     */ 
/*     */     
/*     */     private boolean allowOverride = true;
/*     */ 
/*     */ 
/*     */     
/*     */     private int row;
/*     */ 
/*     */     
/*     */     private int column;
/*     */ 
/*     */     
/*  49 */     private Set<SlotPos> blacklisted = new HashSet<>();
/*     */ 
/*     */ 
/*     */     
/*     */     public Impl(InventoryContents contents, BasicInventory inv, Type type, int startRow, int startColumn) {
/*  54 */       this.contents = contents;
/*  55 */       this.inv = inv;
/*     */       
/*  57 */       this.type = type;
/*     */       
/*  59 */       this.row = startRow;
/*  60 */       this.column = startColumn;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public Impl(InventoryContents contents, BasicInventory inv, Type type) {
/*  66 */       this(contents, inv, type, 0, 0);
/*     */     }
/*     */     public Impl(InventoryContents contents, BasicInventory inv, Type type, Integer startSlot) {
/*  69 */       this(contents, inv, type, startSlot.intValue() / 9, startSlot.intValue() % 9);
/*     */     }
/*     */     
/*     */     public Optional<ClickableItem> get() {
/*  73 */       return this.contents.get(this.row, this.column);
/*     */     }
/*     */ 
/*     */     
/*     */     public SlotIterator set(ClickableItem item) {
/*  78 */       if (canPlace()) {
/*  79 */         this.contents.set(this.row, this.column, item);
/*     */       }
/*  81 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public SlotIterator previous() {
/*  86 */       if (this.row == 0 && this.column == 0) {
/*  87 */         this.started = true;
/*  88 */         return this;
/*     */       } 
/*     */       
/*     */       do {
/*  92 */         if (!this.started) {
/*  93 */           this.started = true;
/*     */         } else {
/*     */           
/*  96 */           switch (this.type) {
/*     */             case HORIZONTAL:
/*  98 */               this.column--;
/*     */               
/* 100 */               if (this.column == 0) {
/* 101 */                 this.column = this.inv.getColumns() - 1;
/* 102 */                 this.row--;
/*     */               } 
/*     */               break;
/*     */             case VERTICAL:
/* 106 */               this.row--;
/*     */               
/* 108 */               if (this.row == 0) {
/* 109 */                 this.row = this.inv.getRows() - 1;
/* 110 */                 this.column--;
/*     */               } 
/*     */               break;
/*     */           } 
/*     */         
/*     */         } 
/* 116 */       } while (!canPlace() && (this.row != 0 || this.column != 0));
/*     */       
/* 118 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public SlotIterator next() {
/* 123 */       if (ended()) {
/* 124 */         this.started = true;
/* 125 */         return this;
/*     */       } 
/*     */       
/*     */       do {
/* 129 */         if (!this.started) {
/* 130 */           this.started = true;
/*     */         } else {
/*     */           
/* 133 */           switch (this.type) {
/*     */             case HORIZONTAL:
/* 135 */               this.column = ++this.column % this.inv.getColumns();
/*     */               
/* 137 */               if (this.column == 0)
/* 138 */                 this.row++; 
/*     */               break;
/*     */             case VERTICAL:
/* 141 */               this.row = ++this.row % this.inv.getRows();
/*     */               
/* 143 */               if (this.row == 0) {
/* 144 */                 this.column++;
/*     */               }
/*     */               break;
/*     */           } 
/*     */         } 
/* 149 */       } while (!canPlace() && !ended());
/*     */       
/* 151 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public SlotIterator blacklist(int row, int column) {
/* 156 */       this.blacklisted.add(SlotPos.of(row, column));
/* 157 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public SlotIterator blacklist(SlotPos slotPos) {
/* 162 */       return blacklist(slotPos.getRow(), slotPos.getColumn());
/*     */     }
/*     */     
/*     */     public int row() {
/* 166 */       return this.row;
/*     */     }
/*     */     
/*     */     public SlotIterator row(int row) {
/* 170 */       this.row = row;
/* 171 */       return this;
/*     */     }
/*     */     
/*     */     public int column() {
/* 175 */       return this.column;
/*     */     }
/*     */     
/*     */     public SlotIterator column(int column) {
/* 179 */       this.column = column;
/* 180 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean started() {
/* 185 */       return this.started;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean ended() {
/* 190 */       return (this.row == this.inv.getRows() - 1 && this.column == this.inv
/* 191 */         .getColumns() - 1);
/*     */     }
/*     */     
/*     */     public boolean doesAllowOverride() {
/* 195 */       return this.allowOverride;
/*     */     }
/*     */     
/*     */     public SlotIterator allowOverride(boolean override) {
/* 199 */       this.allowOverride = override;
/* 200 */       return this;
/*     */     }
/*     */     
/*     */     private boolean canPlace() {
/* 204 */       return (!this.blacklisted.contains(SlotPos.of(this.row, this.column)) && (this.allowOverride || !get().isPresent()));
/*     */     }
/*     */   } }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/inventoryapi/bukkit/content/SlotIterator.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */