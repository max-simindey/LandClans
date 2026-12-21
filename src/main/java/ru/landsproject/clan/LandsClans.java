/*     */ package ru.landsproject.clan;
/*     */ 
/*     */ import com.comphenix.protocol.ProtocolLibrary;
/*     */ import com.comphenix.protocol.ProtocolManager;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Arrays;
/*     */ import java.util.List;
/*     */ import org.bukkit.Bukkit;
/*     */ import org.bukkit.entity.Player;
/*     */ import org.bukkit.event.Listener;
/*     */ import org.bukkit.plugin.Plugin;
/*     */ import org.bukkit.plugin.java.JavaPlugin;
/*     */ import ru.landsproject.api.command.BasicCommand;
/*     */ import ru.landsproject.api.command.controller.CommandController;
/*     */ import ru.landsproject.api.configuration.Configuration;
/*     */ import ru.landsproject.api.configuration.Section;
/*     */ import ru.landsproject.api.configuration.Type;
/*     */ import ru.landsproject.clan.api.CommandManager;
/*     */ import ru.landsproject.clan.command.ClanCommand;
/*     */ import ru.landsproject.clan.model.Clan;
/*     */ import ru.landsproject.clan.model.ClanPlayer;
/*     */ import ru.landsproject.clan.model.exp.ExpController;
/*     */ import ru.landsproject.clan.model.glow.GlowManager;
/*     */ import ru.landsproject.clan.model.handler.ClanHandler;
/*     */ import ru.landsproject.clan.model.leaderbord.LeaderbordController;
/*     */ import ru.landsproject.clan.model.main.MenuManager;
/*     */ import ru.landsproject.clan.model.manager.BaseManager;
/*     */ import ru.landsproject.clan.model.manager.ClanController;
/*     */ import ru.landsproject.clan.model.members.MembersManager;
/*     */ import ru.landsproject.clan.model.placeholder.ClanPlaceholder;
/*     */ import ru.landsproject.clan.model.protocol.ProtocolService;
/*     */ import ru.landsproject.clan.model.rewards.RewardsManager;
/*     */ import ru.landsproject.clan.model.seller.SellerManager;
/*     */ import ru.landsproject.clan.model.storage.StorageManager;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class LandsClans
/*     */   extends JavaPlugin
/*     */ {
/*     */   private static Configuration config;
/*     */   private static Configuration rewards;
/*     */   private static Configuration sellerItems;
/*     */   private static Configuration items;
/*     */   private static Configuration glow;
/*     */   private static LandsClans instance;
/*     */   private static ExpController expController;
/*     */   private CommandManager commandManager;
/*     */   private ClanController clanController;
/*     */   private BaseManager baseManager;
/*     */   private ClanPlaceholder placeholder;
/*     */   private CommandController commandController;
/*     */   private ProtocolManager protocolManager;
/*     */   private ProtocolService protocolService;
/*     */   private Section messager;
/*     */   private Section settings;
/*     */   private static boolean hasProtectionStones = false;
/*     */   private ClanHandler clanHandler;
/*     */   
/*     */   public void onEnable() {
/*  65 */     instance = this;
/*     */     
/*  67 */     config = new Configuration("config.yml", getDataFolder(), Type.YAML);
/*  68 */     items = new Configuration("items.yml", getDataFolder(), Type.YAML);
/*  69 */     rewards = new Configuration("rewards.yml", getDataFolder(), Type.YAML);
/*  70 */     sellerItems = new Configuration("seller.yml", getDataFolder(), Type.YAML);
/*  71 */     glow = new Configuration("glow.yml", getDataFolder(), Type.YAML);
/*     */     
/*  73 */     config.useDefaultColorful();
/*  74 */     items.useDefaultColorful();
/*  75 */     rewards.useDefaultColorful();
/*  76 */     sellerItems.useDefaultColorful();
/*  77 */     glow.useDefaultColorful();
/*     */     
/*  79 */     config.setaClass(getClass());
/*  80 */     items.setaClass(getClass());
/*  81 */     rewards.setaClass(getClass());
/*  82 */     sellerItems.setaClass(getClass());
/*  83 */     glow.setaClass(getClass());
/*     */     
/*  85 */     config.init();
/*  86 */     items.init();
/*  87 */     rewards.init();
/*  88 */     sellerItems.init();
/*  89 */     glow.init();
/*     */     
/*  91 */     this.messager = new Section(config, "messages");
/*  92 */     this.settings = new Section(config, "settings");
/*     */     
/*  94 */     this.commandManager = new CommandManager();
/*  95 */     this.commandManager.init();
/*     */     
/*  97 */     this.baseManager = new BaseManager();
/*  98 */     this.baseManager.init();
/*     */     
/* 100 */     this.clanController = new ClanController();
/* 101 */     this.clanController.init();
/*     */     
/* 103 */     this.placeholder = new ClanPlaceholder();
/* 104 */     this.placeholder.register();
/*     */     
/* 106 */     this.clanHandler = new ClanHandler();
/* 107 */     this.clanHandler.init();
/*     */     
/* 109 */     registerHandlers(new Listener[] { (Listener)this.clanHandler, (Listener)new StorageManager(), (Listener)new MenuManager(), (Listener)new MembersManager(), (Listener)new RewardsManager(), (Listener)new SellerManager(), (Listener)new GlowManager() });
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 118 */     expController = new ExpController();
/* 119 */     expController.init();
/*     */     
/* 121 */     this.commandController = new CommandController();
/* 122 */     this.commandController.init();
/* 123 */     this.commandController.registerCommands(this, new BasicCommand[] { (BasicCommand)new ClanCommand() });
/*     */     
/* 125 */     this.protocolManager = ProtocolLibrary.getProtocolManager();
/* 126 */     this.protocolService = new ProtocolService();
/* 127 */     this.protocolService.init();
/* 128 */     LeaderbordController.getSingleton().init();
/*     */ 
/*     */     
/* 131 */     hasProtectionStones = Tool.hasPlugin("ProtectionStones");
/*     */     
/* 133 */     Bukkit.getScheduler().runTaskAsynchronously((Plugin)getInstance(), () -> Bukkit.getOnlinePlayers().forEach(()));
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
/* 144 */     Bukkit.getScheduler().runTaskTimerAsynchronously((Plugin)getInstance(), () -> { for (Clan clan : ClanController.clanHashMap.values()) { if (clan.getClanGlow() != null && clan.getClanGlow().booleanValue()) ClanController.updateArmorPlayerVisible(clan);  }  }100L, 100L);
/*     */   }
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
/*     */   public void onDisable() {
/* 157 */     for (Clan clan : ClanController.clanHashMap.values()) {
/* 158 */       ClanController.updateArmorPlayerHide(clan);
/*     */     }
/* 160 */     for (Player player : Bukkit.getOnlinePlayers()) {
/* 161 */       player.closeInventory();
/*     */     }
/* 163 */     this.protocolService.destruct();
/* 164 */     this.clanHandler.destruct();
/* 165 */     this.placeholder.unregister();
/* 166 */     this.commandController.destruct();
/* 167 */     this.baseManager.destruct();
/* 168 */     this.commandManager.destruct();
/* 169 */     this.clanController.destruct();
/*     */   }
/*     */   
/*     */   public List<Player> getPlayers(Clan clan) {
/* 173 */     List<Player> playerList = new ArrayList<>();
/* 174 */     for (Player player : ClanController.clanHashMap.keySet()) {
/* 175 */       Clan rawClan = (Clan)ClanController.clanHashMap.get(player);
/* 176 */       if (rawClan.getClanName().equalsIgnoreCase(clan.getClanName())) playerList.add(player); 
/*     */     } 
/* 178 */     return playerList;
/*     */   }
/*     */   
/*     */   private void registerHandlers(Listener... listeners) {
/* 182 */     Arrays.<Listener>stream(listeners).forEach(listener -> Bukkit.getPluginManager().registerEvents(listener, (Plugin)this));
/*     */   }
/*     */   
/*     */   public void sendMessageWithPrefix(Player player, String message) {
/* 186 */     player.sendMessage(getMessager().getString("prefix") + message);
/*     */   }
/*     */ 
/*     */   
/*     */   public static LandsClans getInstance() {
/* 191 */     return instance;
/*     */   }
/*     */   
/*     */   public static Configuration getConfiguration() {
/* 195 */     return config;
/*     */   }
/*     */   
/*     */   public static Configuration getRewards() {
/* 199 */     return rewards;
/*     */   }
/*     */   
/*     */   public static Configuration getSellerItems() {
/* 203 */     return sellerItems;
/*     */   }
/*     */   
/*     */   public CommandManager getCommandManager() {
/* 207 */     return this.commandManager;
/*     */   }
/*     */   
/*     */   public ClanController getClanManager() {
/* 211 */     return this.clanController;
/*     */   }
/*     */   
/*     */   public BaseManager getBaseManager() {
/* 215 */     return this.baseManager;
/*     */   }
/*     */   
/*     */   public ClanPlaceholder getPlaceholder() {
/* 219 */     return this.placeholder;
/*     */   }
/*     */   
/*     */   public static Configuration getItems() {
/* 223 */     return items;
/*     */   }
/*     */   
/*     */   public ClanController getClanController() {
/* 227 */     return this.clanController;
/*     */   }
/*     */   
/*     */   public CommandController getCommandController() {
/* 231 */     return this.commandController;
/*     */   }
/*     */   
/*     */   public static Configuration getGlow() {
/* 235 */     return glow;
/*     */   }
/*     */   
/*     */   public Section getMessager() {
/* 239 */     return this.messager;
/*     */   }
/*     */   
/*     */   public Section getSettings() {
/* 243 */     return this.settings;
/*     */   }
/*     */   
/*     */   public static ExpController getExpController() {
/* 247 */     return expController;
/*     */   }
/*     */   
/*     */   public static boolean isHasProtectionStones() {
/* 251 */     return hasProtectionStones;
/*     */   }
/*     */   
/*     */   public ProtocolManager getProtocolManager() {
/* 255 */     return this.protocolManager;
/*     */   }
/*     */   
/*     */   public ProtocolService getProtocolService() {
/* 259 */     return this.protocolService;
/*     */   }
/*     */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/clan/LandsClans.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */