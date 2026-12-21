/*     */ package ru.landsproject.clan.command;
/*     */ 
/*     */ import com.google.common.cache.Cache;
/*     */ import com.google.common.cache.CacheBuilder;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Arrays;
/*     */ import java.util.Collections;
/*     */ import java.util.List;
/*     */ import java.util.Objects;
/*     */ import java.util.concurrent.ExecutionException;
/*     */ import java.util.concurrent.TimeUnit;
/*     */ import org.bukkit.Bukkit;
/*     */ import org.bukkit.command.CommandSender;
/*     */ import org.bukkit.entity.Player;
/*     */ import org.bukkit.plugin.Plugin;
/*     */ import org.jetbrains.annotations.NotNull;
/*     */ import ru.landsproject.api.command.BasicCommand;
/*     */ import ru.landsproject.api.util.interfaces.Command;
/*     */ import ru.landsproject.clan.LandsClans;
/*     */ import ru.landsproject.clan.api.CCommand;
/*     */ 
/*     */ 
/*     */ @Command(name = "clan", identifier = "landsclans")
/*     */ public class ClanCommand
/*     */   extends BasicCommand
/*     */ {
/*     */   public void sendHelpMessage(Player player) {
/*  28 */     Bukkit.getScheduler().runTaskAsynchronously((Plugin)LandsClans.getInstance(), () -> {
/*     */           player.sendMessage(Objects.<String>requireNonNull(LandsClans.getInstance().getMessager().getString("help.text")));
/*     */           int inner = 1;
/*     */           for (CCommand cCommand : LandsClans.getInstance().getCommandManager().getCCommandList().values()) {
/*     */             boolean hasPermission = getShowResultAsync(player, cCommand.name());
/*     */             if (hasPermission) {
/*     */               int finalInner = inner;
/*     */               player.sendMessage(LandsClans.getInstance().getMessager().getString("help.item").replace("<number>", String.valueOf(finalInner)).replace("<command>", cCommand.name()).replace("<description>", cCommand.description()).replace("<addonName>", cCommand.addonName()));
/*     */               inner++;
/*     */             } 
/*     */           } 
/*     */         });
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*  49 */   private final Cache<String, List<String>> cache = CacheBuilder.newBuilder()
/*  50 */     .expireAfterWrite(5L, TimeUnit.SECONDS)
/*  51 */     .build();
/*     */   private final Cache<CacheKey, Boolean> showCache;
/*     */   
/*     */   public List<String> tabPressComplete(@NotNull CommandSender sender, @NotNull String paramString, @NotNull String[] args) {
/*  55 */     if (sender == null) $$$reportNull$$$0(0);  if (paramString == null) $$$reportNull$$$0(1);  if (args == null) $$$reportNull$$$0(2);  if (!(sender instanceof Player)) return Collections.emptyList(); 
/*  56 */     List<String> format = new ArrayList<>();
/*  57 */     if (args.length == 1 && 
/*  58 */       args[0].isEmpty()) {
/*  59 */       format.addAll(LandsClans.getInstance().getCommandManager().getCCommandList().keySet());
/*  60 */       return format;
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  95 */     return format;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public ClanCommand() {
/* 101 */     this
/*     */       
/* 103 */       .showCache = CacheBuilder.newBuilder().expireAfterWrite(5L, TimeUnit.SECONDS).build();
/*     */   }
/*     */   
/*     */   public void run(CommandSender sender, String paramString, String[] args) {
/* 107 */     if (!(sender instanceof Player))
/*     */       return; 
/* 109 */     Player player = (Player)sender;
/*     */     
/* 111 */     if (args.length == 0) {
/* 112 */       sendHelpMessage(player);
/*     */       
/*     */       return;
/*     */     } 
/* 116 */     String commandName = args[0].toLowerCase();
/* 117 */     if (playerCooldownToggle.getIfPresent(player) != null) {
/* 118 */       LandsClans.getInstance().sendMessageWithPrefix(player, LandsClans.getInstance().getMessager().getString("cooldown.command"));
/*     */       return;
/*     */     } 
/* 121 */     playerCooldownToggle.put(player, Boolean.valueOf(true));
/*     */ 
/*     */     
/* 124 */     Bukkit.getScheduler().runTaskAsynchronously((Plugin)LandsClans.getInstance(), () -> {
/*     */           boolean hasPermission = getShowResultAsync(player, commandName);
/*     */           if (hasPermission) {
/*     */             CCommand cCommand = (CCommand)LandsClans.getInstance().getCommandManager().getCCommandList().get(commandName);
/*     */             if (cCommand != null) {
/*     */               cCommand.init(player, Arrays.<String>copyOfRange(args, 1, args.length));
/*     */               return;
/*     */             } 
/*     */           } else {
/*     */             LandsClans.getInstance().sendMessageWithPrefix(player, LandsClans.getInstance().getMessager().getString("noPermission"));
/*     */           } 
/*     */         });
/*     */   }
/*     */ 
/*     */ 
/*     */   
/* 140 */   public static Cache<Player, Boolean> playerCooldownToggle = CacheBuilder.newBuilder()
/* 141 */     .expireAfterWrite(3L, TimeUnit.SECONDS)
/* 142 */     .build();
/*     */   
/*     */   private boolean getShowResultAsync(Player player, String commandName) {
/*     */     try {
/* 146 */       return ((Boolean)this.showCache.get(new CacheKey(player, commandName), () -> Boolean.valueOf(calculateShowResultAsync(player, commandName)))).booleanValue();
/*     */     }
/* 148 */     catch (ExecutionException e) {
/* 149 */       throw new RuntimeException(e);
/*     */     } 
/*     */   }
/*     */   
/*     */   private boolean calculateShowResultAsync(Player player, String commandName) {
/* 154 */     CCommand cCommand = (CCommand)LandsClans.getInstance().getCommandManager().getCCommandList().get(commandName);
/* 155 */     return (cCommand != null && cCommand.show(player));
/*     */   }
/*     */   
/*     */   public void clearShowCache(Player player, String commandName) {
/* 159 */     this.showCache.invalidate(new CacheKey(player, commandName));
/*     */   }
/*     */   
/*     */   public void clearAllShowCache() {
/* 163 */     this.showCache.invalidateAll();
/*     */   }
/*     */   
/*     */   private static class CacheKey {
/*     */     private final Player player;
/*     */     private final String commandName;
/*     */     
/*     */     public CacheKey(Player player, String commandName) {
/* 171 */       this.player = player;
/* 172 */       this.commandName = commandName;
/*     */     }
/*     */     
/*     */     public Player getPlayer() {
/* 176 */       return this.player;
/*     */     }
/*     */     
/*     */     public String getCommandName() {
/* 180 */       return this.commandName;
/*     */     }
/*     */ 
/*     */     
/*     */     public boolean equals(Object o) {
/* 185 */       if (this == o) return true; 
/* 186 */       if (o == null || getClass() != o.getClass()) return false; 
/* 187 */       CacheKey cacheKey = (CacheKey)o;
/* 188 */       return (this.player.equals(cacheKey.player) && this.commandName.equals(cacheKey.commandName));
/*     */     }
/*     */ 
/*     */     
/*     */     public int hashCode() {
/* 193 */       return this.player.hashCode() * 31 + this.commandName.hashCode();
/*     */     }
/*     */   }
/*     */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/clan/command/ClanCommand.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */