/*     */ package ru.landsproject.clan.model;
/*     */ 
/*     */ import com.j256.ormlite.field.DataType;
/*     */ import com.j256.ormlite.field.DatabaseField;
/*     */ import com.j256.ormlite.table.DatabaseTable;
/*     */ import java.io.Serializable;
/*     */ import ru.landsproject.clan.LandsClans;
/*     */ 
/*     */ 
/*     */ @DatabaseTable(tableName = "LandsClans")
/*     */ public class Clan
/*     */   implements Serializable
/*     */ {
/*     */   @DatabaseField(columnName = "clan_name", id = true)
/*     */   private String clanName;
/*     */   @DatabaseField(columnName = "clan_displayname")
/*     */   private String displayname;
/*     */   @DatabaseField(columnName = "clan_lengthName", defaultValue = "0")
/*  19 */   private Long lengthLimit = Long.valueOf(0L);
/*     */   @DatabaseField(columnName = "clan_level", defaultValue = "1")
/*  21 */   private Integer level = Integer.valueOf(1);
/*     */   @DatabaseField(columnName = "clan_players", dataType = DataType.LONG_STRING)
/*     */   private String clanPlayers;
/*     */   @DatabaseField(columnName = "clan_colors", dataType = DataType.LONG_STRING)
/*     */   private String clanColors;
/*     */   @DatabaseField(columnName = "clan_limitMembers")
/*  27 */   private Long limitMembers = Long.valueOf(LandsClans.getInstance().getSettings().getInt("maxMembersDefault"));
/*     */   @DatabaseField(columnName = "clan_limitSlots", defaultValue = "2")
/*  29 */   private Integer limitSlots = Integer.valueOf(2);
/*     */   @DatabaseField(columnName = "clan_limitHomes")
/*  31 */   private Integer limitHomes = Integer.valueOf(LandsClans.getInstance().getSettings().getInt("maxHomesDefault"));
/*     */   @DatabaseField(columnName = "clan_owner", dataType = DataType.LONG_STRING)
/*     */   private String clanOwner;
/*     */   @DatabaseField(columnName = "clan_pvp")
/*     */   private Boolean clanPvp;
/*     */   @DatabaseField(columnName = "clan_homes", dataType = DataType.LONG_STRING)
/*     */   private String clanHomes;
/*     */   @DatabaseField(columnName = "clan_money")
/*     */   private Long clanMoney;
/*     */   @DatabaseField(columnName = "clan_moneyLimit")
/*  41 */   private Long clanMoneyLimit = Long.valueOf(LandsClans.getInstance().getSettings().getInt("maxMoneyDefault"));
/*     */   
/*     */   @DatabaseField(columnName = "clan_storage", dataType = DataType.LONG_STRING)
/*     */   private String clanStorage;
/*     */   
/*     */   @DatabaseField(columnName = "clanRating")
/*     */   private Long clanRating;
/*     */   
/*     */   @DatabaseField(columnName = "clan_glow", defaultValue = "false")
/*     */   private Boolean clanGlow;
/*     */   @DatabaseField(columnName = "clan_glowColor")
/*     */   private String clanGlowColor;
/*     */   
/*     */   public Clan() {}
/*     */   
/*     */   public Clan(String clanName, String displayname, Long lengthLimit, Integer level, String clanPlayers, String clanColors, Long limitMembers, Integer limitSlots, Integer limitHomes, String clanOwner, Boolean clanPvp, String clanHomes, Long clanMoney, Long clanMoneyLimit, String clanStorage, Long clanRating, Boolean clanGlow, String clanGlowColor) {
/*  57 */     this.clanName = clanName;
/*  58 */     this.displayname = displayname;
/*  59 */     this.lengthLimit = lengthLimit;
/*  60 */     this.level = level;
/*  61 */     this.clanPlayers = clanPlayers;
/*  62 */     this.clanColors = clanColors;
/*  63 */     this.limitMembers = limitMembers;
/*  64 */     this.limitSlots = limitSlots;
/*  65 */     this.limitHomes = limitHomes;
/*  66 */     this.clanOwner = clanOwner;
/*  67 */     this.clanPvp = clanPvp;
/*  68 */     this.clanHomes = clanHomes;
/*  69 */     this.clanMoney = clanMoney;
/*  70 */     this.clanMoneyLimit = clanMoneyLimit;
/*  71 */     this.clanStorage = clanStorage;
/*  72 */     this.clanRating = clanRating;
/*  73 */     this.clanGlow = clanGlow;
/*  74 */     this.clanGlowColor = clanGlowColor;
/*     */   }
/*     */   
/*     */   public Clan(String clanName, String clanPlayers, String clanOwner, Boolean clanPvp, String clanHomes, Long clanMoney, String clanStorage, Long clanRating) {
/*  78 */     this.clanName = clanName;
/*  79 */     this.clanPlayers = clanPlayers;
/*  80 */     this.clanOwner = clanOwner;
/*  81 */     this.clanPvp = clanPvp;
/*  82 */     this.clanHomes = clanHomes;
/*  83 */     this.clanMoney = clanMoney;
/*  84 */     this.clanStorage = clanStorage;
/*  85 */     this.clanRating = clanRating;
/*     */   }
/*     */   
/*     */   public Clan(String clanName, String clanOwner, Boolean clanPvp, Long clanMoney, Long clanRating) {
/*  89 */     this.clanName = clanName;
/*  90 */     this.clanOwner = clanOwner;
/*  91 */     this.clanPvp = clanPvp;
/*  92 */     this.clanMoney = clanMoney;
/*  93 */     this.clanRating = clanRating;
/*     */   }
/*     */   
/*     */   public String getClanName() {
/*  97 */     return this.clanName;
/*     */   }
/*     */   
/*     */   public void setClanName(String clanName) {
/* 101 */     this.clanName = clanName;
/*     */   }
/*     */   
/*     */   public String getDisplayname() {
/* 105 */     return this.displayname;
/*     */   }
/*     */   
/*     */   public void setDisplayname(String displayname) {
/* 109 */     this.displayname = displayname;
/*     */   }
/*     */   
/*     */   public String getClanPlayers() {
/* 113 */     return this.clanPlayers;
/*     */   }
/*     */   
/*     */   public void setClanPlayers(String clanPlayers) {
/* 117 */     this.clanPlayers = clanPlayers;
/*     */   }
/*     */   
/*     */   public Long getLimitMembers() {
/* 121 */     return this.limitMembers;
/*     */   }
/*     */   
/*     */   public void setLimitMembers(Long limitMembers) {
/* 125 */     this.limitMembers = limitMembers;
/*     */   }
/*     */   
/*     */   public String getClanOwner() {
/* 129 */     return this.clanOwner;
/*     */   }
/*     */   
/*     */   public void setClanOwner(String clanOwner) {
/* 133 */     this.clanOwner = clanOwner;
/*     */   }
/*     */   
/*     */   public Boolean getClanPvp() {
/* 137 */     return this.clanPvp;
/*     */   }
/*     */   
/*     */   public void setClanPvp(Boolean clanPvp) {
/* 141 */     this.clanPvp = clanPvp;
/*     */   }
/*     */   
/*     */   public String getClanHomes() {
/* 145 */     return this.clanHomes;
/*     */   }
/*     */   
/*     */   public void setClanHomes(String clanHomes) {
/* 149 */     this.clanHomes = clanHomes;
/*     */   }
/*     */   
/*     */   public Long getClanMoney() {
/* 153 */     return this.clanMoney;
/*     */   }
/*     */   
/*     */   public void setClanMoney(Long clanMoney) {
/* 157 */     this.clanMoney = clanMoney;
/*     */   }
/*     */   
/*     */   public String getClanStorage() {
/* 161 */     return this.clanStorage;
/*     */   }
/*     */   
/*     */   public void setClanStorage(String clanStorage) {
/* 165 */     this.clanStorage = clanStorage;
/*     */   }
/*     */   
/*     */   public Long getClanRating() {
/* 169 */     return this.clanRating;
/*     */   }
/*     */   
/*     */   public void setClanRating(Long clanRating) {
/* 173 */     this.clanRating = clanRating;
/*     */   }
/*     */   
/*     */   public Integer getLimitSlots() {
/* 177 */     return this.limitSlots;
/*     */   }
/*     */   
/*     */   public void setLimitSlots(Integer limitSlots) {
/* 181 */     this.limitSlots = limitSlots;
/*     */   }
/*     */   
/*     */   public Long getClanMoneyLimit() {
/* 185 */     return this.clanMoneyLimit;
/*     */   }
/*     */   
/*     */   public void setClanMoneyLimit(Long clanMoneyLimit) {
/* 189 */     this.clanMoneyLimit = clanMoneyLimit;
/*     */   }
/*     */   
/*     */   public Long getLengthLimit() {
/* 193 */     return this.lengthLimit;
/*     */   }
/*     */   
/*     */   public void setLengthLimit(Long lengthLimit) {
/* 197 */     this.lengthLimit = lengthLimit;
/*     */   }
/*     */   
/*     */   public Integer getLevel() {
/* 201 */     return this.level;
/*     */   }
/*     */   
/*     */   public void setLevel(Integer level) {
/* 205 */     this.level = level;
/*     */   }
/*     */   
/*     */   public Integer getLimitHomes() {
/* 209 */     return this.limitHomes;
/*     */   }
/*     */   
/*     */   public void setLimitHomes(Integer limitHomes) {
/* 213 */     this.limitHomes = limitHomes;
/*     */   }
/*     */   
/*     */   public String getClanColors() {
/* 217 */     return this.clanColors;
/*     */   }
/*     */   
/*     */   public void setClanColors(String clanColors) {
/* 221 */     this.clanColors = clanColors;
/*     */   }
/*     */   
/*     */   public Boolean getClanGlow() {
/* 225 */     return this.clanGlow;
/*     */   }
/*     */   
/*     */   public void setClanGlow(Boolean clanGlow) {
/* 229 */     this.clanGlow = clanGlow;
/*     */   }
/*     */   
/*     */   public String getClanGlowColor() {
/* 233 */     return this.clanGlowColor;
/*     */   }
/*     */   
/*     */   public void setClanGlowColor(String clanGlowColor) {
/* 237 */     this.clanGlowColor = clanGlowColor;
/*     */   }
/*     */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/clan/model/Clan.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */