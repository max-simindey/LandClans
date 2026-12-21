/*    */ package ru.landsproject.clan;
/*    */ 
/*    */ import java.io.ByteArrayInputStream;
/*    */ import java.io.ByteArrayOutputStream;
/*    */ import java.io.IOException;
/*    */ import java.util.Base64;
/*    */ import org.bukkit.util.io.BukkitObjectInputStream;
/*    */ import org.bukkit.util.io.BukkitObjectOutputStream;
/*    */ 
/*    */ public class Convector
/*    */ {
/*    */   public static Object deserialize(String item) {
/* 13 */     Object stack = null;
/*    */     try {
/* 15 */       byte[] serializedObject = Base64.getDecoder().decode(item);
/* 16 */       ByteArrayInputStream io = new ByteArrayInputStream(serializedObject);
/* 17 */       BukkitObjectInputStream os = new BukkitObjectInputStream(io);
/* 18 */       stack = os.readObject();
/* 19 */     } catch (IOException|ClassNotFoundException e) {
/* 20 */       e.printStackTrace();
/*    */     } 
/* 22 */     return stack;
/*    */   }
/*    */   
/*    */   public static String serialize(Object item) {
/* 26 */     String encodedObject = null;
/*    */     try {
/* 28 */       ByteArrayOutputStream io = new ByteArrayOutputStream();
/* 29 */       BukkitObjectOutputStream os = new BukkitObjectOutputStream(io);
/* 30 */       os.writeObject(item);
/* 31 */       os.flush();
/* 32 */       byte[] serializedObject = io.toByteArray();
/* 33 */       encodedObject = Base64.getEncoder().encodeToString(serializedObject);
/* 34 */     } catch (IOException e) {
/* 35 */       e.printStackTrace();
/*    */     } 
/* 37 */     return encodedObject;
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/clan/Convector.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */