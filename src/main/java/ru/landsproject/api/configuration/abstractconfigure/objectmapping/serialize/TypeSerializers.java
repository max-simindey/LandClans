/*     */ package ru.landsproject.api.configuration.abstractconfigure.objectmapping.serialize;
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import com.google.common.collect.ImmutableMap;
/*     */ import com.google.common.collect.Lists;
/*     */ import com.google.common.reflect.TypeToken;
/*     */ import java.lang.reflect.Modifier;
/*     */ import java.net.MalformedURLException;
/*     */ import java.net.URI;
/*     */ import java.net.URISyntaxException;
/*     */ import java.net.URL;
/*     */ import java.util.ArrayList;
/*     */ import java.util.LinkedHashMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Optional;
/*     */ import java.util.UUID;
/*     */ import java.util.regex.Pattern;
/*     */ import java.util.regex.PatternSyntaxException;
/*     */ import ru.landsproject.api.configuration.abstractconfigure.ConfigurationNode;
/*     */ import ru.landsproject.api.configuration.abstractconfigure.SimpleConfigurationNode;
/*     */ import ru.landsproject.api.configuration.abstractconfigure.Types;
/*     */ import ru.landsproject.api.configuration.abstractconfigure.objectmapping.InvalidTypeException;
/*     */ import ru.landsproject.api.configuration.abstractconfigure.objectmapping.ObjectMappingException;
/*     */ import ru.landsproject.api.configuration.abstractconfigure.util.EnumLookup;
/*     */ 
/*     */ public class TypeSerializers {
/*  27 */   private static final TypeSerializerCollection DEFAULT_SERIALIZERS = new TypeSerializerCollection(null);
/*     */   
/*     */   public static TypeSerializerCollection getDefaultSerializers() {
/*  30 */     return DEFAULT_SERIALIZERS;
/*     */   }
/*     */   
/*     */   static {
/*  34 */     DEFAULT_SERIALIZERS.registerType(TypeToken.of(URI.class), new URISerializer());
/*  35 */     DEFAULT_SERIALIZERS.registerType(TypeToken.of(URL.class), new URLSerializer());
/*  36 */     DEFAULT_SERIALIZERS.registerType(TypeToken.of(UUID.class), new UUIDSerializer());
/*  37 */     DEFAULT_SERIALIZERS.registerPredicate(input -> input.getRawType().isAnnotationPresent((Class)ConfigSerializable.class), new AnnotatedObjectSerializer());
/*  38 */     DEFAULT_SERIALIZERS.registerType(TypeToken.of(Number.class), new NumberSerializer());
/*  39 */     DEFAULT_SERIALIZERS.registerType(TypeToken.of(String.class), new StringSerializer());
/*  40 */     DEFAULT_SERIALIZERS.registerType(TypeToken.of(Boolean.class), new BooleanSerializer());
/*  41 */     DEFAULT_SERIALIZERS.registerType(new TypeToken<Map<?, ?>>() {  }, new MapSerializer());
/*  42 */     DEFAULT_SERIALIZERS.registerType(new TypeToken<List<?>>() {  }, new ListSerializer());
/*  43 */     DEFAULT_SERIALIZERS.registerType(new TypeToken<Enum<?>>() {  }, new EnumValueSerializer());
/*  44 */     DEFAULT_SERIALIZERS.registerType(TypeToken.of(Pattern.class), new PatternSerializer());
/*     */   }
/*     */   
/*     */   private static class StringSerializer
/*     */     implements TypeSerializer<String>
/*     */   {
/*     */     public String deserialize(TypeToken<?> type, ConfigurationNode value) throws InvalidTypeException {
/*  51 */       return value.getString();
/*     */     }
/*     */ 
/*     */     
/*     */     public void serialize(TypeToken<?> type, String obj, ConfigurationNode value) {
/*  56 */       value.setValue(obj);
/*     */     }
/*     */   }
/*     */   
/*     */   private static class NumberSerializer
/*     */     implements TypeSerializer<Number> {
/*     */     public Number deserialize(TypeToken<?> type, ConfigurationNode value) throws InvalidTypeException {
/*  63 */       type = type.wrap();
/*  64 */       Class<?> clazz = type.getRawType();
/*  65 */       if (Integer.class.equals(clazz))
/*  66 */         return Integer.valueOf(value.getInt()); 
/*  67 */       if (Long.class.equals(clazz))
/*  68 */         return Long.valueOf(value.getLong()); 
/*  69 */       if (Short.class.equals(clazz))
/*  70 */         return Short.valueOf((short)value.getInt()); 
/*  71 */       if (Byte.class.equals(clazz))
/*  72 */         return Byte.valueOf((byte)value.getInt()); 
/*  73 */       if (Float.class.equals(clazz))
/*  74 */         return Float.valueOf(value.getFloat()); 
/*  75 */       if (Double.class.equals(clazz)) {
/*  76 */         return Double.valueOf(value.getDouble());
/*     */       }
/*  78 */       return null;
/*     */     }
/*     */ 
/*     */     
/*     */     public void serialize(TypeToken<?> type, Number obj, ConfigurationNode value) {
/*  83 */       value.setValue(obj);
/*     */     }
/*     */   }
/*     */   
/*     */   private static class BooleanSerializer
/*     */     implements TypeSerializer<Boolean> {
/*     */     public Boolean deserialize(TypeToken<?> type, ConfigurationNode value) throws InvalidTypeException {
/*  90 */       return Boolean.valueOf(value.getBoolean());
/*     */     }
/*     */ 
/*     */     
/*     */     public void serialize(TypeToken<?> type, Boolean obj, ConfigurationNode value) {
/*  95 */       value.setValue(Types.asBoolean(obj));
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   private static class EnumValueSerializer
/*     */     implements TypeSerializer<Enum>
/*     */   {
/*     */     public Enum deserialize(TypeToken<?> type, ConfigurationNode value) throws ObjectMappingException {
/* 104 */       String enumConstant = value.getString();
/* 105 */       if (enumConstant == null) {
/* 106 */         throw new ObjectMappingException("No value present in node " + value);
/*     */       }
/*     */       
/* 109 */       Optional<Enum> ret = EnumLookup.lookupEnum(type.getRawType().asSubclass(Enum.class), enumConstant);
/*     */       
/* 111 */       if (!ret.isPresent()) {
/* 112 */         throw new ObjectMappingException("Invalid enum constant provided for " + value.getKey() + ": Expected a value of enum " + type + ", got " + enumConstant);
/*     */       }
/*     */       
/* 115 */       return ret.get();
/*     */     }
/*     */ 
/*     */     
/*     */     public void serialize(TypeToken<?> type, Enum obj, ConfigurationNode value) throws ObjectMappingException {
/* 120 */       value.setValue(obj.name());
/*     */     }
/*     */   }
/*     */   
/*     */   private static class MapSerializer
/*     */     implements TypeSerializer<Map<?, ?>> {
/*     */     public Map<?, ?> deserialize(TypeToken<?> type, ConfigurationNode node) throws ObjectMappingException {
/* 127 */       Map<Object, Object> ret = new LinkedHashMap<>();
/* 128 */       if (node.hasMapChildren()) {
/* 129 */         if (!(type.getType() instanceof java.lang.reflect.ParameterizedType)) {
/* 130 */           throw new ObjectMappingException("Raw types are not supported for collections");
/*     */         }
/* 132 */         TypeToken<?> key = type.resolveType(Map.class.getTypeParameters()[0]);
/* 133 */         TypeToken<?> value = type.resolveType(Map.class.getTypeParameters()[1]);
/* 134 */         TypeSerializer<?> keySerial = node.getOptions().getSerializers().get(key);
/* 135 */         TypeSerializer<?> valueSerial = node.getOptions().getSerializers().get(value);
/*     */         
/* 137 */         if (keySerial == null) {
/* 138 */           throw new ObjectMappingException("No type serializer available for type " + key);
/*     */         }
/*     */         
/* 141 */         if (valueSerial == null) {
/* 142 */           throw new ObjectMappingException("No type serializer available for type " + value);
/*     */         }
/*     */         
/* 145 */         for (Map.Entry<Object, ? extends ConfigurationNode> ent : (Iterable<Map.Entry<Object, ? extends ConfigurationNode>>)node.getChildrenMap().entrySet()) {
/* 146 */           Object keyValue = keySerial.deserialize(key, (ConfigurationNode)SimpleConfigurationNode.root().setValue(ent.getKey()));
/* 147 */           Object valueValue = valueSerial.deserialize(value, ent.getValue());
/* 148 */           if (keyValue == null || valueValue == null) {
/*     */             continue;
/*     */           }
/*     */           
/* 152 */           ret.put(keyValue, valueValue);
/*     */         } 
/*     */       } 
/* 155 */       return ret;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public void serialize(TypeToken<?> type, Map<?, ?> obj, ConfigurationNode node) throws ObjectMappingException {
/* 161 */       if (!(type.getType() instanceof java.lang.reflect.ParameterizedType)) {
/* 162 */         throw new ObjectMappingException("Raw types are not supported for collections");
/*     */       }
/* 164 */       TypeToken<?> key = type.resolveType(Map.class.getTypeParameters()[0]);
/* 165 */       TypeToken<?> value = type.resolveType(Map.class.getTypeParameters()[1]);
/* 166 */       TypeSerializer<?> keySerial = node.getOptions().getSerializers().get(key);
/* 167 */       TypeSerializer<?> valueSerial = node.getOptions().getSerializers().get(value);
/*     */       
/* 169 */       if (keySerial == null) {
/* 170 */         throw new ObjectMappingException("No type serializer available for type " + key);
/*     */       }
/*     */       
/* 173 */       if (valueSerial == null) {
/* 174 */         throw new ObjectMappingException("No type serializer available for type " + value);
/*     */       }
/*     */       
/* 177 */       node.setValue(ImmutableMap.of());
/* 178 */       for (Map.Entry<?, ?> ent : obj.entrySet()) {
/* 179 */         SimpleConfigurationNode keyNode = SimpleConfigurationNode.root();
/* 180 */         keySerial.serialize(key, ent.getKey(), (ConfigurationNode)keyNode);
/* 181 */         valueSerial.serialize(value, ent.getValue(), node.getNode(new Object[] { keyNode.getValue() }));
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   private static class ListSerializer
/*     */     implements TypeSerializer<List<?>>
/*     */   {
/*     */     public List<?> deserialize(TypeToken<?> type, ConfigurationNode value) throws ObjectMappingException {
/* 191 */       if (!(type.getType() instanceof java.lang.reflect.ParameterizedType)) {
/* 192 */         throw new ObjectMappingException("Raw types are not supported for collections");
/*     */       }
/* 194 */       TypeToken<?> entryType = type.resolveType(List.class.getTypeParameters()[0]);
/* 195 */       TypeSerializer<?> entrySerial = value.getOptions().getSerializers().get(entryType);
/* 196 */       if (entrySerial == null) {
/* 197 */         throw new ObjectMappingException("No applicable type serializer for type " + entryType);
/*     */       }
/*     */       
/* 200 */       if (value.hasListChildren()) {
/* 201 */         List<? extends ConfigurationNode> values = value.getChildrenList();
/* 202 */         List<Object> ret = new ArrayList(values.size());
/* 203 */         for (ConfigurationNode ent : values) {
/* 204 */           ret.add(entrySerial.deserialize(entryType, ent));
/*     */         }
/* 206 */         return ret;
/*     */       } 
/* 208 */       Object unwrappedVal = value.getValue();
/* 209 */       if (unwrappedVal != null) {
/* 210 */         return Lists.newArrayList(new Object[] { entrySerial.deserialize(entryType, value) });
/*     */       }
/*     */       
/* 213 */       return new ArrayList();
/*     */     }
/*     */ 
/*     */     
/*     */     public void serialize(TypeToken<?> type, List<?> obj, ConfigurationNode value) throws ObjectMappingException {
/* 218 */       if (!(type.getType() instanceof java.lang.reflect.ParameterizedType)) {
/* 219 */         throw new ObjectMappingException("Raw types are not supported for collections");
/*     */       }
/* 221 */       TypeToken<?> entryType = type.resolveType(List.class.getTypeParameters()[0]);
/* 222 */       TypeSerializer<?> entrySerial = value.getOptions().getSerializers().get(entryType);
/* 223 */       if (entrySerial == null) {
/* 224 */         throw new ObjectMappingException("No applicable type serializer for type " + entryType);
/*     */       }
/* 226 */       value.setValue(ImmutableList.of());
/* 227 */       for (Object ent : obj)
/* 228 */         entrySerial.serialize(entryType, ent, value.getAppendedNode()); 
/*     */     }
/*     */   }
/*     */   
/*     */   private static class AnnotatedObjectSerializer
/*     */     implements TypeSerializer<Object>
/*     */   {
/*     */     public Object deserialize(TypeToken<?> type, ConfigurationNode value) throws ObjectMappingException {
/* 236 */       Class<?> clazz = getInstantiableType(type, value.getNode(new Object[] { "__class__" }).getString());
/* 237 */       return value.getOptions().getObjectMapperFactory().getMapper(clazz).bindToNew().populate(value);
/*     */     }
/*     */     
/*     */     private Class<?> getInstantiableType(TypeToken<?> type, String configuredName) throws ObjectMappingException {
/*     */       Class<?> retClass;
/* 242 */       if (type.getRawType().isInterface() || Modifier.isAbstract(type.getRawType().getModifiers())) {
/* 243 */         if (configuredName == null) {
/* 244 */           throw new ObjectMappingException("No available configured type for instances of " + type);
/*     */         }
/*     */         try {
/* 247 */           retClass = Class.forName(configuredName);
/* 248 */         } catch (ClassNotFoundException e) {
/* 249 */           throw new ObjectMappingException("Unknown class of object " + configuredName, e);
/*     */         } 
/* 251 */         if (!type.getRawType().isAssignableFrom(retClass)) {
/* 252 */           throw new ObjectMappingException("Configured type " + configuredName + " does not extend " + type
/* 253 */               .getRawType().getCanonicalName());
/*     */         }
/*     */       } else {
/*     */         
/* 257 */         retClass = type.getRawType();
/*     */       } 
/* 259 */       return retClass;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public void serialize(TypeToken<?> type, Object obj, ConfigurationNode value) throws ObjectMappingException {
/* 265 */       if (type.getRawType().isInterface() || Modifier.isAbstract(type.getRawType().getModifiers()))
/*     */       {
/* 267 */         value.getNode(new Object[] { "__class__" }).setValue(obj.getClass().getName());
/*     */       }
/* 269 */       value.getOptions().getObjectMapperFactory().getMapper(obj.getClass())
/* 270 */         .bind(obj).serialize(value);
/*     */     }
/*     */   }
/*     */   
/*     */   private static class URISerializer implements TypeSerializer<URI> {
/*     */     public URI deserialize(TypeToken<?> type, ConfigurationNode value) throws ObjectMappingException {
/*     */       URI uri;
/* 277 */       String plainUri = value.getString();
/* 278 */       if (plainUri == null) {
/* 279 */         throw new ObjectMappingException("No value present in node " + value);
/*     */       }
/*     */ 
/*     */       
/*     */       try {
/* 284 */         uri = new URI(plainUri);
/* 285 */       } catch (URISyntaxException e) {
/* 286 */         throw new ObjectMappingException("Invalid URI string provided for " + value.getKey() + ": got " + plainUri);
/*     */       } 
/*     */       
/* 289 */       return uri;
/*     */     }
/*     */ 
/*     */     
/*     */     public void serialize(TypeToken<?> type, URI obj, ConfigurationNode value) throws ObjectMappingException {
/* 294 */       value.setValue(obj.toString());
/*     */     }
/*     */   }
/*     */   
/*     */   private static class URLSerializer
/*     */     implements TypeSerializer<URL>
/*     */   {
/*     */     public URL deserialize(TypeToken<?> type, ConfigurationNode value) throws ObjectMappingException {
/*     */       URL url;
/* 303 */       String plainUrl = value.getString();
/* 304 */       if (plainUrl == null) {
/* 305 */         throw new ObjectMappingException("No value present in node " + value);
/*     */       }
/*     */ 
/*     */       
/*     */       try {
/* 310 */         url = new URL(plainUrl);
/* 311 */       } catch (MalformedURLException e) {
/* 312 */         throw new ObjectMappingException("Invalid URL string provided for " + value.getKey() + ": got " + plainUrl);
/*     */       } 
/*     */       
/* 315 */       return url;
/*     */     }
/*     */ 
/*     */     
/*     */     public void serialize(TypeToken<?> type, URL obj, ConfigurationNode value) throws ObjectMappingException {
/* 320 */       value.setValue(obj.toString());
/*     */     }
/*     */   }
/*     */   
/*     */   private static class UUIDSerializer
/*     */     implements TypeSerializer<UUID>
/*     */   {
/*     */     public UUID deserialize(TypeToken<?> type, ConfigurationNode value) throws ObjectMappingException {
/*     */       try {
/* 329 */         return UUID.fromString(value.getString());
/* 330 */       } catch (IllegalArgumentException ex) {
/* 331 */         throw new ObjectMappingException("Value not a UUID", ex);
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/*     */     public void serialize(TypeToken<?> type, UUID obj, ConfigurationNode value) throws ObjectMappingException {
/* 337 */       value.setValue(obj.toString());
/*     */     }
/*     */   }
/*     */   
/*     */   private static class PatternSerializer
/*     */     implements TypeSerializer<Pattern>
/*     */   {
/*     */     public Pattern deserialize(TypeToken<?> type, ConfigurationNode value) throws ObjectMappingException {
/*     */       try {
/* 346 */         return Pattern.compile(value.getString());
/* 347 */       } catch (PatternSyntaxException ex) {
/* 348 */         throw new ObjectMappingException(ex);
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/*     */     public void serialize(TypeToken<?> type, Pattern obj, ConfigurationNode value) throws ObjectMappingException {
/* 354 */       value.setValue(obj.pattern());
/*     */     }
/*     */   }
/*     */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/configuration/abstractconfigure/objectmapping/serialize/TypeSerializers.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */