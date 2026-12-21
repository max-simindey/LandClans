/*     */ package ru.landsproject.api.configuration.json;
/*     */ import com.fasterxml.jackson.core.JsonFactory;
/*     */ import com.fasterxml.jackson.core.JsonGenerator;
/*     */ import com.fasterxml.jackson.core.JsonParser;
/*     */ import com.fasterxml.jackson.core.JsonToken;
/*     */ import java.io.File;
/*     */ import java.io.IOException;
/*     */ import java.io.Writer;
/*     */ import java.net.URL;
/*     */ import java.nio.file.Path;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Optional;
/*     */ import java.util.concurrent.Callable;
/*     */ import ru.landsproject.api.configuration.abstractconfigure.ConfigurationNode;
/*     */ import ru.landsproject.api.configuration.abstractconfigure.ConfigurationOptions;
/*     */ import ru.landsproject.api.configuration.abstractconfigure.commented.CommentedConfigurationNode;
/*     */ import ru.landsproject.api.configuration.abstractconfigure.loader.AbstractConfigurationLoader;
/*     */ import ru.landsproject.api.configuration.abstractconfigure.loader.CommentHandler;
/*     */ import ru.landsproject.api.configuration.abstractconfigure.loader.CommentHandlers;
/*     */ import ru.landsproject.api.configuration.abstractconfigure.loader.HeaderMode;
/*     */ 
/*     */ public class JSONConfigurationLoader extends AbstractConfigurationLoader<ConfigurationNode> {
/*     */   private final JsonFactory factory;
/*     */   private final int indent;
/*     */   private final FieldValueSeparatorStyle fieldValueSeparatorStyle;
/*     */   
/*     */   public static class Builder extends AbstractConfigurationLoader.Builder<Builder> {
/*  30 */     private final JsonFactory factory = new JsonFactory();
/*  31 */     private int indent = 4;
/*  32 */     private FieldValueSeparatorStyle fieldValueSeparatorStyle = FieldValueSeparatorStyle.SPACE_AFTER;
/*     */     
/*     */     protected Builder() {
/*  35 */       this.factory.disable(JsonParser.Feature.AUTO_CLOSE_SOURCE);
/*  36 */       this.factory.enable(JsonParser.Feature.ALLOW_COMMENTS);
/*  37 */       this.factory.enable(JsonParser.Feature.ALLOW_YAML_COMMENTS);
/*  38 */       this.factory.enable(JsonParser.Feature.ALLOW_BACKSLASH_ESCAPING_ANY_CHARACTER);
/*  39 */       this.factory.enable(JsonParser.Feature.ALLOW_UNQUOTED_FIELD_NAMES);
/*  40 */       this.factory.enable(JsonParser.Feature.ALLOW_SINGLE_QUOTES);
/*  41 */       this.factory.enable(JsonParser.Feature.ALLOW_NON_NUMERIC_NUMBERS);
/*  42 */       this.factory.enable(JsonParser.Feature.ALLOW_UNQUOTED_CONTROL_CHARS);
/*     */     }
/*     */     
/*     */     public JsonFactory getFactory() {
/*  46 */       return this.factory;
/*     */     }
/*     */     
/*     */     public Builder setIndent(int indent) {
/*  50 */       this.indent = indent;
/*  51 */       return this;
/*     */     }
/*     */     
/*     */     public Builder setFieldValueSeparatorStyle(FieldValueSeparatorStyle style) {
/*  55 */       this.fieldValueSeparatorStyle = style;
/*  56 */       return this;
/*     */     }
/*     */ 
/*     */     
/*     */     public JSONConfigurationLoader build() {
/*  61 */       return new JSONConfigurationLoader(this);
/*     */     }
/*     */     
/*     */     public int getIndent() {
/*  65 */       return this.indent;
/*     */     }
/*     */     
/*     */     public FieldValueSeparatorStyle getFieldValueSeparatorStyle() {
/*  69 */       return this.fieldValueSeparatorStyle;
/*     */     }
/*     */   }
/*     */   
/*     */   public static Builder builder() {
/*  74 */     return new Builder();
/*     */   }
/*     */   
/*     */   protected JSONConfigurationLoader(Builder builder) {
/*  78 */     super(builder, new CommentHandler[] { (CommentHandler)CommentHandlers.DOUBLE_SLASH, (CommentHandler)CommentHandlers.SLASH_BLOCK, (CommentHandler)CommentHandlers.HASH });
/*     */     
/*  80 */     this.factory = builder.getFactory();
/*  81 */     this.indent = builder.getIndent();
/*  82 */     this.fieldValueSeparatorStyle = builder.getFieldValueSeparatorStyle();
/*     */   }
/*     */ 
/*     */   
/*     */   protected void loadInternal(ConfigurationNode node, BufferedReader reader) throws IOException {
/*  87 */     JsonParser parser = this.factory.createParser(reader); 
/*  88 */     try { parser.nextToken();
/*  89 */       parseValue(parser, node);
/*  90 */       if (parser != null) parser.close();  } catch (Throwable throwable) { if (parser != null)
/*     */         try { parser.close(); }
/*     */         catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }
/*     */           throw throwable; }
/*  94 */      } private void parseValue(JsonParser parser, ConfigurationNode node) throws IOException { double doubleVal; long longVal; JsonToken token = parser.getCurrentToken();
/*  95 */     switch (token) {
/*     */       case START_OBJECT:
/*  97 */         parseObject(parser, node);
/*     */       
/*     */       case START_ARRAY:
/* 100 */         parseArray(parser, node);
/*     */       
/*     */       case VALUE_NUMBER_FLOAT:
/* 103 */         doubleVal = parser.getDoubleValue();
/* 104 */         if ((float)doubleVal != doubleVal) {
/* 105 */           node.setValue(Double.valueOf(parser.getDoubleValue()));
/*     */         } else {
/* 107 */           node.setValue(Float.valueOf(parser.getFloatValue()));
/*     */         } 
/*     */       
/*     */       case VALUE_NUMBER_INT:
/* 111 */         longVal = parser.getLongValue();
/* 112 */         if ((int)longVal != longVal) {
/* 113 */           node.setValue(Long.valueOf(parser.getLongValue()));
/*     */         } else {
/* 115 */           node.setValue(Integer.valueOf(parser.getIntValue()));
/*     */         } 
/*     */       
/*     */       case VALUE_STRING:
/* 119 */         node.setValue(parser.getText());
/*     */       
/*     */       case VALUE_TRUE:
/*     */       case VALUE_FALSE:
/* 123 */         node.setValue(Boolean.valueOf(parser.getBooleanValue()));
/*     */       
/*     */       case VALUE_NULL:
/*     */       case FIELD_NAME:
/*     */         return;
/*     */     } 
/* 129 */     throw new IOException("Unsupported token type: " + token + " (at " + parser.getTokenLocation() + ")"); }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void parseArray(JsonParser parser, ConfigurationNode node) throws IOException {
/*     */     JsonToken token;
/* 136 */     while ((token = parser.nextToken()) != null) {
/* 137 */       switch (token) {
/*     */         case END_ARRAY:
/*     */           return;
/*     */       } 
/* 141 */       parseValue(parser, node.getAppendedNode());
/*     */     } 
/*     */     
/* 144 */     throw new JsonParseException("Reached end of stream with unclosed array!", parser.getCurrentLocation());
/*     */   }
/*     */ 
/*     */   
/*     */   private void parseObject(JsonParser parser, ConfigurationNode node) throws IOException {
/*     */     JsonToken token;
/* 150 */     while ((token = parser.nextToken()) != null) {
/* 151 */       switch (token) {
/*     */         case END_OBJECT:
/*     */           return;
/*     */       } 
/* 155 */       parseValue(parser, node.getNode(new Object[] { parser.getCurrentName() }));
/*     */     } 
/*     */     
/* 158 */     throw new JsonParseException(parser, "Reached end of stream with unclosed array!", parser.getCurrentLocation());
/*     */   }
/*     */ 
/*     */   
/*     */   public void saveInternal(ConfigurationNode node, Writer writer) throws IOException {
/* 163 */     JsonGenerator generator = this.factory.createGenerator(writer); 
/* 164 */     try { generator.setPrettyPrinter((PrettyPrinter)new ConfiguratePrettyPrinter(this.indent, this.fieldValueSeparatorStyle));
/* 165 */       generateValue(generator, node);
/* 166 */       generator.flush();
/* 167 */       writer.write(SYSTEM_LINE_SEPARATOR);
/* 168 */       if (generator != null) generator.close();  }
/*     */     catch (Throwable throwable) { if (generator != null)
/*     */         try { generator.close(); }
/*     */         catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }
/*     */           throw throwable; }
/* 173 */      } public CommentedConfigurationNode createEmptyNode(ConfigurationOptions options) { options = options.setAcceptedTypes((Set)ImmutableSet.of(Map.class, List.class, Double.class, Float.class, Long.class, Integer.class, (Object[])new Class[] { Boolean.class, String.class, byte[].class }));
/*     */     
/* 175 */     return (CommentedConfigurationNode)SimpleCommentedConfigurationNode.root(options); }
/*     */ 
/*     */   
/*     */   private void generateValue(JsonGenerator generator, ConfigurationNode node) throws IOException {
/* 179 */     if (node.hasMapChildren()) {
/* 180 */       generateObject(generator, node);
/* 181 */     } else if (node.hasListChildren()) {
/* 182 */       generateArray(generator, node);
/*     */     } else {
/* 184 */       Object raw = node.getValue();
/* 185 */       if (raw instanceof Double) {
/* 186 */         generator.writeNumber(((Double)raw).doubleValue());
/* 187 */       } else if (raw instanceof Float) {
/* 188 */         generator.writeNumber(((Float)raw).floatValue());
/* 189 */       } else if (raw instanceof Long) {
/* 190 */         generator.writeNumber(((Long)raw).longValue());
/* 191 */       } else if (raw instanceof Integer) {
/* 192 */         generator.writeNumber(((Integer)raw).intValue());
/* 193 */       } else if (raw instanceof Boolean) {
/* 194 */         generator.writeBoolean(((Boolean)raw).booleanValue());
/* 195 */       } else if (raw instanceof byte[]) {
/* 196 */         generator.writeBinary((byte[])raw);
/*     */       } else {
/* 198 */         generator.writeString(raw.toString());
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   private void generateComment(JsonGenerator generator, ConfigurationNode node, boolean inArray) throws IOException {
/* 204 */     if (node instanceof CommentedConfigurationNode) {
/* 205 */       CommentedConfigurationNode commentedConfigurationNode = (CommentedConfigurationNode)node;
/* 206 */       Optional<String> comment = commentedConfigurationNode.getComment();
/* 207 */       if (comment.isPresent()) {
/* 208 */         if (this.indent == 0) {
/* 209 */           generator.writeRaw("/*");
/* 210 */           generator.writeRaw(((String)comment.get()).replaceAll("\\* /", ""));
/* 211 */           generator.writeRaw("* /");
/*     */         } else {
/* 213 */           generator.getPrettyPrinter().beforeObjectEntries(generator);
/* 214 */           for (Iterator<String> it = LINE_SPLITTER.split(comment.get()).iterator(); it.hasNext(); ) {
/* 215 */             generator.writeRaw("// ");
/* 216 */             generator.writeRaw(it.next());
/* 217 */             if (it.hasNext()) {
/* 218 */               generator.writeRaw(SYSTEM_LINE_SEPARATOR);
/*     */             }
/*     */           } 
/* 221 */           if (inArray) {
/* 222 */             generator.writeRaw(SYSTEM_LINE_SEPARATOR);
/*     */           }
/*     */         } 
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   private void generateObject(JsonGenerator generator, ConfigurationNode node) throws IOException {
/* 231 */     if (!node.hasMapChildren()) {
/* 232 */       throw new IOException("Node passed to generateObject does not have map children!");
/*     */     }
/* 234 */     generator.writeStartObject();
/* 235 */     for (Map.Entry<Object, ? extends ConfigurationNode> ent : (Iterable<Map.Entry<Object, ? extends ConfigurationNode>>)node.getChildrenMap().entrySet()) {
/* 236 */       generateComment(generator, ent.getValue(), false);
/* 237 */       generator.writeFieldName(ent.getKey().toString());
/* 238 */       generateValue(generator, ent.getValue());
/*     */     } 
/* 240 */     generator.writeEndObject();
/*     */   }
/*     */ 
/*     */   
/*     */   private void generateArray(JsonGenerator generator, ConfigurationNode node) throws IOException {
/* 245 */     if (!node.hasListChildren()) {
/* 246 */       throw new IOException("Node passed to generateArray does not have list children!");
/*     */     }
/* 248 */     List<? extends ConfigurationNode> children = node.getChildrenList();
/* 249 */     generator.writeStartArray(children.size());
/* 250 */     for (ConfigurationNode child : children) {
/* 251 */       generateComment(generator, child, true);
/* 252 */       generateValue(generator, child);
/*     */     } 
/* 254 */     generator.writeEndArray();
/*     */   }
/*     */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/configuration/json/JSONConfigurationLoader.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */