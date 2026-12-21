/*    */ package ru.landsproject.api.inventoryapi.bukkit.opener;
/*    */ 
/*    */ import com.google.common.collect.ImmutableList;
/*    */ import java.util.List;
/*    */ import org.bukkit.Bukkit;
/*    */ import org.bukkit.entity.Player;
/*    */ import org.bukkit.event.inventory.InventoryType;
/*    */ import org.bukkit.inventory.Inventory;
/*    */ import org.bukkit.inventory.InventoryHolder;
/*    */ import ru.landsproject.api.inventoryapi.bukkit.BasicInventory;
/*    */ import ru.landsproject.api.inventoryapi.bukkit.InventoryManager;
/*    */ 
/*    */ public class SpecialInventoryOpener
/*    */   implements InventoryOpener {
/* 15 */   private static final List<InventoryType> SUPPORTED = (List<InventoryType>)ImmutableList.of(InventoryType.FURNACE, InventoryType.WORKBENCH, InventoryType.DISPENSER, InventoryType.DROPPER, InventoryType.ENCHANTING, InventoryType.BREWING, InventoryType.ANVIL, InventoryType.BEACON, InventoryType.HOPPER);
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Inventory open(BasicInventory inv, Player player) {
/* 29 */     InventoryManager manager = inv.getManager();
/* 30 */     Inventory handle = Bukkit.createInventory((InventoryHolder)player, inv.getType(), inv.getTitle());
/*    */     
/* 32 */     fill(handle, manager.getContents(player).get());
/*    */     
/* 34 */     player.openInventory(handle);
/* 35 */     return handle;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean supports(InventoryType type) {
/* 40 */     return SUPPORTED.contains(type);
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/inventoryapi/bukkit/opener/SpecialInventoryOpener.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */