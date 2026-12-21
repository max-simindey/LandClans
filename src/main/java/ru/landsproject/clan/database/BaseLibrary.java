/*    */ package ru.landsproject.clan.database;
/*    */ 
/*    */ import java.io.File;
/*    */ import java.io.IOException;
/*    */ import java.io.InputStream;
/*    */ import java.net.MalformedURLException;
/*    */ import java.net.URL;
/*    */ import java.nio.file.CopyOption;
/*    */ import java.nio.file.Files;
/*    */ import java.nio.file.Path;
/*    */ import java.nio.file.StandardCopyOption;
/*    */ import java.nio.file.attribute.FileAttribute;
/*    */ 
/*    */ public enum BaseLibrary {
/* 15 */   H2_V1("com.h2database", "h2", "1.4.200"),
/*    */ 
/*    */ 
/*    */ 
/*    */   
/* 20 */   H2_V2("com.h2database", "h2", "2.1.214"),
/*    */ 
/*    */ 
/*    */ 
/*    */   
/* 25 */   MYSQL("com.mysql", "mysql-connector-j", "8.0.33"),
/*    */ 
/*    */ 
/*    */ 
/*    */   
/* 30 */   MARIADB("org.mariadb.jdbc", "mariadb-java-client", "3.1.4"),
/*    */ 
/*    */ 
/*    */ 
/*    */   
/* 35 */   POSTGRESQL("org.postgresql", "postgresql", "42.5.1"),
/*    */ 
/*    */ 
/*    */ 
/*    */   
/* 40 */   SQLITE("org.xerial", "sqlite-jdbc", "3.40.0.0");
/*    */ 
/*    */   
/*    */   private final Path filenamePath;
/*    */ 
/*    */   
/*    */   private final URL mavenRepoURL;
/*    */ 
/*    */   
/*    */   BaseLibrary(String groupId, String artifactId, String version) {
/* 50 */     String mavenPath = String.format("%s/%s/%s/%s-%s.jar", new Object[] { groupId
/* 51 */           .replace(".", "/"), artifactId, version, artifactId, version });
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 58 */     this.filenamePath = (new File("libraries/" + mavenPath)).toPath();
/*    */     
/*    */     try {
/* 61 */       this.mavenRepoURL = new URL("https://repo1.maven.org/maven2/" + mavenPath);
/* 62 */     } catch (MalformedURLException e) {
/* 63 */       throw new IllegalArgumentException(e);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public URL getClassLoaderURL() throws MalformedURLException {
/* 69 */     if (!Files.exists(this.filenamePath, new java.nio.file.LinkOption[0])) {
/*    */       
/* 71 */       try { InputStream in = this.mavenRepoURL.openStream(); 
/* 72 */         try { Files.createDirectories(this.filenamePath.getParent(), (FileAttribute<?>[])new FileAttribute[0]);
/* 73 */           Files.copy(in, Files.createFile(this.filenamePath, (FileAttribute<?>[])new FileAttribute[0]), new CopyOption[] { StandardCopyOption.REPLACE_EXISTING });
/* 74 */           if (in != null) in.close();  } catch (Throwable throwable) { if (in != null)
/* 75 */             try { in.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }   throw throwable; }  } catch (IOException e)
/* 76 */       { throw new IllegalArgumentException(e); }
/*    */     
/*    */     }
/*    */     
/* 80 */     return this.filenamePath.toUri().toURL();
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/clan/database/BaseLibrary.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */