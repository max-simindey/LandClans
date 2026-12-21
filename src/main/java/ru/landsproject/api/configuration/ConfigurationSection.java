/*     */ package ru.landsproject.api.configuration;
/*     */ 
/*     */ import com.google.common.reflect.TypeToken;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collection;
/*     */ import java.util.HashSet;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Set;
/*     */ import java.util.stream.Collectors;
/*     */ import org.jetbrains.annotations.NotNull;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import ru.landsproject.api.configuration.abstractconfigure.ConfigurationNode;
/*     */ import ru.landsproject.api.configuration.abstractconfigure.objectmapping.ObjectMappingException;
/*     */ 
/*     */ public class ConfigurationSection implements ConfigurationMap {
/*     */   public ConfigurationSection(ConfigurationNode node) {
/*  18 */     this.node = node;
/*     */   }
/*     */   private ConfigurationNode node;
/*     */   public ConfigurationNode getNode() {
/*  22 */     return this.node;
/*     */   }
/*     */   public Set<String> getKeys(boolean deep) {
/*  25 */     HashSet<String> keys = new HashSet<>();
/*  26 */     if (deep) {
/*  27 */       populateKeysDeep(keys, this.node, "", true);
/*     */     } else {
/*  29 */       keys.addAll((Collection<? extends String>)this.node.getChildrenMap().keySet().stream().map(Object::toString).collect(Collectors.toSet()));
/*     */     } 
/*  31 */     return keys;
/*     */   }
/*     */   
/*     */   private void populateKeysDeep(Set<String> keys, ConfigurationNode currentNode, String currentPath, boolean deep) {
/*  35 */     for (Map.Entry<Object, ? extends ConfigurationNode> entry : (Iterable<Map.Entry<Object, ? extends ConfigurationNode>>)currentNode.getChildrenMap().entrySet()) {
/*  36 */       String key = entry.getKey().toString();
/*  37 */       ConfigurationNode childNode = entry.getValue();
/*  38 */       String childPath = currentPath.isEmpty() ? key : (currentPath + "." + currentPath);
/*  39 */       keys.add(childPath);
/*  40 */       if (!deep || !childNode.hasMapChildren())
/*  41 */         continue;  populateKeysDeep(keys, childNode, childPath, true);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public String getString(@NotNull String path) {
/*  49 */     if (path == null) $$$reportNull$$$0(0);  return getNode().getNode((Object[])path.split("\\.")).getString();
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public String getString(@NotNull String path, @Nullable String def) {
/*  54 */     if (path == null) $$$reportNull$$$0(1);  return getNode().getNode((Object[])path.split("\\.")).getString(def);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isString(@NotNull String path) {
/*  59 */     if (path == null) $$$reportNull$$$0(2);  Object value = getNode().getNode((Object[])path.split("\\.")).getValue();
/*  60 */     return value instanceof String;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isSet(@NotNull String path) {
/*  65 */     if (path == null) $$$reportNull$$$0(3);  ConfigurationNode subNode = getNode().getNode((Object[])path.split("\\."));
/*  66 */     return !subNode.isVirtual();
/*     */   }
/*     */ 
/*     */   
/*     */   public int getInt(@NotNull String path) {
/*  71 */     if (path == null) $$$reportNull$$$0(4);  return getNode().getNode((Object[])path.split("\\.")).getInt();
/*     */   }
/*     */ 
/*     */   
/*     */   public int getInt(@NotNull String path, int def) {
/*  76 */     if (path == null) $$$reportNull$$$0(5);  return getNode().getNode((Object[])path.split("\\.")).getInt(def);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isInt(@NotNull String path) {
/*  81 */     if (path == null) $$$reportNull$$$0(6);  Object value = getNode().getNode((Object[])path.split("\\.")).getValue();
/*  82 */     return value instanceof Integer;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean getBoolean(@NotNull String path) {
/*  87 */     if (path == null) $$$reportNull$$$0(7);  return getNode().getNode((Object[])path.split("\\.")).getBoolean();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean getBoolean(@NotNull String path, boolean def) {
/*  92 */     if (path == null) $$$reportNull$$$0(8);  return getNode().getNode((Object[])path.split("\\.")).getBoolean(def);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isBoolean(@NotNull String path) {
/*  97 */     if (path == null) $$$reportNull$$$0(9);  Object value = getNode().getNode((Object[])path.split("\\.")).getValue();
/*  98 */     return value instanceof Boolean;
/*     */   }
/*     */ 
/*     */   
/*     */   public double getDouble(@NotNull String path) {
/* 103 */     if (path == null) $$$reportNull$$$0(10);  return getNode().getNode((Object[])path.split("\\.")).getDouble();
/*     */   }
/*     */ 
/*     */   
/*     */   public double getDouble(@NotNull String path, double def) {
/* 108 */     if (path == null) $$$reportNull$$$0(11);  return getNode().getNode((Object[])path.split("\\.")).getDouble(def);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isDouble(@NotNull String path) {
/* 113 */     if (path == null) $$$reportNull$$$0(12);  Object value = getNode().getNode((Object[])path.split("\\.")).getValue();
/* 114 */     return value instanceof Double;
/*     */   }
/*     */ 
/*     */   
/*     */   public long getLong(@NotNull String path) {
/* 119 */     if (path == null) $$$reportNull$$$0(13);  return getNode().getNode((Object[])path.split("\\.")).getLong();
/*     */   }
/*     */ 
/*     */   
/*     */   public long getLong(@NotNull String path, long def) {
/* 124 */     if (path == null) $$$reportNull$$$0(14);  return getNode().getNode((Object[])path.split("\\.")).getLong(def);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isLong(@NotNull String path) {
/* 129 */     if (path == null) $$$reportNull$$$0(15);  Object value = getNode().getNode((Object[])path.split("\\.")).getValue();
/* 130 */     return value instanceof Long;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public ConfigurationSection getConfigurationSection(@NotNull String path) {
/* 135 */     if (path == null) $$$reportNull$$$0(16);  ConfigurationNode subNode = this.node.getNode((Object[])path.split("\\."));
/* 136 */     return new ConfigurationSection(subNode);
/*     */   }
/*     */   @Nullable
/*     */   public List<?> getList(@NotNull String path) {
/* 140 */     if (path == null) $$$reportNull$$$0(17);  if (!isSet(path)) return new ArrayList(); 
/*     */     try {
/* 142 */       return getNode().getNode((Object[])path.split("\\.")).getList(TypeToken.of(Object.class));
/* 143 */     } catch (ObjectMappingException e) {
/* 144 */       throw new RuntimeException(e);
/*     */     } 
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public List<?> getList(@NotNull String path, @Nullable List<?> def) {
/* 150 */     if (path == null) $$$reportNull$$$0(18);  if (!isSet(path)) return def; 
/*     */     try {
/* 152 */       return getNode().getNode((Object[])path.split("\\.")).getList(TypeToken.of(Object.class));
/* 153 */     } catch (ObjectMappingException e) {
/* 154 */       throw new RuntimeException(e);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isList(@NotNull String path) {
/* 160 */     if (path == null) $$$reportNull$$$0(19);  Object value = getNode().getNode((Object[])path.split("\\.")).getValue();
/* 161 */     return value instanceof List;
/*     */   }
/*     */ 
/*     */   
/*     */   @NotNull
/*     */   public List<String> getStringList(@NotNull String path) {
/* 167 */     if (path == null) $$$reportNull$$$0(20);  try { if (getNode().getNode((Object[])path.split("\\.")).getList(TypeToken.of(String.class)) == null) $$$reportNull$$$0(21);  return getNode().getNode((Object[])path.split("\\.")).getList(TypeToken.of(String.class)); }
/* 168 */     catch (ObjectMappingException e)
/* 169 */     { throw new RuntimeException(e); }
/*     */   
/*     */   }
/*     */ 
/*     */   
/*     */   @NotNull
/*     */   public List<Integer> getIntegerList(@NotNull String path) {
/* 176 */     if (path == null) $$$reportNull$$$0(22);  try { if (getNode().getNode((Object[])path.split("\\.")).getList(TypeToken.of(Integer.class)) == null) $$$reportNull$$$0(23);  return getNode().getNode((Object[])path.split("\\.")).getList(TypeToken.of(Integer.class)); }
/* 177 */     catch (ObjectMappingException e)
/* 178 */     { throw new RuntimeException(e); }
/*     */   
/*     */   }
/*     */ 
/*     */   
/*     */   @NotNull
/*     */   public List<Boolean> getBooleanList(@NotNull String path) {
/* 185 */     if (path == null) $$$reportNull$$$0(24);  try { if (getNode().getNode((Object[])path.split("\\.")).getList(TypeToken.of(Boolean.class)) == null) $$$reportNull$$$0(25);  return getNode().getNode((Object[])path.split("\\.")).getList(TypeToken.of(Boolean.class)); }
/* 186 */     catch (ObjectMappingException e)
/* 187 */     { throw new RuntimeException(e); }
/*     */   
/*     */   }
/*     */ 
/*     */   
/*     */   @NotNull
/*     */   public List<Double> getDoubleList(@NotNull String path) {
/* 194 */     if (path == null) $$$reportNull$$$0(26);  try { if (getNode().getNode((Object[])path.split("\\.")).getList(TypeToken.of(Double.class)) == null) $$$reportNull$$$0(27);  return getNode().getNode((Object[])path.split("\\.")).getList(TypeToken.of(Double.class)); }
/* 195 */     catch (ObjectMappingException e)
/* 196 */     { throw new RuntimeException(e); }
/*     */   
/*     */   }
/*     */ 
/*     */   
/*     */   @NotNull
/*     */   public List<Float> getFloatList(@NotNull String path) {
/* 203 */     if (path == null) $$$reportNull$$$0(28);  try { if (getNode().getNode((Object[])path.split("\\.")).getList(TypeToken.of(Float.class)) == null) $$$reportNull$$$0(29);  return getNode().getNode((Object[])path.split("\\.")).getList(TypeToken.of(Float.class)); }
/* 204 */     catch (ObjectMappingException e)
/* 205 */     { throw new RuntimeException(e); }
/*     */   
/*     */   }
/*     */ 
/*     */   
/*     */   @NotNull
/*     */   public List<Long> getLongList(@NotNull String path) {
/* 212 */     if (path == null) $$$reportNull$$$0(30);  try { if (getNode().getNode((Object[])path.split("\\.")).getList(TypeToken.of(Long.class)) == null) $$$reportNull$$$0(31);  return getNode().getNode((Object[])path.split("\\.")).getList(TypeToken.of(Long.class)); }
/* 213 */     catch (ObjectMappingException e)
/* 214 */     { throw new RuntimeException(e); }
/*     */   
/*     */   }
/*     */ 
/*     */   
/*     */   @NotNull
/*     */   public List<Byte> getByteList(@NotNull String path) {
/* 221 */     if (path == null) $$$reportNull$$$0(32);  try { if (getNode().getNode((Object[])path.split("\\.")).getList(TypeToken.of(Byte.class)) == null) $$$reportNull$$$0(33);  return getNode().getNode((Object[])path.split("\\.")).getList(TypeToken.of(Byte.class)); }
/* 222 */     catch (ObjectMappingException e)
/* 223 */     { throw new RuntimeException(e); }
/*     */   
/*     */   }
/*     */ 
/*     */   
/*     */   @NotNull
/*     */   public List<Character> getCharacterList(@NotNull String path) {
/* 230 */     if (path == null) $$$reportNull$$$0(34);  try { if (getNode().getNode((Object[])path.split("\\.")).getList(TypeToken.of(Character.class)) == null) $$$reportNull$$$0(35);  return getNode().getNode((Object[])path.split("\\.")).getList(TypeToken.of(Character.class)); }
/* 231 */     catch (ObjectMappingException e)
/* 232 */     { throw new RuntimeException(e); }
/*     */   
/*     */   }
/*     */ 
/*     */   
/*     */   @NotNull
/*     */   public List<Short> getShortList(@NotNull String path) {
/* 239 */     if (path == null) $$$reportNull$$$0(36);  try { if (getNode().getNode((Object[])path.split("\\.")).getList(TypeToken.of(Short.class)) == null) $$$reportNull$$$0(37);  return getNode().getNode((Object[])path.split("\\.")).getList(TypeToken.of(Short.class)); }
/* 240 */     catch (ObjectMappingException e)
/* 241 */     { throw new RuntimeException(e); }
/*     */   
/*     */   }
/*     */ 
/*     */   
/*     */   public List<Map> getMapList(@NotNull String path) {
/* 247 */     if (path == null) $$$reportNull$$$0(38);  try { return getNode().getNode((Object[])path.split("\\.")).getList(TypeToken.of(Map.class)); }
/* 248 */     catch (ObjectMappingException e)
/* 249 */     { throw new RuntimeException(e); }
/*     */   
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public <T> T getObject(@NotNull String path, Object def) {
/* 255 */     if (path == null) $$$reportNull$$$0(39);  return (T)getNode().getNode((Object[])path.split("\\.")).getValue(def);
/*     */   }
/*     */ 
/*     */   
/*     */   public Object getObject(@NotNull String path) {
/* 260 */     if (path == null) $$$reportNull$$$0(40);  return getNode().getNode((Object[])path.split("\\.")).getValue();
/*     */   }
/*     */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/configuration/ConfigurationSection.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */