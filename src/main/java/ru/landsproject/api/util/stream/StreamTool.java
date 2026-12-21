/*    */ package ru.landsproject.api.util.stream;
/*    */ import java.io.File;
/*    */ import java.io.FileOutputStream;
/*    */ import java.io.IOException;
/*    */ import java.io.InputStream;
/*    */ import java.io.OutputStream;
/*    */ import java.net.URL;
/*    */ import java.net.URLConnection;
/*    */ import java.util.logging.Logger;
/*    */ import org.jetbrains.annotations.NotNull;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public class StreamTool {
/*    */   public static void saveResource(Class<?> clazz, File folder, @NotNull String resourcePath, boolean replace) {
/* 15 */     if (resourcePath == null) $$$reportNull$$$0(0);  if (resourcePath != null && !resourcePath.equals("")) {
/* 16 */       resourcePath = resourcePath.replace('\\', '/');
/* 17 */       InputStream in = getResource(clazz, resourcePath);
/* 18 */       if (in == null) {
/* 19 */         File file = new File(folder, resourcePath);
/*    */         try {
/* 21 */           file.createNewFile();
/* 22 */         } catch (IOException e) {
/* 23 */           throw new RuntimeException(e);
/*    */         } 
/*    */       } else {
/* 26 */         File outFile = new File(folder, resourcePath);
/* 27 */         int lastIndex = resourcePath.lastIndexOf('/');
/* 28 */         File outDir = new File(folder, resourcePath.substring(0, (lastIndex >= 0) ? lastIndex : 0));
/* 29 */         if (!outDir.exists()) {
/* 30 */           outDir.mkdirs();
/*    */         }
/*    */         
/*    */         try {
/* 34 */           if (outFile.exists() && !replace) {
/* 35 */             Logger.getGlobal().warning("Could not save " + outFile.getName() + " to " + outFile + " because " + outFile.getName() + " already exists.");
/*    */           } else {
/* 37 */             OutputStream out = new FileOutputStream(outFile);
/* 38 */             byte[] buf = new byte[1024];
/*    */             
/*    */             int len;
/* 41 */             while ((len = in.read(buf)) > 0) {
/* 42 */               out.write(buf, 0, len);
/*    */             }
/*    */             
/* 45 */             out.close();
/* 46 */             in.close();
/*    */           } 
/* 48 */         } catch (IOException ex) {
/* 49 */           Logger.getGlobal().severe("Could not save " + outFile.getName() + " to " + outFile + ex);
/*    */         } 
/*    */       } 
/*    */     } else {
/*    */       
/* 54 */       throw new IllegalArgumentException("ResourcePath cannot be null or empty");
/*    */     } 
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public static InputStream getResource(@NotNull Class<?> clazz, @NotNull String filename) {
/* 60 */     if (clazz == null) $$$reportNull$$$0(1);  if (filename == null) $$$reportNull$$$0(2);  try { URL url = clazz.getClassLoader().getResource(filename);
/* 61 */       if (url == null) {
/* 62 */         return null;
/*    */       }
/* 64 */       URLConnection connection = url.openConnection();
/* 65 */       connection.setUseCaches(false);
/* 66 */       return connection.getInputStream(); }
/*    */     
/* 68 */     catch (IOException ex)
/* 69 */     { return null; }
/*    */   
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/util/stream/StreamTool.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */