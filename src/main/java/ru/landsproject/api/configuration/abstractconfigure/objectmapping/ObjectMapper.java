/*     */ package ru.landsproject.api.configuration.abstractconfigure.objectmapping;
/*     */ 
/*     */ import com.google.common.base.Preconditions;
/*     */ import com.google.common.reflect.TypeToken;
/*     */ import java.lang.reflect.Constructor;
/*     */ import java.lang.reflect.Field;
/*     */ import java.lang.reflect.InvocationTargetException;
/*     */ import java.util.HashMap;
/*     */ import java.util.Map;
/*     */ import ru.landsproject.api.configuration.abstractconfigure.ConfigurationNode;
/*     */ import ru.landsproject.api.configuration.abstractconfigure.commented.CommentedConfigurationNode;
/*     */ import ru.landsproject.api.configuration.abstractconfigure.objectmapping.serialize.TypeSerializer;
/*     */ 
/*     */ 
/*     */ public class ObjectMapper<T>
/*     */ {
/*     */   private final Class<T> clazz;
/*     */   private final Constructor<T> constructor;
/*  19 */   private final Map<String, FieldData> cachedFields = new HashMap<>();
/*     */ 
/*     */ 
/*     */   
/*     */   public static <T> ObjectMapper<T> forClass(Class<T> clazz) throws ObjectMappingException {
/*  24 */     return DefaultObjectMapperFactory.getInstance().getMapper(clazz);
/*     */   }
/*     */ 
/*     */   
/*     */   public static <T> BoundInstance forObject(T obj) throws ObjectMappingException {
/*  29 */     Preconditions.checkNotNull(obj);
/*  30 */     return forClass((Class)obj.getClass()).bind(obj);
/*     */   }
/*     */ 
/*     */   
/*     */   protected static class FieldData
/*     */   {
/*     */     private final Field field;
/*     */     
/*     */     private final TypeToken<?> fieldType;
/*     */     
/*     */     private final String comment;
/*     */     
/*     */     public FieldData(Field field, String comment) throws ObjectMappingException {
/*  43 */       this.field = field;
/*  44 */       this.comment = comment;
/*  45 */       this.fieldType = TypeToken.of(field.getGenericType());
/*     */     }
/*     */     
/*     */     public void deserializeFrom(Object instance, ConfigurationNode node) throws ObjectMappingException {
/*  49 */       TypeSerializer<?> serial = node.getOptions().getSerializers().get(this.fieldType);
/*  50 */       if (serial == null) {
/*  51 */         throw new ObjectMappingException("No TypeSerializer found for field " + this.field.getName() + " of type " + this.fieldType);
/*     */       }
/*     */       
/*  54 */       Object newVal = node.isVirtual() ? null : serial.deserialize(this.fieldType, node);
/*     */       try {
/*  56 */         if (newVal == null) {
/*  57 */           Object existingVal = this.field.get(instance);
/*  58 */           if (existingVal != null) {
/*  59 */             serializeTo(instance, node);
/*     */           }
/*     */         } else {
/*  62 */           this.field.set(instance, newVal);
/*     */         } 
/*  64 */       } catch (IllegalAccessException e) {
/*  65 */         throw new ObjectMappingException("Unable to deserialize field " + this.field.getName(), e);
/*     */       } 
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public void serializeTo(Object instance, ConfigurationNode node) throws ObjectMappingException {
/*     */       try {
/*  73 */         Object fieldVal = this.field.get(instance);
/*  74 */         if (fieldVal == null) {
/*  75 */           node.setValue(null);
/*     */         } else {
/*  77 */           TypeSerializer serial = node.getOptions().getSerializers().get(this.fieldType);
/*  78 */           if (serial == null) {
/*  79 */             throw new ObjectMappingException("No TypeSerializer found for field " + this.field.getName() + " of type " + this.fieldType);
/*     */           }
/*     */           
/*  82 */           serial.serialize(this.fieldType, fieldVal, node);
/*     */         } 
/*     */         
/*  85 */         if (node instanceof CommentedConfigurationNode && this.comment != null && !this.comment.isEmpty()) {
/*  86 */           CommentedConfigurationNode commentNode = (CommentedConfigurationNode)node;
/*  87 */           if (!commentNode.getComment().isPresent()) {
/*  88 */             commentNode.setComment(this.comment);
/*     */           }
/*     */         } 
/*  91 */       } catch (IllegalAccessException e) {
/*  92 */         throw new ObjectMappingException("Unable to serialize field " + this.field.getName(), e);
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public class BoundInstance
/*     */   {
/*     */     private final T boundInstance;
/*     */ 
/*     */     
/*     */     protected BoundInstance(T boundInstance) {
/* 105 */       this.boundInstance = boundInstance;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public T populate(ConfigurationNode source) throws ObjectMappingException {
/* 115 */       for (Map.Entry<String, FieldData> ent : ObjectMapper.this.cachedFields.entrySet()) {
/* 116 */         ConfigurationNode node = source.getNode(new Object[] { ent.getKey() });
/* 117 */         ((FieldData)ent.getValue()).deserializeFrom(this.boundInstance, node);
/*     */       } 
/* 119 */       return this.boundInstance;
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public void serialize(ConfigurationNode target) throws ObjectMappingException {
/* 129 */       for (Map.Entry<String, FieldData> ent : ObjectMapper.this.cachedFields.entrySet()) {
/* 130 */         ConfigurationNode node = target.getNode(new Object[] { ent.getKey() });
/* 131 */         ((FieldData)ent.getValue()).serializeTo(this.boundInstance, node);
/*     */       } 
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     public T getInstance() {
/* 141 */       return this.boundInstance;
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected ObjectMapper(Class<T> clazz) throws ObjectMappingException {
/* 152 */     this.clazz = clazz;
/* 153 */     Constructor<T> constructor = null;
/*     */     try {
/* 155 */       constructor = clazz.getDeclaredConstructor(new Class[0]);
/* 156 */       constructor.setAccessible(true);
/* 157 */     } catch (NoSuchMethodException noSuchMethodException) {}
/*     */     
/* 159 */     this.constructor = constructor;
/* 160 */     Class<? super T> collectClass = clazz;
/*     */     do {
/* 162 */       collectFields(this.cachedFields, collectClass);
/* 163 */     } while (!(collectClass = collectClass.getSuperclass()).equals(Object.class));
/*     */   }
/*     */   
/*     */   protected void collectFields(Map<String, FieldData> cachedFields, Class<? super T> clazz) throws ObjectMappingException {
/* 167 */     for (Field field : clazz.getDeclaredFields()) {
/* 168 */       if (field.isAnnotationPresent((Class)Setting.class)) {
/* 169 */         Setting setting = field.<Setting>getAnnotation(Setting.class);
/* 170 */         String path = setting.value();
/* 171 */         if (path.isEmpty()) {
/* 172 */           path = field.getName();
/*     */         }
/*     */         
/* 175 */         FieldData data = new FieldData(field, setting.comment());
/* 176 */         field.setAccessible(true);
/* 177 */         if (!cachedFields.containsKey(path)) {
/* 178 */           cachedFields.put(path, data);
/*     */         }
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected T constructObject() throws ObjectMappingException {
/* 192 */     if (this.constructor == null) {
/* 193 */       throw new ObjectMappingException("No zero-arg constructor is available for class " + this.clazz + " but is required to construct new instances!");
/*     */     }
/*     */     try {
/* 196 */       return this.constructor.newInstance(new Object[0]);
/* 197 */     } catch (InstantiationException e) {
/* 198 */       throw new ObjectMappingException("Unable to create instance of target class " + this.clazz, e);
/* 199 */     } catch (IllegalAccessException e) {
/* 200 */       throw new ObjectMappingException("Unable to create instance of target class " + this.clazz, e);
/* 201 */     } catch (InvocationTargetException e) {
/* 202 */       throw new ObjectMappingException("Unable to create instance of target class " + this.clazz, e);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean canCreateInstances() {
/* 213 */     return (this.constructor != null);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BoundInstance bind(T instance) {
/* 223 */     return new BoundInstance(instance);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BoundInstance bindToNew() throws ObjectMappingException {
/* 234 */     return new BoundInstance(constructObject());
/*     */   }
/*     */   
/*     */   public Class<T> getMappedType() {
/* 238 */     return this.clazz;
/*     */   }
/*     */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/configuration/abstractconfigure/objectmapping/ObjectMapper.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */