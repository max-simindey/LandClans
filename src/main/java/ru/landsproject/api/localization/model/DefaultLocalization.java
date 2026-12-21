/*    */ package ru.landsproject.api.localization.model;
/*    */ 
/*    */ import java.io.File;
/*    */ import org.bukkit.Material;
/*    */ import org.jetbrains.annotations.NotNull;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ import ru.landsproject.api.configuration.Configuration;
/*    */ import ru.landsproject.api.configuration.Type;
/*    */ import ru.landsproject.api.localization.Localization;
/*    */ 
/*    */ 
/*    */ public class DefaultLocalization
/*    */   implements Localization
/*    */ {
/*    */   private String fileName;
/*    */   private Configuration configuration;
/*    */   
/*    */   public DefaultLocalization(String fileName, File folder) {
/* 19 */     this.fileName = fileName;
/*    */     
/* 21 */     this.configuration = new Configuration(fileName, folder, Type.JSON);
/*    */   }
/*    */   
/*    */   public String getFileName() {
/* 25 */     return this.fileName;
/*    */   }
/*    */   
/*    */   public Configuration getConfiguration() {
/* 29 */     return this.configuration;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public String getTranslated(@NotNull String key) {
/* 34 */     if (key == null) $$$reportNull$$$0(0);  return getConfiguration().getString(key);
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public Material getMaterial(@NotNull String key) {
/* 39 */     if (key == null) $$$reportNull$$$0(1);  return Material.valueOf(getTranslated("material." + key.toLowerCase()));
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/localization/model/DefaultLocalization.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */