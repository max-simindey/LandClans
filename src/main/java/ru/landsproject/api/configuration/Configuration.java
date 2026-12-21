/*     */ package ru.landsproject.api.configuration;
/*     */ 
/*     */ import com.google.common.reflect.TypeToken;
/*     */ import java.io.File;
/*     */ import java.io.IOException;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import org.jetbrains.annotations.NotNull;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import ru.landsproject.api.configuration.abstractconfigure.ConfigurationNode;
/*     */ import ru.landsproject.api.configuration.abstractconfigure.loader.AbstractConfigurationLoader;
/*     */ import ru.landsproject.api.configuration.abstractconfigure.loader.ConfigurationLoader;
/*     */ import ru.landsproject.api.configuration.abstractconfigure.objectmapping.ObjectMappingException;
/*     */ import ru.landsproject.api.configuration.json.JSONConfigurationLoader;
/*     */ import ru.landsproject.api.configuration.yaml.YAMLConfigurationLoader;
/*     */ import ru.landsproject.api.util.interfaces.Colorful;
/*     */ import ru.landsproject.api.util.interfaces.Initable;
/*     */ import ru.landsproject.api.util.stream.StreamTool;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Configuration
/*     */   implements ConfigurationMap, Initable
/*     */ {
/*     */   private String fileName;
/*     */   private final File file;
/*     */   private final File folder;
/*     */   private Colorful colorful;
/*     */   private AbstractConfigurationLoader loader;
/*     */   private ConfigurationNode configuration;
/*  33 */   private final Map<String, ConfigurationSection> sectionCache = new HashMap<>(); private Type type;
/*     */   private Class aClass;
/*     */   
/*     */   public Configuration(String fileName, File folder, Type type) {
/*  37 */     this.fileName = fileName;
/*  38 */     this.file = new File(folder, fileName);
/*  39 */     this.folder = folder;
/*  40 */     this.type = type;
/*  41 */     folder.mkdirs();
/*  42 */     setColorful(new Colorful()
/*     */         {
/*     */           public String getColor(String text) {
/*  45 */             return text.replace("&", "§");
/*     */           }
/*     */         });
/*     */   }
/*     */   
/*     */   public void useDefaultColorful() {
/*  51 */     setColorful(new Colorful()
/*     */         {
/*     */           public String getColor(String text) {
/*  54 */             return Messager.color(text);
/*     */           }
/*     */         });
/*     */   }
/*     */ 
/*     */   
/*     */   public void init() {
/*  61 */     setConfiguration(getConfiguration(this.fileName));
/*  62 */     loadSections();
/*     */   }
/*     */   
/*     */   public Colorful getColorful() {
/*  66 */     return this.colorful;
/*     */   }
/*     */   
/*     */   public void setColorful(Colorful colorful) {
/*  70 */     this.colorful = colorful;
/*     */   }
/*     */   
/*     */   public File getFile() {
/*  74 */     return this.file;
/*     */   }
/*     */   
/*     */   public void setFileName(String fileName) {
/*  78 */     this.fileName = fileName;
/*     */   }
/*     */   
/*     */   public void setConfiguration(ConfigurationNode configuration) {
/*  82 */     if (configuration != null) {
/*  83 */       this.configuration = configuration;
/*     */     }
/*     */   }
/*     */   
/*     */   public void setaClass(Class aClass) {
/*  88 */     this.aClass = aClass;
/*     */   }
/*     */   
/*     */   public Class getaClass() {
/*  92 */     if (this.aClass == null) return getClass(); 
/*  93 */     return this.aClass;
/*     */   }
/*     */   
/*     */   public Type getType() {
/*  97 */     return this.type;
/*     */   }
/*     */   
/*     */   public ConfigurationNode getConfiguration() {
/* 101 */     return this.configuration;
/*     */   }
/*     */   
/*     */   public Map<String, ConfigurationSection> getSectionCache() {
/* 105 */     return this.sectionCache;
/*     */   }
/*     */ 
/*     */   
/*     */   public void save() {
/*     */     try {
/*     */       YAMLConfigurationLoader yAMLConfigurationLoader;
/* 112 */       if (this.type == Type.JSON) {
/*     */ 
/*     */         
/* 115 */         JSONConfigurationLoader jSONConfigurationLoader = ((JSONConfigurationLoader.Builder)JSONConfigurationLoader.builder().setPath(this.file.toPath())).build();
/* 116 */       } else if (this.type == Type.YAML) {
/*     */ 
/*     */         
/* 119 */         yAMLConfigurationLoader = ((YAMLConfigurationLoader.Builder)YAMLConfigurationLoader.builder().setPath(this.file.toPath())).build();
/*     */       } else {
/* 121 */         throw new UnsupportedOperationException("Unsupported configuration type");
/*     */       } 
/* 123 */       ConfigurationNode rootNode = getConfiguration();
/* 124 */       yAMLConfigurationLoader.save(rootNode, this.file);
/* 125 */     } catch (IOException e) {
/* 126 */       ConfigurationLoader<?> configurationLoader; configurationLoader.printStackTrace();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void set(String path, Object value) {
/* 132 */     getConfiguration().getNode((Object[])path.split("\\.")).setValue(value);
/*     */   }
/*     */ 
/*     */   
/*     */   public void setNoReplace(String path, Object value) {
/* 137 */     if (isSet(path))
/* 138 */       return;  set(path, value);
/*     */   }
/*     */ 
/*     */   
/*     */   public ConfigurationNode getConfiguration(String fileName) {
/* 143 */     ConfigurationNode configuration = this.configuration;
/* 144 */     if (configuration == null) {
/* 145 */       File configFile = new File(this.folder, fileName);
/* 146 */       if (!configFile.exists()) {
/* 147 */         StreamTool.saveResource(getaClass(), this.folder, fileName, false);
/*     */       }
/* 149 */       configuration = loadConfiguration(configFile);
/* 150 */       assert configuration != null;
/* 151 */       applyColorToConfiguration(configuration);
/*     */     } 
/* 153 */     return configuration;
/*     */   }
/*     */   
/*     */   public ConfigurationNode loadConfiguration(File file) {
/* 157 */     if (this.type == Type.JSON) {
/* 158 */       this.loader = (AbstractConfigurationLoader)((JSONConfigurationLoader.Builder)JSONConfigurationLoader.builder().setFile(file)).build();
/* 159 */     } else if (this.type == Type.YAML) {
/* 160 */       this.loader = (AbstractConfigurationLoader)((YAMLConfigurationLoader.Builder)YAMLConfigurationLoader.builder().setFile(file)).build();
/*     */     } 
/*     */     try {
/* 163 */       return this.loader.load();
/* 164 */     } catch (IOException e) {
/* 165 */       e.printStackTrace();
/* 166 */       return null;
/*     */     } 
/*     */   }
/*     */   
/*     */   private void loadSections() {
/* 171 */     this.sectionCache.clear();
/* 172 */     populateSections(this.configuration, "", this.sectionCache);
/*     */   }
/*     */   
/*     */   private void populateSections(ConfigurationNode node, String path, Map<String, ConfigurationSection> sections) {
/* 176 */     if (node.hasMapChildren()) {
/* 177 */       for (Map.Entry<Object, ? extends ConfigurationNode> entry : (Iterable<Map.Entry<Object, ? extends ConfigurationNode>>)node.getChildrenMap().entrySet()) {
/* 178 */         String key = entry.getKey().toString();
/* 179 */         ConfigurationNode childNode = entry.getValue();
/* 180 */         String childPath = path.isEmpty() ? key : (path + "." + path);
/* 181 */         ConfigurationSection section = new ConfigurationSection(childNode);
/* 182 */         sections.put(childPath, section);
/* 183 */         populateSections(childNode, childPath, sections);
/*     */       } 
/*     */     }
/*     */   }
/*     */   
/*     */   public void applyColorToConfiguration(ConfigurationNode configuration) {
/* 189 */     if (configuration.getChildrenMap().isEmpty())
/* 190 */       return;  configuration.getChildrenMap().forEach((key, value) -> {
/*     */           if (value.hasListChildren()) {
/*     */             List<? extends ConfigurationNode> listChildren = value.getChildrenList();
/*     */             ArrayList<ConfigurationNode> modifiedListChildren = new ArrayList<>();
/*     */             for (ConfigurationNode configurationNode : listChildren) {
/*     */               if (configurationNode.getValue() instanceof String) {
/*     */                 String stringValue = (String)configurationNode.getValue();
/*     */                 configurationNode.setValue(getColorful().getColor(stringValue));
/*     */               } 
/*     */               modifiedListChildren.add(configurationNode);
/*     */             } 
/*     */             value.setValue(modifiedListChildren);
/*     */             applyColorToConfiguration(value);
/*     */           } else if (value.hasMapChildren()) {
/*     */             applyColorToConfiguration(value);
/*     */           } else if (value.getValue() instanceof String) {
/*     */             String stringValue = (String)value.getValue();
/*     */             value.setValue(getColorful().getColor(stringValue));
/*     */           } 
/*     */         });
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public String getString(@NotNull String path) {
/* 215 */     if (path == null) $$$reportNull$$$0(0);  return getConfiguration().getNode((Object[])path.split("\\.")).getString();
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public String getString(@NotNull String path, @Nullable String def) {
/* 220 */     if (path == null) $$$reportNull$$$0(1);  return getConfiguration().getNode((Object[])path.split("\\.")).getString(def);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isString(@NotNull String path) {
/* 225 */     if (path == null) $$$reportNull$$$0(2);  Object value = getConfiguration().getNode((Object[])path.split("\\.")).getValue();
/* 226 */     return value instanceof String;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isSet(@NotNull String path) {
/* 231 */     if (path == null) $$$reportNull$$$0(3);  ConfigurationNode subNode = getConfiguration().getNode((Object[])path.split("\\."));
/* 232 */     return !subNode.isVirtual();
/*     */   }
/*     */ 
/*     */   
/*     */   public int getInt(@NotNull String path) {
/* 237 */     if (path == null) $$$reportNull$$$0(4);  return getConfiguration().getNode((Object[])path.split("\\.")).getInt();
/*     */   }
/*     */ 
/*     */   
/*     */   public int getInt(@NotNull String path, int def) {
/* 242 */     if (path == null) $$$reportNull$$$0(5);  return getConfiguration().getNode((Object[])path.split("\\.")).getInt(def);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isInt(@NotNull String path) {
/* 247 */     if (path == null) $$$reportNull$$$0(6);  Object value = getConfiguration().getNode((Object[])path.split("\\.")).getValue();
/* 248 */     return value instanceof Integer;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean getBoolean(@NotNull String path) {
/* 253 */     if (path == null) $$$reportNull$$$0(7);  return getConfiguration().getNode((Object[])path.split("\\.")).getBoolean();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean getBoolean(@NotNull String path, boolean def) {
/* 258 */     if (path == null) $$$reportNull$$$0(8);  return getConfiguration().getNode((Object[])path.split("\\.")).getBoolean(def);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isBoolean(@NotNull String path) {
/* 263 */     if (path == null) $$$reportNull$$$0(9);  Object value = getConfiguration().getNode((Object[])path.split("\\.")).getValue();
/* 264 */     return value instanceof Boolean;
/*     */   }
/*     */ 
/*     */   
/*     */   public double getDouble(@NotNull String path) {
/* 269 */     if (path == null) $$$reportNull$$$0(10);  return getConfiguration().getNode((Object[])path.split("\\.")).getDouble();
/*     */   }
/*     */ 
/*     */   
/*     */   public double getDouble(@NotNull String path, double def) {
/* 274 */     if (path == null) $$$reportNull$$$0(11);  return getConfiguration().getNode((Object[])path.split("\\.")).getDouble(def);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isDouble(@NotNull String path) {
/* 279 */     if (path == null) $$$reportNull$$$0(12);  Object value = getConfiguration().getNode((Object[])path.split("\\.")).getValue();
/* 280 */     return value instanceof Double;
/*     */   }
/*     */ 
/*     */   
/*     */   public long getLong(@NotNull String path) {
/* 285 */     if (path == null) $$$reportNull$$$0(13);  return getConfiguration().getNode((Object[])path.split("\\.")).getLong();
/*     */   }
/*     */ 
/*     */   
/*     */   public long getLong(@NotNull String path, long def) {
/* 290 */     if (path == null) $$$reportNull$$$0(14);  return getConfiguration().getNode((Object[])path.split("\\.")).getLong(def);
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isLong(@NotNull String path) {
/* 295 */     if (path == null) $$$reportNull$$$0(15);  Object value = getConfiguration().getNode((Object[])path.split("\\.")).getValue();
/* 296 */     return value instanceof Long;
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public ConfigurationSection getConfigurationSection(@NotNull String path) {
/* 301 */     if (path == null) $$$reportNull$$$0(16);  if (this.sectionCache.containsKey(path)) {
/* 302 */       return this.sectionCache.get(path);
/*     */     }
/* 304 */     ConfigurationNode node = this.configuration.getNode((Object[])path.split("\\."));
/* 305 */     if (node.isVirtual()) {
/* 306 */       return null;
/*     */     }
/* 308 */     ConfigurationSection section = new ConfigurationSection(node);
/* 309 */     this.sectionCache.put(path, section);
/* 310 */     return section;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public List<?> getList(@NotNull String path) {
/* 316 */     if (path == null) $$$reportNull$$$0(17);  if (!isSet(path)) return new ArrayList(); 
/*     */     try {
/* 318 */       return getConfiguration().getNode((Object[])path.split("\\.")).getList(TypeToken.of(Object.class));
/* 319 */     } catch (ObjectMappingException e) {
/* 320 */       throw new RuntimeException(e);
/*     */     } 
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public List<?> getList(@NotNull String path, @Nullable List<?> def) {
/* 326 */     if (path == null) $$$reportNull$$$0(18);  if (!isSet(path)) return def; 
/*     */     try {
/* 328 */       return getConfiguration().getNode((Object[])path.split("\\.")).getList(TypeToken.of(Object.class));
/* 329 */     } catch (ObjectMappingException e) {
/* 330 */       throw new RuntimeException(e);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isList(@NotNull String path) {
/* 336 */     if (path == null) $$$reportNull$$$0(19);  Object value = getConfiguration().getNode((Object[])path.split("\\.")).getValue();
/* 337 */     return value instanceof List;
/*     */   }
/*     */ 
/*     */   
/*     */   @NotNull
/*     */   public List<String> getStringList(@NotNull String path) {
/* 343 */     if (path == null) $$$reportNull$$$0(20);  try { if (getConfiguration().getNode((Object[])path.split("\\.")).getList(TypeToken.of(String.class)) == null) $$$reportNull$$$0(21);  return getConfiguration().getNode((Object[])path.split("\\.")).getList(TypeToken.of(String.class)); }
/* 344 */     catch (ObjectMappingException e)
/* 345 */     { throw new RuntimeException(e); }
/*     */   
/*     */   }
/*     */ 
/*     */   
/*     */   @NotNull
/*     */   public List<Integer> getIntegerList(@NotNull String path) {
/* 352 */     if (path == null) $$$reportNull$$$0(22);  try { if (getConfiguration().getNode((Object[])path.split("\\.")).getList(TypeToken.of(Integer.class)) == null) $$$reportNull$$$0(23);  return getConfiguration().getNode((Object[])path.split("\\.")).getList(TypeToken.of(Integer.class)); }
/* 353 */     catch (ObjectMappingException e)
/* 354 */     { throw new RuntimeException(e); }
/*     */   
/*     */   }
/*     */ 
/*     */   
/*     */   @NotNull
/*     */   public List<Boolean> getBooleanList(@NotNull String path) {
/* 361 */     if (path == null) $$$reportNull$$$0(24);  try { if (getConfiguration().getNode((Object[])path.split("\\.")).getList(TypeToken.of(Boolean.class)) == null) $$$reportNull$$$0(25);  return getConfiguration().getNode((Object[])path.split("\\.")).getList(TypeToken.of(Boolean.class)); }
/* 362 */     catch (ObjectMappingException e)
/* 363 */     { throw new RuntimeException(e); }
/*     */   
/*     */   }
/*     */ 
/*     */   
/*     */   @NotNull
/*     */   public List<Double> getDoubleList(@NotNull String path) {
/* 370 */     if (path == null) $$$reportNull$$$0(26);  try { if (getConfiguration().getNode((Object[])path.split("\\.")).getList(TypeToken.of(Double.class)) == null) $$$reportNull$$$0(27);  return getConfiguration().getNode((Object[])path.split("\\.")).getList(TypeToken.of(Double.class)); }
/* 371 */     catch (ObjectMappingException e)
/* 372 */     { throw new RuntimeException(e); }
/*     */   
/*     */   }
/*     */ 
/*     */   
/*     */   @NotNull
/*     */   public List<Float> getFloatList(@NotNull String path) {
/* 379 */     if (path == null) $$$reportNull$$$0(28);  try { if (getConfiguration().getNode((Object[])path.split("\\.")).getList(TypeToken.of(Float.class)) == null) $$$reportNull$$$0(29);  return getConfiguration().getNode((Object[])path.split("\\.")).getList(TypeToken.of(Float.class)); }
/* 380 */     catch (ObjectMappingException e)
/* 381 */     { throw new RuntimeException(e); }
/*     */   
/*     */   }
/*     */ 
/*     */   
/*     */   @NotNull
/*     */   public List<Long> getLongList(@NotNull String path) {
/* 388 */     if (path == null) $$$reportNull$$$0(30);  try { if (getConfiguration().getNode((Object[])path.split("\\.")).getList(TypeToken.of(Long.class)) == null) $$$reportNull$$$0(31);  return getConfiguration().getNode((Object[])path.split("\\.")).getList(TypeToken.of(Long.class)); }
/* 389 */     catch (ObjectMappingException e)
/* 390 */     { throw new RuntimeException(e); }
/*     */   
/*     */   }
/*     */ 
/*     */   
/*     */   @NotNull
/*     */   public List<Byte> getByteList(@NotNull String path) {
/* 397 */     if (path == null) $$$reportNull$$$0(32);  try { if (getConfiguration().getNode((Object[])path.split("\\.")).getList(TypeToken.of(Byte.class)) == null) $$$reportNull$$$0(33);  return getConfiguration().getNode((Object[])path.split("\\.")).getList(TypeToken.of(Byte.class)); }
/* 398 */     catch (ObjectMappingException e)
/* 399 */     { throw new RuntimeException(e); }
/*     */   
/*     */   }
/*     */ 
/*     */   
/*     */   @NotNull
/*     */   public List<Character> getCharacterList(@NotNull String path) {
/* 406 */     if (path == null) $$$reportNull$$$0(34);  try { if (getConfiguration().getNode((Object[])path.split("\\.")).getList(TypeToken.of(Character.class)) == null) $$$reportNull$$$0(35);  return getConfiguration().getNode((Object[])path.split("\\.")).getList(TypeToken.of(Character.class)); }
/* 407 */     catch (ObjectMappingException e)
/* 408 */     { throw new RuntimeException(e); }
/*     */   
/*     */   }
/*     */ 
/*     */   
/*     */   @NotNull
/*     */   public List<Short> getShortList(@NotNull String path) {
/* 415 */     if (path == null) $$$reportNull$$$0(36);  try { if (getConfiguration().getNode((Object[])path.split("\\.")).getList(TypeToken.of(Short.class)) == null) $$$reportNull$$$0(37);  return getConfiguration().getNode((Object[])path.split("\\.")).getList(TypeToken.of(Short.class)); }
/* 416 */     catch (ObjectMappingException e)
/* 417 */     { throw new RuntimeException(e); }
/*     */   
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Map> getMapList(@NotNull String path) {
/* 424 */     if (path == null) $$$reportNull$$$0(38);  try { return getConfiguration().getNode((Object[])path.split("\\.")).getList(TypeToken.of(Map.class)); }
/* 425 */     catch (ObjectMappingException e)
/* 426 */     { throw new RuntimeException(e); }
/*     */   
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public <T> T getObject(@NotNull String path, Object def) {
/* 432 */     if (path == null) $$$reportNull$$$0(39);  return (T)getConfiguration().getNode((Object[])path.split("\\.")).getValue(def);
/*     */   }
/*     */ 
/*     */   
/*     */   public Object getObject(@NotNull String path) {
/* 437 */     if (path == null) $$$reportNull$$$0(40);  return getConfiguration().getNode((Object[])path.split("\\.")).getValue();
/*     */   }
/*     */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/configuration/Configuration.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */