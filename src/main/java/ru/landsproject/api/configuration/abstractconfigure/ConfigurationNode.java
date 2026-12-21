/*     */ package ru.landsproject.api.configuration.abstractconfigure;
/*     */ import com.google.common.reflect.TypeToken;
/*     */ import java.util.List;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.Supplier;
/*     */ import ru.landsproject.api.configuration.abstractconfigure.objectmapping.ObjectMappingException;
/*     */ 
/*     */ public interface ConfigurationNode {
/*     */   public static final int NUMBER_DEF = 0;
/*     */   
/*     */   Object getKey();
/*     */   
/*     */   Object[] getPath();
/*     */   
/*     */   ConfigurationNode getParent();
/*     */   
/*     */   ConfigurationOptions getOptions();
/*     */   
/*     */   default Object getValue() {
/*  20 */     return getValue((Object)null);
/*     */   }
/*     */   Object getValue(Object paramObject);
/*     */   
/*     */   Object getValue(Supplier<Object> paramSupplier);
/*     */   
/*     */   default <T> T getValue(Function<Object, T> transformer) {
/*  27 */     return getValue(transformer, (T)null);
/*     */   }
/*     */   
/*     */   <T> T getValue(Function<Object, T> paramFunction, T paramT);
/*     */   
/*     */   <T> T getValue(Function<Object, T> paramFunction, Supplier<T> paramSupplier);
/*     */   
/*     */   default <T> List<T> getList(TypeToken<T> type) throws ObjectMappingException {
/*  35 */     return getList(type, (List<T>)ImmutableList.of());
/*     */   } <T> List<T> getList(Function<Object, T> paramFunction);
/*     */   <T> List<T> getList(Function<Object, T> paramFunction, List<T> paramList);
/*     */   <T> List<T> getList(Function<Object, T> paramFunction, Supplier<List<T>> paramSupplier);
/*     */   <T> List<T> getList(TypeToken<T> paramTypeToken, List<T> paramList) throws ObjectMappingException;
/*     */   <T> List<T> getList(TypeToken<T> paramTypeToken, Supplier<List<T>> paramSupplier) throws ObjectMappingException;
/*     */   default String getString() {
/*  42 */     return getString(null);
/*     */   }
/*     */   
/*     */   default String getString(String def) {
/*  46 */     return getValue(Types::asString, def);
/*     */   }
/*     */   
/*     */   default float getFloat() {
/*  50 */     return getFloat(0.0F);
/*     */   }
/*     */   
/*     */   default float getFloat(float def) {
/*  54 */     return ((Float)getValue(Types::asFloat, Float.valueOf(def))).floatValue();
/*     */   }
/*     */   
/*     */   default double getDouble() {
/*  58 */     return getDouble(0.0D);
/*     */   }
/*     */   
/*     */   default double getDouble(double def) {
/*  62 */     return ((Double)getValue(Types::asDouble, Double.valueOf(def))).doubleValue();
/*     */   }
/*     */   
/*     */   default int getInt() {
/*  66 */     return getInt(0);
/*     */   }
/*     */   
/*     */   default int getInt(int def) {
/*  70 */     return ((Integer)getValue(Types::asInt, Integer.valueOf(def))).intValue();
/*     */   }
/*     */   
/*     */   default long getLong() {
/*  74 */     return getLong(0L);
/*     */   }
/*     */   
/*     */   default long getLong(long def) {
/*  78 */     return ((Long)getValue(Types::asLong, Long.valueOf(def))).longValue();
/*     */   }
/*     */   
/*     */   default boolean getBoolean() {
/*  82 */     return getBoolean(false);
/*     */   }
/*     */   
/*     */   default boolean getBoolean(boolean def) {
/*  86 */     return ((Boolean)getValue(Types::asBoolean, Boolean.valueOf(def))).booleanValue();
/*     */   }
/*     */   
/*     */   ConfigurationNode setValue(Object paramObject);
/*     */   
/*     */   default <T> T getValue(TypeToken<T> type) throws ObjectMappingException {
/*  92 */     return getValue(type, (T)null);
/*     */   }
/*     */   <T> T getValue(TypeToken<T> paramTypeToken, T paramT) throws ObjectMappingException;
/*     */   
/*     */   <T> T getValue(TypeToken<T> paramTypeToken, Supplier<T> paramSupplier) throws ObjectMappingException;
/*     */   
/*     */   default <T> ConfigurationNode setValue(TypeToken<T> type, T value) throws ObjectMappingException {
/*  99 */     if (value == null) {
/* 100 */       setValue(null);
/* 101 */       return this;
/*     */     } 
/* 103 */     TypeSerializer serial = getOptions().getSerializers().get(type);
/* 104 */     if (serial != null) {
/* 105 */       serial.serialize(type, value, this);
/* 106 */     } else if (getOptions().acceptsType(value.getClass())) {
/* 107 */       setValue(value);
/*     */     } else {
/* 109 */       throw new ObjectMappingException("No serializer available for type " + type);
/*     */     } 
/* 111 */     return this;
/*     */   }
/*     */   
/*     */   ConfigurationNode mergeValuesFrom(ConfigurationNode paramConfigurationNode);
/*     */   
/*     */   boolean hasListChildren();
/*     */   
/*     */   boolean hasMapChildren();
/*     */   
/*     */   List<? extends ConfigurationNode> getChildrenList();
/*     */   
/*     */   Map<Object, ? extends ConfigurationNode> getChildrenMap();
/*     */   
/*     */   boolean removeChild(Object paramObject);
/*     */   
/*     */   ConfigurationNode getAppendedNode();
/*     */   
/*     */   ConfigurationNode getNode(Object... paramVarArgs);
/*     */   
/*     */   boolean isVirtual();
/*     */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/configuration/abstractconfigure/ConfigurationNode.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */