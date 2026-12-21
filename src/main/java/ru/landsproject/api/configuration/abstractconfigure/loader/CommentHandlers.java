/*     */ package ru.landsproject.api.configuration.abstractconfigure.loader;
/*     */ 
/*     */ import com.google.common.collect.Collections2;
/*     */ import java.io.BufferedReader;
/*     */ import java.io.IOException;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collection;
/*     */ import java.util.Optional;
/*     */ import java.util.stream.Collectors;
/*     */ 
/*     */ public enum CommentHandlers
/*     */   implements CommentHandler
/*     */ {
/*  14 */   HASH("#"),
/*  15 */   DOUBLE_SLASH("//"),
/*  16 */   SLASH_BLOCK
/*     */   {
/*     */     public Optional<String> extractHeader(BufferedReader reader) throws IOException {
/*  19 */       StringBuilder build = new StringBuilder();
/*  20 */       String line = reader.readLine();
/*  21 */       if (line == null) {
/*  22 */         return Optional.empty();
/*     */       }
/*  24 */       if (!line.trim().startsWith("/*")) {
/*  25 */         return Optional.empty();
/*     */       }
/*  27 */       line = line.substring(line.indexOf("/*") + 2);
/*  28 */       if (handleSingleLine(build, line)) {
/*  29 */         for (line = reader.readLine(); line != null && 
/*  30 */           handleSingleLine(build, line); line = reader.readLine());
/*     */       }
/*     */ 
/*     */ 
/*     */       
/*  35 */       line = reader.readLine();
/*  36 */       if (line != null && !line.trim().isEmpty()) {
/*  37 */         return Optional.empty();
/*     */       }
/*     */       
/*  40 */       if (build.length() > 0) {
/*  41 */         return Optional.of(build.toString());
/*     */       }
/*  43 */       return Optional.empty();
/*     */     }
/*     */ 
/*     */     
/*     */     private boolean handleSingleLine(StringBuilder builder, String line) {
/*  48 */       boolean moreLines = true;
/*  49 */       if (line.trim().endsWith("*/")) {
/*  50 */         line = line.substring(0, line.lastIndexOf("*/"));
/*  51 */         if (line.endsWith(" ")) {
/*  52 */           line = line.substring(0, line.length() - 1);
/*     */         }
/*     */         
/*  55 */         moreLines = false;
/*  56 */         if (line.isEmpty()) {
/*  57 */           return false;
/*     */         }
/*     */       } 
/*  60 */       if (line.trim().startsWith("*")) {
/*  61 */         line = line.substring(line.indexOf("*") + 1);
/*     */       }
/*     */       
/*  64 */       if (line.startsWith(" ")) {
/*  65 */         line = line.substring(1);
/*     */       }
/*     */       
/*  68 */       if (builder.length() > 0) {
/*  69 */         builder.append("\n");
/*     */       }
/*  71 */       builder.append(line.replace("\r", "").replace("\n", "").replace("\r\n", ""));
/*  72 */       return moreLines;
/*     */     }
/*     */ 
/*     */     
/*     */     public Collection<String> toComment(Collection<String> lines) {
/*  77 */       if (lines.size() == 1) {
/*  78 */         return (Collection<String>)lines.stream().map(i -> "/* " + i + " */").collect(Collectors.toList());
/*     */       }
/*  80 */       Collection<String> ret = new ArrayList<>();
/*  81 */       ret.add("/*");
/*  82 */       ret.addAll((Collection<? extends String>)lines.stream().map(i -> " * " + i).collect(Collectors.toList()));
/*  83 */       ret.add(" */");
/*  84 */       return ret;
/*     */     }
/*     */   };
/*     */ 
/*     */   
/*     */   private static final int READAHEAD_LEN = 4096;
/*     */   
/*     */   private final String commentPrefix;
/*     */ 
/*     */   
/*     */   CommentHandlers() {
/*  95 */     this.commentPrefix = null;
/*     */   }
/*     */   
/*     */   CommentHandlers(String commentPrefix) {
/*  99 */     this.commentPrefix = commentPrefix;
/*     */   }
/*     */   
/*     */   public Optional<String> extractHeader(BufferedReader reader) throws IOException {
/* 103 */     StringBuilder build = new StringBuilder();
/* 104 */     for (String line = reader.readLine(); line != null; line = reader.readLine()) {
/* 105 */       if (line.trim().startsWith(this.commentPrefix)) {
/* 106 */         line = line.substring(line.indexOf(this.commentPrefix) + 1);
/* 107 */         if (line.startsWith(" ")) {
/* 108 */           line = line.substring(1);
/*     */         }
/* 110 */         if (build.length() > 0) {
/* 111 */           build.append("\n");
/*     */         }
/* 113 */         build.append(line);
/*     */       } else {
/* 115 */         if (line.trim().isEmpty()) {
/*     */           break;
/*     */         }
/* 118 */         return Optional.empty();
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 123 */     return (build.length() > 0) ? Optional.<String>ofNullable(build.toString()) : Optional.<String>empty();
/*     */   }
/*     */ 
/*     */   
/*     */   public Collection<String> toComment(Collection<String> lines) {
/* 128 */     return Collections2.transform(lines, s -> s.startsWith(" ") ? (this.commentPrefix + this.commentPrefix) : (this.commentPrefix + " " + this.commentPrefix));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String extractComment(BufferedReader reader, CommentHandler... allowedHeaderTypes) throws IOException {
/* 138 */     reader.mark(4096);
/* 139 */     for (CommentHandler handler : allowedHeaderTypes) {
/* 140 */       Optional<String> comment = handler.extractHeader(reader);
/* 141 */       if (!comment.isPresent()) {
/* 142 */         reader.reset();
/*     */       } else {
/* 144 */         return comment.get();
/*     */       } 
/*     */     } 
/* 147 */     return null;
/*     */   }
/*     */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/configuration/abstractconfigure/loader/CommentHandlers.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */