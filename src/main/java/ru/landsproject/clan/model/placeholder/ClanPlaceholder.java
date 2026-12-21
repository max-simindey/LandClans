/*     */ package ru.landsproject.clan.model.placeholder;
/*     */ 
/*     */ import com.google.common.cache.Cache;
/*     */ import com.google.common.cache.CacheBuilder;
/*     */ import java.util.concurrent.TimeUnit;
/*     */ import me.clip.placeholderapi.expansion.PlaceholderExpansion;
/*     */ import org.bukkit.entity.Player;
/*     */ import org.jetbrains.annotations.NotNull;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ import ru.landsproject.api.configuration.Messager;
/*     */ import ru.landsproject.clan.LandsClans;
/*     */ import ru.landsproject.clan.Tool;
/*     */ import ru.landsproject.clan.model.Clan;
/*     */ import ru.landsproject.clan.model.ClanPlayer;
/*     */ import ru.landsproject.clan.model.leaderbord.LeaderbordController;
/*     */ import ru.landsproject.clan.model.manager.ClanController;
/*     */ 
/*     */ 
/*     */ public class ClanPlaceholder
/*     */   extends PlaceholderExpansion
/*     */ {
/*  22 */   public final Cache<Player, String> waitAccept = CacheBuilder.newBuilder().expireAfterWrite(5L, TimeUnit.SECONDS).build();
/*     */   @Nullable
/*     */   public String onPlaceholderRequest(Player player, @NotNull String params) {
/*  25 */     if (params == null) $$$reportNull$$$0(0);  if (params.equals("name")) {
/*  26 */       if (this.waitAccept.getIfPresent(player) != null) {
/*  27 */         return (String)this.waitAccept.getIfPresent(player);
/*     */       }
/*  29 */       String format = LandsClans.getInstance().getMessager().getString("placeholder");
/*  30 */       ClanPlayer clanPlayer = ClanController.getClanPlayer(player);
/*  31 */       if (clanPlayer != null) {
/*  32 */         Clan c = ClanController.getClan(clanPlayer.getClan());
/*  33 */         if (c != null) {
/*  34 */           format = ClanController.getClan(ClanController.getClanPlayer(player).getClan()).getDisplayname();
/*     */         }
/*     */       } 
/*  37 */       this.waitAccept.put(player, format);
/*  38 */       return format;
/*     */     } 
/*  40 */     if (params.equals("name_format")) {
/*  41 */       String format = "";
/*  42 */       ClanPlayer clanPlayer = ClanController.getClanPlayer(player);
/*  43 */       if (clanPlayer != null) {
/*  44 */         Clan c = ClanController.getClan(clanPlayer.getClan());
/*  45 */         if (c != null) {
/*  46 */           format = ClanController.getClan(ClanController.getClanPlayer(player).getClan()).getDisplayname();
/*     */         }
/*     */       } 
/*  49 */       if (!format.equals("")) {
/*  50 */         return "§7<" + format + "§7> ";
/*     */       }
/*  52 */       return "";
/*     */     } 
/*  54 */     if (params.equals("name_format_no")) {
/*  55 */       String format = "";
/*  56 */       ClanPlayer clanPlayer = ClanController.getClanPlayer(player);
/*  57 */       if (clanPlayer != null) {
/*  58 */         Clan c = ClanController.getClan(clanPlayer.getClan());
/*  59 */         if (c != null) {
/*  60 */           format = ClanController.getClan(ClanController.getClanPlayer(player).getClan()).getDisplayname();
/*     */         }
/*     */       } 
/*  63 */       return format;
/*     */     } 
/*  65 */     if (params.equalsIgnoreCase("timeUpdate"))
/*  66 */       return Messager.getRuTimeForm(LeaderbordController.getSingleton().getSeconds()); 
/*  67 */     LeaderbordController leaderbordController = LeaderbordController.getSingleton();
/*  68 */     if (params.startsWith("topBalance_clan_")) {
/*  69 */       int top = Integer.parseInt(params.replace("topBalance_clan_", "")) - 1;
/*  70 */       if (leaderbordController.getTopBalance().containsKey(Integer.valueOf(top)))
/*  71 */         return ((Clan)leaderbordController.getTopBalance().get(Integer.valueOf(top))).getDisplayname(); 
/*  72 */       return LandsClans.getConfiguration().getString("absent");
/*     */     } 
/*     */     
/*  75 */     if (params.startsWith("topBalance_you")) {
/*  76 */       ClanPlayer clanPlayer = ClanController.getClanPlayer(player);
/*  77 */       if (clanPlayer != null) {
/*  78 */         Clan c = ClanController.getClan(clanPlayer.getClan());
/*  79 */         return String.valueOf(Tool.format(leaderbordController.getClanPosition(c)));
/*     */       } 
/*     */     } 
/*  82 */     if (params.startsWith("topBalance_player_")) {
/*  83 */       int top = Integer.parseInt(params.replace("topBalance_player_", "")) - 1;
/*  84 */       if (leaderbordController.getTopBalance().containsKey(Integer.valueOf(top)))
/*  85 */         return ClanController.getClanOwner((Clan)leaderbordController.getTopBalance().get(Integer.valueOf(top))).getPlayer(); 
/*  86 */       return LandsClans.getConfiguration().getString("absent");
/*     */     } 
/*  88 */     if (params.startsWith("topBalance_size_")) {
/*  89 */       int top = Integer.parseInt(params.replace("topBalance_size_", "")) - 1;
/*  90 */       if (leaderbordController.getTopBalance().containsKey(Integer.valueOf(top)))
/*  91 */         return String.valueOf(Tool.format(((Clan)leaderbordController.getTopBalance().get(Integer.valueOf(top))).getClanRating().longValue())); 
/*  92 */       return LandsClans.getConfiguration().getString("absent");
/*     */     } 
/*     */     
/*  95 */     return null;
/*     */   }
/*     */   
/*     */   @NotNull
/*     */   public String getIdentifier() {
/* 100 */     return "landsclans";
/*     */   }
/*     */   
/*     */   @NotNull
/*     */   public String getAuthor() {
/* 105 */     return "Power_Lands";
/*     */   }
/*     */   
/*     */   @NotNull
/*     */   public String getVersion() {
/* 110 */     return "1.0";
/*     */   }
/*     */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/clan/model/placeholder/ClanPlaceholder.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */