/*    */ package ru.landsproject.api.util.dependency;
/*    */ 
/*    */ import com.google.common.base.Supplier;
/*    */ import com.google.common.base.Suppliers;
/*    */ import java.io.File;
/*    */ import java.lang.reflect.InvocationTargetException;
/*    */ import java.net.MalformedURLException;
/*    */ import java.net.URL;
/*    */ import java.net.URLClassLoader;
/*    */ import org.bukkit.plugin.Plugin;
/*    */ import org.jetbrains.annotations.NotNull;
/*    */ import ru.landsproject.api.util.URLClassLoaderAccess;
/*    */ import ru.landsproject.api.util.internal.LoaderUtils;
/*    */ 
/*    */ public final class PluginDependencyLoader
/*    */   implements DependencyLoader
/*    */ {
/*    */   private final URLClassLoader pluginClassLoader;
/*    */   
/*    */   public static DependencyLoader forPlugin(@NotNull Plugin plugin) {
/* 21 */     if (plugin == null) $$$reportNull$$$0(0);  DependencyLoader dependencyLoader = null;
/*    */     try {
/* 23 */       dependencyLoader = new PluginDependencyLoader(plugin);
/* 24 */     } catch (IllegalArgumentException illegalArgumentException) {}
/*    */     
/* 26 */     return dependencyLoader;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   private PluginDependencyLoader(@NotNull Plugin plugin) {
/* 32 */     ClassLoader pluginClassLoader = plugin.getClass().getClassLoader();
/* 33 */     if (pluginClassLoader instanceof URLClassLoader) {
/* 34 */       this.pluginClassLoader = (URLClassLoader)pluginClassLoader;
/*    */     } else {
/* 36 */       throw new IllegalArgumentException("Plugin class loader is not instance of URLClassLoader");
/*    */     } 
/*    */   }
/*    */   
/* 40 */   private static final Supplier<URLClassLoaderAccess> URL_INJECTOR = Suppliers.memoize(() -> URLClassLoaderAccess.create((URLClassLoader)LoaderUtils.getPlugin().getClass().getClassLoader()));
/*    */ 
/*    */   
/*    */   public boolean load(@NotNull File dependencyFile) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException, MalformedURLException {
/* 44 */     if (dependencyFile == null) $$$reportNull$$$0(2);  URL url = dependencyFile.toPath().toUri().toURL();
/* 45 */     ((URLClassLoaderAccess)URL_INJECTOR.get()).addURL(url);
/* 46 */     return true;
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/util/dependency/PluginDependencyLoader.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */