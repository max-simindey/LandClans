/*    */ package ru.landsproject.clan.model;
/*    */ 
/*    */ import java.io.Serializable;
/*    */ import org.bukkit.Location;
/*    */ 
/*    */ public class ClanHome
/*    */   implements Serializable
/*    */ {
/*    */   private String name;
/*    */   private String world;
/*    */   private Location location;
/*    */   
/*    */   public ClanHome(String name, String world, Location location) {
/* 14 */     this.name = name;
/* 15 */     this.world = world;
/* 16 */     this.location = location;
/*    */   }
/*    */   
/*    */   public String getName() {
/* 20 */     return this.name;
/*    */   }
/*    */   
/*    */   public void setName(String name) {
/* 24 */     this.name = name;
/*    */   }
/*    */   
/*    */   public String getWorld() {
/* 28 */     return this.world;
/*    */   }
/*    */   
/*    */   public void setWorld(String world) {
/* 32 */     this.world = world;
/*    */   }
/*    */   
/*    */   public Location getLocation() {
/* 36 */     return this.location;
/*    */   }
/*    */   
/*    */   public void setLocation(Location location) {
/* 40 */     this.location = location;
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/clan/model/ClanHome.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */