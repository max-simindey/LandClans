/*    */ package ru.landsproject.api.configuration.abstractconfigure.objectmapping.serialize;
/*    */ 
/*    */ import com.google.common.base.Preconditions;
/*    */ import com.google.common.reflect.TypeToken;
/*    */ import java.util.Map;
/*    */ import java.util.concurrent.ConcurrentHashMap;
/*    */ import java.util.function.Predicate;
/*    */ 
/*    */ 
/*    */ public class TypeSerializerCollection
/*    */ {
/*    */   private final TypeSerializerCollection parent;
/* 13 */   private final Map<TypeToken<?>, TypeSerializer<?>> typeMatches = new ConcurrentHashMap<>();
/* 14 */   private final Map<Predicate<TypeToken<?>>, TypeSerializer<?>> functionMatches = new ConcurrentHashMap<>();
/*    */   
/*    */   TypeSerializerCollection(TypeSerializerCollection parent) {
/* 17 */     this.parent = parent;
/*    */   }
/*    */ 
/*    */   
/*    */   public <T> TypeSerializer<T> get(TypeToken<T> type) {
/* 22 */     Preconditions.checkNotNull(type, "type");
/* 23 */     type = type.wrap();
/* 24 */     TypeSerializer<?> serial = this.typeMatches.get(type);
/* 25 */     if (serial == null) {
/* 26 */       for (Map.Entry<TypeToken<?>, TypeSerializer<?>> ent : this.typeMatches.entrySet()) {
/* 27 */         if (((TypeToken)ent.getKey()).isSupertypeOf(type)) {
/* 28 */           serial = ent.getValue();
/* 29 */           this.typeMatches.put(type, serial);
/*    */           
/*    */           break;
/*    */         } 
/*    */       } 
/*    */     }
/* 35 */     if (serial == null) {
/* 36 */       for (Map.Entry<Predicate<TypeToken<?>>, TypeSerializer<?>> ent : this.functionMatches.entrySet()) {
/* 37 */         if (((Predicate<TypeToken<T>>)ent.getKey()).test(type)) {
/* 38 */           serial = ent.getValue();
/* 39 */           this.typeMatches.put(type, serial);
/*    */           
/*    */           break;
/*    */         } 
/*    */       } 
/*    */     }
/* 45 */     if (serial == null && this.parent != null) {
/* 46 */       serial = this.parent.get(type);
/*    */     }
/*    */     
/* 49 */     return (TypeSerializer)serial;
/*    */   }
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
/*    */   public <T> TypeSerializerCollection registerType(TypeToken<T> type, TypeSerializer<? super T> serializer) {
/* 62 */     Preconditions.checkNotNull(type, "type");
/* 63 */     Preconditions.checkNotNull(serializer, "serializer");
/* 64 */     this.typeMatches.put(type, serializer);
/* 65 */     return this;
/*    */   }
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
/*    */   public <T> TypeSerializerCollection registerPredicate(Predicate<TypeToken<T>> type, TypeSerializer<? super T> serializer) {
/* 79 */     Preconditions.checkNotNull(type, "type");
/* 80 */     Preconditions.checkNotNull(serializer, "serializer");
/* 81 */     this.functionMatches.put(type, serializer);
/* 82 */     return this;
/*    */   }
/*    */   
/*    */   public TypeSerializerCollection newChild() {
/* 86 */     return new TypeSerializerCollection(this);
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/configuration/abstractconfigure/objectmapping/serialize/TypeSerializerCollection.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */