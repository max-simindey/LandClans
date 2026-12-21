/*    */ package ru.landsproject.clan.api;
/*    */ 
/*    */ import java.util.List;
/*    */ import org.bukkit.entity.Player;
/*    */ 
/*    */ public interface CCommand {
/*    */   String name();
/*    */   
/*    */   String description();
/*    */   
/* 11 */   default List<String[]> tabComplete() { return null; } default List<String[]> tabComplete(Player player) {
/* 12 */     return null;
/*    */   } default String addonName() {
/* 14 */     return "";
/*    */   }
/*    */   default void register() {
/* 17 */     LandsClans.getInstance().getCommandManager().register(this);
/*    */   }
/*    */   
/*    */   void init(Player paramPlayer, String[] paramArrayOfString);
/*    */   
/*    */   boolean show(Player paramPlayer);
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/clan/api/CCommand.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */