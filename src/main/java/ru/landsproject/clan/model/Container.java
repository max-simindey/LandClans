/*    */ package ru.landsproject.clan.model;
/*    */ 
/*    */ import java.io.Serializable;
/*    */ import java.util.HashMap;
/*    */ import org.bukkit.inventory.ItemStack;
/*    */ 
/*    */ public class Container implements Serializable {
/*    */   public HashMap<Integer, ItemStack> containerHashMap;
/*    */   
/*    */   public Container(HashMap<Integer, ItemStack> containerHashMap) {
/* 11 */     this.containerHashMap = containerHashMap;
/*    */   }
/*    */   public HashMap<Integer, ItemStack> getContainerHashMap() {
/* 14 */     return this.containerHashMap;
/*    */   }
/*    */   public void setContainerHashMap(HashMap<Integer, ItemStack> containerHashMap) {
/* 17 */     this.containerHashMap = containerHashMap;
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/clan/model/Container.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */