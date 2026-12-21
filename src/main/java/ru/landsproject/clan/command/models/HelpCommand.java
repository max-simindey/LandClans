/*    */ package ru.landsproject.clan.command.models;
/*    */ 
/*    */ import java.util.List;
/*    */ import org.bukkit.entity.Player;
/*    */ import ru.landsproject.clan.LandsClans;
/*    */ import ru.landsproject.clan.api.CCommand;
/*    */ 
/*    */ public class HelpCommand
/*    */   implements CCommand
/*    */ {
/*    */   public String name() {
/* 12 */     return "help";
/*    */   }
/*    */   
/* 15 */   private final String description = "Выводит этот список";
/*    */   
/*    */   public String description() {
/* 18 */     return "Выводит этот список";
/*    */   }
/*    */ 
/*    */   
/*    */   public List<String[]> tabComplete() {
/* 23 */     return null;
/*    */   }
/*    */ 
/*    */   
/*    */   public void init(Player player, String[] args) {
/* 28 */     int inner = 1;
/* 29 */     player.sendMessage(LandsClans.getInstance().getMessager().getString("help.text"));
/* 30 */     for (CCommand cCommand : LandsClans.getInstance().getCommandManager().getCCommandList().values()) {
/* 31 */       if (cCommand.show(player)) {
/* 32 */         player.sendMessage(LandsClans.getInstance().getMessager().getString("help.item")
/* 33 */             .replace("<number>", String.valueOf(inner))
/* 34 */             .replace("<command>", cCommand.name())
/* 35 */             .replace("<description>", cCommand.description())
/* 36 */             .replace("<addonName>", cCommand.addonName()));
/*    */         
/* 38 */         inner++;
/*    */       } 
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean show(Player player) {
/* 45 */     return player.hasPermission("clan.command.help");
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/clan/command/models/HelpCommand.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */