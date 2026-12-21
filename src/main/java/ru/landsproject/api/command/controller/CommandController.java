/*     */ package ru.landsproject.api.command.controller;
/*     */ import java.lang.reflect.Field;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.concurrent.ConcurrentHashMap;
/*     */ import java.util.logging.Logger;
/*     */ import org.bukkit.command.Command;
/*     */ import org.bukkit.command.SimpleCommandMap;
/*     */ import org.bukkit.plugin.SimplePluginManager;
/*     */ import org.bukkit.plugin.java.JavaPlugin;
/*     */ import ru.landsproject.api.command.BasicCommand;
/*     */ import ru.landsproject.api.util.interfaces.Command;
/*     */ import ru.landsproject.api.util.interfaces.Initable;
/*     */ 
/*     */ public class CommandController implements Initable {
/*  18 */   private final Logger LOG = Logger.getLogger(CommandController.class.getName());
/*     */ 
/*     */   
/*     */   public SimplePluginManager simplePluginManager;
/*     */   
/*     */   public SimpleCommandMap simpleCommandMap;
/*     */   
/*     */   private final ConcurrentHashMap<BasicCommand, JavaPlugin> commandList;
/*     */ 
/*     */   
/*     */   public void init() {
/*  29 */     this.simplePluginManager = (SimplePluginManager)Bukkit.getServer().getPluginManager();
/*  30 */     Field f = null;
/*     */     try {
/*  32 */       f = SimplePluginManager.class.getDeclaredField("commandMap");
/*  33 */     } catch (Exception e) {
/*  34 */       e.printStackTrace();
/*     */     } 
/*  36 */     assert f != null;
/*  37 */     f.setAccessible(true);
/*     */     try {
/*  39 */       this.simpleCommandMap = (SimpleCommandMap)f.get(this.simplePluginManager);
/*  40 */     } catch (Exception e) {
/*  41 */       e.printStackTrace();
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void destruct() {
/*  47 */     for (JavaPlugin javaPlugin : this.commandList.values())
/*  48 */       unRegisterAll(javaPlugin); 
/*     */   }
/*     */   
/*     */   public CommandController() {
/*  52 */     this.commandList = new ConcurrentHashMap<>();
/*     */   }
/*     */   public void registerCommands(JavaPlugin plugin, BasicCommand... commands) {
/*  55 */     for (BasicCommand command : commands) {
/*  56 */       if (command.getClass().isAnnotationPresent((Class)Command.class)) {
/*  57 */         Command commandAnnotation = command.getClass().<Command>getAnnotation(Command.class);
/*  58 */         String commandName = commandAnnotation.name();
/*  59 */         command.setName(commandName);
/*     */         
/*  61 */         String[] aliases = commandAnnotation.aliases();
/*  62 */         command.setAliases(Arrays.asList(aliases));
/*  63 */         command.setPlugin(plugin);
/*  64 */         command.setPermission(commandAnnotation.permission());
/*  65 */         command.setNoPermissionMessage(commandAnnotation.permissionMessage());
/*  66 */         this.simpleCommandMap.register(commandAnnotation.identifier(), (Command)command);
/*     */         
/*  68 */         this.commandList.put(command, plugin);
/*     */       } else {
/*  70 */         this.LOG.warning("ERROR TO REGISTER COMMAND! NO ANNOTATION!");
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public void unRegisterAll(JavaPlugin plugin) {
/*  76 */     Field f = null;
/*     */     try {
/*  78 */       f = SimpleCommandMap.class.getDeclaredField("knownCommands");
/*  79 */     } catch (Exception e) {
/*  80 */       e.printStackTrace();
/*     */     } 
/*  82 */     assert f != null;
/*  83 */     f.setAccessible(true);
/*     */     try {
/*  85 */       Map<String, Command> commandMap = (Map<String, Command>)f.get(this.simpleCommandMap);
/*     */       
/*  87 */       Iterator<Map.Entry<String, Command>> iterator = commandMap.entrySet().iterator();
/*  88 */       while (iterator.hasNext()) {
/*  89 */         Map.Entry<String, Command> entry = iterator.next();
/*  90 */         Command command = entry.getValue();
/*     */         
/*  92 */         for (BasicCommand basicCommand : getCommandsByPlugin(plugin)) {
/*  93 */           if (basicCommand.getName().equals(command.getName())) {
/*  94 */             command.unregister((CommandMap)this.simpleCommandMap);
/*  95 */             iterator.remove();
/*     */           }
/*     */         
/*     */         } 
/*     */       } 
/* 100 */     } catch (IllegalAccessException e) {
/* 101 */       throw new RuntimeException(e);
/*     */     } 
/*     */     
/* 104 */     this.commandList.clear();
/*     */   }
/*     */   
/*     */   private List<BasicCommand> getCommandsByPlugin(JavaPlugin plugin) {
/* 108 */     List<BasicCommand> basicCommands = new ArrayList<>();
/* 109 */     for (BasicCommand basicCommand : this.commandList.keySet()) {
/* 110 */       if (Objects.equals(basicCommand.getPlugin(), plugin)) {
/* 111 */         basicCommands.add(basicCommand);
/*     */       }
/*     */     } 
/* 114 */     return basicCommands;
/*     */   }
/*     */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/command/controller/CommandController.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */