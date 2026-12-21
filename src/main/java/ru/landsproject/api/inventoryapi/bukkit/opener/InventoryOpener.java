/*    */ package ru.landsproject.api.inventoryapi.bukkit.opener;
/*    */ 
/*    */ import org.bukkit.entity.Player;
/*    */ import org.bukkit.event.inventory.InventoryType;
/*    */ import org.bukkit.inventory.Inventory;
/*    */ import ru.landsproject.api.inventoryapi.bukkit.BasicInventory;
/*    */ import ru.landsproject.api.inventoryapi.bukkit.ClickableItem;
/*    */ import ru.landsproject.api.inventoryapi.bukkit.content.InventoryContents;
/*    */ 
/*    */ public interface InventoryOpener {
/*    */   Inventory open(BasicInventory paramBasicInventory, Player paramPlayer);
/*    */   
/*    */   boolean supports(InventoryType paramInventoryType);
/*    */   
/*    */   default void fill(Inventory handle, InventoryContents contents) {
/* 16 */     ClickableItem[][] items = contents.all();
/*    */     
/* 18 */     for (int row = 0; row < items.length; row++) {
/* 19 */       for (int column = 0; column < (items[row]).length; column++) {
/* 20 */         if (items[row][column] != null)
/* 21 */           handle.setItem(9 * row + column, items[row][column].getItem()); 
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/inventoryapi/bukkit/opener/InventoryOpener.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */