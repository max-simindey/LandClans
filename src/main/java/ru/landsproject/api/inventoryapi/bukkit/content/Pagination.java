/*     */ package ru.landsproject.api.inventoryapi.bukkit.content;
/*     */ 
/*     */ import java.util.Arrays;
/*     */ import ru.landsproject.api.inventoryapi.bukkit.ClickableItem;
/*     */ 
/*     */ public interface Pagination {
/*     */   ClickableItem[] getPageItems();
/*     */   
/*     */   int getPage();
/*     */   
/*     */   Pagination page(int paramInt);
/*     */   
/*     */   boolean isFirst();
/*     */   
/*     */   boolean isLast();
/*     */   
/*     */   Pagination first();
/*     */   
/*     */   Pagination previous();
/*     */   
/*     */   Pagination next();
/*     */   
/*     */   Pagination last();
/*     */   
/*     */   Pagination addToIterator(SlotIterator paramSlotIterator);
/*     */   
/*     */   Pagination setItems(ClickableItem... paramVarArgs);
/*     */   
/*     */   Pagination setItemsPerPage(int paramInt);
/*     */   
/*     */   public static class Impl implements Pagination {
/*  32 */     private ClickableItem[] items = new ClickableItem[0]; private int currentPage;
/*  33 */     private int itemsPerPage = 5;
/*     */ 
/*     */     
/*     */     public ClickableItem[] getPageItems() {
/*  37 */       return Arrays.<ClickableItem>copyOfRange(this.items, this.currentPage * this.itemsPerPage, (this.currentPage + 1) * this.itemsPerPage);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public int getPage() {
/*  44 */       return this.currentPage;
/*     */     }
/*     */ 
/*     */     
/*     */     public Pagination page(int page) {
/*  49 */       this.currentPage = page;
/*  50 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean isFirst() {
/*  55 */       return (this.currentPage == 0);
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean isLast() {
/*  60 */       int pageCount = (int)Math.ceil(this.items.length / this.itemsPerPage);
/*  61 */       return (this.currentPage >= pageCount - 1);
/*     */     }
/*     */ 
/*     */     
/*     */     public Pagination first() {
/*  66 */       this.currentPage = 0;
/*  67 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public Pagination previous() {
/*  72 */       if (!isFirst()) {
/*  73 */         this.currentPage--;
/*     */       }
/*  75 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public Pagination next() {
/*  80 */       if (!isLast()) {
/*  81 */         this.currentPage++;
/*     */       }
/*  83 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public Pagination last() {
/*  88 */       this.currentPage = this.items.length / this.itemsPerPage;
/*  89 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public Pagination addToIterator(SlotIterator iterator) {
/*  94 */       for (ClickableItem item : getPageItems()) {
/*  95 */         iterator.next().set(item);
/*     */         
/*  97 */         if (iterator.ended()) {
/*     */           break;
/*     */         }
/*     */       } 
/* 101 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public Pagination setItems(ClickableItem... items) {
/* 106 */       this.items = items;
/* 107 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public Pagination setItemsPerPage(int itemsPerPage) {
/* 112 */       this.itemsPerPage = itemsPerPage;
/* 113 */       return this;
/*     */     }
/*     */   }
/*     */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/inventoryapi/bukkit/content/Pagination.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */