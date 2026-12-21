/*     */ package ru.landsproject.api.configuration.abstractconfigure;
/*     */ 
/*     */ import com.google.common.base.Objects;
/*     */ import java.util.LinkedHashMap;
/*     */ import java.util.Map;
/*     */ import java.util.concurrent.ConcurrentMap;
/*     */ 
/*     */ class MapConfigValue
/*     */   extends ConfigValue
/*     */ {
/*     */   volatile ConcurrentMap<Object, SimpleConfigurationNode> values;
/*     */   
/*     */   public MapConfigValue(SimpleConfigurationNode holder) {
/*  14 */     super(holder);
/*  15 */     this.values = newMap();
/*     */   }
/*     */ 
/*     */   
/*     */   public Object getValue() {
/*  20 */     Map<Object, Object> value = new LinkedHashMap<>();
/*  21 */     for (Map.Entry<Object, ? extends SimpleConfigurationNode> ent : this.values.entrySet()) {
/*  22 */       value.put(ent.getKey(), ((SimpleConfigurationNode)ent.getValue()).getValue());
/*     */     }
/*  24 */     return value;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setValue(Object value) {
/*  29 */     if (value instanceof Map) {
/*  30 */       ConcurrentMap<Object, SimpleConfigurationNode> newValue = newMap();
/*  31 */       for (Map.Entry<?, ?> ent : (Iterable<Map.Entry<?, ?>>)((Map)value).entrySet()) {
/*  32 */         if (ent.getValue() == null) {
/*     */           continue;
/*     */         }
/*  35 */         SimpleConfigurationNode child = this.holder.createNode(ent.getKey());
/*  36 */         newValue.put(ent.getKey(), child);
/*  37 */         child.attached = true;
/*  38 */         child.setValue(ent.getValue());
/*     */       } 
/*  40 */       synchronized (this) {
/*  41 */         ConcurrentMap<Object, SimpleConfigurationNode> oldMap = this.values;
/*  42 */         this.values = newValue;
/*  43 */         detachChildren(oldMap);
/*     */       } 
/*     */     } else {
/*  46 */       throw new IllegalArgumentException("Map configuration values can only be set to values of type Map");
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   SimpleConfigurationNode putChild(Object key, SimpleConfigurationNode value) {
/*  53 */     if (value == null) {
/*  54 */       return this.values.remove(key);
/*     */     }
/*  56 */     return this.values.put(key, value);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   SimpleConfigurationNode putChildIfAbsent(Object key, SimpleConfigurationNode value) {
/*  62 */     if (value == null) {
/*  63 */       return this.values.remove(key);
/*     */     }
/*  65 */     return this.values.putIfAbsent(key, value);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public SimpleConfigurationNode getChild(Object key) {
/*  71 */     return this.values.get(key);
/*     */   }
/*     */ 
/*     */   
/*     */   public Iterable<SimpleConfigurationNode> iterateChildren() {
/*  76 */     return this.values.values();
/*     */   }
/*     */   
/*     */   private void detachChildren(Map<Object, SimpleConfigurationNode> map) {
/*  80 */     for (SimpleConfigurationNode value : map.values()) {
/*  81 */       value.attached = false;
/*  82 */       value.clear();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void clear() {
/*  88 */     synchronized (this) {
/*  89 */       ConcurrentMap<Object, SimpleConfigurationNode> oldMap = this.values;
/*  90 */       this.values = newMap();
/*  91 */       detachChildren(oldMap);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private ConcurrentMap<Object, SimpleConfigurationNode> newMap() {
/*  97 */     return this.holder.getOptions().getMapFactory().create();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean equals(Object o) {
/* 102 */     if (this == o) {
/* 103 */       return true;
/*     */     }
/* 105 */     if (o == null || getClass() != o.getClass()) {
/* 106 */       return false;
/*     */     }
/* 108 */     MapConfigValue that = (MapConfigValue)o;
/* 109 */     return Objects.equal(this.values, that.values);
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 114 */     return Objects.hashCode(new Object[] { this.values });
/*     */   }
/*     */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/configuration/abstractconfigure/MapConfigValue.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */