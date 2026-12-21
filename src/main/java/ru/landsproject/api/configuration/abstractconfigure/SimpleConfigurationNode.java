/*     */ package ru.landsproject.api.configuration.abstractconfigure;
/*     */ import com.google.common.base.Preconditions;
/*     */ import com.google.common.collect.ImmutableList;
/*     */ import com.google.common.collect.ImmutableMap;
/*     */ import com.google.common.reflect.TypeParameter;
/*     */ import com.google.common.reflect.TypeToken;
/*     */ import java.util.Collections;
/*     */ import java.util.LinkedList;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.function.Function;
/*     */ import java.util.function.Supplier;
/*     */ import ru.landsproject.api.configuration.abstractconfigure.objectmapping.ObjectMappingException;
/*     */ import ru.landsproject.api.configuration.abstractconfigure.objectmapping.serialize.TypeSerializer;
/*     */ 
/*     */ public class SimpleConfigurationNode implements ConfigurationNode {
/*     */   private final ConfigurationOptions options;
/*     */   volatile boolean attached;
/*     */   volatile Object key;
/*     */   private SimpleConfigurationNode parent;
/*     */   private volatile ConfigValue value;
/*     */   
/*     */   public static SimpleConfigurationNode root() {
/*  24 */     return root(ConfigurationOptions.defaults());
/*     */   }
/*     */   
/*     */   public static SimpleConfigurationNode root(ConfigurationOptions options) {
/*  28 */     return new SimpleConfigurationNode(null, null, options);
/*     */   }
/*     */   
/*     */   protected SimpleConfigurationNode(Object key, SimpleConfigurationNode parent, ConfigurationOptions options) {
/*  32 */     Preconditions.checkNotNull(options, "options");
/*     */     
/*  34 */     this.key = key;
/*  35 */     if (parent == null) {
/*  36 */       this.attached = true;
/*     */     }
/*  38 */     this.options = options;
/*  39 */     this.parent = (parent == null) ? null : parent;
/*     */     
/*  41 */     this.value = new NullConfigValue(this);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Object getValue(Object def) {
/*  47 */     Object ret = this.value.getValue();
/*  48 */     return (ret == null) ? calculateDef(def) : ret;
/*     */   }
/*     */ 
/*     */   
/*     */   public Object getValue(Supplier<Object> defSupplier) {
/*  53 */     Object ret = this.value.getValue();
/*  54 */     return (ret == null) ? calculateDef(defSupplier.get()) : ret;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public <T> T getValue(Function<Object, T> transformer, T def) {
/*  61 */     T ret = transformer.apply(getValue());
/*  62 */     return (ret == null) ? calculateDef(def) : ret;
/*     */   }
/*     */ 
/*     */   
/*     */   public <T> T getValue(Function<Object, T> transformer, Supplier<T> defSupplier) {
/*  67 */     T ret = transformer.apply(getValue());
/*  68 */     return (ret == null) ? calculateDef(defSupplier.get()) : ret;
/*     */   }
/*     */   
/*     */   private <T> T calculateDef(T defValue) {
/*  72 */     if (defValue != null && getOptions().shouldCopyDefaults()) {
/*  73 */       setValue(defValue);
/*     */     }
/*  75 */     return defValue;
/*     */   }
/*     */ 
/*     */   
/*     */   public <T> List<T> getList(Function<Object, T> transformer) {
/*  80 */     ImmutableList.Builder<T> build = ImmutableList.builder();
/*  81 */     ConfigValue value = this.value;
/*  82 */     if (value instanceof ListConfigValue) {
/*  83 */       for (SimpleConfigurationNode o : value.iterateChildren()) {
/*  84 */         T transformed = transformer.apply(o.getValue());
/*  85 */         if (transformed != null) {
/*  86 */           build.add(transformed);
/*     */         }
/*     */       } 
/*     */     } else {
/*  90 */       T transformed = transformer.apply(value.getValue());
/*  91 */       if (transformed != null) {
/*  92 */         build.add(transformed);
/*     */       }
/*     */     } 
/*     */     
/*  96 */     return (List<T>)build.build();
/*     */   }
/*     */ 
/*     */   
/*     */   public <T> List<T> getList(Function<Object, T> transformer, List<T> def) {
/* 101 */     List<T> ret = getList(transformer);
/* 102 */     return ret.isEmpty() ? calculateDef(def) : ret;
/*     */   }
/*     */ 
/*     */   
/*     */   public <T> List<T> getList(Function<Object, T> transformer, Supplier<List<T>> defSupplier) {
/* 107 */     List<T> ret = getList(transformer);
/* 108 */     return ret.isEmpty() ? calculateDef(defSupplier.get()) : ret;
/*     */   }
/*     */ 
/*     */   
/*     */   public <T> List<T> getList(TypeToken<T> type, List<T> def) throws ObjectMappingException {
/* 113 */     List<T> ret = getValue((new TypeToken<List<T>>() { 
/* 114 */         },  ).where(new TypeParameter<T>() {  }, type), def);
/* 115 */     return ret.isEmpty() ? calculateDef(def) : ret;
/*     */   }
/*     */ 
/*     */   
/*     */   public <T> List<T> getList(TypeToken<T> type, Supplier<List<T>> defSupplier) throws ObjectMappingException {
/* 120 */     List<T> ret = getValue((new TypeToken<List<T>>() { 
/* 121 */         },  ).where(new TypeParameter<T>() {  }, type), defSupplier);
/* 122 */     return ret.isEmpty() ? calculateDef(defSupplier.get()) : ret;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public SimpleConfigurationNode setValue(Object newValue) {
/* 129 */     if (newValue instanceof ConfigurationNode) {
/* 130 */       ConfigurationNode newNode = (ConfigurationNode)newValue;
/* 131 */       if (newNode.hasListChildren()) {
/* 132 */         attachIfNecessary();
/* 133 */         ListConfigValue newList = new ListConfigValue(this);
/* 134 */         synchronized (newNode) {
/* 135 */           List<? extends ConfigurationNode> children = newNode.getChildrenList();
/* 136 */           for (int i = 0; i < children.size(); i++) {
/* 137 */             SimpleConfigurationNode child = createNode(Integer.valueOf(i));
/* 138 */             child.attached = true;
/* 139 */             newList.putChild(Integer.valueOf(i), child);
/* 140 */             child.setValue(children.get(i));
/*     */           } 
/*     */         } 
/* 143 */         this.value = newList;
/* 144 */         return this;
/* 145 */       }  if (newNode.hasMapChildren()) {
/* 146 */         attachIfNecessary();
/* 147 */         MapConfigValue newMap = new MapConfigValue(this);
/* 148 */         synchronized (newNode) {
/* 149 */           Map<Object, ? extends ConfigurationNode> children = newNode.getChildrenMap();
/* 150 */           for (Map.Entry<Object, ? extends ConfigurationNode> ent : children.entrySet()) {
/* 151 */             SimpleConfigurationNode child = createNode(ent.getKey());
/* 152 */             child.attached = true;
/* 153 */             newMap.putChild(ent.getKey(), child);
/* 154 */             child.setValue(ent.getValue());
/*     */           } 
/*     */         } 
/* 157 */         this.value = newMap;
/* 158 */         return this;
/*     */       } 
/* 160 */       newValue = newNode.getValue();
/*     */     } 
/*     */ 
/*     */     
/* 164 */     if (newValue == null) {
/* 165 */       if (this.parent == null) {
/* 166 */         clear();
/*     */       } else {
/* 168 */         this.parent.removeChild(this.key);
/*     */       } 
/* 170 */       return this;
/*     */     } 
/*     */     
/* 173 */     insertNewValue(newValue, false);
/* 174 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public <T> T getValue(TypeToken<T> type, T def) throws ObjectMappingException {
/* 180 */     Object value = getValue();
/* 181 */     if (value == null) {
/* 182 */       if (def != null && getOptions().shouldCopyDefaults()) {
/* 183 */         setValue(type, def);
/*     */       }
/* 185 */       return def;
/*     */     } 
/* 187 */     TypeSerializer serial = getOptions().getSerializers().get(type);
/* 188 */     if (serial == null) {
/* 189 */       if (type.getRawType().isInstance(value)) {
/* 190 */         return type.getRawType().cast(value);
/*     */       }
/* 192 */       if (def != null && getOptions().shouldCopyDefaults()) {
/* 193 */         setValue(type, def);
/*     */       }
/* 195 */       return def;
/*     */     } 
/*     */     
/* 198 */     return (T)serial.deserialize(type, this);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public <T> T getValue(TypeToken<T> type, Supplier<T> defSupplier) throws ObjectMappingException {
/* 204 */     Object value = getValue();
/* 205 */     if (value == null) {
/* 206 */       T def = defSupplier.get();
/* 207 */       if (def != null && getOptions().shouldCopyDefaults()) {
/* 208 */         setValue(type, def);
/*     */       }
/* 210 */       return def;
/*     */     } 
/* 212 */     TypeSerializer serial = getOptions().getSerializers().get(type);
/* 213 */     if (serial == null) {
/* 214 */       if (type.getRawType().isInstance(value)) {
/* 215 */         return type.getRawType().cast(value);
/*     */       }
/* 217 */       T def = defSupplier.get();
/* 218 */       if (def != null && getOptions().shouldCopyDefaults()) {
/* 219 */         setValue(type, def);
/*     */       }
/* 221 */       return def;
/*     */     } 
/*     */     
/* 224 */     return (T)serial.deserialize(type, this);
/*     */   }
/*     */   
/*     */   private void insertNewValue(Object newValue, boolean onlyIfNull) {
/* 228 */     attachIfNecessary();
/* 229 */     synchronized (this) {
/*     */       
/* 231 */       ConfigValue value = this.value, oldValue = value;
/* 232 */       if (onlyIfNull && !(oldValue instanceof NullConfigValue)) {
/*     */         return;
/*     */       }
/* 235 */       if (newValue instanceof java.util.Collection) {
/* 236 */         if (!(value instanceof ListConfigValue)) {
/* 237 */           value = new ListConfigValue(this);
/*     */         }
/* 239 */       } else if (newValue instanceof Map) {
/* 240 */         if (!(value instanceof MapConfigValue)) {
/* 241 */           value = new MapConfigValue(this);
/*     */         }
/* 243 */       } else if (!(value instanceof ScalarConfigValue)) {
/* 244 */         value = new ScalarConfigValue(this);
/*     */       } 
/* 246 */       value.setValue(newValue);
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 251 */       this.value = value;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public ConfigurationNode mergeValuesFrom(ConfigurationNode other) {
/* 272 */     if (other.hasMapChildren()) {
/*     */       
/* 274 */       synchronized (this) {
/* 275 */         ConfigValue newValue = this.value, oldValue = newValue;
/* 276 */         if (!(oldValue instanceof MapConfigValue)) {
/* 277 */           if (oldValue instanceof NullConfigValue) {
/* 278 */             newValue = new MapConfigValue(this);
/*     */           } else {
/* 280 */             return this;
/*     */           } 
/*     */         }
/* 283 */         for (Map.Entry<Object, ? extends ConfigurationNode> ent : other.getChildrenMap().entrySet()) {
/* 284 */           SimpleConfigurationNode newChild = createNode(ent.getKey());
/* 285 */           newChild.attached = true;
/* 286 */           newChild.setValue(ent.getValue());
/* 287 */           SimpleConfigurationNode existing = newValue.putChildIfAbsent(ent.getKey(), newChild);
/* 288 */           if (existing != null) {
/* 289 */             existing.mergeValuesFrom(newChild);
/*     */           }
/*     */         } 
/* 292 */         this.value = newValue;
/*     */       } 
/* 294 */     } else if (other.getValue() != null) {
/* 295 */       insertNewValue(other.getValue(), true);
/*     */     } 
/* 297 */     return this;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public SimpleConfigurationNode getNode(Object... path) {
/* 303 */     SimpleConfigurationNode ret = this;
/* 304 */     for (Object el : path) {
/* 305 */       ret = ret.getChild(el, false);
/*     */     }
/* 307 */     return ret;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isVirtual() {
/* 312 */     return !this.attached;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean hasListChildren() {
/* 317 */     return this.value instanceof ListConfigValue;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean hasMapChildren() {
/* 322 */     return this.value instanceof MapConfigValue;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public List<? extends SimpleConfigurationNode> getChildrenList() {
/* 328 */     ConfigValue value = this.value;
/* 329 */     return (value instanceof ListConfigValue) ? (List<? extends SimpleConfigurationNode>)ImmutableList.copyOf(((ListConfigValue)value).values.get()) : 
/* 330 */       Collections.<SimpleConfigurationNode>emptyList();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Map<Object, ? extends SimpleConfigurationNode> getChildrenMap() {
/* 336 */     ConfigValue value = this.value;
/* 337 */     return (value instanceof MapConfigValue) ? (Map<Object, ? extends SimpleConfigurationNode>)ImmutableMap.copyOf(((MapConfigValue)value).values) : 
/* 338 */       Collections.<Object, SimpleConfigurationNode>emptyMap();
/*     */   }
/*     */   
/*     */   protected SimpleConfigurationNode getChild(Object key, boolean attach) {
/* 342 */     SimpleConfigurationNode child = this.value.getChild(key);
/*     */     
/* 344 */     if (child == null) {
/* 345 */       if (attach) {
/* 346 */         attachIfNecessary();
/* 347 */         SimpleConfigurationNode existingChild = this.value.putChildIfAbsent(key, child = createNode(key));
/* 348 */         if (existingChild != null) {
/* 349 */           child = existingChild;
/*     */         } else {
/* 351 */           attachChild(child);
/*     */         } 
/*     */       } else {
/* 354 */         child = createNode(key);
/*     */       } 
/*     */     }
/*     */     
/* 358 */     return child;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean removeChild(Object key) {
/* 363 */     return (possiblyDetach(this.value.putChild(key, null)) != null);
/*     */   }
/*     */   
/*     */   private SimpleConfigurationNode possiblyDetach(SimpleConfigurationNode node) {
/* 367 */     if (node != null) {
/* 368 */       node.attached = false;
/* 369 */       node.clear();
/*     */     } 
/* 371 */     return node;
/*     */   }
/*     */ 
/*     */   
/*     */   public SimpleConfigurationNode getAppendedNode() {
/* 376 */     return getChild(Integer.valueOf(-1), false);
/*     */   }
/*     */ 
/*     */   
/*     */   public Object getKey() {
/* 381 */     return this.key;
/*     */   }
/*     */ 
/*     */   
/*     */   public Object[] getPath() {
/* 386 */     LinkedList<Object> pathElements = new LinkedList();
/* 387 */     ConfigurationNode ptr = this;
/* 388 */     if (ptr.getParent() == null) {
/* 389 */       return new Object[] { getKey() };
/*     */     }
/*     */     
/*     */     do {
/* 393 */       pathElements.addFirst(ptr.getKey());
/* 394 */     } while ((ptr = ptr.getParent()).getParent() != null);
/* 395 */     return pathElements.toArray();
/*     */   }
/*     */   
/*     */   public SimpleConfigurationNode getParent() {
/* 399 */     return this.parent;
/*     */   }
/*     */ 
/*     */   
/*     */   public ConfigurationOptions getOptions() {
/* 404 */     return this.options;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   SimpleConfigurationNode getParentAttached() {
/* 410 */     SimpleConfigurationNode parent = this.parent;
/* 411 */     if (parent.isVirtual()) {
/* 412 */       parent = parent.getParentAttached().attachChildIfAbsent(parent);
/*     */     }
/*     */     
/* 415 */     return this.parent = parent;
/*     */   }
/*     */   private SimpleConfigurationNode attachChildIfAbsent(SimpleConfigurationNode child) {
/*     */     ConfigValue oldValue, newValue;
/* 419 */     if (isVirtual()) {
/* 420 */       throw new IllegalStateException("This parent is not currently attached. This is an internal state violation.");
/*     */     }
/* 422 */     if (!child.getParentAttached().equals(this)) {
/* 423 */       throw new IllegalStateException("Child " + child + " path is not a direct parent of me (" + this + "), cannot attach");
/*     */     }
/*     */ 
/*     */     
/* 427 */     synchronized (this) {
/* 428 */       newValue = oldValue = this.value;
/* 429 */       if (!(oldValue instanceof MapConfigValue)) {
/* 430 */         if (child.key instanceof Integer) {
/* 431 */           if (oldValue instanceof NullConfigValue) {
/* 432 */             newValue = new ListConfigValue(this);
/*     */           }
/* 434 */           else if (!(oldValue instanceof ListConfigValue)) {
/* 435 */             newValue = new ListConfigValue(this, oldValue.getValue());
/*     */           } 
/*     */         } else {
/* 438 */           newValue = new MapConfigValue(this);
/*     */         } 
/*     */       }
/* 441 */       SimpleConfigurationNode oldChild = newValue.putChildIfAbsent(child.key, child);
/* 442 */       if (oldChild != null) {
/* 443 */         return oldChild;
/*     */       }
/* 445 */       this.value = newValue;
/*     */     } 
/* 447 */     if (newValue != oldValue) {
/* 448 */       oldValue.clear();
/*     */     }
/* 450 */     child.attached = true;
/* 451 */     return child;
/*     */   }
/*     */   
/*     */   protected SimpleConfigurationNode createNode(Object path) {
/* 455 */     return new SimpleConfigurationNode(path, this, this.options);
/*     */   }
/*     */   
/*     */   protected void attachIfNecessary() {
/* 459 */     if (!this.attached)
/* 460 */       getParentAttached().attachChild(this); 
/*     */   }
/*     */   
/*     */   protected void attachChild(SimpleConfigurationNode child) {
/*     */     ConfigValue oldValue, newValue;
/* 465 */     if (isVirtual()) {
/* 466 */       throw new IllegalStateException("This parent is not currently attached. This is an internal state violation.");
/*     */     }
/* 468 */     if (!child.getParentAttached().equals(this)) {
/* 469 */       throw new IllegalStateException("Child " + child + " path is not a direct parent of me (" + this + "), cannot attach");
/*     */     }
/*     */ 
/*     */     
/* 473 */     synchronized (this) {
/* 474 */       newValue = oldValue = this.value;
/* 475 */       if (!(oldValue instanceof MapConfigValue)) {
/* 476 */         if (child.key instanceof Integer) {
/* 477 */           if (oldValue instanceof NullConfigValue) {
/* 478 */             newValue = new ListConfigValue(this);
/*     */           }
/* 480 */           else if (!(oldValue instanceof ListConfigValue)) {
/* 481 */             newValue = new ListConfigValue(this, oldValue.getValue());
/*     */           } 
/*     */         } else {
/* 484 */           newValue = new MapConfigValue(this);
/*     */         } 
/*     */       }
/* 487 */       possiblyDetach(newValue.putChild(child.key, child));
/* 488 */       this.value = newValue;
/*     */     } 
/* 490 */     if (newValue != oldValue) {
/* 491 */       oldValue.clear();
/*     */     }
/* 493 */     child.attached = true;
/*     */   }
/*     */   
/*     */   protected void clear() {
/* 497 */     synchronized (this) {
/* 498 */       ConfigValue oldValue = this.value;
/* 499 */       this.value = new NullConfigValue(this);
/* 500 */       oldValue.clear();
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object o) {
/* 508 */     if (this == o) return true; 
/* 509 */     if (!(o instanceof SimpleConfigurationNode)) return false;
/*     */     
/* 511 */     SimpleConfigurationNode that = (SimpleConfigurationNode)o;
/*     */     
/* 513 */     if (this.attached != that.attached) return false; 
/* 514 */     if ((this.key != null) ? !this.key.equals(that.key) : (that.key != null)) return false; 
/* 515 */     if (!this.options.equals(that.options)) return false; 
/* 516 */     if ((this.parent != null) ? !this.parent.equals(that.parent) : (that.parent != null))
/* 517 */       return false; 
/* 518 */     if (!this.value.equals(that.value)) return false;
/*     */     
/* 520 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 525 */     int result = this.options.hashCode();
/* 526 */     result = 31 * result + (this.attached ? 1 : 0);
/* 527 */     result = 31 * result + ((this.key != null) ? this.key.hashCode() : 0);
/* 528 */     result = 31 * result + ((this.parent != null) ? this.parent.hashCode() : 0);
/* 529 */     result = 31 * result + this.value.hashCode();
/* 530 */     return result;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 535 */     return "SimpleConfigurationNode{options=" + this.options + ", attached=" + this.attached + ", key=" + this.key + ", parent=" + this.parent + ", value=" + this.value + "}";
/*     */   }
/*     */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/configuration/abstractconfigure/SimpleConfigurationNode.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */