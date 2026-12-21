/*     */ package ru.landsproject.api.inventoryapi.bukkit.item;
/*     */ 
/*     */ import com.mojang.authlib.GameProfile;
/*     */ import com.mojang.authlib.properties.Property;
/*     */ import com.mojang.authlib.properties.PropertyMap;
/*     */ import java.util.Base64;
/*     */ import java.util.UUID;
/*     */ import org.bukkit.Material;
/*     */ import org.bukkit.inventory.ItemStack;
/*     */ import org.bukkit.inventory.meta.ItemMeta;
/*     */ import org.bukkit.inventory.meta.SkullMeta;
/*     */ import org.json.JSONException;
/*     */ import org.json.JSONObject;
/*     */ import ru.landsproject.api.util.Reflection;
/*     */ 
/*     */ public enum Skull
/*     */ {
/*  18 */   ARROW_LEFT("MHF_ArrowLeft"),
/*  19 */   ARROW_RIGHT("MHF_ArrowRight"),
/*  20 */   ARROW_UP("MHF_ArrowUp"),
/*  21 */   ARROW_DOWN("MHF_ArrowDown"),
/*  22 */   QUESTION("MHF_Question"),
/*  23 */   EXCLAMATION("MHF_Exclamation"),
/*  24 */   CAMERA("FHG_Cam"),
/*  25 */   ZOMBIE_PIGMAN("MHF_PigZombie"),
/*  26 */   PIG("MHF_Pig"),
/*  27 */   SHEEP("MHF_Sheep"),
/*  28 */   BLAZE("MHF_Blaze"),
/*  29 */   CHICKEN("MHF_Chicken"),
/*  30 */   COW("MHF_Cow"),
/*  31 */   SLIME("MHF_Slime"),
/*  32 */   SPIDER("MHF_Spider"),
/*  33 */   SQUID("MHF_Squid"),
/*  34 */   VILLAGER("MHF_Villager"),
/*  35 */   OCELOT("MHF_Ocelot"),
/*  36 */   HEROBRINE("MHF_Herobrine"),
/*  37 */   LAVA_SLIME("MHF_LavaSlime"),
/*  38 */   MOOSHROOM("MHF_MushroomCow"),
/*  39 */   GOLEM("MHF_Golem"),
/*  40 */   GHAST("MHF_Ghast"),
/*  41 */   ENDERMAN("MHF_Enderman"),
/*  42 */   CAVE_SPIDER("MHF_CaveSpider"),
/*  43 */   CACTUS("MHF_Cactus"),
/*  44 */   CAKE("MHF_Cake"),
/*  45 */   CHEST("MHF_Chest"),
/*  46 */   MELON("MHF_Melon"),
/*  47 */   LOG("MHF_OakLog"),
/*  48 */   PUMPKIN("MHF_Pumpkin"),
/*  49 */   TNT("MHF_TNT"),
/*  50 */   DYNAMITE("MHF_TNT2");
/*     */   
/*     */   private String id;
/*     */   
/*     */   Skull(String id) {
/*  55 */     this.id = id;
/*     */   }
/*     */   
/*     */   public static ItemStack getCustomSkullByValue(String value) throws JSONException {
/*  59 */     JSONObject jsonObject = new JSONObject(new String(Base64.getDecoder().decode(value)));
/*  60 */     return getCustomSkullByUrl(jsonObject.getJSONObject("textures").getJSONObject("SKIN").getString("url"));
/*     */   }
/*     */   
/*     */   public static ItemStack getCustomSkullByUrl(String url) {
/*  64 */     UUID uuid = UUID.fromString((new StringBuilder(url.split("/")[(url.split("/")).length - 1].substring(32)))
/*  65 */         .insert(20, '-')
/*  66 */         .insert(16, '-')
/*  67 */         .insert(12, '-')
/*  68 */         .insert(8, '-')
/*  69 */         .toString());
/*  70 */     GameProfile profile = new GameProfile(uuid, null);
/*  71 */     PropertyMap propertyMap = profile.getProperties();
/*  72 */     if (propertyMap == null)
/*  73 */       throw new IllegalStateException("Profile doesn't contain a property map"); 
/*  74 */     byte[] encodedData = Base64.getEncoder().encode(String.format("{textures:{SKIN:{url:\"%s\"}}}", new Object[] { url }).getBytes());
/*  75 */     propertyMap.put("textures", new Property("textures", new String(encodedData)));
/*  76 */     ItemStack head = new ItemStack(Material.PLAYER_HEAD, 1, (short)3);
/*  77 */     ItemMeta headMeta = head.getItemMeta();
/*  78 */     Class<?> headMetaClass = headMeta.getClass();
/*  79 */     Reflection.getField(headMetaClass, "profile", GameProfile.class).set(headMeta, profile);
/*  80 */     head.setItemMeta(headMeta);
/*  81 */     return head;
/*     */   }
/*     */   
/*     */   public static ItemStack getCustomSkullByPlayerName(String playerName) {
/*  85 */     ItemStack itemStack = new ItemStack(Material.PLAYER_HEAD, 1, (short)3);
/*  86 */     SkullMeta meta = (SkullMeta)itemStack.getItemMeta();
/*  87 */     meta.setOwner(playerName);
/*  88 */     itemStack.setItemMeta((ItemMeta)meta);
/*  89 */     return itemStack;
/*     */   }
/*     */   
/*     */   public String getId() {
/*  93 */     return this.id;
/*     */   }
/*     */   
/*     */   public ItemStack getSkull() {
/*  97 */     ItemStack itemStack = new ItemStack(Material.PLAYER_HEAD, 1, (short)3);
/*  98 */     SkullMeta meta = (SkullMeta)itemStack.getItemMeta();
/*  99 */     meta.setOwner(this.id);
/* 100 */     itemStack.setItemMeta((ItemMeta)meta);
/* 101 */     return itemStack;
/*     */   }
/*     */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/inventoryapi/bukkit/item/Skull.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */