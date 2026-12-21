/*     */ package ru.landsproject.api.command;
/*     */ 
/*     */ import java.util.ArrayList;
/*     */ import java.util.Arrays;
/*     */ import java.util.List;
/*     */ import org.bukkit.Bukkit;
/*     */ import org.bukkit.ChatColor;
/*     */ import org.bukkit.command.Command;
/*     */ import org.bukkit.command.CommandSender;
/*     */ import org.bukkit.command.PluginIdentifiableCommand;
/*     */ import org.bukkit.entity.Player;
/*     */ import org.bukkit.plugin.Plugin;
/*     */ import org.bukkit.plugin.java.JavaPlugin;
/*     */ import org.jetbrains.annotations.NotNull;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public abstract class BasicCommand
/*     */   extends Command implements PluginIdentifiableCommand {
/*     */   protected CommandSender sender;
/*     */   protected JavaPlugin plugin;
/*     */   
/*     */   protected BasicCommand() {
/*  23 */     super("landsapi");
/*     */   }
/*     */   protected String noPermissionMessage;
/*     */   protected String permission;
/*     */   
/*     */   public List<String> tabComplete(@NotNull CommandSender sender, @NotNull String alias, @NotNull String[] args) throws IllegalArgumentException {
/*  29 */     if (sender == null) $$$reportNull$$$0(0);  if (alias == null) $$$reportNull$$$0(1);  if (args == null) $$$reportNull$$$0(2);  this.sender = sender;
/*  30 */     List<String> complete = tabPressComplete(sender, alias, args);
/*  31 */     if (complete == null) {
/*  32 */       complete = new ArrayList<>();
/*  33 */       for (Player player : Bukkit.getOnlinePlayers())
/*  34 */         complete.add(player.getName()); 
/*     */     } 
/*  36 */     return complete;
/*     */   }
/*     */   
/*     */   @NotNull
/*     */   public Command setAliases(@NotNull List<String> aliases) {
/*  41 */     if (aliases == null) $$$reportNull$$$0(3);  if (super.setAliases(aliases) == null) $$$reportNull$$$0(4);  return super.setAliases(aliases);
/*     */   }
/*     */   
/*     */   public boolean setName(@NotNull String name) {
/*  45 */     if (name == null) $$$reportNull$$$0(5);  return super.setName(name);
/*     */   }
/*     */   
/*     */   public boolean execute(@NotNull CommandSender sender, @NotNull String commandLabel, String[] arguments) {
/*  49 */     if (sender == null) $$$reportNull$$$0(6);  if (commandLabel == null) $$$reportNull$$$0(7);  this.sender = sender;
/*  50 */     if (getPermission() != null && 
/*  51 */       !getPermission().isEmpty() && 
/*  52 */       !hasPermission(getPermission())) {
/*  53 */       if (!getNoPermissionMessage().isEmpty()) {
/*  54 */         sendMessage(new String[] { getNoPermissionMessage() });
/*     */       }
/*  56 */       return true;
/*     */     } 
/*     */ 
/*     */     
/*  60 */     run(sender, commandLabel, arguments);
/*  61 */     return true;
/*     */   }
/*     */   
/*     */   protected void sendMessage(String... messages) {
/*  65 */     Arrays.<String>stream(messages)
/*  66 */       .forEach(message -> this.sender.sendMessage(ChatColor.translateAlternateColorCodes('&', message)));
/*     */   }
/*     */   
/*     */   protected void sendMessage(CommandSender sender, String... messages) {
/*  70 */     Arrays.<String>stream(messages)
/*  71 */       .forEach(message -> sender.sendMessage(ChatColor.translateAlternateColorCodes('&', message)));
/*     */   }
/*     */   
/*     */   protected boolean hasPermission(String permission) {
/*  75 */     return this.sender.hasPermission(permission);
/*     */   }
/*     */   
/*     */   @NotNull
/*     */   public Plugin getPlugin() {
/*  80 */     if (this.plugin == null) $$$reportNull$$$0(8);  return (Plugin)this.plugin;
/*     */   }
/*     */   
/*     */   public void setPlugin(JavaPlugin plugin) {
/*  84 */     this.plugin = plugin;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setNoPermissionMessage(String noPermissionMessage) {
/*  92 */     this.noPermissionMessage = noPermissionMessage;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setPermission(String permission) {
/*  97 */     this.permission = permission;
/*     */   }
/*     */   
/*     */   public String getNoPermissionMessage() {
/* 101 */     return this.noPermissionMessage;
/*     */   }
/*     */ 
/*     */   
/*     */   @Nullable
/*     */   public String getPermission() {
/* 107 */     return this.permission;
/*     */   }
/*     */   
/*     */   public abstract List<String> tabPressComplete(@NotNull CommandSender paramCommandSender, @NotNull String paramString, @NotNull String[] paramArrayOfString);
/*     */   
/*     */   public abstract void run(CommandSender paramCommandSender, String paramString, String[] paramArrayOfString);
/*     */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/command/BasicCommand.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */