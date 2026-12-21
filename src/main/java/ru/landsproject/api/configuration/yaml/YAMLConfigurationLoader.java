/*     */ package ru.landsproject.api.configuration.yaml;
/*     */ import java.io.BufferedReader;
/*     */ import java.io.BufferedWriter;
/*     */ import java.io.File;
/*     */ import java.io.IOException;
/*     */ import java.io.Writer;
/*     */ import java.net.URL;
/*     */ import java.nio.charset.StandardCharsets;
/*     */ import java.nio.file.Path;
/*     */ import java.util.Map;
/*     */ import java.util.concurrent.Callable;
/*     */ import org.yaml.snakeyaml.DumperOptions;
/*     */ import org.yaml.snakeyaml.Yaml;
/*     */ import ru.landsproject.api.configuration.abstractconfigure.ConfigurationNode;
/*     */ import ru.landsproject.api.configuration.abstractconfigure.ConfigurationOptions;
/*     */ import ru.landsproject.api.configuration.abstractconfigure.loader.AbstractConfigurationLoader;
/*     */ import ru.landsproject.api.configuration.abstractconfigure.loader.AtomicFiles;
/*     */ import ru.landsproject.api.configuration.abstractconfigure.loader.CommentHandler;
/*     */ import ru.landsproject.api.configuration.abstractconfigure.loader.HeaderMode;
/*     */ 
/*     */ public class YAMLConfigurationLoader extends AbstractConfigurationLoader<ConfigurationNode> {
/*     */   private final ThreadLocal<Yaml> yaml;
/*     */   
/*     */   public static class Builder extends AbstractConfigurationLoader.Builder<Builder> {
/*  25 */     private final DumperOptions options = new DumperOptions();
/*     */     
/*     */     protected Builder() {
/*  28 */       setIndent(4);
/*     */     }
/*     */     
/*     */     public Builder setIndent(int indent) {
/*  32 */       this.options.setIndent(indent);
/*  33 */       return this;
/*     */     }
/*     */     
/*     */     public Builder setFlowStyle(DumperOptions.FlowStyle style) {
/*  37 */       this.options.setDefaultFlowStyle(style);
/*  38 */       return this;
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*     */     public YAMLConfigurationLoader build() {
/*  44 */       return new YAMLConfigurationLoader(this);
/*     */     }
/*     */   }
/*     */   
/*     */   public static Builder builder() {
/*  49 */     return new Builder();
/*     */   }
/*     */   
/*     */   private YAMLConfigurationLoader(Builder builder) {
/*  53 */     super(builder, new CommentHandler[] { (CommentHandler)CommentHandlers.HASH });
/*  54 */     final DumperOptions opts = builder.options;
/*  55 */     this.yaml = new ThreadLocal<Yaml>()
/*     */       {
/*     */         protected Yaml initialValue() {
/*  58 */           return new Yaml(opts);
/*     */         }
/*     */       };
/*     */   }
/*     */ 
/*     */   
/*     */   protected void loadInternal(ConfigurationNode node, BufferedReader reader) throws IOException {
/*  65 */     node.setValue(((Yaml)this.yaml.get()).load(reader));
/*     */   }
/*     */ 
/*     */   
/*     */   protected void saveInternal(ConfigurationNode node, Writer writer) throws IOException {
/*  70 */     ((Yaml)this.yaml.get()).dump(node.getValue(), writer);
/*     */   }
/*     */ 
/*     */   
/*     */   public ConfigurationNode createEmptyNode(ConfigurationOptions options) {
/*  75 */     return (ConfigurationNode)SimpleConfigurationNode.root(options);
/*     */   }
/*     */ 
/*     */   
/*     */   public void save(ConfigurationNode node, File file) throws IOException {
/*  80 */     if (!canSave()) {
/*  81 */       throw new IOException("No sink present to write to!");
/*     */     }
/*     */     
/*  84 */     DumperOptions dumperOptions = new DumperOptions();
/*  85 */     dumperOptions.setIndent(2);
/*  86 */     dumperOptions.setDefaultFlowStyle(DumperOptions.FlowStyle.BLOCK);
/*  87 */     Path absPath = ((Path)Objects.<Path>requireNonNull(file.toPath(), "path")).toAbsolutePath();
/*  88 */     Callable<BufferedWriter> sink = AtomicFiles.createAtomicWriterFactory(absPath, StandardCharsets.UTF_8); 
/*  89 */     try { Writer writer = sink.call(); 
/*  90 */       try { Yaml yaml = new Yaml(dumperOptions);
/*     */ 
/*     */         
/*  93 */         String header = node.getOptions().getHeader();
/*  94 */         if (header != null && !header.isEmpty()) {
/*  95 */           String[] headerLines = header.split("\\n");
/*  96 */           for (String line : headerLines) {
/*  97 */             writer.write("# ");
/*  98 */             writer.write(line);
/*  99 */             writer.write(System.lineSeparator());
/*     */           } 
/* 101 */           writer.write(System.lineSeparator());
/*     */         } 
/*     */ 
/*     */         
/* 105 */         Map<String, Object> data = saveInternalToMap(node);
/* 106 */         yaml.dump(data, writer);
/* 107 */         if (writer != null) writer.close();  } catch (Throwable throwable) { if (writer != null) try { writer.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }   throw throwable; }  } catch (Exception e)
/* 108 */     { if (e instanceof IOException) {
/* 109 */         throw (IOException)e;
/*     */       }
/* 111 */       throw new IOException(e); }
/*     */   
/*     */   }
/*     */ 
/*     */   
/*     */   private Map<String, Object> saveInternalToMap(ConfigurationNode node) {
/* 117 */     Map<String, Object> dataMap = new LinkedHashMap<>();
/* 118 */     for (Map.Entry<Object, ? extends ConfigurationNode> entry : (Iterable<Map.Entry<Object, ? extends ConfigurationNode>>)node.getChildrenMap().entrySet()) {
/* 119 */       String key = entry.getKey().toString();
/* 120 */       ConfigurationNode childNode = entry.getValue();
/* 121 */       if (childNode.getValue() != null) {
/* 122 */         Object value = childNode.getValue();
/* 123 */         dataMap.put(key, value);
/*     */       } 
/*     */     } 
/* 126 */     return dataMap;
/*     */   }
/*     */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/configuration/yaml/YAMLConfigurationLoader.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */