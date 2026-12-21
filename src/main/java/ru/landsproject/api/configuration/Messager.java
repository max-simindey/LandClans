/*     */ package ru.landsproject.api.configuration;
/*     */ 
/*     */ import me.clip.placeholderapi.PlaceholderAPI;
/*     */ import net.md_5.bungee.api.ChatColor;
/*     */ import net.md_5.bungee.api.ChatMessageType;
/*     */ import net.md_5.bungee.api.chat.ComponentBuilder;
/*     */ import org.bukkit.Bukkit;
/*     */ import org.bukkit.ChatColor;
/*     */ import org.bukkit.entity.Player;
/*     */ 
/*     */ public class Messager {
/*     */   public static String parseApi(String text, Player player) {
/*  13 */     String s2 = text;
/*  14 */     if (player != null && Bukkit.getPluginManager().getPlugin("PlaceholderAPI") != null) {
/*  15 */       s2 = PlaceholderAPI.setPlaceholders(player, text);
/*     */     }
/*     */     
/*  18 */     return s2;
/*     */   }
/*     */   
/*     */   public static void sendTitle(Player player, String text, int fadeIn, int fadeStay, int fadeOut) {
/*  22 */     if (!text.contains("<br>")) {
/*  23 */       player.sendTitle(color(text), "", fadeIn, fadeStay, fadeOut);
/*     */     } else {
/*  25 */       String[] lines = text.split("<br>");
/*  26 */       player.sendTitle(color(lines[0]), color(lines[1]), fadeIn, fadeStay, fadeOut);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void sendActionBar(Player player, String text) {
/*  31 */     player.spigot().sendMessage(ChatMessageType.ACTION_BAR, (new ComponentBuilder(color(text))).create());
/*     */   }
/*     */   
/*     */   public static String color(String text) {
/*  35 */     if (!text.contains("&")) {
/*  36 */       return text;
/*     */     }
/*  38 */     String[] texts = text.split(String.format("((?<=%1$s)|(?=%1$s))", new Object[] { "&" }));
/*  39 */     StringBuilder finalText = new StringBuilder();
/*     */     
/*     */     try {
/*  42 */       for (int i = 0; i < texts.length; i++) {
/*  43 */         if (texts[i].equalsIgnoreCase("&")) {
/*  44 */           i++;
/*  45 */           if (texts[i].charAt(0) == '#') {
/*     */             try {
/*  47 */               finalText.append(ChatColor.of(texts[i].substring(0, 7))).append(texts[i].substring(7));
/*  48 */             } catch (Exception e) {
/*  49 */               finalText.append(ChatColor.translateAlternateColorCodes('&', "&" + texts[i]));
/*     */             } 
/*     */           } else {
/*  52 */             finalText.append(ChatColor.translateAlternateColorCodes('&', "&" + texts[i]));
/*     */           } 
/*     */         } else {
/*  55 */           finalText.append(texts[i]);
/*     */         } 
/*     */       } 
/*  58 */     } catch (Exception e) {
/*  59 */       return ChatColor.translateAlternateColorCodes('&', text);
/*     */     } 
/*     */     
/*  62 */     return finalText.toString();
/*     */   }
/*     */ 
/*     */   
/*     */   public static String getRuTimeForm(long seconds) {
/*  67 */     if (seconds < 0L) {
/*  68 */       throw new IllegalArgumentException("Seconds cannot be negative");
/*     */     }
/*     */     
/*  71 */     if (seconds == 0L) {
/*  72 */       return "0 секунд";
/*     */     }
/*     */     
/*  75 */     long days = seconds / 86400L;
/*  76 */     seconds %= 86400L;
/*  77 */     long hours = seconds / 3600L;
/*  78 */     seconds %= 3600L;
/*  79 */     long minutes = seconds / 60L;
/*  80 */     seconds %= 60L;
/*     */     
/*  82 */     StringBuilder result = new StringBuilder();
/*     */     
/*  84 */     if (days > 0L) {
/*  85 */       result.append(days).append(" ").append(getRussianWordForNumber(days, "день", "дня", "дней")).append(" ");
/*     */     }
/*     */     
/*  88 */     if (hours > 0L) {
/*  89 */       result.append(hours).append(" ").append(getRussianWordForNumber(hours, "час", "часа", "часов")).append(" ");
/*     */     }
/*     */     
/*  92 */     if (minutes > 0L) {
/*  93 */       result.append(minutes).append(" ").append(getRussianWordForNumber(minutes, "минута", "минуты", "минут")).append(" ");
/*     */     }
/*     */     
/*  96 */     if (seconds > 0L) {
/*  97 */       result.append(seconds).append(" ").append(getRussianWordForNumber(seconds, "секунда", "секунды", "секунд"));
/*     */     }
/*     */     
/* 100 */     return result.toString();
/*     */   }
/*     */   
/*     */   private static String getRussianWordForNumber(long number, String form1, String form2, String form5) {
/* 104 */     number = Math.abs(number) % 100L;
/* 105 */     long remainder = number % 10L;
/* 106 */     if (number > 10L && number < 20L) {
/* 107 */       return form5;
/*     */     }
/* 109 */     if (remainder > 1L && remainder < 5L) {
/* 110 */       return form2;
/*     */     }
/* 112 */     if (remainder == 1L) {
/* 113 */       return form1;
/*     */     }
/* 115 */     return form5;
/*     */   }
/*     */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/configuration/Messager.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */