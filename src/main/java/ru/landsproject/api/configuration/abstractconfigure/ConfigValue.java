/*    */ package ru.landsproject.api.configuration.abstractconfigure;
/*    */ 
/*    */ import java.util.Iterator;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ abstract class ConfigValue
/*    */ {
/*    */   protected final SimpleConfigurationNode holder;
/*    */   
/*    */   protected ConfigValue(SimpleConfigurationNode holder) {
/* 25 */     this.holder = holder;
/*    */   }
/*    */ 
/*    */   
/*    */   abstract Object getValue();
/*    */   
/*    */   abstract void setValue(Object paramObject);
/*    */   
/*    */   abstract SimpleConfigurationNode putChild(Object paramObject, SimpleConfigurationNode paramSimpleConfigurationNode);
/*    */   
/*    */   void clear() {
/* 36 */     for (Iterator<SimpleConfigurationNode> it = iterateChildren().iterator(); it.hasNext(); ) {
/* 37 */       SimpleConfigurationNode node = it.next();
/* 38 */       node.attached = false;
/* 39 */       it.remove();
/* 40 */       if (node.getParentAttached().equals(this.holder))
/* 41 */         node.clear(); 
/*    */     } 
/*    */   }
/*    */   
/*    */   abstract SimpleConfigurationNode putChildIfAbsent(Object paramObject, SimpleConfigurationNode paramSimpleConfigurationNode);
/*    */   
/*    */   abstract SimpleConfigurationNode getChild(Object paramObject);
/*    */   
/*    */   abstract Iterable<SimpleConfigurationNode> iterateChildren();
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/configuration/abstractconfigure/ConfigValue.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */