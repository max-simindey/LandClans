/*    */ package ru.landsproject.api.configuration.abstractconfigure.transformation;
/*    */ 
/*    */ import java.util.Map;
/*    */ import java.util.SortedMap;
/*    */ import ru.landsproject.api.configuration.abstractconfigure.ConfigurationNode;
/*    */ 
/*    */ class VersionedTransformation extends ConfigurationTransformation {
/*    */   private final Object[] versionPath;
/*    */   private final SortedMap<Integer, ConfigurationTransformation> versionTransformations;
/*    */   
/*    */   VersionedTransformation(Object[] versionPath, SortedMap<Integer, ConfigurationTransformation> versionTransformations) {
/* 12 */     this.versionPath = versionPath;
/* 13 */     this.versionTransformations = versionTransformations;
/*    */   }
/*    */ 
/*    */   
/*    */   public void apply(ConfigurationNode node) {
/* 18 */     ConfigurationNode versionNode = node.getNode(this.versionPath);
/* 19 */     int currentVersion = versionNode.getInt(-1);
/* 20 */     for (Map.Entry<Integer, ConfigurationTransformation> entry : this.versionTransformations.entrySet()) {
/* 21 */       if (((Integer)entry.getKey()).intValue() <= currentVersion) {
/*    */         continue;
/*    */       }
/* 24 */       ((ConfigurationTransformation)entry.getValue()).apply(node);
/* 25 */       currentVersion = ((Integer)entry.getKey()).intValue();
/*    */     } 
/* 27 */     versionNode.setValue(Integer.valueOf(currentVersion));
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/configuration/abstractconfigure/transformation/VersionedTransformation.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */