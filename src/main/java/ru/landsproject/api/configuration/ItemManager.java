/*    */ package ru.landsproject.api.configuration;
/*    */ 
/*    */ import java.util.HashMap;
/*    */ import org.bukkit.NamespacedKey;
/*    */ import org.bukkit.inventory.ItemStack;
/*    */ import org.bukkit.inventory.meta.ItemMeta;
/*    */ import org.bukkit.inventory.meta.tags.CustomItemTagContainer;
/*    */ import org.bukkit.inventory.meta.tags.ItemTagType;
/*    */ import org.bukkit.persistence.PersistentDataContainer;
/*    */ import org.bukkit.persistence.PersistentDataType;
/*    */ import org.bukkit.plugin.Plugin;
/*    */ import org.bukkit.plugin.java.JavaPlugin;
/*    */ 
/*    */ public class ItemManager {
/*    */   public static boolean hasTag(JavaPlugin plugin, ItemStack stack, String tag) {
/* 16 */     return (getTag(plugin, stack, tag) != null);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static ItemStack setTag(JavaPlugin plugin, ItemStack stack, String tag, String source) {
/* 29 */     NamespacedKey keyz = new NamespacedKey((Plugin)plugin, tag);
/* 30 */     ItemMeta itemMeta = stack.getItemMeta();
/* 31 */     itemMeta.getCustomTagContainer().setCustomTag(keyz, ItemTagType.STRING, source);
/* 32 */     stack.setItemMeta(itemMeta);
/* 33 */     return stack;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static String getTag(JavaPlugin plugin, ItemStack stack, String tag) {
/* 45 */     NamespacedKey keyz = new NamespacedKey((Plugin)plugin, tag);
/* 46 */     if (!stack.hasItemMeta()) return null; 
/* 47 */     ItemMeta itemMeta = stack.getItemMeta();
/* 48 */     CustomItemTagContainer tagContainer = itemMeta.getCustomTagContainer();
/* 49 */     if (tagContainer.hasCustomTag(keyz, ItemTagType.STRING)) {
/* 50 */       return (String)tagContainer.getCustomTag(keyz, ItemTagType.STRING);
/*    */     }
/* 52 */     return null;
/*    */   }
/*    */   
/*    */   public static HashMap<String, String> getTags(JavaPlugin plugin, ItemStack stack) {
/* 56 */     HashMap<String, String> list = new HashMap<>();
/* 57 */     if (!stack.hasItemMeta()) return null; 
/* 58 */     ItemMeta itemMeta = stack.getItemMeta();
/* 59 */     PersistentDataContainer tagContainer = itemMeta.getPersistentDataContainer();
/* 60 */     for (NamespacedKey str : tagContainer.getKeys()) {
/* 61 */       if (tagContainer.has(str, PersistentDataType.STRING)) {
/* 62 */         list.put(str.getKey(), (String)tagContainer.get(str, PersistentDataType.STRING));
/*    */       }
/*    */     } 
/* 65 */     return list;
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/configuration/ItemManager.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */