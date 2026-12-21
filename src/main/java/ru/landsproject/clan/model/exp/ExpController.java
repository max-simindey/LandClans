/*    */ package ru.landsproject.clan.model.exp;
/*    */ 
/*    */ import java.util.HashMap;
/*    */ import org.bukkit.Material;
/*    */ import ru.landsproject.api.configuration.Configuration;
/*    */ import ru.landsproject.api.configuration.Section;
/*    */ import ru.landsproject.api.configuration.Type;
/*    */ import ru.landsproject.api.util.interfaces.Initable;
/*    */ import ru.landsproject.clan.LandsClans;
/*    */ 
/*    */ 
/*    */ public class ExpController
/*    */   implements Initable
/*    */ {
/*    */   private Configuration exp;
/*    */   private Section settings;
/* 17 */   private HashMap<Material, Integer> blockBreakMaterial = new HashMap<>();
/*    */   
/* 19 */   private HashMap<Material, Integer> blockPlaceMaterial = new HashMap<>();
/*    */   
/*    */   public void init() {
/* 22 */     this.exp = new Configuration("exp.yml", LandsClans.getInstance().getDataFolder(), Type.YAML);
/*    */     
/* 24 */     this.exp.useDefaultColorful();
/* 25 */     this.exp.setaClass(getClass());
/* 26 */     this.exp.init();
/*    */     
/* 28 */     this.settings = new Section(this.exp, "settings");
/* 29 */     for (String str : this.settings.getStringList("blocksBreak"))
/* 30 */       this.blockBreakMaterial.put(Material.valueOf(str.split(":")[0]), Integer.valueOf(str.split(":")[1])); 
/* 31 */     for (String str : this.settings.getStringList("blocksPlace"))
/* 32 */       this.blockPlaceMaterial.put(Material.valueOf(str.split(":")[0]), Integer.valueOf(str.split(":")[1])); 
/*    */   }
/*    */   
/*    */   public static Integer getBlockBreak(Material material) {
/* 36 */     LandsClans.getInstance(); ExpController expController = LandsClans.getExpController();
/* 37 */     if (expController.blockBreakMaterial.containsKey(material))
/* 38 */       return expController.blockBreakMaterial.get(material); 
/* 39 */     return Integer.valueOf(0);
/*    */   }
/*    */   
/*    */   public static Integer getBlockPlace(Material material) {
/* 43 */     LandsClans.getInstance(); ExpController expController = LandsClans.getExpController();
/* 44 */     if (expController.blockPlaceMaterial.containsKey(material))
/* 45 */       return expController.blockPlaceMaterial.get(material); 
/* 46 */     return Integer.valueOf(0);
/*    */   }
/*    */   
/*    */   public Configuration getExp() {
/* 50 */     return this.exp;
/*    */   }
/*    */   
/*    */   public Section getSettings() {
/* 54 */     return this.settings;
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/clan/model/exp/ExpController.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */