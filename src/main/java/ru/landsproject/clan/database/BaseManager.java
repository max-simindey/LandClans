/*    */ package ru.landsproject.clan.database;
/*    */ 
/*    */ import org.bukkit.plugin.java.JavaPlugin;
/*    */ import ru.landsproject.api.configuration.Configuration;
/*    */ import ru.landsproject.api.configuration.ConfigurationMap;
/*    */ import ru.landsproject.api.configuration.Section;
/*    */ import ru.landsproject.api.util.interfaces.Initable;
/*    */ import ru.landsproject.clan.database.model.Database;
/*    */ 
/*    */ public class BaseManager
/*    */   implements Initable {
/*    */   private Section section;
/*    */   private DatabaseLibrary databaseLibrary;
/*    */   public Database database;
/*    */   private JavaPlugin javaPlugin;
/*    */   private Configuration expansionConfig;
/*    */   
/*    */   public BaseManager(JavaPlugin javaPlugin, Configuration expansionConfig) {
/* 19 */     this.javaPlugin = javaPlugin;
/* 20 */     this.expansionConfig = expansionConfig;
/*    */   }
/*    */ 
/*    */   
/*    */   public BaseManager() {}
/*    */ 
/*    */   
/*    */   public void init() {
/* 28 */     this.section = new Section(this.expansionConfig, "database");
/* 29 */     this.databaseLibrary = DatabaseLibrary.valueOf(this.section.getString("type"));
/*    */     
/* 31 */     this.database = new Database(this.databaseLibrary, this.section.getString("database"));
/* 32 */     this.database.connect(this.javaPlugin
/* 33 */         .getDataFolder(), this.section
/* 34 */         .getString("address"), this.section
/* 35 */         .getString("user"), this.section
/* 36 */         .getString("password"), this.section
/* 37 */         .getString("database") + this.section.getString("parameters"));
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void destruct() {
/* 45 */     this.database.close();
/*    */   }
/*    */   
/*    */   public Section getSection() {
/* 49 */     return this.section;
/*    */   }
/*    */   
/*    */   public DatabaseLibrary getDatabaseLibrary() {
/* 53 */     return this.databaseLibrary;
/*    */   }
/*    */   
/*    */   public Database getDatabase() {
/* 57 */     return this.database;
/*    */   }
/*    */   
/*    */   public JavaPlugin getJavaPlugin() {
/* 61 */     return this.javaPlugin;
/*    */   }
/*    */   
/*    */   public ConfigurationMap getConfig() {
/* 65 */     return (ConfigurationMap)this.expansionConfig;
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/clan/database/BaseManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */