/*     */ package ru.landsproject.api.configuration.abstractconfigure.loader;
/*     */ import com.google.common.base.Splitter;
/*     */ import java.io.BufferedReader;
/*     */ import java.io.BufferedWriter;
/*     */ import java.io.File;
/*     */ import java.io.FileNotFoundException;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStreamReader;
/*     */ import java.io.Writer;
/*     */ import java.net.URL;
/*     */ import java.nio.charset.StandardCharsets;
/*     */ import java.nio.file.Files;
/*     */ import java.nio.file.Path;
/*     */ import java.util.Collection;
/*     */ import java.util.Objects;
/*     */ import java.util.concurrent.Callable;
/*     */ import ru.landsproject.api.configuration.abstractconfigure.ConfigurationNode;
/*     */ import ru.landsproject.api.configuration.abstractconfigure.ConfigurationOptions;
/*     */ 
/*     */ public abstract class AbstractConfigurationLoader<NodeType extends ConfigurationNode> implements ConfigurationLoader<NodeType> {
/*     */   public static final String CONFIGURATE_LINE_SEPARATOR = "\n";
/*  22 */   protected static final Splitter LINE_SPLITTER = Splitter.on("\n");
/*  23 */   protected static final String SYSTEM_LINE_SEPARATOR = System.lineSeparator();
/*     */   protected final Callable<BufferedReader> source;
/*     */   private final Callable<BufferedWriter> sink;
/*     */   private final CommentHandler[] commentHandlers;
/*     */   private final HeaderMode headerMode;
/*     */   private final ConfigurationOptions defaultOptions;
/*     */   
/*     */   protected static abstract class Builder<T extends Builder> {
/*  31 */     protected HeaderMode headerMode = HeaderMode.PRESERVE;
/*     */     protected Callable<BufferedReader> source;
/*     */     protected Callable<BufferedWriter> sink;
/*  34 */     protected ConfigurationOptions defaultOptions = ConfigurationOptions.defaults();
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     private T self() {
/*  40 */       return (T)this;
/*     */     }
/*     */     
/*     */     public T setFile(File file) {
/*  44 */       return setPath(file.toPath());
/*     */     }
/*     */     
/*     */     public T setPath(Path path) {
/*  48 */       Path absPath = ((Path)Objects.<Path>requireNonNull(path, "path")).toAbsolutePath();
/*  49 */       this.source = (() -> Files.newBufferedReader(absPath, StandardCharsets.UTF_8));
/*  50 */       this.sink = AtomicFiles.createAtomicWriterFactory(absPath, StandardCharsets.UTF_8);
/*  51 */       return self();
/*     */     }
/*     */     
/*     */     public T setURL(URL url) {
/*  55 */       this.source = (() -> new BufferedReader(new InputStreamReader(url.openConnection().getInputStream(), StandardCharsets.UTF_8)));
/*  56 */       return self();
/*     */     }
/*     */     
/*     */     public T setSource(Callable<BufferedReader> source) {
/*  60 */       this.source = source;
/*  61 */       return self();
/*     */     }
/*     */     
/*     */     public T setSink(Callable<BufferedWriter> sink) {
/*  65 */       this.sink = sink;
/*  66 */       return self();
/*     */     }
/*     */     
/*     */     public Callable<BufferedReader> getSource() {
/*  70 */       return this.source;
/*     */     }
/*     */     
/*     */     public Callable<BufferedWriter> getSink() {
/*  74 */       return this.sink;
/*     */     }
/*     */     
/*     */     @Deprecated
/*     */     public T setPreservesHeader(boolean preservesHeader) {
/*  79 */       this.headerMode = preservesHeader ? HeaderMode.PRESERVE : HeaderMode.PRESET;
/*  80 */       return self();
/*     */     }
/*     */     
/*     */     @Deprecated
/*     */     public boolean preservesHeader() {
/*  85 */       return (this.headerMode == HeaderMode.PRESERVE);
/*     */     }
/*     */     
/*     */     public T setHeaderMode(HeaderMode mode) {
/*  89 */       this.headerMode = mode;
/*  90 */       return self();
/*     */     }
/*     */     
/*     */     public HeaderMode getHeaderMode() {
/*  94 */       return this.headerMode;
/*     */     }
/*     */     
/*     */     public T setDefaultOptions(ConfigurationOptions defaultOptions) {
/*  98 */       this.defaultOptions = Objects.<ConfigurationOptions>requireNonNull(defaultOptions, "defaultOptions");
/*  99 */       return self();
/*     */     }
/*     */     
/*     */     public ConfigurationOptions getDefaultOptions() {
/* 103 */       return this.defaultOptions;
/*     */     }
/*     */ 
/*     */     
/*     */     public abstract AbstractConfigurationLoader build();
/*     */   }
/*     */   
/*     */   protected AbstractConfigurationLoader(Builder<?> builder, CommentHandler[] commentHandlers) {
/* 111 */     this.source = builder.getSource();
/* 112 */     this.sink = builder.getSink();
/* 113 */     this.headerMode = builder.getHeaderMode();
/* 114 */     this.defaultOptions = builder.getDefaultOptions();
/* 115 */     this.commentHandlers = commentHandlers;
/*     */   }
/*     */   
/*     */   public CommentHandler getDefaultCommentHandler() {
/* 119 */     return this.commentHandlers[0];
/*     */   }
/*     */ 
/*     */   
/*     */   public NodeType load(ConfigurationOptions options) throws IOException {
/* 124 */     if (!canLoad())
/* 125 */       throw new IOException("No source present to read from!"); 
/*     */     
/* 127 */     try { BufferedReader reader = this.source.call();
/*     */       
/* 129 */       try { if (this.headerMode == HeaderMode.PRESERVE || this.headerMode == HeaderMode.NONE) {
/* 130 */           String comment = CommentHandlers.extractComment(reader, this.commentHandlers);
/* 131 */           if (comment != null && comment.length() > 0) {
/* 132 */             options = options.setHeader(comment);
/*     */           }
/*     */         } 
/* 135 */         NodeType node = createEmptyNode(options);
/* 136 */         loadInternal(node, reader);
/* 137 */         NodeType nodeType1 = node;
/* 138 */         if (reader != null) reader.close();  return nodeType1; } catch (Throwable throwable) { if (reader != null) try { reader.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }   throw throwable; }  } catch (FileNotFoundException|java.nio.file.NoSuchFileException fileNotFoundException)
/*     */     {  }
/* 140 */     catch (Exception e)
/* 141 */     { if (e instanceof IOException) {
/* 142 */         throw (IOException)e;
/*     */       }
/* 144 */       throw new IOException(e); }
/*     */ 
/*     */     
/* 147 */     return createEmptyNode(options);
/*     */   }
/*     */ 
/*     */   
/*     */   protected abstract void loadInternal(NodeType paramNodeType, BufferedReader paramBufferedReader) throws IOException;
/*     */   
/*     */   public void save(ConfigurationNode node, File file) throws IOException {
/* 154 */     if (!canSave())
/* 155 */       throw new IOException("No sink present to write to!"); 
/*     */     
/* 157 */     try { Writer writer = this.sink.call(); 
/* 158 */       try { if (this.headerMode != HeaderMode.NONE) {
/* 159 */           String header = node.getOptions().getHeader();
/* 160 */           if (header != null && !header.isEmpty()) {
/* 161 */             for (String line : getDefaultCommentHandler().toComment((Collection<String>)ImmutableList.copyOf(LINE_SPLITTER.split(header)))) {
/* 162 */               writer.write(line);
/* 163 */               writer.write(SYSTEM_LINE_SEPARATOR);
/*     */             } 
/* 165 */             writer.write(SYSTEM_LINE_SEPARATOR);
/*     */           } 
/*     */         } 
/* 168 */         saveInternal(node, writer);
/* 169 */         if (writer != null) writer.close();  } catch (Throwable throwable) { if (writer != null) try { writer.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }   throw throwable; }  } catch (Exception e)
/* 170 */     { if (e instanceof IOException) {
/* 171 */         throw (IOException)e;
/*     */       }
/* 173 */       throw new IOException(e); }
/*     */   
/*     */   }
/*     */ 
/*     */   
/*     */   protected abstract void saveInternal(ConfigurationNode paramConfigurationNode, Writer paramWriter) throws IOException;
/*     */ 
/*     */   
/*     */   public ConfigurationOptions getDefaultOptions() {
/* 182 */     return this.defaultOptions;
/*     */   }
/*     */   
/*     */   public boolean canLoad() {
/* 186 */     return (this.source != null);
/*     */   }
/*     */   
/*     */   public boolean canSave() {
/* 190 */     return (this.sink != null);
/*     */   }
/*     */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/configuration/abstractconfigure/loader/AbstractConfigurationLoader.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */