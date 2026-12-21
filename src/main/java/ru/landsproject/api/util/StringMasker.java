/*    */ package ru.landsproject.api.util;
/*    */ 
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public final class StringMasker {
/*    */   private static final char MASKING_CHAR = '*';
/*    */   
/*    */   @Nullable
/*    */   public static String maskAccessKey(@Nullable String input) {
/* 10 */     if (input == null || input.isEmpty()) {
/* 11 */       return input;
/*    */     }
/* 13 */     char[] chars = input.toCharArray();
/* 14 */     int length = chars.length;
/*    */     
/* 16 */     if (length > 8)
/* 17 */       for (int i = 4; i < length - 4; i++) {
/* 18 */         chars[i] = '*';
/*    */       } 
/* 20 */     return new String(chars);
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/util/StringMasker.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */