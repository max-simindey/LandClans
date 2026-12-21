/*    */ package ru.landsproject.api.localization;
/*    */ 
/*    */ import org.bukkit.Material;
/*    */ import org.jetbrains.annotations.NotNull;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public interface Localization {
/*    */   @Nullable
/*    */   String getTranslated(@NotNull String paramString);
/*    */   
/*    */   @Nullable
/*    */   default Material getMaterial(@NotNull String key) {
/* 13 */     if (key == null) $$$reportNull$$$0(0);  return Material.AIR;
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/localization/Localization.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */