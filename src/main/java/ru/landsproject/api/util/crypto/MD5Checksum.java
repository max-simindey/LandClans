/*    */ package ru.landsproject.api.util.crypto;
/*    */ 
/*    */ import java.io.File;
/*    */ import java.io.FileInputStream;
/*    */ import java.io.InputStream;
/*    */ import java.nio.file.Files;
/*    */ import java.security.MessageDigest;
/*    */ 
/*    */ public final class MD5Checksum
/*    */ {
/* 11 */   private static final char[] HEX_CODE = "0123456789abcdef".toCharArray();
/*    */   public static byte[] createChecksum(File file) throws Exception {
/*    */     int numRead;
/* 14 */     InputStream fileInputStream = new FileInputStream(file);
/*    */     
/* 16 */     byte[] buffer = new byte[1024];
/* 17 */     MessageDigest digest = MessageDigest.getInstance("MD5");
/*    */ 
/*    */     
/*    */     do {
/* 21 */       numRead = fileInputStream.read(buffer);
/* 22 */       if (numRead <= 0)
/* 23 */         continue;  digest.update(buffer, 0, numRead);
/* 24 */     } while (numRead != -1);
/*    */     
/* 26 */     fileInputStream.close();
/* 27 */     return digest.digest();
/*    */   }
/*    */   
/*    */   public static String getMD5Checksum(File file) throws Exception {
/* 31 */     MessageDigest messageDigest = MessageDigest.getInstance("MD5");
/* 32 */     messageDigest.update(Files.readAllBytes(file.toPath()));
/*    */     
/* 34 */     byte[] digest = messageDigest.digest();
/* 35 */     return printHexBinary(digest).toUpperCase();
/*    */   }
/*    */   
/*    */   private static String printHexBinary(byte[] data) {
/* 39 */     StringBuilder builder = new StringBuilder(data.length * 2);
/* 40 */     for (byte b : data) {
/* 41 */       builder.append(HEX_CODE[b >> 4 & 0xF]);
/* 42 */       builder.append(HEX_CODE[b & 0xF]);
/*    */     } 
/* 44 */     return builder.toString();
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/util/crypto/MD5Checksum.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */