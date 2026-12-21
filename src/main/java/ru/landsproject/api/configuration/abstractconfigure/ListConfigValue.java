/*     */ package ru.landsproject.api.configuration.abstractconfigure;
/*     */ 
/*     */ import com.google.common.base.Objects;
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collection;
/*     */ import java.util.Collections;
/*     */ import java.util.List;
/*     */ import java.util.concurrent.atomic.AtomicReference;
/*     */ 
/*     */ 
/*     */ public class ListConfigValue
/*     */   extends ConfigValue
/*     */ {
/*  15 */   final AtomicReference<List<SimpleConfigurationNode>> values = new AtomicReference<>();
/*     */   
/*     */   ListConfigValue(SimpleConfigurationNode holder) {
/*  18 */     super(holder);
/*  19 */     this.values.set(new ArrayList<>());
/*     */   }
/*     */   
/*     */   ListConfigValue(SimpleConfigurationNode holder, Object startValue) {
/*  23 */     super(holder);
/*  24 */     this.values.set(new ArrayList<>());
/*  25 */     SimpleConfigurationNode child = holder.createNode(Integer.valueOf(0));
/*  26 */     child.attached = true;
/*  27 */     child.setValue(startValue);
/*  28 */     ((List<SimpleConfigurationNode>)this.values.get()).add(child);
/*     */   }
/*     */ 
/*     */   
/*     */   public Object getValue() {
/*  33 */     List<SimpleConfigurationNode> values = this.values.get();
/*  34 */     synchronized (values) {
/*  35 */       List<Object> ret = new ArrayList(values.size());
/*  36 */       for (SimpleConfigurationNode obj : values) {
/*  37 */         ret.add(obj.getValue());
/*     */       }
/*  39 */       return ret;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void setValue(Object value) {
/*  45 */     if (!(value instanceof Collection)) {
/*  46 */       value = Collections.singleton(value);
/*     */     }
/*  48 */     Collection<?> valueList = (Collection)value;
/*  49 */     List<SimpleConfigurationNode> newValue = new ArrayList<>(valueList.size());
/*  50 */     int count = 0;
/*  51 */     for (Object o : valueList) {
/*  52 */       if (o == null) {
/*     */         continue;
/*     */       }
/*  55 */       SimpleConfigurationNode child = this.holder.createNode(Integer.valueOf(count));
/*  56 */       newValue.add(count, child);
/*  57 */       child.attached = true;
/*  58 */       child.setValue(o);
/*  59 */       count++;
/*     */     } 
/*  61 */     detachNodes(this.values.getAndSet(newValue));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public SimpleConfigurationNode putChild(Object key, SimpleConfigurationNode value) {
/*  67 */     return putChild(key, value, false);
/*     */   }
/*     */ 
/*     */   
/*     */   SimpleConfigurationNode putChildIfAbsent(Object key, SimpleConfigurationNode value) {
/*  72 */     return putChild(key, value, true);
/*     */   }
/*     */   
/*     */   private SimpleConfigurationNode putChild(Object key, SimpleConfigurationNode value, boolean onlyIfAbsent) {
/*  76 */     SimpleConfigurationNode ret = null;
/*     */     
/*     */     while (true) {
/*  79 */       List<SimpleConfigurationNode> values = this.values.get();
/*  80 */       synchronized (values) {
/*  81 */         int index = ((Integer)key).intValue();
/*  82 */         if (value == null) {
/*  83 */           if (index < values.size()) {
/*  84 */             ret = values.remove(index);
/*  85 */             for (int i = index; i < values.size(); i++) {
/*  86 */               ((SimpleConfigurationNode)values.get(i)).key = Integer.valueOf(index);
/*     */             }
/*     */           }
/*     */         
/*  90 */         } else if (index >= 0 && index < values.size()) {
/*  91 */           if (onlyIfAbsent) {
/*  92 */             return values.get(index);
/*     */           }
/*  94 */           ret = values.set(index, value);
/*     */         }
/*  96 */         else if (index == -1) {
/*  97 */           values.add(value);
/*  98 */           value.key = Integer.valueOf(values.lastIndexOf(value));
/*     */         } else {
/* 100 */           values.add(index, value);
/*     */         } 
/*     */       } 
/*     */       
/* 104 */       if (this.values.compareAndSet(values, values)) {
/* 105 */         return ret;
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public SimpleConfigurationNode getChild(Object key) {
/* 111 */     List<SimpleConfigurationNode> values = this.values.get();
/* 112 */     synchronized (values) {
/* 113 */       Integer value = Types.asInt(key);
/* 114 */       if (value == null || value.intValue() < 0 || value.intValue() >= values.size()) {
/* 115 */         return null;
/*     */       }
/* 117 */       return values.get(value.intValue());
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public Iterable<SimpleConfigurationNode> iterateChildren() {
/* 123 */     List<SimpleConfigurationNode> values = this.values.get();
/* 124 */     synchronized (values) {
/* 125 */       return (Iterable<SimpleConfigurationNode>)ImmutableList.copyOf(values);
/*     */     } 
/*     */   }
/*     */   
/*     */   private void detachNodes(List<SimpleConfigurationNode> children) {
/* 130 */     synchronized (children) {
/* 131 */       for (SimpleConfigurationNode node : children) {
/* 132 */         node.attached = false;
/* 133 */         node.clear();
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void clear() {
/* 140 */     List<SimpleConfigurationNode> oldValues = this.values.getAndSet(new ArrayList<>());
/* 141 */     detachNodes(oldValues);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean equals(Object o) {
/* 146 */     if (this == o) {
/* 147 */       return true;
/*     */     }
/* 149 */     if (o == null || getClass() != o.getClass()) {
/* 150 */       return false;
/*     */     }
/* 152 */     ListConfigValue that = (ListConfigValue)o;
/* 153 */     return Objects.equal(this.values, that.values);
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 158 */     return Objects.hashCode(new Object[] { this.values });
/*     */   }
/*     */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/configuration/abstractconfigure/ListConfigValue.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */