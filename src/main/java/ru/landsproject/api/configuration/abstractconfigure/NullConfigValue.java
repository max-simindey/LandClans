/*    */ package ru.landsproject.api.configuration.abstractconfigure;
/*    */ 
/*    */ import java.util.Collections;
/*    */ 
/*    */ class NullConfigValue
/*    */   extends ConfigValue {
/*    */   NullConfigValue(SimpleConfigurationNode holder) {
/*  8 */     super(holder);
/*    */   }
/*    */   
/*    */   public Object getValue() {
/* 12 */     return null;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void setValue(Object value) {}
/*    */ 
/*    */   
/*    */   SimpleConfigurationNode putChild(Object key, SimpleConfigurationNode value) {
/* 21 */     return null;
/*    */   }
/*    */ 
/*    */   
/*    */   SimpleConfigurationNode putChildIfAbsent(Object key, SimpleConfigurationNode value) {
/* 26 */     return null;
/*    */   }
/*    */ 
/*    */   
/*    */   public SimpleConfigurationNode getChild(Object key) {
/* 31 */     return null;
/*    */   }
/*    */ 
/*    */   
/*    */   public Iterable<SimpleConfigurationNode> iterateChildren() {
/* 36 */     return Collections.emptySet();
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void clear() {}
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean equals(Object o) {
/* 46 */     return o instanceof NullConfigValue;
/*    */   }
/*    */ 
/*    */   
/*    */   public int hashCode() {
/* 51 */     return 1009;
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/configuration/abstractconfigure/NullConfigValue.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */