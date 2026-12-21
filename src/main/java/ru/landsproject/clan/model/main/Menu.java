/*     */ package ru.landsproject.clan.model.main;
/*     */ 
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.stream.Collectors;
/*     */ import org.bukkit.Bukkit;
/*     */ import org.bukkit.Material;
/*     */ import org.bukkit.entity.Player;
/*     */ import org.bukkit.inventory.Inventory;
/*     */ import org.bukkit.inventory.InventoryHolder;
/*     */ import org.bukkit.inventory.ItemStack;
/*     */ import org.bukkit.inventory.meta.ItemMeta;
/*     */ import org.bukkit.metadata.FixedMetadataValue;
/*     */ import org.bukkit.metadata.MetadataValue;
/*     */ import org.bukkit.plugin.Plugin;
/*     */ import org.bukkit.plugin.java.JavaPlugin;
/*     */ import ru.landsproject.api.configuration.ItemManager;
/*     */ import ru.landsproject.api.configuration.Messager;
/*     */ import ru.landsproject.api.inventoryapi.bukkit.item.ItemBuilder;
/*     */ import ru.landsproject.clan.LandsClans;
/*     */ import ru.landsproject.clan.Tool;
/*     */ import ru.landsproject.clan.model.Clan;
/*     */ import ru.landsproject.clan.model.Container;
/*     */ import ru.landsproject.clan.model.manager.ClanController;
/*     */ 
/*     */ public class Menu {
/*     */   private Player player;
/*     */   private Clan clan;
/*     */   private Inventory inventory;
/*     */   private Container container;
/*     */   
/*     */   public Menu(Player player, Clan clan) {
/*  33 */     this.player = player;
/*  34 */     this.clan = clan;
/*  35 */     setContainer(ClanController.getStorage(clan));
/*     */   }
/*     */   
/*     */   public void fill() {
/*  39 */     int[] ints = { 0, 1, 2, 3, 4, 5, 6, 7, 8, 17, 26, 35, 9, 18, 27, 36, 37, 38, 39, 40, 41, 42, 43, 44 };
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  47 */     ItemStack itemStack = (new ItemBuilder(LandsClans.getItems(), "items.panel")).build();
/*  48 */     itemStack = ItemManager.setTag((JavaPlugin)LandsClans.getInstance(), itemStack, "customItem", "true");
/*  49 */     for (int j : ints) {
/*  50 */       this.inventory.setItem(j, itemStack);
/*     */     }
/*     */     
/*  53 */     ItemStack leaderBord = (new ItemBuilder(LandsClans.getItems(), "items.storage")).build();
/*  54 */     ItemMeta meta = leaderBord.getItemMeta();
/*     */     
/*  56 */     if (meta.hasLore()) {
/*  57 */       meta.setLore((List)meta.getLore().stream().map(this::replace).collect(Collectors.toList()));
/*     */     }
/*  59 */     leaderBord.setItemMeta(meta);
/*  60 */     this.inventory.setItem(34, leaderBord);
/*     */ 
/*     */     
/*  63 */     leaderBord = (new ItemBuilder(LandsClans.getItems(), "items.leaderbord")).build();
/*  64 */     meta = leaderBord.getItemMeta();
/*  65 */     if (meta.hasLore()) {
/*  66 */       meta.setLore((List)meta.getLore().stream().map(this::replace).collect(Collectors.toList()));
/*     */     }
/*  68 */     leaderBord.setItemMeta(meta);
/*  69 */     this.inventory.setItem(13, leaderBord);
/*     */ 
/*     */     
/*  72 */     leaderBord = (new ItemBuilder(LandsClans.getItems(), "items.glow")).build();
/*  73 */     meta = leaderBord.getItemMeta();
/*  74 */     if (meta.hasLore()) {
/*  75 */       meta.setLore((List)meta.getLore().stream().map(this::replace).collect(Collectors.toList()));
/*     */     }
/*  77 */     leaderBord.setItemMeta(meta);
/*  78 */     this.inventory.setItem(14, leaderBord);
/*     */ 
/*     */     
/*  81 */     leaderBord = (new ItemBuilder(LandsClans.getItems(), "items.level")).build();
/*  82 */     meta = leaderBord.getItemMeta();
/*  83 */     if (meta.hasLore()) {
/*  84 */       meta.setLore((List)meta.getLore().stream().map(this::replace).collect(Collectors.toList()));
/*     */     }
/*  86 */     leaderBord.setItemMeta(meta);
/*  87 */     this.inventory.setItem(12, leaderBord);
/*     */ 
/*     */     
/*  90 */     leaderBord = (new ItemBuilder(LandsClans.getItems(), "items.members")).build();
/*  91 */     meta = leaderBord.getItemMeta();
/*  92 */     if (meta.hasLore()) {
/*  93 */       meta.setLore((List)meta.getLore().stream().map(this::replace).collect(Collectors.toList()));
/*     */     }
/*  95 */     leaderBord.setItemMeta(meta);
/*  96 */     this.inventory.setItem(11, leaderBord);
/*     */ 
/*     */     
/*  99 */     leaderBord = (new ItemBuilder(LandsClans.getItems(), "items.info")).build();
/* 100 */     meta = leaderBord.getItemMeta();
/* 101 */     if (meta.hasLore()) {
/* 102 */       meta.setLore((List)meta.getLore().stream().map(this::replace).collect(Collectors.toList()));
/*     */     }
/* 104 */     leaderBord.setItemMeta(meta);
/* 105 */     this.inventory.setItem(10, leaderBord);
/*     */ 
/*     */     
/* 108 */     leaderBord = new ItemStack(Material.NAME_TAG);
/* 109 */     meta = leaderBord.getItemMeta();
/* 110 */     List<String> list = new ArrayList<>();
/*     */     
/* 112 */     meta.setDisplayName(Messager.color("&6Доступные цветовые коды"));
/* 113 */     StringBuilder builder = new StringBuilder();
/* 114 */     int i = 0;
/* 115 */     for (String str : ClanController.getColors(this.clan)) {
/* 116 */       if (i >= 3) {
/* 117 */         list.add(Messager.color(builder.toString()));
/* 118 */         builder = new StringBuilder();
/* 119 */         i = 0;
/*     */       } 
/* 121 */       if (str.equalsIgnoreCase("rgb")) {
/* 122 */         str = "&#f90000R&#a60053G&#5300a6B";
/* 123 */         builder.append(" §7 - ").append(Messager.color(str)).append(" ");
/* 124 */         i++;
/*     */         continue;
/*     */       } 
/* 127 */       builder.append(" §7 - ").append(Messager.color("&" + str) + "&").append(Messager.color("&" + str)).append(str).append(" ");
/* 128 */       i++;
/*     */     } 
/* 130 */     list.add(Messager.color(builder.toString()));
/* 131 */     list.addAll(LandsClans.getConfiguration().getStringList("messages.colors"));
/* 132 */     meta.setLore(list);
/*     */     
/* 134 */     leaderBord.setItemMeta(meta);
/* 135 */     this.inventory.setItem(28, leaderBord);
/*     */   }
/*     */ 
/*     */   
/*     */   private String replace(String str) {
/* 140 */     String state = "disable";
/* 141 */     if (!this.clan.getClanPvp().booleanValue()) {
/* 142 */       state = "enable";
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
/* 155 */     str = str.replace("<name>", this.clan.getDisplayname()).replace("<xp>", Tool.format(this.clan.getClanRating().longValue()) + "").replace("<size>", (ClanController.getClanPlayers(this.clan).size() + 1) + "").replace("<max>", this.clan.getLimitMembers() + "").replace("<bank_balance>", Tool.format(this.clan.getClanMoney().longValue()) + "").replace("<bank_limit>", Tool.format(this.clan.getClanMoneyLimit().longValue()) + "").replace("<storage_limit>", this.clan.getLimitSlots() + "").replace("<max_length>", this.clan.getLengthLimit() + "").replace("<level>", this.clan.getLevel() + "").replace("<pvp>", LandsClans.getInstance().getMessager().getString("pvp." + state));
/* 156 */     return Messager.parseApi(str, this.player);
/*     */   }
/*     */   
/*     */   public void open() {
/* 160 */     this.inventory = Bukkit.createInventory((InventoryHolder)this.player, 45, LandsClans.getConfiguration().getString("interface.main.title").replace("<name>", this.clan.getDisplayname()));
/*     */     
/* 162 */     fill();
/*     */     
/* 164 */     Bukkit.getScheduler().runTask((Plugin)LandsClans.getInstance(), () -> {
/*     */           set();
/*     */           this.player.openInventory(this.inventory);
/*     */           set();
/*     */         });
/*     */   }
/*     */   private void set() {
/* 171 */     this.player.setMetadata("mainMenu", (MetadataValue)new FixedMetadataValue((Plugin)LandsClans.getInstance(), "mainMenu"));
/* 172 */     MenuManager.MENU_HASH_MAP.put(this.player, this);
/*     */   }
/*     */   
/*     */   public Player getPlayer() {
/* 176 */     return this.player;
/*     */   }
/*     */   
/*     */   public void setPlayer(Player player) {
/* 180 */     this.player = player;
/*     */   }
/*     */   
/*     */   public Clan getClan() {
/* 184 */     return this.clan;
/*     */   }
/*     */   
/*     */   public void setClan(Clan clan) {
/* 188 */     this.clan = clan;
/*     */   }
/*     */   
/*     */   public Inventory getInventory() {
/* 192 */     return this.inventory;
/*     */   }
/*     */   
/*     */   public void setInventory(Inventory inventory) {
/* 196 */     this.inventory = inventory;
/*     */   }
/*     */   
/*     */   public Container getContainer() {
/* 200 */     return this.container;
/*     */   }
/*     */   
/*     */   public void setContainer(Container container) {
/* 204 */     this.container = container;
/*     */   }
/*     */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/clan/model/main/Menu.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */