/*    */ package ru.landsproject.api.util;
/*    */ 
/*    */ import java.util.Objects;
/*    */ import org.jetbrains.annotations.NotNull;
/*    */ 
/*    */ public final class Pair<K, V>
/*    */ {
/*    */   private final K key;
/*    */   private final V value;
/*    */   
/*    */   public K getKey() {
/* 12 */     return this.key; } public V getValue() {
/* 13 */     return this.value;
/*    */   }
/*    */   public Pair(K key, V value) {
/* 16 */     this.key = key;
/* 17 */     this.value = value;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean equals(Object o) {
/* 22 */     if (this == o) return true; 
/* 23 */     if (o == null || getClass() != o.getClass()) return false;
/*    */     
/* 25 */     Pair<?, ?> pair = (Pair<?, ?>)o;
/* 26 */     return (Objects.equals(this.key, pair.key) && 
/* 27 */       Objects.equals(this.value, pair.value));
/*    */   }
/*    */ 
/*    */   
/*    */   public int hashCode() {
/* 32 */     return Objects.hash(new Object[] { this.key, this.value });
/*    */   }
/*    */   
/*    */   @NotNull
/*    */   public String toString() {
/* 37 */     if ("Pair{key=" + this.key + ", value=" + this.value + "}" == null) $$$reportNull$$$0(0);  return "Pair{key=" + this.key + ", value=" + this.value + "}";
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/util/Pair.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */