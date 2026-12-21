/*    */ package ru.landsproject.api.configuration.abstractconfigure.transformation;
/*    */ 
/*    */ import ru.landsproject.api.configuration.abstractconfigure.ConfigurationNode;
/*    */ 
/*    */ public enum MoveStrategy {
/*  6 */   MERGE
/*    */   {
/*    */     public void move(ConfigurationNode source, ConfigurationNode target) {
/*  9 */       target.mergeValuesFrom(source);
/*    */     }
/*    */   },
/* 12 */   OVERWRITE
/*    */   {
/*    */     public void move(ConfigurationNode source, ConfigurationNode target) {
/* 15 */       target.setValue(source);
/*    */     }
/*    */   };
/*    */   
/*    */   public abstract void move(ConfigurationNode paramConfigurationNode1, ConfigurationNode paramConfigurationNode2);
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/configuration/abstractconfigure/transformation/MoveStrategy.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */