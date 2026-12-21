/*    */ package ru.landsproject.clan.command.models;
/*    */ 
/*    */ import java.util.List;
/*    */ import org.bukkit.entity.Player;
/*    */ import ru.landsproject.api.configuration.Messager;
/*    */ import ru.landsproject.clan.LandsClans;
/*    */ import ru.landsproject.clan.api.CCommand;
/*    */ 
/*    */ 
/*    */ public class TopCommand
/*    */   implements CCommand
/*    */ {
/*    */   public String name() {
/* 14 */     return "top";
/*    */   }
/*    */   
/* 17 */   private final String description = "ТОП кланов по уровню";
/*    */   
/*    */   public String description() {
/* 20 */     return "ТОП кланов по уровню";
/*    */   }
/*    */ 
/*    */   
/*    */   public List<String[]> tabComplete() {
/* 25 */     return null;
/*    */   }
/*    */ 
/*    */   
/*    */   public void init(Player player, String[] args) {
/* 30 */     LandsClans.getInstance().sendMessageWithPrefix(player, replace(LandsClans.getInstance().getMessager().getString("top"), player));
/*    */   }
/*    */   private String replace(String str, Player player) {
/* 33 */     return Messager.parseApi(str, player);
/*    */   }
/*    */   
/*    */   public boolean show(Player player) {
/* 37 */     return player.hasPermission("clan.command.top");
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/clan/command/models/TopCommand.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */