/*     */ package ru.landsproject.api.configuration;
/*     */ 
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import org.jetbrains.annotations.NotNull;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import ru.landsproject.api.configuration.abstractconfigure.ConfigurationNode;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Section
/*     */   implements ConfigurationMap
/*     */ {
/*     */   private Configuration configuration;
/*     */   private String sectionName;
/*     */   
/*     */   public Section(Configuration configuration, String sectionName) {
/*  20 */     this.configuration = configuration;
/*  21 */     this.sectionName = sectionName;
/*     */   }
/*     */   
/*     */   public ConfigurationNode getConfigurationNode() {
/*  25 */     return this.configuration.getConfiguration();
/*     */   }
/*     */   
/*     */   public Configuration getConfiguration() {
/*  29 */     return this.configuration;
/*     */   }
/*     */   
/*     */   public void setConfiguration(Configuration configuration) {
/*  33 */     this.configuration = configuration;
/*     */   }
/*     */   
/*     */   public String getSectionName() {
/*  37 */     return this.sectionName;
/*     */   }
/*     */   
/*     */   public void setSectionName(String sectionName) {
/*  41 */     this.sectionName = sectionName;
/*     */   }
/*     */ 
/*     */   
/*     */   public void save() {
/*  46 */     this.configuration.save();
/*     */   }
/*     */ 
/*     */   
/*     */   public void set(String path, Object value) {
/*  51 */     this.configuration.set(path, value);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public String getString(@NotNull String path) {
/*  56 */     if (path == null) $$$reportNull$$$0(0);  return this.configuration.getString(this.sectionName + "." + this.sectionName);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public String getString(@NotNull String path, @Nullable String def) {
/*  61 */     if (path == null) $$$reportNull$$$0(1);  return this.configuration.getString(this.sectionName + "." + this.sectionName, def);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isString(@NotNull String path) {
/*  66 */     if (path == null) $$$reportNull$$$0(2);  return this.configuration.isString(this.sectionName + "." + this.sectionName);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isSet(@NotNull String path) {
/*  71 */     if (path == null) $$$reportNull$$$0(3);  return this.configuration.isSet(this.sectionName + "." + this.sectionName);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getInt(@NotNull String path) {
/*  76 */     if (path == null) $$$reportNull$$$0(4);  return this.configuration.getInt(this.sectionName + "." + this.sectionName);
/*     */   }
/*     */ 
/*     */   
/*     */   public int getInt(@NotNull String path, int def) {
/*  81 */     if (path == null) $$$reportNull$$$0(5);  return this.configuration.getInt(this.sectionName + "." + this.sectionName, def);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isInt(@NotNull String path) {
/*  86 */     if (path == null) $$$reportNull$$$0(6);  return this.configuration.isInt(this.sectionName + "." + this.sectionName);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean getBoolean(@NotNull String path) {
/*  91 */     if (path == null) $$$reportNull$$$0(7);  return this.configuration.getBoolean(this.sectionName + "." + this.sectionName);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean getBoolean(@NotNull String path, boolean def) {
/*  96 */     if (path == null) $$$reportNull$$$0(8);  return this.configuration.getBoolean(this.sectionName + "." + this.sectionName, def);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isBoolean(@NotNull String path) {
/* 101 */     if (path == null) $$$reportNull$$$0(9);  return this.configuration.isBoolean(this.sectionName + "." + this.sectionName);
/*     */   }
/*     */ 
/*     */   
/*     */   public double getDouble(@NotNull String path) {
/* 106 */     if (path == null) $$$reportNull$$$0(10);  return this.configuration.getDouble(this.sectionName + "." + this.sectionName);
/*     */   }
/*     */ 
/*     */   
/*     */   public double getDouble(@NotNull String path, double def) {
/* 111 */     if (path == null) $$$reportNull$$$0(11);  return this.configuration.getDouble(this.sectionName + "." + this.sectionName, def);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isDouble(@NotNull String path) {
/* 116 */     if (path == null) $$$reportNull$$$0(12);  return this.configuration.isDouble(this.sectionName + "." + this.sectionName);
/*     */   }
/*     */ 
/*     */   
/*     */   public long getLong(@NotNull String path) {
/* 121 */     if (path == null) $$$reportNull$$$0(13);  return this.configuration.getLong(this.sectionName + "." + this.sectionName);
/*     */   }
/*     */ 
/*     */   
/*     */   public long getLong(@NotNull String path, long def) {
/* 126 */     if (path == null) $$$reportNull$$$0(14);  return this.configuration.getLong(this.sectionName + "." + this.sectionName, def);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isLong(@NotNull String path) {
/* 131 */     if (path == null) $$$reportNull$$$0(15);  return this.configuration.isLong(this.sectionName + "." + this.sectionName);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public ConfigurationSection getConfigurationSection(@NotNull String path) {
/* 136 */     if (path == null) $$$reportNull$$$0(16);  return null;
/*     */   }
/*     */   @Nullable
/*     */   public List<?> getList(@NotNull String path) {
/* 140 */     if (path == null) $$$reportNull$$$0(17);  if (!isSet(path)) return new ArrayList(); 
/* 141 */     return this.configuration.getList(this.sectionName + "." + this.sectionName);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public List<?> getList(@NotNull String path, @Nullable List<?> def) {
/* 146 */     if (path == null) $$$reportNull$$$0(18);  if (!isSet(path)) return def; 
/* 147 */     return this.configuration.getList(this.sectionName + "." + this.sectionName, def);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isList(@NotNull String path) {
/* 152 */     if (path == null) $$$reportNull$$$0(19);  return this.configuration.isList(this.sectionName + "." + this.sectionName);
/*     */   }
/*     */   
/*     */   @NotNull
/*     */   public List<String> getStringList(@NotNull String path) {
/* 157 */     if (path == null) $$$reportNull$$$0(20);  if (this.configuration.getStringList(this.sectionName + "." + this.sectionName) == null) $$$reportNull$$$0(21);  return this.configuration.getStringList(this.sectionName + "." + this.sectionName);
/*     */   }
/*     */   
/*     */   @NotNull
/*     */   public List<Integer> getIntegerList(@NotNull String path) {
/* 162 */     if (path == null) $$$reportNull$$$0(22);  if (this.configuration.getIntegerList(this.sectionName + "." + this.sectionName) == null) $$$reportNull$$$0(23);  return this.configuration.getIntegerList(this.sectionName + "." + this.sectionName);
/*     */   }
/*     */   
/*     */   @NotNull
/*     */   public List<Boolean> getBooleanList(@NotNull String path) {
/* 167 */     if (path == null) $$$reportNull$$$0(24);  if (this.configuration.getBooleanList(this.sectionName + "." + this.sectionName) == null) $$$reportNull$$$0(25);  return this.configuration.getBooleanList(this.sectionName + "." + this.sectionName);
/*     */   }
/*     */   
/*     */   @NotNull
/*     */   public List<Double> getDoubleList(@NotNull String path) {
/* 172 */     if (path == null) $$$reportNull$$$0(26);  if (this.configuration.getDoubleList(this.sectionName + "." + this.sectionName) == null) $$$reportNull$$$0(27);  return this.configuration.getDoubleList(this.sectionName + "." + this.sectionName);
/*     */   }
/*     */   
/*     */   @NotNull
/*     */   public List<Float> getFloatList(@NotNull String path) {
/* 177 */     if (path == null) $$$reportNull$$$0(28);  if (this.configuration.getFloatList(this.sectionName + "." + this.sectionName) == null) $$$reportNull$$$0(29);  return this.configuration.getFloatList(this.sectionName + "." + this.sectionName);
/*     */   }
/*     */   
/*     */   @NotNull
/*     */   public List<Long> getLongList(@NotNull String path) {
/* 182 */     if (path == null) $$$reportNull$$$0(30);  if (this.configuration.getLongList(this.sectionName + "." + this.sectionName) == null) $$$reportNull$$$0(31);  return this.configuration.getLongList(this.sectionName + "." + this.sectionName);
/*     */   }
/*     */   
/*     */   @NotNull
/*     */   public List<Byte> getByteList(@NotNull String path) {
/* 187 */     if (path == null) $$$reportNull$$$0(32);  if (this.configuration.getByteList(this.sectionName + "." + this.sectionName) == null) $$$reportNull$$$0(33);  return this.configuration.getByteList(this.sectionName + "." + this.sectionName);
/*     */   }
/*     */   
/*     */   @NotNull
/*     */   public List<Character> getCharacterList(@NotNull String path) {
/* 192 */     if (path == null) $$$reportNull$$$0(34);  if (this.configuration.getCharacterList(this.sectionName + "." + this.sectionName) == null) $$$reportNull$$$0(35);  return this.configuration.getCharacterList(this.sectionName + "." + this.sectionName);
/*     */   }
/*     */   
/*     */   @NotNull
/*     */   public List<Short> getShortList(@NotNull String path) {
/* 197 */     if (path == null) $$$reportNull$$$0(36);  if (this.configuration.getShortList(this.sectionName + "." + this.sectionName) == null) $$$reportNull$$$0(37);  return this.configuration.getShortList(this.sectionName + "." + this.sectionName);
/*     */   }
/*     */   
/*     */   public List<Map> getMapList(@NotNull String path) {
/* 201 */     if (path == null) $$$reportNull$$$0(38);  return this.configuration.getMapList(this.sectionName + "." + this.sectionName);
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public <T> T getObject(@NotNull String path, Object def) {
/* 206 */     if (path == null) $$$reportNull$$$0(39);  return this.configuration.getObject(this.sectionName + "." + this.sectionName, def);
/*     */   }
/*     */ 
/*     */   
/*     */   public Object getObject(@NotNull String path) {
/* 211 */     if (path == null) $$$reportNull$$$0(40);  return this.configuration.getObject(this.sectionName + "." + this.sectionName);
/*     */   }
/*     */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/configuration/Section.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */