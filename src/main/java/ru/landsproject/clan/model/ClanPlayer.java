/*    */ package ru.landsproject.clan.model;
/*    */ 
/*    */ import java.io.Serializable;
/*    */ import java.util.List;
/*    */ 
/*    */ public class ClanPlayer
/*    */   implements Serializable {
/*    */   private String player;
/*    */   private List<ClanPermission> clanPermissionList;
/*    */   private String clan;
/*    */   private String prefix;
/*    */   
/*    */   public ClanPlayer(String player, List<ClanPermission> clanPermissionList, String clan, String prefix) {
/* 14 */     this.player = player;
/* 15 */     this.clanPermissionList = clanPermissionList;
/* 16 */     this.clan = clan;
/* 17 */     this.prefix = prefix;
/*    */   }
/*    */   
/*    */   public String getPlayer() {
/* 21 */     return this.player;
/*    */   }
/*    */   
/*    */   public void setPlayer(String player) {
/* 25 */     this.player = player;
/*    */   }
/*    */   
/*    */   public List<ClanPermission> getClanPermissionList() {
/* 29 */     return this.clanPermissionList;
/*    */   }
/*    */   
/*    */   public void setClanPermissionList(List<ClanPermission> clanPermissionList) {
/* 33 */     this.clanPermissionList = clanPermissionList;
/*    */   }
/*    */   
/*    */   public String getClan() {
/* 37 */     return this.clan;
/*    */   }
/*    */   
/*    */   public void setClan(String clan) {
/* 41 */     this.clan = clan;
/*    */   }
/*    */   
/*    */   public String getPrefix() {
/* 45 */     return this.prefix;
/*    */   }
/*    */   
/*    */   public void setPrefix(String prefix) {
/* 49 */     this.prefix = prefix;
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/clan/model/ClanPlayer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */