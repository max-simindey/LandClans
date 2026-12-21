/*    */ package ru.landsproject.clan;
/*    */ 
/*    */ import org.bukkit.Color;
/*    */ import org.bukkit.Material;
/*    */ import org.bukkit.inventory.ItemStack;
/*    */ import org.bukkit.inventory.meta.ItemMeta;
/*    */ import org.bukkit.inventory.meta.LeatherArmorMeta;
/*    */ import ru.landsproject.clan.model.Clan;
/*    */ 
/*    */ 
/*    */ public class ItemManager
/*    */ {
/*    */   public static ItemStack getItem(Clan clan, Material material) {
/* 14 */     ItemStack itemStack = new ItemStack(material);
/* 15 */     ItemMeta meta = itemStack.getItemMeta();
/* 16 */     LeatherArmorMeta armorMeta = (LeatherArmorMeta)meta;
/*    */     
/* 18 */     if (clan.getClanGlowColor() == null) {
/* 19 */       armorMeta.setColor(Color.fromRGB(122, 245, 160));
/*    */     } else {
/* 21 */       String rawColor = clan.getClanGlowColor();
/* 22 */       int red = Integer.parseInt(rawColor.split(";")[0]);
/* 23 */       int green = Integer.parseInt(rawColor.split(";")[1]);
/* 24 */       int blue = Integer.parseInt(rawColor.split(";")[2]);
/* 25 */       armorMeta.setColor(Color.fromRGB(red, green, blue));
/*    */     } 
/* 27 */     itemStack.setItemMeta((ItemMeta)armorMeta);
/* 28 */     return itemStack;
/*    */   }
/*    */   public static ItemStack[] getItems(ItemStack... itemStacks) {
/* 31 */     return itemStacks;
/*    */   }
/*    */   public static ItemStack getItem(ItemStack itemStack) {
/* 34 */     if (itemStack == null) return new ItemStack(Material.AIR); 
/* 35 */     return itemStack;
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/clan/ItemManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */