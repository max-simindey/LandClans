/*     */ package ru.landsproject.clan.model.rewards;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ import java.util.stream.Collectors;
/*     */ import org.bukkit.Bukkit;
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
/*     */ import ru.landsproject.api.inventoryapi.bukkit.item.ItemBuilder;
/*     */ import ru.landsproject.clan.LandsClans;
/*     */ import ru.landsproject.clan.Tool;
/*     */ import ru.landsproject.clan.model.Clan;
/*     */ import ru.landsproject.clan.model.manager.ClanController;
/*     */ 
/*     */ public class Rewards {
/*  24 */   private Integer page = Integer.valueOf(1);
/*     */   
/*     */   private Player player;
/*     */   
/*     */   private Inventory inventory;
/*     */   
/*  30 */   private List<ItemStack> items = new ArrayList<>();
/*     */   private Clan clan;
/*  32 */   private HashMap<Integer, List<ItemStack>> map = new HashMap<>();
/*     */   private int selected;
/*     */   
/*     */   public Rewards(Player player, Clan clan) {
/*  36 */     setSelected(1);
/*  37 */     setPlayer(player);
/*  38 */     setClan(clan);
/*  39 */     getPlayer().setMetadata("rewardsMenu", (MetadataValue)new FixedMetadataValue((Plugin)LandsClans.getInstance(), player));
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
/*  51 */       if (inner == 28) {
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
/*     */   public void open(Integer page) {
/*  63 */     setPage(page);
/*  64 */     this.inventory = Bukkit.createInventory((InventoryHolder)this.player, 54, LandsClans.getConfiguration().getString("interface.members.title").replace("<page>", page + "").replace("<name>", this.clan.getDisplayname()));
/*  65 */     Bukkit.getScheduler().runTaskAsynchronously((Plugin)LandsClans.getInstance(), () -> {
/*     */           ItemStack panel = (new ItemBuilder(LandsClans.getItems(), "items.panel")).build();
/*     */           
/*     */           if (this.map.containsKey(Integer.valueOf(page.intValue() - 1))) {
/*     */             ItemStack stack = (new ItemBuilder(LandsClans.getItems(), "items.lastPage")).build();
/*     */             
/*     */             this.inventory.setItem(45, ItemManager.setTag((JavaPlugin)LandsClans.getInstance(), stack, "back", "true"));
/*     */           } else {
/*     */             this.inventory.setItem(45, panel);
/*     */           } 
/*     */           
/*     */           if (this.map.containsKey(Integer.valueOf(page.intValue() + 1))) {
/*     */             ItemStack stack = (new ItemBuilder(LandsClans.getItems(), "items.nextPage")).build();
/*     */             
/*     */             this.inventory.setItem(53, ItemManager.setTag((JavaPlugin)LandsClans.getInstance(), stack, "next", "true"));
/*     */           } else {
/*     */             this.inventory.setItem(53, panel);
/*     */           } 
/*     */           
/*     */           int[] ints = { 
/*     */               0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 
/*     */               17, 18, 26, 27, 35, 36, 44, 46, 47, 48, 
/*     */               49, 50, 51, 52 };
/*     */           
/*     */           ItemStack itemStack = (new ItemBuilder(LandsClans.getItems(), "items.panel")).build();
/*     */           
/*     */           itemStack = ItemManager.setTag((JavaPlugin)LandsClans.getInstance(), itemStack, "customItem", "true");
/*     */           
/*     */           for (int i : ints) {
/*     */             this.inventory.setItem(i, itemStack);
/*     */           }
/*     */           
/*     */           List<ItemStack> list = this.map.get(page);
/*     */           int inner = 10;
/*     */           for (ItemStack section : list) {
/*     */             if (inner == 17) {
/*     */               inner = 19;
/*     */             } else if (inner == 26) {
/*     */               inner = 28;
/*     */             } else if (inner == 35) {
/*     */               inner = 37;
/*     */             } 
/*     */             this.inventory.setItem(inner, section);
/*     */             inner++;
/*     */           } 
/*     */           this.inventory.setItem(2, (new ItemBuilder(LandsClans.getItems(), "items.back")).build());
/*     */           this.inventory.setItem(4, (new ItemBuilder(LandsClans.getItems(), "items.dop_info")).build());
/*     */           this.inventory.setItem(5, (new ItemBuilder(LandsClans.getItems(), "items.dop_info1")).build());
/*     */           ItemStack leaderBord = (new ItemBuilder(LandsClans.getItems(), "items.leaderbord")).build();
/*     */           ItemMeta meta = leaderBord.getItemMeta();
/*     */           meta.setLore((List)meta.getLore().stream().map(this::replace).collect(Collectors.toList()));
/*     */           leaderBord.setItemMeta(meta);
/*     */           this.inventory.setItem(6, leaderBord);
/*     */         });
/* 119 */     getPlayer().openInventory(this.inventory);
/* 120 */     if (!getPlayer().hasMetadata("rewardsMenu") || RewardsManager.PLAYER_REWARDS_HASH_MAP.containsKey(this.player)) {
/* 121 */       getPlayer().setMetadata("rewardsMenu", (MetadataValue)new FixedMetadataValue((Plugin)LandsClans.getInstance(), this.player));
/* 122 */       RewardsManager.PLAYER_REWARDS_HASH_MAP.put(this.player, this);
/*     */     } 
/*     */   }
/*     */   
/*     */   private String replace(String str) {
/* 127 */     String state = "disable";
/* 128 */     if (!this.clan.getClanPvp().booleanValue()) {
/* 129 */       state = "enable";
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
/* 142 */     str = str.replace("<name>", this.clan.getDisplayname()).replace("<xp>", Tool.format(this.clan.getClanRating().longValue()) + "").replace("<size>", (ClanController.getClanPlayers(this.clan).size() + 1) + "").replace("<max>", this.clan.getLimitMembers() + "").replace("<bank_balance>", Tool.format(this.clan.getClanMoney().longValue()) + "").replace("<bank_limit>", Tool.format(this.clan.getClanMoneyLimit().longValue()) + "").replace("<storage_limit>", this.clan.getLimitSlots() + "").replace("<max_length>", this.clan.getLengthLimit() + "").replace("<level>", this.clan.getLevel() + "").replace("<pvp>", LandsClans.getInstance().getMessager().getString("pvp." + state));
/* 143 */     return Messager.parseApi(str, this.player);
/*     */   }
/*     */   
/*     */   public void fillInfo() {
/* 147 */     List<ItemStack> itemStacks = new ArrayList<>();
/* 148 */     List<String> categoryKeys = RewardController.rewards();
/*     */     
/* 150 */     int i = 1;
/* 151 */     for (String str : categoryKeys) {
/* 152 */       ItemStack itemStack = (new ItemBuilder(LandsClans.getRewards(), "items." + str)).build();
/* 153 */       if (i < this.clan.getLevel().intValue()) {
/* 154 */         itemStack = (new ItemBuilder(LandsClans.getRewards(), "item.success")).build();
/* 155 */         ItemMeta itemMeta = itemStack.getItemMeta();
/* 156 */         itemMeta.setDisplayName(replace(itemMeta.getDisplayName(), Integer.valueOf(i)));
/* 157 */         itemStack.setItemMeta(itemMeta);
/* 158 */         itemStacks.add(itemStack);
/* 159 */         i++;
/*     */         continue;
/*     */       } 
/* 162 */       ItemMeta meta = itemStack.getItemMeta();
/* 163 */       i++;
/*     */       
/* 165 */       List<String> lore = meta.getLore();
/* 166 */       if (lore != null) {
/*     */         
/* 168 */         lore = (List<String>)lore.stream().map(s -> replace(s, Integer.valueOf(LandsClans.getRewards().getInt("items." + str + ".need")))).collect(Collectors.toList());
/*     */         
/* 170 */         meta.setLore(lore);
/* 171 */         itemStack.setItemMeta(meta);
/*     */       } 
/* 173 */       itemStacks.add(itemStack);
/*     */     } 
/* 175 */     setItems(itemStacks);
/*     */   }
/*     */   
/*     */   private String replace(String str, Integer need) {
/* 179 */     return str.replace("<now>", this.clan.getClanRating() + "").replace("<need>", need + "").replace("<level>", need + "");
/*     */   }
/*     */   
/*     */   public Integer getPage() {
/* 183 */     return this.page;
/*     */   }
/*     */   
/*     */   public void setPage(Integer page) {
/* 187 */     this.page = page;
/*     */   }
/*     */   
/*     */   public Player getPlayer() {
/* 191 */     return this.player;
/*     */   }
/*     */   
/*     */   public void setPlayer(Player player) {
/* 195 */     this.player = player;
/*     */   }
/*     */   
/*     */   public Inventory getInventory() {
/* 199 */     return this.inventory;
/*     */   }
/*     */   
/*     */   public void setInventory(Inventory inventory) {
/* 203 */     this.inventory = inventory;
/*     */   }
/*     */   
/*     */   public List<ItemStack> getItems() {
/* 207 */     return this.items;
/*     */   }
/*     */   
/*     */   public void setItems(List<ItemStack> items) {
/* 211 */     this.items = items;
/*     */   }
/*     */   
/*     */   public HashMap<Integer, List<ItemStack>> getMap() {
/* 215 */     return this.map;
/*     */   }
/*     */   
/*     */   public void setMap(HashMap<Integer, List<ItemStack>> map) {
/* 219 */     this.map = map;
/*     */   }
/*     */   
/*     */   public Clan getClan() {
/* 223 */     return this.clan;
/*     */   }
/*     */   
/*     */   public void setClan(Clan clan) {
/* 227 */     this.clan = clan;
/*     */   }
/*     */   
/*     */   public int getSelected() {
/* 231 */     return this.selected;
/*     */   }
/*     */   
/*     */   public void setSelected(int selected) {
/* 235 */     this.selected = selected;
/*     */   }
/*     */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/clan/model/rewards/Rewards.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */