/*    */ package ru.landsproject.api.configuration.json;
/*    */ 
/*    */ public enum FieldValueSeparatorStyle {
/*  4 */   SPACE_BOTH_SIDES(" : "),
/*  5 */   SPACE_AFTER(": "),
/*  6 */   NO_SPACE(":");
/*    */   private final String decorationType;
/*    */   
/*    */   FieldValueSeparatorStyle(String decorationType) {
/* 10 */     this.decorationType = decorationType;
/*    */   }
/*    */   
/*    */   public String getValue() {
/* 14 */     return this.decorationType;
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/configuration/json/FieldValueSeparatorStyle.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */