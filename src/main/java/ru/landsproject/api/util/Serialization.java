/*    */ package ru.landsproject.api.util;
/*    */ 
/*    */ import com.google.gson.Gson;
/*    */ import com.google.gson.reflect.TypeToken;
/*    */ import java.io.ByteArrayInputStream;
/*    */ import java.io.ByteArrayOutputStream;
/*    */ import java.io.IOException;
/*    */ import org.bukkit.inventory.ItemStack;
/*    */ import org.bukkit.util.io.BukkitObjectInputStream;
/*    */ import org.bukkit.util.io.BukkitObjectOutputStream;
/*    */ 
/*    */ 
/*    */ public class Serialization
/*    */ {
/*    */   public static String serialize(Object object) {
/* 16 */     return (new Gson()).toJson(object);
/*    */   }
/*    */   public static Object deserialize(String json) {
/* 19 */     return (new Gson()).fromJson(json, (new TypeToken<Object>() {  }).getType());
/*    */   } public static ItemStack deserializeItemStack(byte[] serializedObject) {
/*    */     
/* 22 */     try { ByteArrayInputStream io = new ByteArrayInputStream(serializedObject); 
/* 23 */       try { BukkitObjectInputStream os = new BukkitObjectInputStream(io); 
/* 24 */         try { ItemStack itemStack = (ItemStack)os.readObject();
/* 25 */           os.close(); io.close(); return itemStack; } catch (Throwable throwable) { try { os.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }  throw throwable; }  } catch (Throwable throwable) { try { io.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }  throw throwable; }  } catch (IOException|ClassNotFoundException e)
/* 26 */     { e.printStackTrace();
/*    */       
/* 28 */       return null; }
/*    */   
/*    */   } public static byte[] serializeItemStack(ItemStack item) {
/*    */     
/* 32 */     try { ByteArrayOutputStream io = new ByteArrayOutputStream(); 
/* 33 */       try { BukkitObjectOutputStream os = new BukkitObjectOutputStream(io); 
/* 34 */         try { os.writeObject(item);
/* 35 */           os.flush();
/* 36 */           byte[] arrayOfByte = io.toByteArray();
/* 37 */           os.close(); io.close(); return arrayOfByte; } catch (Throwable throwable) { try { os.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }  throw throwable; }  } catch (Throwable throwable) { try { io.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }  throw throwable; }  } catch (IOException e)
/* 38 */     { e.printStackTrace();
/*    */       
/* 40 */       return null; }
/*    */   
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/util/Serialization.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */