/*     */ package ru.landsproject.api.configuration.abstractconfigure;
/*     */ 
/*     */ import com.google.common.base.Objects;
/*     */ import com.google.common.base.Preconditions;
/*     */ import com.google.common.collect.ImmutableSet;
/*     */ import com.google.common.collect.UnmodifiableIterator;
/*     */ import java.util.Set;
/*     */ import ru.landsproject.api.configuration.abstractconfigure.objectmapping.DefaultObjectMapperFactory;
/*     */ import ru.landsproject.api.configuration.abstractconfigure.objectmapping.ObjectMapperFactory;
/*     */ import ru.landsproject.api.configuration.abstractconfigure.objectmapping.serialize.TypeSerializerCollection;
/*     */ import ru.landsproject.api.configuration.abstractconfigure.objectmapping.serialize.TypeSerializers;
/*     */ import ru.landsproject.api.configuration.abstractconfigure.util.MapFactories;
/*     */ import ru.landsproject.api.configuration.abstractconfigure.util.MapFactory;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ConfigurationOptions
/*     */ {
/*     */   private final MapFactory mapSupplier;
/*     */   private final String header;
/*     */   private final TypeSerializerCollection serializers;
/*     */   private final ImmutableSet<Class<?>> acceptedTypes;
/*     */   private final ObjectMapperFactory objectMapperFactory;
/*     */   private final boolean shouldCopyDefaults;
/*     */   
/*     */   private ConfigurationOptions(MapFactory mapSupplier, String header, TypeSerializerCollection serializers, Set<Class<?>> acceptedTypes, ObjectMapperFactory objectMapperFactory, boolean shouldCopyDefaults) {
/*  40 */     this.mapSupplier = mapSupplier;
/*  41 */     this.header = header;
/*  42 */     this.serializers = serializers;
/*  43 */     this.acceptedTypes = (acceptedTypes == null) ? null : ImmutableSet.copyOf(acceptedTypes);
/*  44 */     this.objectMapperFactory = objectMapperFactory;
/*  45 */     this.shouldCopyDefaults = shouldCopyDefaults;
/*     */   }
/*     */   public static ConfigurationOptions defaults() {
/*  48 */     return new ConfigurationOptions(MapFactories.insertionOrdered(), null, 
/*  49 */         TypeSerializers.getDefaultSerializers(), null, DefaultObjectMapperFactory.getInstance(), false);
/*     */   }
/*     */   public MapFactory getMapFactory() {
/*  52 */     return this.mapSupplier;
/*     */   }
/*     */   public ConfigurationOptions setMapFactory(MapFactory factory) {
/*  55 */     Preconditions.checkNotNull(factory, "factory");
/*  56 */     return new ConfigurationOptions(factory, this.header, this.serializers, (Set<Class<?>>)this.acceptedTypes, this.objectMapperFactory, this.shouldCopyDefaults);
/*     */   }
/*     */   public String getHeader() {
/*  59 */     return this.header;
/*     */   }
/*     */   public ConfigurationOptions setHeader(String header) {
/*  62 */     return new ConfigurationOptions(this.mapSupplier, header, this.serializers, (Set<Class<?>>)this.acceptedTypes, this.objectMapperFactory, this.shouldCopyDefaults);
/*     */   }
/*     */   
/*     */   public TypeSerializerCollection getSerializers() {
/*  66 */     return this.serializers;
/*     */   }
/*     */   public ConfigurationOptions setSerializers(TypeSerializerCollection serializers) {
/*  69 */     return new ConfigurationOptions(this.mapSupplier, this.header, serializers, (Set<Class<?>>)this.acceptedTypes, this.objectMapperFactory, this.shouldCopyDefaults);
/*     */   }
/*     */   public ObjectMapperFactory getObjectMapperFactory() {
/*  72 */     return this.objectMapperFactory;
/*     */   }
/*     */   public ConfigurationOptions setObjectMapperFactory(ObjectMapperFactory factory) {
/*  75 */     Preconditions.checkNotNull(factory, "factory");
/*  76 */     return new ConfigurationOptions(this.mapSupplier, this.header, this.serializers, (Set<Class<?>>)this.acceptedTypes, factory, this.shouldCopyDefaults);
/*     */   }
/*     */   public boolean acceptsType(Class<?> type) {
/*  79 */     if (this.acceptedTypes == null) {
/*  80 */       return true;
/*     */     }
/*  82 */     if (this.acceptedTypes.contains(type)) {
/*  83 */       return true;
/*     */     }
/*     */     
/*  86 */     for (UnmodifiableIterator<Class<?>> unmodifiableIterator = this.acceptedTypes.iterator(); unmodifiableIterator.hasNext(); ) { Class<?> clazz = unmodifiableIterator.next();
/*  87 */       if (clazz.isAssignableFrom(type)) {
/*  88 */         return true;
/*     */       } }
/*     */ 
/*     */     
/*  92 */     return false;
/*     */   }
/*     */   public ConfigurationOptions setAcceptedTypes(Set<Class<?>> acceptedTypes) {
/*  95 */     return new ConfigurationOptions(this.mapSupplier, this.header, this.serializers, acceptedTypes, this.objectMapperFactory, this.shouldCopyDefaults);
/*     */   }
/*     */   public boolean shouldCopyDefaults() {
/*  98 */     return this.shouldCopyDefaults;
/*     */   }
/*     */   public ConfigurationOptions setShouldCopyDefaults(boolean shouldCopyDefaults) {
/* 101 */     return new ConfigurationOptions(this.mapSupplier, this.header, this.serializers, (Set<Class<?>>)this.acceptedTypes, this.objectMapperFactory, shouldCopyDefaults);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean equals(Object o) {
/* 106 */     if (this == o) return true; 
/* 107 */     if (!(o instanceof ConfigurationOptions)) return false; 
/* 108 */     ConfigurationOptions that = (ConfigurationOptions)o;
/* 109 */     return (Objects.equal(Boolean.valueOf(this.shouldCopyDefaults), Boolean.valueOf(that.shouldCopyDefaults)) && 
/* 110 */       Objects.equal(this.mapSupplier, that.mapSupplier) && 
/* 111 */       Objects.equal(this.header, that.header) && 
/* 112 */       Objects.equal(this.serializers, that.serializers) && 
/* 113 */       Objects.equal(this.acceptedTypes, that.acceptedTypes) && 
/* 114 */       Objects.equal(this.objectMapperFactory, that.objectMapperFactory));
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 119 */     return Objects.hashCode(new Object[] { this.mapSupplier, this.header, this.serializers, this.acceptedTypes, this.objectMapperFactory, Boolean.valueOf(this.shouldCopyDefaults) });
/*     */   }
/*     */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/configuration/abstractconfigure/ConfigurationOptions.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */