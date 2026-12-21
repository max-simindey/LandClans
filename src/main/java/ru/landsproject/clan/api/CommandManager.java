/*    */ package ru.landsproject.clan.api;
/*    */ import java.util.HashMap;
/*    */ import ru.landsproject.api.util.interfaces.Initable;
/*    */ import ru.landsproject.clan.command.models.CreateCommand;
/*    */ import ru.landsproject.clan.command.models.DisbandCommand;
/*    */ import ru.landsproject.clan.command.models.GlowCommand;
/*    */ import ru.landsproject.clan.command.models.InvestCommand;
/*    */ import ru.landsproject.clan.command.models.LeaveCommand;
/*    */ import ru.landsproject.clan.command.models.MenuCommand;
/*    */ import ru.landsproject.clan.command.models.MoneyCommand;
/*    */ import ru.landsproject.clan.command.models.WithdrawCommand;
/*    */ 
/*    */ public class CommandManager implements Initable {
/* 14 */   private final HashMap<String, CCommand> CCommandList = new HashMap<>();
/*    */ 
/*    */   
/*    */   public void init() {
/* 18 */     registers(new CCommand[] { (CCommand)new HelpCommand(), (CCommand)new CreateCommand(), (CCommand)new CancelCommand(), (CCommand)new AcceptCommand(), (CCommand)new MenuCommand(), (CCommand)new TopCommand(), (CCommand)new LeaveCommand(), (CCommand)new MoneyCommand(), (CCommand)new InvestCommand(), (CCommand)new WithdrawCommand(), (CCommand)new PvpCommand(), (CCommand)new StorageCommand(), (CCommand)new HomeCommand(), (CCommand)new SetHomeCommand(), (CCommand)new DelHomeCommand(), (CCommand)new InviteCommand(), (CCommand)new PrefixCommand(), (CCommand)new KickCommand(), (CCommand)new RenameCommand(), (CCommand)new DisbandCommand(), (CCommand)new GlowCommand() });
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
/*    */ 
/*    */ 
/*    */   
/*    */   public void registers(CCommand... cCommands) {
/* 44 */     Arrays.<CCommand>asList(cCommands).forEach(this::register);
/*    */   }
/*    */   public void register(CCommand cCommand) {
/* 47 */     this.CCommandList.put(cCommand.name(), cCommand);
/*    */   }
/*    */   public void unregister(CCommand cCommand) {
/* 50 */     this.CCommandList.remove(cCommand);
/*    */   }
/*    */   
/*    */   public HashMap<String, CCommand> getCCommandList() {
/* 54 */     return this.CCommandList;
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/clan/api/CommandManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */