/*     */ package ru.landsproject.clan.model.manager;
/*     */ import com.j256.ormlite.dao.CloseableIterator;
/*     */ import com.j256.ormlite.dao.Dao;
/*     */ import java.sql.SQLException;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Arrays;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ import org.bukkit.Bukkit;
/*     */ import org.bukkit.Material;
/*     */ import org.bukkit.entity.Player;
/*     */ import org.bukkit.inventory.ItemStack;
/*     */ import org.bukkit.inventory.PlayerInventory;
/*     */ import ru.landsproject.api.util.interfaces.Initable;
/*     */ import ru.landsproject.clan.Convector;
/*     */ import ru.landsproject.clan.ItemManager;
/*     */ import ru.landsproject.clan.LandsClans;
/*     */ import ru.landsproject.clan.model.Clan;
/*     */ import ru.landsproject.clan.model.ClanHome;
/*     */ import ru.landsproject.clan.model.ClanPermission;
/*     */ import ru.landsproject.clan.model.ClanPlayer;
/*     */ import ru.landsproject.clan.model.Container;
/*     */ import ru.landsproject.clan.model.glow.GlowManager;
/*     */ import ru.landsproject.clan.model.glow.GlowMenu;
/*     */ import ru.landsproject.clan.model.protocol.ProtocolService;
/*     */ 
/*     */ public class ClanController implements Initable {
/*  28 */   public static HashMap<Player, Clan> clanHashMap = new HashMap<>();
/*     */ 
/*     */ 
/*     */   
/*     */   public static void updateArmorPlayerVisible(Clan clan, Player target, Player receiver) {
/*  33 */     ItemStack[] itemStacks = ItemManager.getItems(new ItemStack[] {
/*  34 */           ItemManager.getItem(clan, Material.LEATHER_HELMET), 
/*  35 */           ItemManager.getItem(clan, Material.LEATHER_CHESTPLATE), 
/*  36 */           ItemManager.getItem(clan, Material.LEATHER_LEGGINGS), 
/*  37 */           ItemManager.getItem(clan, Material.LEATHER_BOOTS)
/*     */         });
/*     */     
/*  40 */     LandsClans.getInstance().getProtocolService().sendPacketArmor(target, receiver, itemStacks);
/*     */   }
/*     */ 
/*     */   
/*     */   public static void updateArmorPlayerVisible(Clan clan) {
/*  45 */     List<Player> playerList = LandsClans.getInstance().getPlayers(clan);
/*     */     
/*  47 */     ItemStack[] itemStacks = ItemManager.getItems(new ItemStack[] {
/*  48 */           ItemManager.getItem(clan, Material.LEATHER_HELMET), 
/*  49 */           ItemManager.getItem(clan, Material.LEATHER_CHESTPLATE), 
/*  50 */           ItemManager.getItem(clan, Material.LEATHER_LEGGINGS), 
/*  51 */           ItemManager.getItem(clan, Material.LEATHER_BOOTS)
/*     */         });
/*     */     
/*  54 */     for (Player target : playerList) {
/*  55 */       for (Player receiver : playerList) {
/*  56 */         if (target == receiver)
/*  57 */           continue;  LandsClans.getInstance().getProtocolService().sendPacketArmor(target, receiver, itemStacks);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void updateArmorPlayerHide(Clan clan) {
/*  63 */     List<Player> playerList = LandsClans.getInstance().getPlayers(clan);
/*  64 */     for (Player target : playerList) {
/*  65 */       for (Player receiver : playerList) {
/*  66 */         if (target == receiver)
/*  67 */           continue;  PlayerInventory inventory = target.getInventory();
/*  68 */         LandsClans.getInstance()
/*  69 */           .getProtocolService()
/*  70 */           .sendPacketArmor(target, receiver, ItemManager.getItems(new ItemStack[] {
/*  71 */                 ItemManager.getItem(inventory.getHelmet()), 
/*  72 */                 ItemManager.getItem(inventory.getChestplate()), 
/*  73 */                 ItemManager.getItem(inventory.getLeggings()), 
/*  74 */                 ItemManager.getItem(inventory.getBoots())
/*     */               }));
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void updateArmorPlayerHide(Player receiver, Player target) {
/*  81 */     PlayerInventory inventory = target.getInventory();
/*  82 */     LandsClans.getInstance()
/*  83 */       .getProtocolService()
/*  84 */       .sendPacketArmor(target, receiver, ItemManager.getItems(new ItemStack[] {
/*  85 */             ItemManager.getItem(inventory.getHelmet()), 
/*  86 */             ItemManager.getItem(inventory.getChestplate()), 
/*  87 */             ItemManager.getItem(inventory.getLeggings()), 
/*  88 */             ItemManager.getItem(inventory.getBoots())
/*     */           }));
/*     */   }
/*     */   
/*     */   private static void putInBase(Clan clan) {
/*  93 */     LandsClans.getInstance().getBaseManager().runAsync(() -> (LandsClans.getInstance().getBaseManager()).clanDao.create(clan));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   private static void removeInBase(Clan clan) {
/*  99 */     LandsClans.getInstance().getBaseManager().runAsync(() -> {
/*     */           for (ClanPlayer clanPlayer : getClanPlayers(clan)) {
/*     */             Player rawPlayer = Bukkit.getPlayer(clanPlayer.getPlayer());
/*     */             if (rawPlayer != null) {
/*     */               clanHashMap.remove(rawPlayer);
/*     */             }
/*     */           } 
/*     */           Player owner = Bukkit.getPlayer(getClanOwner(clan).getPlayer());
/*     */           if (owner != null) {
/*     */             clanHashMap.remove(owner);
/*     */           }
/*     */           (LandsClans.getInstance().getBaseManager()).clanDao.delete(clan);
/*     */         });
/*     */   }
/*     */   
/*     */   private static Clan updateInBase(Clan clan) {
/* 115 */     LandsClans.getInstance().getBaseManager().runAsync(() -> {
/*     */           for (ClanPlayer clanPlayer : getClanPlayers(clan)) {
/*     */             Player rawPlayer = Bukkit.getPlayer(clanPlayer.getPlayer());
/*     */             
/*     */             if (rawPlayer != null) {
/*     */               clanHashMap.put(rawPlayer, clan);
/*     */             }
/*     */           } 
/*     */           Player owner = Bukkit.getPlayer(getClanOwner(clan).getPlayer());
/*     */           if (owner != null) {
/*     */             clanHashMap.put(owner, clan);
/*     */           }
/*     */           (LandsClans.getInstance().getBaseManager()).clanDao.update(clan);
/*     */         });
/* 129 */     for (GlowMenu glowMenu : GlowManager.glowMenuHashMap.values()) {
/* 130 */       if (glowMenu.getClan().getClanName().equals(clan.getClanName())) {
/* 131 */         glowMenu.setClan(clan);
/* 132 */         glowMenu.update();
/*     */       } 
/*     */     } 
/* 135 */     return clan;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static Clan createClan(Player player, String name) {
/* 141 */     Clan clan = new Clan(name, "", Boolean.valueOf(false), Long.valueOf(0L), Long.valueOf(0L));
/* 142 */     clan.setDisplayname(name);
/* 143 */     clan.setClanPlayers(Convector.serialize(new ArrayList()));
/* 144 */     ClanPlayer owner = new ClanPlayer(player.getName(), Arrays.asList(ClanPermission.ALL), clan.getClanName(), "§eВладелец");
/* 145 */     clan.setClanOwner(Convector.serialize(owner));
/*     */     
/* 147 */     putInBase(clan);
/* 148 */     clanHashMap.put(player, clan);
/* 149 */     return clan;
/*     */   }
/*     */ 
/*     */   
/*     */   public static void prefix(String player, Clan clan, String prefix) {
/* 154 */     ClanPlayer owner = getClanOwner(clan);
/* 155 */     if (owner.getPlayer().equals(player)) {
/* 156 */       clan.setClanOwner(Convector.serialize(new ClanPlayer(player, Arrays.asList(ClanPermission.ALL), clan.getClanName(), prefix)));
/*     */       
/*     */       return;
/*     */     } 
/* 160 */     List<ClanPlayer> players = getClanPlayers(clan);
/* 161 */     ClanPlayer clanPlayer = getClanPlayer(player);
/* 162 */     players.removeIf(cp -> cp.getPlayer().equals(player));
/* 163 */     assert clanPlayer != null;
/* 164 */     clanPlayer.setPrefix(prefix);
/* 165 */     players.add(clanPlayer);
/* 166 */     clan.setClanPlayers(Convector.serialize(players));
/* 167 */     updateClan(clan);
/*     */   }
/*     */   
/*     */   public static void removeClan(Clan clan) {
/* 171 */     updateArmorPlayerHide(clan);
/* 172 */     removeInBase(clan);
/*     */   }
/*     */   
/*     */   public static void setName(Clan clan, String name, String player) {
/* 176 */     List<ClanPlayer> players = getClanPlayers(clan);
/* 177 */     notify(players, LandsClans.getInstance().getMessager().getString("rename.notifyAll").replace("<player>", player).replace("<name>", name), clan);
/* 178 */     clan.setDisplayname(name);
/* 179 */     updateClan(clan);
/*     */   }
/*     */   
/*     */   public static void addMember(String player, Clan clan) {
/* 183 */     List<ClanPlayer> players = getClanPlayers(clan);
/* 184 */     players.add(new ClanPlayer(player, Arrays.asList(new ClanPermission[0]), clan.getClanName(), "§eУчастник"));
/* 185 */     notify(players, LandsClans.getInstance().getMessager().getString("invite.notifyAll").replace("<player>", player), clan);
/* 186 */     clan.setClanPlayers(Convector.serialize(players));
/* 187 */     updateClan(clan);
/* 188 */     Player rawPlayer = Bukkit.getPlayer(player);
/* 189 */     if (rawPlayer != null) {
/* 190 */       clanHashMap.put(rawPlayer, clan);
/*     */       
/* 192 */       if (clan.getClanGlow().booleanValue()) {
/* 193 */         ProtocolService.showPlayers.add(rawPlayer);
/*     */       }
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void addMoney(String player, Clan clan, Long size) {
/* 199 */     List<ClanPlayer> players = getClanPlayers(clan);
/* 200 */     notify(players, LandsClans.getInstance().getMessager().getString("invest.notifyAll").replace("<player>", player).replace("<size>", size + ""), clan);
/* 201 */     clan.setClanMoney(Long.valueOf(clan.getClanMoney().longValue() + size.longValue()));
/* 202 */     updateClan(clan);
/*     */   }
/*     */   
/*     */   public static void takeMoney(String player, Clan clan, Long size) {
/* 206 */     List<ClanPlayer> players = getClanPlayers(clan);
/* 207 */     notify(players, LandsClans.getInstance().getMessager().getString("withdraw.notifyAll").replace("<player>", player).replace("<size>", size + ""), clan);
/* 208 */     clan.setClanMoney(Long.valueOf(clan.getClanMoney().longValue() - size.longValue()));
/* 209 */     updateClan(clan);
/*     */   }
/*     */   
/*     */   public static void togglePvp(String player, Clan clan, String state) {
/* 213 */     List<ClanPlayer> players = getClanPlayers(clan);
/* 214 */     notify(players, LandsClans.getInstance().getMessager().getString("pvp.notifyAll").replace("<player>", player).replace("<state>", LandsClans.getInstance().getMessager().getString("pvp." + state)), clan);
/* 215 */     clan.setClanPvp(Boolean.valueOf(!clan.getClanPvp().booleanValue()));
/* 216 */     updateClan(clan);
/*     */   }
/*     */   
/*     */   public static Clan toggleGlow(Clan clan, String state, Player player) {
/* 220 */     List<ClanPlayer> players = getClanPlayers(clan);
/* 221 */     clan.setClanGlow(Boolean.valueOf(!clan.getClanGlow().booleanValue()));
/* 222 */     updateClan(clan);
/* 223 */     if (clan.getClanGlow().booleanValue()) {
/* 224 */       List<Player> playerList = LandsClans.getInstance().getPlayers(clan);
/* 225 */       updateArmorPlayerVisible(clan);
/* 226 */       ProtocolService.showPlayers.addAll(playerList);
/*     */     } else {
/* 228 */       updateArmorPlayerHide(clan);
/* 229 */       List<Player> playerList = LandsClans.getInstance().getPlayers(clan);
/* 230 */       ProtocolService.showPlayers.removeAll(playerList);
/*     */     } 
/* 232 */     if (player != null)
/* 233 */       notify(players, LandsClans.getInstance().getMessager().getString("glow.notifyAll").replace("<player>", player.getName()).replace("<state>", LandsClans.getInstance().getMessager().getString("glow." + state)), clan); 
/* 234 */     return clan;
/*     */   }
/*     */   
/*     */   public static void removeMember(String player, Clan clan) {
/* 238 */     Player rawPlayer = Bukkit.getPlayer(player);
/* 239 */     List<ClanPlayer> players = getClanPlayers(clan);
/* 240 */     notify(players, LandsClans.getInstance().getMessager().getString("leave.notifyAll").replace("<player>", player), clan);
/* 241 */     players.removeIf(clanPlayer -> clanPlayer.getPlayer().equals(player));
/* 242 */     clan.setClanPlayers(Convector.serialize(players));
/* 243 */     updateClan(clan);
/* 244 */     if (rawPlayer != null) {
/* 245 */       ProtocolService.showPlayers.remove(rawPlayer);
/* 246 */       clanHashMap.remove(rawPlayer);
/*     */       
/* 248 */       List<Player> playerList = LandsClans.getInstance().getPlayers(clan);
/* 249 */       playerList.forEach(receiver -> updateArmorPlayerHide(receiver, rawPlayer));
/*     */ 
/*     */       
/* 252 */       playerList.forEach(receiver -> updateArmorPlayerHide(rawPlayer, receiver));
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static void notify(List<ClanPlayer> players, String text, Clan clan) {
/* 259 */     players.forEach(clanPlayer -> {
/*     */           Player raw = Bukkit.getPlayer(clanPlayer.getPlayer());
/*     */           
/*     */           if (raw != null) {
/*     */             LandsClans.getInstance().sendMessageWithPrefix(raw, text);
/*     */           }
/*     */         });
/* 266 */     Player raw = Bukkit.getPlayer(getClanOwner(clan).getPlayer());
/* 267 */     if (raw != null) {
/* 268 */       LandsClans.getInstance().sendMessageWithPrefix(raw, text);
/*     */     }
/*     */   }
/*     */   
/*     */   public static void addPermission(Clan clan, String player, ClanPermission clanPermission) {
/* 273 */     List<ClanPlayer> players = getClanPlayers(clan);
/* 274 */     ClanPlayer clanPlayer = getClanPlayer(player);
/* 275 */     players.removeIf(cp -> cp.getPlayer().equals(player));
/* 276 */     assert clanPlayer != null;
/* 277 */     List<ClanPermission> clanPermissionList = new ArrayList<>(clanPlayer.getClanPermissionList());
/* 278 */     clanPermissionList.add(clanPermission);
/* 279 */     clanPlayer.setClanPermissionList(clanPermissionList);
/* 280 */     players.add(clanPlayer);
/* 281 */     clan.setClanPlayers(Convector.serialize(players));
/* 282 */     updateClan(clan);
/*     */   }
/*     */   
/*     */   public static void removePermission(Clan clan, String player, ClanPermission clanPermission) {
/* 286 */     List<ClanPlayer> players = getClanPlayers(clan);
/* 287 */     ClanPlayer clanPlayer = getClanPlayer(player);
/* 288 */     players.removeIf(cp -> cp.getPlayer().equals(player));
/* 289 */     assert clanPlayer != null;
/* 290 */     List<ClanPermission> clanPermissionList = new ArrayList<>(clanPlayer.getClanPermissionList());
/* 291 */     clanPermissionList.remove(clanPermission);
/* 292 */     clanPlayer.setClanPermissionList(clanPermissionList);
/* 293 */     players.add(clanPlayer);
/* 294 */     clan.setClanPlayers(Convector.serialize(players));
/* 295 */     updateClan(clan);
/*     */   }
/*     */   
/*     */   public static boolean hasColor(Clan clan, String color) {
/* 299 */     return (getColors(clan).contains("rgb") || getColors(clan).contains(color.toLowerCase()));
/*     */   }
/*     */   
/*     */   public static Clan updateClan(Clan clan) {
/* 303 */     return updateInBase(clan);
/*     */   }
/*     */   
/*     */   public static void addColor(Clan clan, String color) {
/* 307 */     List<String> colors = new ArrayList<>(getColors(clan));
/* 308 */     colors.add(color);
/* 309 */     clan.setClanColors(String.join(", ", (Iterable)colors));
/* 310 */     updateClan(clan);
/*     */   }
/*     */   
/*     */   public static List<String> getColors(Clan clan) {
/* 314 */     if (clan.getClanColors() == null) {
/* 315 */       return new ArrayList<>();
/*     */     }
/* 317 */     return Arrays.asList(clan.getClanColors().split(", "));
/*     */   }
/*     */   
/*     */   public static List<ClanPlayer> getClanPlayers(Clan clan) {
/* 321 */     return (List<ClanPlayer>)Convector.deserialize(clan.getClanPlayers());
/*     */   }
/*     */   
/*     */   public static ClanPlayer getClanOwner(Clan clan) {
/* 325 */     return (ClanPlayer)Convector.deserialize(clan.getClanOwner());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void destruct() {}
/*     */ 
/*     */   
/*     */   public static Clan getClan(String name) {
/* 334 */     Clan clan = LandsClans.getInstance().getBaseManager().<Clan>supplyAsync(() -> (Clan)LandsClans.getInstance().getBaseManager().getClanDao().queryForId(name)).join();
/* 335 */     return clan;
/*     */   }
/*     */   
/*     */   public static List<ClanHome> getClanHomes(Clan clan) {
/* 339 */     String str = clan.getClanHomes();
/* 340 */     List<ClanHome> clanHomes = null;
/* 341 */     if (str != null) {
/* 342 */       clanHomes = (List<ClanHome>)Convector.deserialize(str);
/*     */     }
/* 344 */     if (clanHomes == null) {
/* 345 */       clanHomes = new ArrayList<>();
/*     */     }
/* 347 */     return clanHomes;
/*     */   }
/*     */   
/*     */   public static Container getStorage(Clan clan) {
/* 351 */     String str = clan.getClanStorage();
/* 352 */     Container container = null;
/* 353 */     if (str != null) {
/* 354 */       container = (Container)Convector.deserialize(str);
/*     */     }
/* 356 */     if (container == null) {
/* 357 */       container = new Container(new HashMap<>());
/*     */     }
/* 359 */     return container;
/*     */   }
/*     */   
/*     */   public static void addItem(Clan clan, int slot, ItemStack itemStack) {
/* 363 */     Container container = getStorage(clan);
/* 364 */     container.getContainerHashMap().put(Integer.valueOf(slot), itemStack);
/* 365 */     clan.setClanStorage(Convector.serialize(container));
/* 366 */     updateClan(clan);
/*     */   }
/*     */   
/*     */   public static void removeItem(Clan clan, int slot) {
/* 370 */     Container container = getStorage(clan);
/* 371 */     container.getContainerHashMap().remove(Integer.valueOf(slot));
/* 372 */     clan.setClanStorage(Convector.serialize(container));
/* 373 */     updateClan(clan);
/*     */   }
/*     */   
/*     */   public static ClanHome getClanHome(String name, Clan clan) {
/* 377 */     for (ClanHome clanHome : getClanHomes(clan)) {
/* 378 */       if (clanHome.getName().equals(name)) {
/* 379 */         return clanHome;
/*     */       }
/*     */     } 
/* 382 */     return null;
/*     */   }
/*     */   
/*     */   public static void addHome(Clan clan, ClanHome home) {
/* 386 */     List<ClanHome> homes = getClanHomes(clan);
/* 387 */     homes.add(home);
/* 388 */     clan.setClanHomes(Convector.serialize(homes));
/* 389 */     updateClan(clan);
/*     */   }
/*     */   
/*     */   public static void removeHome(Clan clan, String name) {
/* 393 */     List<ClanHome> homes = getClanHomes(clan);
/* 394 */     homes.removeIf(home -> home.getName().equals(name));
/* 395 */     clan.setClanHomes(Convector.serialize(homes));
/* 396 */     updateClan(clan);
/*     */   }
/*     */   
/*     */   public static ClanPlayer getClanPlayer(Player player) {
/* 400 */     return getClanPlayer(player.getName());
/*     */   }
/*     */   
/*     */   public static ClanPlayer getClanPlayer(String player) {
/* 404 */     Player rawPlayer = Bukkit.getPlayer(player);
/* 405 */     if (rawPlayer != null && 
/* 406 */       clanHashMap.containsKey(rawPlayer)) {
/* 407 */       Clan clan = clanHashMap.get(rawPlayer);
/* 408 */       for (ClanPlayer clanPlayer : getClanPlayers(clan)) {
/* 409 */         if (clanPlayer.getPlayer().equals(player)) {
/* 410 */           return clanPlayer;
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 415 */     for (CloseableIterator<Clan> closeableIterator = ((Dao)LandsClans.getInstance().getBaseManager().<Dao>supplyAsync(() -> LandsClans.getInstance().getBaseManager().getClanDao()).join()).iterator(); closeableIterator.hasNext(); ) { Clan clan = closeableIterator.next();
/* 416 */       ClanPlayer owner = getClanOwner(clan);
/* 417 */       if (owner == null)
/* 418 */         continue;  if (owner.getPlayer().equals(player)) return owner; 
/* 419 */       for (ClanPlayer clanPlayer : getClanPlayers(clan)) {
/* 420 */         if (clanPlayer.getPlayer().equals(player)) {
/* 421 */           return clanPlayer;
/*     */         }
/*     */       }  }
/*     */     
/* 425 */     return null;
/*     */   }
/*     */   
/*     */   public static boolean hasClan(Player player) {
/* 429 */     return (getClanPlayer(player) != null);
/*     */   }
/*     */   
/*     */   public static boolean hasPermission(Player player, ClanPermission clanPermission) {
/* 433 */     return hasPermission(player.getName(), clanPermission);
/*     */   }
/*     */   
/*     */   public static boolean hasPermission(String player, ClanPermission clanPermission) {
/* 437 */     ClanPlayer clanPlayer = getClanPlayer(player);
/* 438 */     if (clanPlayer == null) return false; 
/* 439 */     List<ClanPermission> clanPermissionList = clanPlayer.getClanPermissionList();
/* 440 */     if (clanPermissionList.contains(ClanPermission.ALL)) return true; 
/* 441 */     return clanPermissionList.contains(clanPermission);
/*     */   }
/*     */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/clan/model/manager/ClanController.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */