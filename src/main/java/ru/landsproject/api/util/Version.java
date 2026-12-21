/*     */ package ru.landsproject.api.util;
/*     */ 
/*     */ import java.util.logging.Level;
/*     */ import java.util.logging.Logger;
/*     */ import org.apache.commons.lang.Validate;
/*     */ import org.bukkit.Server;
/*     */ import org.jetbrains.annotations.NotNull;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public enum Version implements Comparable<Version> {
/*  11 */   v1_20_R3(23),
/*  12 */   v1_20_R2(22),
/*  13 */   v1_20_R1(21),
/*  14 */   v1_19_R3(20),
/*  15 */   v1_19_R2(19),
/*  16 */   v1_19_R1(18),
/*  17 */   v1_18_R2(17),
/*  18 */   v1_18_R1(16),
/*  19 */   v1_17_R1(15),
/*  20 */   v1_16_R3(14),
/*  21 */   v1_16_R2(13),
/*  22 */   v1_16_R1(12),
/*  23 */   v1_15_R1(11),
/*  24 */   v1_14_R1(10),
/*  25 */   v1_13_R2(9),
/*  26 */   v1_13_R1(8),
/*  27 */   v1_12_R1(7),
/*  28 */   v1_11_R1(6),
/*  29 */   v1_10_R1(5),
/*  30 */   v1_9_R2(4),
/*  31 */   v1_9_R1(3),
/*  32 */   v1_8_R3(2),
/*  33 */   v1_8_R2(1),
/*  34 */   v1_8_R1(0),
/*  35 */   UNKNOWN(-1);
/*     */   
/*     */   private final int value;
/*     */   
/*     */   Version(int value) {
/*  40 */     this.value = value;
/*     */   }
/*     */   
/*     */   @NotNull
/*     */   public static Version getServerVersion(@NotNull Server server) {
/*  45 */     if (server == null) $$$reportNull$$$0(0);  Validate.notNull(server, "Server cannot be null");
/*  46 */     String packageName = server.getClass().getPackage().getName();
/*  47 */     String version = packageName.substring(packageName.lastIndexOf('.') + 1);
/*     */     try {
/*  49 */       if (valueOf(version.trim()) == null) $$$reportNull$$$0(1);  return valueOf(version.trim());
/*  50 */     } catch (IllegalArgumentException e) {
/*  51 */       if (UNKNOWN == null) $$$reportNull$$$0(2);  return UNKNOWN;
/*     */     } 
/*     */   }
/*     */   
/*     */   public static boolean isPaper(@NotNull Server server) {
/*  56 */     if (server == null) $$$reportNull$$$0(3);  Validate.notNull(server, "Server cannot be null");
/*  57 */     return server.getName().equalsIgnoreCase("Paper");
/*     */   }
/*     */   
/*     */   public static boolean isSupportedVersion(@Nullable Logger logger, @NotNull Version serverVersion, @NotNull Version... supportedVersions) {
/*  61 */     if (serverVersion == null) $$$reportNull$$$0(4);  if (supportedVersions == null) $$$reportNull$$$0(5);  for (Version version : supportedVersions) {
/*  62 */       if (version == serverVersion)
/*  63 */         return true; 
/*     */     } 
/*  65 */     if (logger == null)
/*  66 */       return false; 
/*  67 */     logger.warning(String.format("The Server version which you are running is unsupported, you are running version '%s'.", new Object[] { serverVersion }));
/*  68 */     logger.warning(String.format("The plugin supports following versions %s.", new Object[] { combineVersions(supportedVersions) }));
/*  69 */     if (serverVersion == UNKNOWN) {
/*  70 */       logger.warning(String.format("The Version '%s' can indicate, that you are using a newer Minecraft version than currently supported.", new Object[] { serverVersion }));
/*  71 */       logger.warning("In this case please update to the newest version of this plugin. If this is the newest Version, than please be patient. It can take some weeks until the plugin is updated.");
/*     */     } 
/*  73 */     logger.log(Level.WARNING, "No compatible Server version found!", new IllegalStateException("No compatible Server version found!"));
/*  74 */     return false;
/*     */   }
/*     */   
/*     */   @NotNull
/*     */   private static String combineVersions(@NotNull Version... versions) {
/*  79 */     if (versions == null) $$$reportNull$$$0(6);  StringBuilder stringBuilder = new StringBuilder();
/*  80 */     boolean first = true;
/*  81 */     for (Version version : versions) {
/*  82 */       if (first) {
/*  83 */         first = false;
/*     */       } else {
/*  85 */         stringBuilder.append(" ");
/*     */       } 
/*  87 */       stringBuilder.append("'");
/*  88 */       stringBuilder.append(version);
/*  89 */       stringBuilder.append("'");
/*     */     } 
/*  91 */     if (stringBuilder.toString() == null) $$$reportNull$$$0(7);  return stringBuilder.toString();
/*     */   }
/*     */   
/*     */   public boolean isNewerThan(@NotNull Version version) {
/*  95 */     if (version == null) $$$reportNull$$$0(8);  Validate.notNull(version, "Version cannot be null");
/*  96 */     Validate.isTrue((this != UNKNOWN), "Cannot check, if version UNKNOWN is newer");
/*  97 */     Validate.isTrue((version != UNKNOWN), "Cannot check, if version UNKNOWN is newer");
/*  98 */     return (this.value > version.value);
/*     */   }
/*     */   
/*     */   public boolean isNewerOrSameThan(@NotNull Version version) {
/* 102 */     if (version == null) $$$reportNull$$$0(9);  Validate.notNull(version, "Version cannot be null");
/* 103 */     Validate.isTrue((this != UNKNOWN), "Cannot check, if version UNKNOWN is newer or same");
/* 104 */     Validate.isTrue((version != UNKNOWN), "Cannot check, if version UNKNOWN is newer or same");
/* 105 */     return (this.value >= version.value);
/*     */   }
/*     */   
/*     */   public boolean isOlderThan(@NotNull Version version) {
/* 109 */     if (version == null) $$$reportNull$$$0(10);  Validate.notNull(version, "Version cannot be null");
/* 110 */     Validate.isTrue((this != UNKNOWN), "Cannot check, if version UNKNOWN is older");
/* 111 */     Validate.isTrue((version != UNKNOWN), "Cannot check, if version UNKNOWN is older");
/* 112 */     return (this.value < version.value);
/*     */   }
/*     */   
/*     */   public boolean isOlderOrSameThan(@NotNull Version version) {
/* 116 */     if (version == null) $$$reportNull$$$0(11);  Validate.notNull(version, "Version cannot be null");
/* 117 */     Validate.isTrue((this != UNKNOWN), "Cannot check, if version UNKNOWN is older or same");
/* 118 */     Validate.isTrue((version != UNKNOWN), "Cannot check, if version UNKNOWN is older or same");
/* 119 */     return (this.value <= version.value);
/*     */   }
/*     */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/util/Version.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */