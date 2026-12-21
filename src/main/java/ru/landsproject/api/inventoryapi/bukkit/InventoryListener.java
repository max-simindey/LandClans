/*    */ package ru.landsproject.api.inventoryapi.bukkit;
/*    */ 
/*    */ import java.util.function.Consumer;
/*    */ 
/*    */ public class InventoryListener<T>
/*    */ {
/*    */   private Class<T> type;
/*    */   private Consumer<T> consumer;
/*    */   
/*    */   public InventoryListener(Class<T> type, Consumer<T> consumer) {
/* 11 */     this.type = type;
/* 12 */     this.consumer = consumer;
/*    */   }
/*    */   public void accept(T t) {
/* 15 */     this.consumer.accept(t);
/*    */   } public Class<T> getType() {
/* 17 */     return this.type;
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/inventoryapi/bukkit/InventoryListener.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */