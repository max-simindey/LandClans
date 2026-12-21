/*    */ package ru.landsproject.api.configuration.abstractconfigure.loader;
/*    */ 
/*    */ import com.google.common.base.Preconditions;
/*    */ import java.io.BufferedWriter;
/*    */ import java.io.FilterWriter;
/*    */ import java.io.IOException;
/*    */ import java.io.Writer;
/*    */ import java.nio.charset.Charset;
/*    */ import java.nio.file.CopyOption;
/*    */ import java.nio.file.Files;
/*    */ import java.nio.file.Path;
/*    */ import java.nio.file.StandardCopyOption;
/*    */ import java.nio.file.attribute.FileAttribute;
/*    */ import java.util.concurrent.Callable;
/*    */ 
/*    */ public class AtomicFiles
/*    */ {
/* 18 */   private static final FileAttribute<?>[] EMPTY_ATTRIBUTE_ARR = (FileAttribute<?>[])new FileAttribute[0];
/*    */ 
/*    */   
/*    */   public static Callable<BufferedWriter> createAtomicWriterFactory(Path path, Charset charset) {
/* 22 */     Preconditions.checkNotNull(path, "path");
/* 23 */     return () -> createAtomicBufferedWriter(path, charset);
/*    */   }
/*    */   
/*    */   private static Path getTemporaryPath(Path parent, String key) {
/* 27 */     String fileName = "" + System.nanoTime() + System.nanoTime() + ".tmp";
/*    */     
/* 29 */     return parent.resolve(fileName);
/*    */   }
/*    */   
/*    */   public static BufferedWriter createAtomicBufferedWriter(Path path, Charset charset) throws IOException {
/* 33 */     path = path.toAbsolutePath();
/*    */     
/* 35 */     Path writePath = getTemporaryPath(path.getParent(), path.getFileName().toString());
/* 36 */     if (Files.exists(path, new java.nio.file.LinkOption[0])) {
/* 37 */       Files.copy(path, writePath, new CopyOption[] { StandardCopyOption.COPY_ATTRIBUTES, StandardCopyOption.REPLACE_EXISTING });
/*    */     }
/*    */     
/* 40 */     BufferedWriter output = Files.newBufferedWriter(writePath, charset, new java.nio.file.OpenOption[0]);
/* 41 */     return new BufferedWriter(new AtomicFileWriter(writePath, path, output));
/*    */   }
/*    */   
/*    */   private static class AtomicFileWriter extends FilterWriter {
/*    */     private final Path targetPath;
/*    */     
/*    */     protected AtomicFileWriter(Path writePath, Path targetPath, Writer wrapping) throws IOException {
/* 48 */       super(wrapping);
/* 49 */       this.writePath = writePath;
/* 50 */       this.targetPath = targetPath;
/*    */     }
/*    */     private final Path writePath;
/*    */     
/*    */     public void close() throws IOException {
/* 55 */       super.close();
/* 56 */       Files.move(this.writePath, this.targetPath, new CopyOption[] { StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING });
/*    */     }
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/configuration/abstractconfigure/loader/AtomicFiles.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */