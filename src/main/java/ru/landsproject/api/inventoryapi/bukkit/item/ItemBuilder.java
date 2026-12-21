/*     */ package ru.landsproject.api.inventoryapi.bukkit.item;
/*     */ 
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.Set;
/*     */ import org.bukkit.Bukkit;
/*     */ import org.bukkit.Color;
/*     */ import org.bukkit.DyeColor;
/*     */ import org.bukkit.Material;
/*     */ import org.bukkit.block.Banner;
/*     */ import org.bukkit.block.BlockState;
/*     */ import org.bukkit.block.banner.Pattern;
/*     */ import org.bukkit.block.banner.PatternType;
/*     */ import org.bukkit.craftbukkit.v1_16_R3.inventory.CraftMetaBanner;
/*     */ import org.bukkit.enchantments.Enchantment;
/*     */ import org.bukkit.entity.EntityType;
/*     */ import org.bukkit.inventory.ItemFlag;
/*     */ import org.bukkit.inventory.ItemStack;
/*     */ import org.bukkit.inventory.meta.BlockStateMeta;
/*     */ import org.bukkit.inventory.meta.ItemMeta;
/*     */ import org.bukkit.inventory.meta.LeatherArmorMeta;
/*     */ import org.bukkit.inventory.meta.SpawnEggMeta;
/*     */ import ru.landsproject.api.configuration.Configuration;
/*     */ import ru.landsproject.api.configuration.ConfigurationSection;
/*     */ import ru.landsproject.api.util.Version;
/*     */ import ru.landsproject.api.util.interfaces.Colorful;
/*     */ 
/*     */ 
/*     */ public class ItemBuilder
/*     */ {
/*     */   private ConfigurationSection configurationSection;
/*     */   private ItemStack itemStack;
/*     */   private Colorful colorful;
/*     */   
/*     */   public ItemBuilder(Configuration configuration, String configurationSection) {
/*  36 */     this.configurationSection = configuration.getConfigurationSection(configurationSection);
/*  37 */     this.itemStack = new ItemStack(Material.DIRT, 1);
/*  38 */     this.colorful = configuration.getColorful();
/*     */   }
/*     */   
/*     */   public void setColorful(Colorful colorful) {
/*  42 */     this.colorful = colorful;
/*     */   }
/*     */   
/*     */   public Colorful getColorful() {
/*  46 */     return this.colorful;
/*     */   }
/*     */   
/*     */   public void buildMaterial() {
/*  50 */     Material material = Material.valueOf(this.configurationSection.getString("material"));
/*  51 */     if (material != Material.PLAYER_HEAD) {
/*  52 */       this.itemStack.setType(material);
/*     */       return;
/*     */     } 
/*  55 */     String owner = this.configurationSection.getString("owner", null);
/*  56 */     if (owner != null)
/*  57 */       this.itemStack = Skull.getCustomSkullByPlayerName(owner); 
/*  58 */     String textureUrl = this.configurationSection.getString("texture_url", null);
/*  59 */     if (textureUrl != null)
/*  60 */       this.itemStack = Skull.getCustomSkullByUrl(textureUrl); 
/*  61 */     String value = this.configurationSection.getString("value", null);
/*  62 */     if (value != null) {
/*     */       try {
/*  64 */         this.itemStack = Skull.getCustomSkullByValue(value);
/*  65 */       } catch (Exception e) {
/*  66 */         throw new RuntimeException(e);
/*     */       } 
/*     */     }
/*     */   }
/*     */   
/*     */   public void buildAmount() {
/*  72 */     this.itemStack.setAmount(this.configurationSection.getInt("amount", 1));
/*     */   }
/*     */   
/*     */   public void buildDurabilityData() {
/*  76 */     Object object = this.configurationSection.getObject("durability_data", null);
/*  77 */     if (object == null)
/*     */       return; 
/*  79 */     this.itemStack.setDurability((short)this.configurationSection.getInt("durability_data"));
/*     */   }
/*     */ 
/*     */   
/*     */   public void buildDisplayName() {
/*  84 */     String displayName = this.configurationSection.getString("display_name", null);
/*  85 */     if (displayName != null) {
/*  86 */       ItemMeta itemMeta = this.itemStack.getItemMeta();
/*  87 */       itemMeta.setDisplayName(getColorful().getColor(displayName));
/*  88 */       this.itemStack.setItemMeta(itemMeta);
/*     */       
/*     */       return;
/*     */     } 
/*     */     
/*  93 */     displayName = this.configurationSection.getString("name", null);
/*  94 */     if (displayName != null) {
/*  95 */       ItemMeta itemMeta = this.itemStack.getItemMeta();
/*  96 */       itemMeta.setDisplayName(getColorful().getColor(displayName));
/*  97 */       this.itemStack.setItemMeta(itemMeta);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void buildDescription() {
/* 104 */     List<String> stringList = this.configurationSection.getStringList("description");
/* 105 */     if (stringList.isEmpty()) {
/* 106 */       stringList = this.configurationSection.getStringList("lore");
/*     */     }
/* 108 */     if (stringList.isEmpty())
/* 109 */       return;  List<String> lore = new ArrayList<>();
/* 110 */     for (String string : stringList)
/* 111 */       lore.add(getColorful().getColor(string)); 
/* 112 */     ItemMeta itemMeta = this.itemStack.getItemMeta();
/* 113 */     itemMeta.setLore(lore);
/* 114 */     this.itemStack.setItemMeta(itemMeta);
/*     */   }
/*     */ 
/*     */   
/*     */   public void buildUnbreakable() {
/* 119 */     Object object = this.configurationSection.getObject("unbreakable", null);
/* 120 */     boolean unbreakable = (object != null) ? this.configurationSection.getBoolean("unbreakable") : true;
/* 121 */     ItemMeta itemMeta = this.itemStack.getItemMeta();
/* 122 */     itemMeta.setUnbreakable(unbreakable);
/* 123 */     this.itemStack.setItemMeta(itemMeta);
/*     */   }
/*     */   
/*     */   public void buildEnchanted() {
/* 127 */     boolean enchanted = this.configurationSection.getBoolean("enchanted", false);
/* 128 */     if (enchanted) {
/* 129 */       ItemMeta itemMeta = this.itemStack.getItemMeta();
/* 130 */       itemMeta.addEnchant(Enchantment.ARROW_INFINITE, 1, true);
/* 131 */       this.itemStack.setItemMeta(itemMeta);
/*     */     } 
/*     */   }
/*     */   
/*     */   public void buildRGB() {
/* 136 */     Object object = this.configurationSection.getObject("rgb", null);
/* 137 */     if (object == null)
/*     */       return; 
/* 139 */     ItemMeta itemMeta = this.itemStack.getItemMeta();
/* 140 */     ConfigurationSection rgbConfigurationSection = this.configurationSection.getConfigurationSection("rgb");
/* 141 */     int r = rgbConfigurationSection.getInt("r");
/* 142 */     int g = rgbConfigurationSection.getInt("g");
/* 143 */     int b = rgbConfigurationSection.getInt("b");
/*     */     try {
/* 145 */       ((LeatherArmorMeta)itemMeta).setColor(Color.fromRGB(r, g, b));
/* 146 */     } catch (ClassCastException classCastException) {}
/* 147 */     this.itemStack.setItemMeta(itemMeta);
/*     */   }
/*     */   
/*     */   public void buildHideAttributes() {
/* 151 */     boolean hideAttributes = this.configurationSection.getBoolean("hide_attributes", true);
/* 152 */     if (hideAttributes) {
/* 153 */       ItemMeta itemMeta = this.itemStack.getItemMeta();
/* 154 */       for (ItemFlag itemFlag : ItemFlag.values()) {
/* 155 */         itemMeta.addItemFlags(new ItemFlag[] { itemFlag });
/*     */       } 
/* 157 */       this.itemStack.setItemMeta(itemMeta);
/*     */     } 
/*     */   }
/*     */   
/*     */   public void buildBannerPatternList() {
/*     */     try {
/* 163 */       ConfigurationSection shieldPatternListConfigurationSection = this.configurationSection.getConfigurationSection("banner_pattern_list");
/* 164 */       if (shieldPatternListConfigurationSection == null)
/*     */         return; 
/* 166 */       ItemMeta itemMeta = this.itemStack.getItemMeta();
/* 167 */       Set<String> stringSet = shieldPatternListConfigurationSection.getKeys(false);
/* 168 */       for (String string : stringSet) {
/* 169 */         ConfigurationSection shieldPatternConfigurationSection = shieldPatternListConfigurationSection.getConfigurationSection(string);
/* 170 */         shieldPatternConfigurationSection.getObject("color");
/* 171 */         shieldPatternConfigurationSection.getObject("pattern");
/* 172 */         CraftMetaBanner craftMetaBanner = (CraftMetaBanner)itemMeta;
/* 173 */         DyeColor dyeColor = DyeColor.valueOf(shieldPatternConfigurationSection.getString("color"));
/* 174 */         PatternType patternType = PatternType.valueOf(shieldPatternConfigurationSection.getString("pattern"));
/* 175 */         craftMetaBanner.addPattern(new Pattern(dyeColor, patternType));
/*     */       } 
/* 177 */       this.itemStack.setItemMeta(itemMeta);
/* 178 */     } catch (Exception exception) {}
/*     */   }
/*     */   
/*     */   public void buildShieldPatternList() {
/* 182 */     Version version = Version.getServerVersion(Bukkit.getServer());
/* 183 */     if (!version.isNewerOrSameThan(Version.v1_9_R1))
/*     */       return; 
/*     */     try {
/* 186 */       ConfigurationSection shieldPatternListConfigurationSection = this.configurationSection.getConfigurationSection("shield_pattern_list");
/* 187 */       if (shieldPatternListConfigurationSection == null)
/*     */         return; 
/* 189 */       ItemMeta itemMeta = this.itemStack.getItemMeta();
/* 190 */       Set<String> stringSet = shieldPatternListConfigurationSection.getKeys(false);
/* 191 */       for (String string : stringSet) {
/* 192 */         ConfigurationSection shieldPatternConfigurationSection = shieldPatternListConfigurationSection.getConfigurationSection(string);
/* 193 */         shieldPatternConfigurationSection.getObject("color");
/* 194 */         shieldPatternConfigurationSection.getObject("pattern");
/* 195 */         BlockStateMeta blockStateMeta = (BlockStateMeta)itemMeta;
/* 196 */         BlockState blockState = blockStateMeta.getBlockState();
/* 197 */         Banner banner = (Banner)blockState;
/* 198 */         DyeColor dyeColor = DyeColor.valueOf(shieldPatternConfigurationSection.getString("color"));
/* 199 */         PatternType patternType = PatternType.valueOf(shieldPatternConfigurationSection.getString("pattern"));
/* 200 */         banner.addPattern(new Pattern(dyeColor, patternType));
/* 201 */         blockStateMeta.setBlockState((BlockState)banner);
/*     */       } 
/* 203 */       this.itemStack.setItemMeta(itemMeta);
/* 204 */     } catch (Exception exception) {}
/*     */   }
/*     */   public void buildSpawnEgg() {
/* 207 */     ItemMeta meta = this.itemStack.getItemMeta();
/* 208 */     if (meta instanceof SpawnEggMeta) {
/* 209 */       SpawnEggMeta spawnEggMeta = (SpawnEggMeta)meta;
/* 210 */       if (this.configurationSection.isSet("eggentitytype"))
/* 211 */         spawnEggMeta.setSpawnedType(EntityType.valueOf("eggentitytype")); 
/*     */     } 
/*     */   }
/*     */   
/*     */   public void buildFlags() {
/* 216 */     ItemMeta meta = this.itemStack.getItemMeta();
/* 217 */     if (this.configurationSection.isSet("flags"))
/* 218 */       for (String str : this.configurationSection.getStringList("flags")) {
/* 219 */         meta.addItemFlags(new ItemFlag[] { ItemFlag.valueOf(str) });
/*     */       }  
/*     */   }
/*     */   
/*     */   public void buildEnchants() {
/* 224 */     ItemMeta meta = this.itemStack.getItemMeta();
/* 225 */     if (this.configurationSection.isSet("enchantments")) {
/* 226 */       for (String str : this.configurationSection.getStringList("enchantments")) {
/* 227 */         Enchantment enchantment = Enchantment.getByName(str.split(";")[0]);
/* 228 */         int level = Integer.parseInt(str.split(";")[1]);
/* 229 */         meta.addEnchant(enchantment, level, true);
/*     */       } 
/*     */     }
/*     */   }
/*     */   
/*     */   public ItemStack build() {
/* 235 */     buildMaterial();
/* 236 */     buildAmount();
/* 237 */     buildDurabilityData();
/* 238 */     buildDisplayName();
/* 239 */     buildDescription();
/* 240 */     buildUnbreakable();
/* 241 */     buildEnchanted();
/* 242 */     buildRGB();
/* 243 */     buildHideAttributes();
/* 244 */     buildBannerPatternList();
/* 245 */     buildShieldPatternList();
/* 246 */     buildSpawnEgg();
/* 247 */     buildFlags();
/* 248 */     buildEnchants();
/* 249 */     return this.itemStack;
/*     */   }
/*     */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/inventoryapi/bukkit/item/ItemBuilder.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */