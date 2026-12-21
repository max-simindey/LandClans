/*     */ package ru.landsproject.clan.model.members;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Comparator;
/*     */ import java.util.List;
/*     */ import java.util.concurrent.ConcurrentHashMap;
/*     */ import org.bukkit.Bukkit;
/*     */ import org.bukkit.entity.Player;
/*     */ import org.bukkit.inventory.Inventory;
/*     */ import org.bukkit.inventory.ItemStack;
/*     */ import org.bukkit.inventory.meta.ItemMeta;
/*     */ import org.bukkit.metadata.FixedMetadataValue;
/*     */ import org.bukkit.metadata.MetadataValue;
/*     */ import org.bukkit.plugin.Plugin;
/*     */ import org.bukkit.plugin.java.JavaPlugin;
/*     */ import ru.landsproject.api.configuration.ItemManager;
/*     */ import ru.landsproject.api.inventoryapi.bukkit.item.ItemBuilder;
/*     */ import ru.landsproject.clan.LandsClans;
/*     */ import ru.landsproject.clan.model.Clan;
/*     */ import ru.landsproject.clan.model.ClanPermission;
/*     */ import ru.landsproject.clan.model.ClanPlayer;
/*     */ import ru.landsproject.clan.model.manager.ClanController;
/*     */ 
/*     */ public class Members {
/*  24 */   private Integer page = Integer.valueOf(1);
/*     */   
/*     */   private Player player;
/*     */   
/*     */   private Inventory inventory;
/*     */   
/*  30 */   private List<ItemStack> items = new ArrayList<>();
/*     */   private Clan clan;
/*  32 */   private ConcurrentHashMap<Integer, List<ItemStack>> map = new ConcurrentHashMap<>();
/*     */   private int selected;
/*     */   
/*     */   public Members(Player player, Clan clan) {
/*  36 */     setSelected(1);
/*  37 */     setPlayer(player);
/*  38 */     setClan(clan);
/*  39 */     getPlayer().setMetadata("membersEditor", (MetadataValue)new FixedMetadataValue((Plugin)LandsClans.getInstance(), player));
/*  40 */     load();
/*  41 */     open(Integer.valueOf(1));
/*     */   }
/*     */   
/*     */   public void load() {
/*  45 */     fillInfo();
/*  46 */     if (this.items.isEmpty())
/*  47 */       this.map.put(this.page, new ArrayList<>()); 
/*  48 */     int innerpage = 1;
/*  49 */     int inner = 0;
/*  50 */     for (int inner2 = 0; inner2 < getItems().size(); inner2++) {
/*  51 */       if (inner == 21) {
/*  52 */         inner = 0;
/*  53 */         innerpage++;
/*     */       } 
/*  55 */       if (!this.map.containsKey(Integer.valueOf(innerpage)))
/*  56 */         this.map.put(Integer.valueOf(innerpage), new ArrayList<>()); 
/*  57 */       ((List<ItemStack>)this.map.get(Integer.valueOf(innerpage))).add(getItems().get(inner2));
/*  58 */       inner++;
/*     */     } 
/*     */   }
/*     */   
/*     */   public void update() {
/*  63 */     Bukkit.getScheduler().runTaskAsynchronously((Plugin)LandsClans.getInstance(), () -> {
/*     */           this.inventory.clear();
/*     */           
/*     */           this.map.clear();
/*     */           
/*     */           fillInfo();
/*     */           
/*     */           load();
/*     */           
/*     */           ItemStack panel = (new ItemBuilder(LandsClans.getItems(), "items.panel")).build();
/*     */           if (this.map.containsKey(Integer.valueOf(this.page.intValue() - 1))) {
/*     */             ItemStack stack = (new ItemBuilder(LandsClans.getItems(), "items.lastPage")).build();
/*     */             this.inventory.setItem(18, ItemManager.setTag((JavaPlugin)LandsClans.getInstance(), stack, "back", "true"));
/*     */           } else {
/*     */             this.inventory.setItem(18, panel);
/*     */           } 
/*     */           if (this.map.containsKey(Integer.valueOf(this.page.intValue() + 1))) {
/*     */             ItemStack stack = (new ItemBuilder(LandsClans.getItems(), "items.nextPage")).build();
/*     */             this.inventory.setItem(26, ItemManager.setTag((JavaPlugin)LandsClans.getInstance(), stack, "next", "true"));
/*     */           } else {
/*     */             this.inventory.setItem(26, panel);
/*     */           } 
/*     */           int[] ints = { 
/*     */               0, 1, 2, 3, 4, 5, 6, 7, 8, 17, 
/*     */               35, 9, 27, 36, 37, 38, 39, 40, 41, 42, 
/*     */               43, 44 };
/*     */           ItemStack itemStack = (new ItemBuilder(LandsClans.getItems(), "items.panel")).build();
/*     */           itemStack = ItemManager.setTag((JavaPlugin)LandsClans.getInstance(), itemStack, "customItem", "true");
/*     */           for (int i : ints) {
/*     */             this.inventory.setItem(i, itemStack);
/*     */           }
/*     */           this.inventory.setItem(4, (new ItemBuilder(LandsClans.getItems(), "items.back")).build());
/*     */           List<ItemStack> list = this.map.get(this.page);
/*     */           int inner = 10;
/*     */           for (ItemStack section : list) {
/*     */             if (inner == 17) {
/*     */               inner = 19;
/*     */             } else if (inner == 26) {
/*     */               inner = 28;
/*     */             } 
/*     */             this.inventory.setItem(inner, section);
/*     */             inner++;
/*     */           } 
/*     */           if (!getPlayer().hasMetadata("membersEditor") || MembersManager.PLAYER_MEMBERS_HASH_MAP.containsKey(this.player)) {
/*     */             getPlayer().setMetadata("membersEditor", (MetadataValue)new FixedMetadataValue((Plugin)LandsClans.getInstance(), this.player));
/*     */             MembersManager.PLAYER_MEMBERS_HASH_MAP.put(this.player, this);
/*     */           } 
/*     */         });
/* 111 */     this.player.updateInventory();
/*     */   }
/*     */   public void open(Integer page) {
/* 114 */     setPage(page);
/* 115 */     ItemStack panel = (new ItemBuilder(LandsClans.getItems(), "items.panel")).build();
/* 116 */     this.inventory = Bukkit.createInventory((InventoryHolder)this.player, 45, LandsClans.getConfiguration().getString("interface.members.title").replace("<page>", page + "").replace("<name>", this.clan.getDisplayname()));
/* 117 */     if (this.map.containsKey(Integer.valueOf(page.intValue() - 1))) {
/* 118 */       ItemStack stack = (new ItemBuilder(LandsClans.getItems(), "items.lastPage")).build();
/* 119 */       this.inventory.setItem(18, ItemManager.setTag((JavaPlugin)LandsClans.getInstance(), stack, "back", "true"));
/*     */     } else {
/* 121 */       this.inventory.setItem(18, panel);
/*     */     } 
/* 123 */     if (this.map.containsKey(Integer.valueOf(page.intValue() + 1))) {
/* 124 */       ItemStack stack = (new ItemBuilder(LandsClans.getItems(), "items.nextPage")).build();
/* 125 */       this.inventory.setItem(26, ItemManager.setTag((JavaPlugin)LandsClans.getInstance(), stack, "next", "true"));
/*     */     } else {
/* 127 */       this.inventory.setItem(26, panel);
/*     */     } 
/* 129 */     int[] ints = { 0, 1, 2, 3, 4, 5, 6, 7, 8, 17, 35, 9, 27, 36, 37, 38, 39, 40, 41, 42, 43, 44 };
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 137 */     ItemStack itemStack = (new ItemBuilder(LandsClans.getItems(), "items.panel")).build();
/* 138 */     itemStack = ItemManager.setTag((JavaPlugin)LandsClans.getInstance(), itemStack, "customItem", "true");
/* 139 */     for (int i : ints) {
/* 140 */       this.inventory.setItem(i, itemStack);
/*     */     }
/* 142 */     this.inventory.setItem(4, (new ItemBuilder(LandsClans.getItems(), "items.back")).build());
/* 143 */     List<ItemStack> list = this.map.get(page);
/* 144 */     int inner = 10;
/* 145 */     for (ItemStack section : list) {
/* 146 */       if (inner == 17) {
/* 147 */         inner = 19;
/* 148 */       } else if (inner == 26) {
/* 149 */         inner = 28;
/*     */       } 
/* 151 */       this.inventory.setItem(inner, section);
/* 152 */       inner++;
/*     */     } 
/* 154 */     getPlayer().openInventory(this.inventory);
/* 155 */     if (!getPlayer().hasMetadata("membersEditor") || MembersManager.PLAYER_MEMBERS_HASH_MAP.containsKey(this.player)) {
/* 156 */       getPlayer().setMetadata("membersEditor", (MetadataValue)new FixedMetadataValue((Plugin)LandsClans.getInstance(), this.player));
/* 157 */       MembersManager.PLAYER_MEMBERS_HASH_MAP.put(this.player, this);
/*     */     } 
/*     */   }
/*     */   
/*     */   public void fillInfo() {
/* 162 */     List<ClanPlayer> clanPlayers = ClanController.getClanPlayers(this.clan);
/* 163 */     Comparator<ClanPlayer> categoryComparator = Comparator.comparingInt(key -> key.getPlayer().length());
/* 164 */     clanPlayers.sort(categoryComparator);
/*     */     
/* 166 */     clanPlayers.add(ClanController.getClanOwner(this.clan));
/* 167 */     Collections.reverse(clanPlayers);
/* 168 */     List<ItemStack> itemStacks = new ArrayList<>();
/*     */     
/* 170 */     for (ClanPlayer clanPlayer : clanPlayers) {
/* 171 */       ItemStack itemStack = (new ItemBuilder(LandsClans.getItems(), "items.player")).build();
/* 172 */       itemStack = ItemManager.setTag((JavaPlugin)LandsClans.getInstance(), itemStack, "memberPlayer", clanPlayer.getPlayer());
/* 173 */       ItemMeta itemMeta = itemStack.getItemMeta();
/* 174 */       if (itemMeta instanceof SkullMeta) {
/* 175 */         itemMeta = itemStack.getItemMeta();
/* 176 */         ((SkullMeta)itemMeta).setOwningPlayer((OfflinePlayer)this.player);
/*     */       } 
/* 178 */       itemMeta.setDisplayName(itemMeta.getDisplayName().replace("<prefix>", clanPlayer.getPrefix()).replace("<player>", clanPlayer.getPlayer()));
/* 179 */       List<String> list = new ArrayList<>();
/* 180 */       if (ClanController.getClanOwner(this.clan).getPlayer().equals(clanPlayer.getPlayer())) {
/* 181 */         list.add(LandsClans.getItems().getString("items.player.owner"));
/*     */       } else {
/* 183 */         list.addAll(LandsClans.getConfiguration().getStringList("messages.lore"));
/* 184 */         int inner = 1;
/* 185 */         for (ClanPermission clanPermission : ClanPermission.values()) {
/* 186 */           if (inner == getSelected()) {
/* 187 */             if (ClanController.hasPermission(clanPlayer.getPlayer(), clanPermission)) {
/* 188 */               list.add(LandsClans.getItems().getString("items.player.select") + LandsClans.getInstance().getMessager().getString(clanPermission.name()) + "§a [Да]");
/*     */             } else {
/* 190 */               list.add(LandsClans.getItems().getString("items.player.select") + LandsClans.getInstance().getMessager().getString(clanPermission.name()) + "§c [Нет]");
/*     */             }
/*     */           
/* 193 */           } else if (ClanController.hasPermission(clanPlayer.getPlayer(), clanPermission)) {
/* 194 */             list.add(LandsClans.getItems().getString("items.player.noSelect") + LandsClans.getInstance().getMessager().getString(clanPermission.name()) + "§a Да");
/*     */           } else {
/* 196 */             list.add(LandsClans.getItems().getString("items.player.noSelect") + LandsClans.getInstance().getMessager().getString(clanPermission.name()) + "§c Нет");
/*     */           } 
/*     */           
/* 199 */           inner++;
/*     */         } 
/*     */       } 
/* 202 */       itemMeta.setLore(list);
/* 203 */       itemStack.setItemMeta(itemMeta);
/* 204 */       itemStacks.add(itemStack);
/*     */     } 
/* 206 */     setItems(itemStacks);
/*     */   }
/*     */   
/*     */   public Integer getPage() {
/* 210 */     return this.page;
/*     */   }
/*     */   
/*     */   public void setPage(Integer page) {
/* 214 */     this.page = page;
/*     */   }
/*     */   
/*     */   public Player getPlayer() {
/* 218 */     return this.player;
/*     */   }
/*     */   
/*     */   public void setPlayer(Player player) {
/* 222 */     this.player = player;
/*     */   }
/*     */   
/*     */   public Inventory getInventory() {
/* 226 */     return this.inventory;
/*     */   }
/*     */   
/*     */   public void setInventory(Inventory inventory) {
/* 230 */     this.inventory = inventory;
/*     */   }
/*     */   
/*     */   public List<ItemStack> getItems() {
/* 234 */     return this.items;
/*     */   }
/*     */   
/*     */   public void setItems(List<ItemStack> items) {
/* 238 */     this.items = items;
/*     */   }
/*     */   
/*     */   public ConcurrentHashMap<Integer, List<ItemStack>> getMap() {
/* 242 */     return this.map;
/*     */   }
/*     */   
/*     */   public void setMap(ConcurrentHashMap<Integer, List<ItemStack>> map) {
/* 246 */     this.map = map;
/*     */   }
/*     */   
/*     */   public Clan getClan() {
/* 250 */     return this.clan;
/*     */   }
/*     */   
/*     */   public void setClan(Clan clan) {
/* 254 */     this.clan = clan;
/*     */   }
/*     */   
/*     */   public int getSelected() {
/* 258 */     return this.selected;
/*     */   }
/*     */   
/*     */   public void setSelected(int selected) {
/* 262 */     this.selected = selected;
/*     */   }
/*     */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/clan/model/members/Members.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */