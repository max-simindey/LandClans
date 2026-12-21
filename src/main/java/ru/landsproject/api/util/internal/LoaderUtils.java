/*    */ package ru.landsproject.api.util.internal;
/*    */ 
/*    */ import javax.annotation.Nonnull;
/*    */ import org.bukkit.plugin.java.JavaPlugin;
/*    */ 
/*    */ public final class LoaderUtils {
/*  7 */   private static JavaPlugin plugin = null;
/*    */   @Nonnull
/*    */   public static synchronized JavaPlugin getPlugin() {
/* 10 */     if (plugin == null) {
/* 11 */       plugin = JavaPlugin.getProvidingPlugin(LoaderUtils.class);
/*    */     }
/* 13 */     return plugin;
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/util/internal/LoaderUtils.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */