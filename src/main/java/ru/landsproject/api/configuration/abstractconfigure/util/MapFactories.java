/*     */ package ru.landsproject.api.configuration.abstractconfigure.util;
/*     */ 
/*     */ import com.google.common.base.Objects;
/*     */ import com.google.common.collect.ImmutableSet;
/*     */ import java.util.Collection;
/*     */ import java.util.Comparator;
/*     */ import java.util.LinkedHashMap;
/*     */ import java.util.Map;
/*     */ import java.util.Set;
/*     */ import java.util.concurrent.ConcurrentHashMap;
/*     */ import java.util.concurrent.ConcurrentMap;
/*     */ import java.util.concurrent.ConcurrentSkipListMap;
/*     */ 
/*     */ public class MapFactories {
/*     */   private static class SynchronizedWrapper<K, V>
/*     */     implements ConcurrentMap<K, V> {
/*     */     private final Map<K, V> wrapped;
/*     */     
/*     */     private SynchronizedWrapper(Map<K, V> wrapped) {
/*  20 */       this.wrapped = wrapped;
/*     */     }
/*     */ 
/*     */     
/*     */     public V putIfAbsent(K k, V v) {
/*  25 */       synchronized (this.wrapped) {
/*  26 */         if (!this.wrapped.containsKey(k)) {
/*  27 */           this.wrapped.put(k, v);
/*     */         } else {
/*  29 */           return this.wrapped.get(k);
/*     */         } 
/*     */       } 
/*  32 */       return null;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean remove(Object key, Object expected) {
/*  37 */       synchronized (this.wrapped) {
/*  38 */         if (Objects.equal(expected, this.wrapped.get(key))) {
/*  39 */           return (this.wrapped.remove(key) != null);
/*     */         }
/*     */       } 
/*  42 */       return false;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean replace(K key, V old, V replace) {
/*  47 */       synchronized (this.wrapped) {
/*  48 */         if (Objects.equal(old, this.wrapped.get(key))) {
/*  49 */           this.wrapped.put(key, replace);
/*  50 */           return true;
/*     */         } 
/*     */       } 
/*  53 */       return false;
/*     */     }
/*     */ 
/*     */     
/*     */     public V replace(K k, V v) {
/*  58 */       synchronized (this.wrapped) {
/*  59 */         if (this.wrapped.containsKey(k)) {
/*  60 */           return this.wrapped.put(k, v);
/*     */         }
/*     */       } 
/*  63 */       return null;
/*     */     }
/*     */ 
/*     */     
/*     */     public int size() {
/*  68 */       synchronized (this.wrapped) {
/*  69 */         return this.wrapped.size();
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean isEmpty() {
/*  75 */       synchronized (this.wrapped) {
/*  76 */         return this.wrapped.isEmpty();
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean containsKey(Object o) {
/*  82 */       synchronized (this.wrapped) {
/*  83 */         return this.wrapped.containsKey(o);
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean containsValue(Object o) {
/*  89 */       synchronized (this.wrapped) {
/*  90 */         return this.wrapped.containsKey(o);
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/*     */     public V get(Object o) {
/*  96 */       synchronized (this.wrapped) {
/*  97 */         return this.wrapped.get(o);
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/*     */     public V put(K k, V v) {
/* 103 */       synchronized (this.wrapped) {
/* 104 */         return this.wrapped.put(k, v);
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/*     */     public V remove(Object o) {
/* 110 */       synchronized (this.wrapped) {
/* 111 */         return this.wrapped.remove(o);
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/*     */     public void putAll(Map<? extends K, ? extends V> map) {
/* 117 */       synchronized (this.wrapped) {
/* 118 */         this.wrapped.putAll(map);
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/*     */     public void clear() {
/* 124 */       synchronized (this.wrapped) {
/* 125 */         this.wrapped.clear();
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/*     */     public Set<K> keySet() {
/* 131 */       synchronized (this.wrapped) {
/* 132 */         return (Set<K>)ImmutableSet.copyOf(this.wrapped.keySet());
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/*     */     public Collection<V> values() {
/* 138 */       synchronized (this.wrapped) {
/* 139 */         return (Collection<V>)ImmutableSet.copyOf(this.wrapped.values());
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/*     */     public Set<Entry<K, V>> entrySet() {
/* 145 */       synchronized (this.wrapped) {
/* 146 */         return (Set<Entry<K, V>>)ImmutableSet.copyOf(this.wrapped.entrySet());
/*     */       } 
/*     */     }
/*     */   }
/*     */   
/*     */   public static MapFactory unordered() {
/* 152 */     return new EqualsSupplier()
/*     */       {
/*     */         public <K, V> ConcurrentMap<K, V> create() {
/* 155 */           return new ConcurrentHashMap<>();
/*     */         }
/*     */       };
/*     */   }
/*     */   
/*     */   public static MapFactory sorted(final Comparator<Object> comparator) {
/* 161 */     return new EqualsSupplier()
/*     */       {
/*     */         public <K, V> ConcurrentMap<K, V> create() {
/* 164 */           return new ConcurrentSkipListMap<>(comparator);
/*     */         }
/*     */       };
/*     */   }
/*     */   
/*     */   public static MapFactory sortedNatural() {
/* 170 */     return new EqualsSupplier()
/*     */       {
/*     */         public <K, V> ConcurrentMap<K, V> create() {
/* 173 */           return new ConcurrentSkipListMap<>();
/*     */         }
/*     */       };
/*     */   }
/*     */   
/*     */   public static MapFactory insertionOrdered() {
/* 179 */     return new EqualsSupplier()
/*     */       {
/*     */         public <K, V> ConcurrentMap<K, V> create() {
/* 182 */           return new SynchronizedWrapper<>(new LinkedHashMap<>());
/*     */         }
/*     */       };
/*     */   }
/*     */   
/*     */   private static abstract class EqualsSupplier
/*     */     implements MapFactory {
/*     */     public boolean equals(Object o) {
/* 190 */       return o.getClass().equals(getClass());
/*     */     }
/*     */   }
/*     */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/configuration/abstractconfigure/util/MapFactories.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */