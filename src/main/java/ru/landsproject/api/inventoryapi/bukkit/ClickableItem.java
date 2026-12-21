/*    */ package ru.landsproject.api.inventoryapi.bukkit;
/*    */ 
/*    */ import java.util.function.Consumer;
/*    */ import org.bukkit.event.inventory.InventoryClickEvent;
/*    */ import org.bukkit.inventory.ItemStack;
/*    */ 
/*    */ 
/*    */ public class ClickableItem
/*    */ {
/*    */   private ItemStack item;
/*    */   private Consumer<InventoryClickEvent> consumer;
/*    */   
/*    */   private ClickableItem(ItemStack item, Consumer<InventoryClickEvent> consumer) {
/* 14 */     this.item = item;
/* 15 */     this.consumer = consumer;
/*    */   }
/*    */   
/*    */   public static ClickableItem empty(ItemStack item) {
/* 19 */     return of(item, e -> {
/*    */         
/*    */         });
/*    */   } public static ClickableItem of(ItemStack item, Consumer<InventoryClickEvent> consumer) {
/* 23 */     return new ClickableItem(item, consumer);
/*    */   }
/*    */   public void run(InventoryClickEvent e) {
/* 26 */     this.consumer.accept(e);
/*    */   } public ItemStack getItem() {
/* 28 */     return this.item;
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/inventoryapi/bukkit/ClickableItem.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */