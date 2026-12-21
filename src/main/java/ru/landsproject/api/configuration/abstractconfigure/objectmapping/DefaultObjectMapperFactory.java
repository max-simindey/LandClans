/*    */ package ru.landsproject.api.configuration.abstractconfigure.objectmapping;
/*    */ 
/*    */ import com.google.common.base.Preconditions;
/*    */ import com.google.common.cache.CacheBuilder;
/*    */ import com.google.common.cache.CacheLoader;
/*    */ import com.google.common.cache.LoadingCache;
/*    */ import java.util.concurrent.ExecutionException;
/*    */ 
/*    */ 
/*    */ public class DefaultObjectMapperFactory
/*    */   implements ObjectMapperFactory
/*    */ {
/* 13 */   private static final ObjectMapperFactory INSTANCE = new DefaultObjectMapperFactory();
/* 14 */   private final LoadingCache<Class<?>, ObjectMapper<?>> mapperCache = CacheBuilder.newBuilder().weakKeys()
/* 15 */     .maximumSize(500L).build(new CacheLoader<Class<?>, ObjectMapper<?>>()
/*    */       {
/*    */         public ObjectMapper<?> load(Class<?> key) throws Exception {
/* 18 */           return new ObjectMapper(key);
/*    */         }
/*    */       });
/*    */ 
/*    */ 
/*    */   
/*    */   public <T> ObjectMapper<T> getMapper(Class<T> type) throws ObjectMappingException {
/* 25 */     Preconditions.checkNotNull(type, "type");
/*    */     try {
/* 27 */       return (ObjectMapper<T>)this.mapperCache.get(type);
/* 28 */     } catch (ExecutionException e) {
/* 29 */       if (e.getCause() instanceof ObjectMappingException) {
/* 30 */         throw (ObjectMappingException)e.getCause();
/*    */       }
/* 32 */       throw new ObjectMappingException(e);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public static ObjectMapperFactory getInstance() {
/* 38 */     return INSTANCE;
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/configuration/abstractconfigure/objectmapping/DefaultObjectMapperFactory.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */