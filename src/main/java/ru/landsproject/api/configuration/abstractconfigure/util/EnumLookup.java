/*    */ package ru.landsproject.api.configuration.abstractconfigure.util;
/*    */ 
/*    */ import com.google.common.base.Preconditions;
/*    */ import com.google.common.cache.CacheBuilder;
/*    */ import com.google.common.cache.CacheLoader;
/*    */ import com.google.common.cache.LoadingCache;
/*    */ import com.google.common.collect.ImmutableMap;
/*    */ import java.util.HashMap;
/*    */ import java.util.Map;
/*    */ import java.util.Optional;
/*    */ import java.util.concurrent.ExecutionException;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class EnumLookup
/*    */ {
/* 17 */   private static final LoadingCache<Class<? extends Enum<?>>, Map<String, Enum<?>>> enumFieldCache = CacheBuilder.newBuilder()
/* 18 */     .weakKeys()
/* 19 */     .maximumSize(512L)
/* 20 */     .build(new CacheLoader<Class<? extends Enum<?>>, Map<String, Enum<?>>>()
/*    */       {
/*    */         public Map<String, Enum<?>> load(Class<? extends Enum<?>> key) throws Exception {
/* 23 */           Map<String, Enum<?>> ret = new HashMap<>();
/* 24 */           for (Enum<?> field : (Enum[])key.getEnumConstants()) {
/* 25 */             ret.put(field.name(), field);
/* 26 */             ret.putIfAbsent(EnumLookup.processKey(field.name()), field);
/*    */           } 
/* 28 */           return (Map<String, Enum<?>>)ImmutableMap.copyOf(ret);
/*    */         }
/*    */       });
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   private static String processKey(String key) {
/* 37 */     Preconditions.checkNotNull(key, "key");
/* 38 */     return "🌸" + key.toLowerCase().replace("_", "");
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public static <T extends Enum<T>> Optional<T> lookupEnum(Class<T> clazz, String key) {
/* 44 */     Preconditions.checkNotNull(clazz, "clazz");
/*    */     try {
/* 46 */       Map<String, Enum<?>> vals = (Map<String, Enum<?>>)enumFieldCache.get(clazz);
/* 47 */       Enum<?> possibleRet = vals.get(key);
/* 48 */       if (possibleRet != null) {
/* 49 */         return Optional.of((T)possibleRet);
/*    */       }
/* 51 */       return Optional.ofNullable((T)vals.get(processKey(key)));
/* 52 */     } catch (ExecutionException e) {
/* 53 */       return Optional.empty();
/*    */     } 
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/configuration/abstractconfigure/util/EnumLookup.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */