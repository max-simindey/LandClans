/*    */ package ru.landsproject.api.configuration.abstractconfigure.transformation;
/*    */ 
/*    */ import java.util.Arrays;
/*    */ import java.util.List;
/*    */ import java.util.Map;
/*    */ import ru.landsproject.api.configuration.abstractconfigure.ConfigurationNode;
/*    */ 
/*    */ class SingleConfigurationTransformation
/*    */   extends ConfigurationTransformation
/*    */ {
/*    */   private final MoveStrategy strategy;
/*    */   private final Map<Object[], TransformAction> actions;
/*    */   
/* 14 */   private final ThreadLocal<NodePath> sharedPath = new ThreadLocal<NodePath>()
/*    */     {
/*    */       protected NodePath initialValue() {
/* 17 */         return new NodePath();
/*    */       }
/*    */     };
/*    */   
/*    */   protected SingleConfigurationTransformation(Map<Object[], TransformAction> actions, MoveStrategy strategy) {
/* 22 */     this.actions = actions;
/* 23 */     this.strategy = strategy;
/*    */   }
/*    */   
/*    */   public static Builder builder() {
/* 27 */     return new Builder();
/*    */   }
/*    */ 
/*    */   
/*    */   public void apply(ConfigurationNode node) {
/* 32 */     for (Map.Entry<Object[], TransformAction> ent : this.actions.entrySet()) {
/* 33 */       applySingleAction(node, ent.getKey(), 0, node, ent.getValue());
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   protected void applySingleAction(ConfigurationNode start, Object[] path, int startIdx, ConfigurationNode node, TransformAction action) {
/* 39 */     for (int i = startIdx; i < path.length; i++) {
/* 40 */       if (path[i] == WILDCARD_OBJECT) {
/* 41 */         if (node.hasListChildren()) {
/* 42 */           List<? extends ConfigurationNode> children = node.getChildrenList();
/* 43 */           for (int cI = 0; cI < children.size(); cI++) {
/* 44 */             path[i] = Integer.valueOf(cI);
/* 45 */             applySingleAction(start, path, i + 1, children.get(cI), action);
/*    */           } 
/* 47 */           path[i] = WILDCARD_OBJECT;
/* 48 */         } else if (node.hasMapChildren()) {
/* 49 */           for (Map.Entry<Object, ? extends ConfigurationNode> ent : (Iterable<Map.Entry<Object, ? extends ConfigurationNode>>)node.getChildrenMap().entrySet()) {
/* 50 */             path[i] = ent.getKey();
/* 51 */             applySingleAction(start, path, i + 1, ent.getValue(), action);
/*    */           } 
/* 53 */           path[i] = WILDCARD_OBJECT;
/*    */         } else {
/*    */           return;
/*    */         } 
/*    */         
/*    */         return;
/*    */       } 
/* 60 */       node = node.getNode(new Object[] { path[i] });
/* 61 */       if (node.isVirtual()) {
/*    */         return;
/*    */       }
/*    */     } 
/*    */     
/* 66 */     NodePath immutablePath = this.sharedPath.get();
/* 67 */     immutablePath.arr = path;
/* 68 */     Object[] transformedPath = action.visitPath(immutablePath, node);
/* 69 */     if (transformedPath != null && !Arrays.equals(path, transformedPath)) {
/* 70 */       this.strategy.move(node, start.getNode(transformedPath));
/* 71 */       node.setValue(null);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/configuration/abstractconfigure/transformation/SingleConfigurationTransformation.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */