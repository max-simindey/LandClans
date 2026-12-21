/*    */ package ru.landsproject.api.configuration.abstractconfigure.transformation;
/*    */ 
/*    */ import com.google.common.collect.Iterators;
/*    */ import java.util.Arrays;
/*    */ import java.util.Iterator;
/*    */ import java.util.Map;
/*    */ import java.util.SortedMap;
/*    */ import java.util.TreeMap;
/*    */ import ru.landsproject.api.configuration.abstractconfigure.ConfigurationNode;
/*    */ 
/*    */ public abstract class ConfigurationTransformation {
/* 12 */   public static final Object WILDCARD_OBJECT = new Object();
/*    */   
/*    */   public abstract void apply(ConfigurationNode paramConfigurationNode);
/*    */   
/*    */   public static class NodePath
/*    */     implements Iterable<Object>
/*    */   {
/*    */     Object[] arr;
/*    */     
/*    */     public Object get(int i) {
/* 22 */       return this.arr[i];
/*    */     }
/*    */     
/*    */     public int size() {
/* 26 */       return this.arr.length;
/*    */     }
/*    */     
/*    */     public Object[] getArray() {
/* 30 */       return Arrays.copyOf(this.arr, this.arr.length);
/*    */     }
/*    */ 
/*    */     
/*    */     public Iterator<Object> iterator() {
/* 35 */       return (Iterator<Object>)Iterators.forArray(this.arr);
/*    */     }
/*    */   }
/*    */   
/*    */   public static final class Builder {
/* 40 */     private MoveStrategy strategy = MoveStrategy.OVERWRITE;
/*    */     private final SortedMap<Object[], TransformAction> actions;
/*    */     
/*    */     protected Builder() {
/* 44 */       this.actions = (SortedMap)new TreeMap<>(new NodePathComparator());
/*    */     }
/*    */     
/*    */     public Builder addAction(Object[] path, TransformAction action) {
/* 48 */       this.actions.put(path, action);
/* 49 */       return this;
/*    */     }
/*    */     
/*    */     public MoveStrategy getMoveStrategy() {
/* 53 */       return this.strategy;
/*    */     }
/*    */     
/*    */     public Builder setMoveStrategy(MoveStrategy strategy) {
/* 57 */       this.strategy = strategy;
/* 58 */       return this;
/*    */     }
/*    */     
/*    */     public ConfigurationTransformation build() {
/* 62 */       return new SingleConfigurationTransformation((Map<Object[], TransformAction>)this.actions, this.strategy);
/*    */     }
/*    */   }
/*    */   
/*    */   public static Builder builder() {
/* 67 */     return new Builder();
/*    */   }
/*    */   
/*    */   public static final class VersionedBuilder {
/* 71 */     private Object[] versionKey = new Object[] { "version" };
/* 72 */     private final SortedMap<Integer, ConfigurationTransformation> versions = new TreeMap<>();
/*    */ 
/*    */ 
/*    */     
/*    */     public VersionedBuilder setVersionKey(Object... versionKey) {
/* 77 */       this.versionKey = Arrays.copyOf(versionKey, versionKey.length, Object[].class);
/* 78 */       return this;
/*    */     }
/*    */     
/*    */     public VersionedBuilder addVersion(int version, ConfigurationTransformation transformation) {
/* 82 */       this.versions.put(Integer.valueOf(version), transformation);
/* 83 */       return this;
/*    */     }
/*    */     
/*    */     public ConfigurationTransformation build() {
/* 87 */       return new VersionedTransformation(this.versionKey, this.versions);
/*    */     }
/*    */   }
/*    */   
/*    */   public static VersionedBuilder versionedBuilder() {
/* 92 */     return new VersionedBuilder();
/*    */   }
/*    */   
/*    */   public static ConfigurationTransformation chain(ConfigurationTransformation... transformations) {
/* 96 */     return new ChainedConfigurationTransformation(transformations);
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/configuration/abstractconfigure/transformation/ConfigurationTransformation.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */