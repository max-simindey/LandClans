/*    */ package ru.landsproject.api.inventoryapi.bukkit.content;
/*    */ 
/*    */ public class SlotPos
/*    */ {
/*    */   private final int row;
/*    */   private final int column;
/*    */   
/*    */   public SlotPos(int row, int column) {
/*  9 */     this.row = row;
/* 10 */     this.column = column;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean equals(Object obj) {
/* 15 */     if (this == obj)
/* 16 */       return true; 
/* 17 */     if (obj == null || getClass() != obj.getClass()) {
/* 18 */       return false;
/*    */     }
/* 20 */     SlotPos slotPos = (SlotPos)obj;
/*    */     
/* 22 */     return (this.row == slotPos.row && this.column == slotPos.column);
/*    */   }
/*    */ 
/*    */   
/*    */   public int hashCode() {
/* 27 */     int result = this.row;
/* 28 */     result = 31 * result + this.column;
/*    */     
/* 30 */     return result;
/*    */   }
/*    */   
/* 33 */   public int getRow() { return this.row; } public int getColumn() {
/* 34 */     return this.column;
/*    */   }
/*    */   public static SlotPos of(int row, int column) {
/* 37 */     return new SlotPos(row, column);
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/inventoryapi/bukkit/content/SlotPos.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */