/*    */ package ru.landsproject.api.inventoryapi.bukkit.opener;
/*    */ 
/*    */ import com.google.common.base.Preconditions;
/*    */ import org.bukkit.Bukkit;
/*    */ import org.bukkit.entity.Player;
/*    */ import org.bukkit.event.inventory.InventoryType;
/*    */ import org.bukkit.inventory.Inventory;
/*    */ import org.bukkit.inventory.InventoryHolder;
/*    */ import ru.landsproject.api.inventoryapi.bukkit.BasicInventory;
/*    */ import ru.landsproject.api.inventoryapi.bukkit.InventoryManager;
/*    */ 
/*    */ public class ChestInventoryOpener
/*    */   implements InventoryOpener {
/*    */   public Inventory open(BasicInventory inv, Player player) {
/* 15 */     Preconditions.checkArgument((inv.getColumns() == 9), "The column count for the chest inventory must be 9, found: %s.", inv
/* 16 */         .getColumns());
/* 17 */     Preconditions.checkArgument((inv.getRows() >= 1 && inv.getRows() <= 6), "The row count for the chest inventory must be between 1 and 6, found: %s", inv
/* 18 */         .getRows());
/*    */     
/* 20 */     InventoryManager manager = inv.getManager();
/* 21 */     Inventory handle = Bukkit.createInventory((InventoryHolder)player, inv.getRows() * inv.getColumns(), inv.getTitle());
/*    */     
/* 23 */     fill(handle, manager.getContents(player).get());
/*    */     
/* 25 */     player.openInventory(handle);
/* 26 */     return handle;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean supports(InventoryType type) {
/* 31 */     return (type == InventoryType.CHEST || type == InventoryType.ENDER_CHEST);
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/inventoryapi/bukkit/opener/ChestInventoryOpener.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */