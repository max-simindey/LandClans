/*     */ package ru.landsproject.api.util;
/*     */ import java.lang.reflect.Field;
/*     */ import java.lang.reflect.Method;
/*     */ import java.net.URL;
/*     */ import java.net.URLClassLoader;
/*     */ import java.util.Collection;
/*     */ import javax.annotation.Nonnull;
/*     */ 
/*     */ public abstract class URLClassLoaderAccess {
/*     */   private final URLClassLoader classLoader;
/*     */   
/*     */   public static URLClassLoaderAccess create(URLClassLoader classLoader) {
/*  13 */     if (Reflection.isSupported())
/*  14 */       return new Reflection(classLoader); 
/*  15 */     if (Unsafe.isSupported()) {
/*  16 */       return new Unsafe(classLoader);
/*     */     }
/*  18 */     return Noop.INSTANCE;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   protected URLClassLoaderAccess(URLClassLoader classLoader) {
/*  25 */     this.classLoader = classLoader;
/*     */   }
/*     */   
/*     */   public abstract void addURL(@Nonnull URL paramURL);
/*     */   
/*     */   private static class Reflection extends URLClassLoaderAccess {
/*     */     private static final Method ADD_URL_METHOD;
/*     */     
/*     */     static {
/*     */       Method addUrlMethod;
/*     */       try {
/*  36 */         addUrlMethod = URLClassLoader.class.getDeclaredMethod("addURL", new Class[] { URL.class });
/*  37 */         addUrlMethod.setAccessible(true);
/*  38 */       } catch (Exception e) {
/*  39 */         addUrlMethod = null;
/*     */       } 
/*  41 */       ADD_URL_METHOD = addUrlMethod;
/*     */     }
/*     */     
/*     */     private static boolean isSupported() {
/*  45 */       return (ADD_URL_METHOD != null);
/*     */     }
/*     */     
/*     */     Reflection(URLClassLoader classLoader) {
/*  49 */       super(classLoader);
/*     */     }
/*     */ 
/*     */     
/*     */     public void addURL(@Nonnull URL url) {
/*     */       try {
/*  55 */         ADD_URL_METHOD.invoke(this.classLoader, new Object[] { url });
/*  56 */       } catch (ReflectiveOperationException e) {
/*  57 */         throw new RuntimeException(e);
/*     */       } 
/*     */     } }
/*     */   
/*     */   private static class Unsafe extends URLClassLoaderAccess {
/*     */     private static final sun.misc.Unsafe UNSAFE;
/*     */     
/*     */     static {
/*     */       sun.misc.Unsafe unsafe;
/*     */       try {
/*  67 */         Field unsafeField = sun.misc.Unsafe.class.getDeclaredField("theUnsafe");
/*  68 */         unsafeField.setAccessible(true);
/*  69 */         unsafe = (sun.misc.Unsafe)unsafeField.get(null);
/*  70 */       } catch (Throwable t) {
/*  71 */         unsafe = null;
/*     */       } 
/*  73 */       UNSAFE = unsafe;
/*     */     }
/*     */     private final Collection<URL> unopenedURLs; private final Collection<URL> pathURLs;
/*     */     private static boolean isSupported() {
/*  77 */       return (UNSAFE != null);
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     Unsafe(URLClassLoader classLoader) {
/*  85 */       super(classLoader);
/*     */       
/*     */       Collection<URL> unopenedURLs, pathURLs;
/*     */       
/*     */       try {
/*  90 */         Object ucp = fetchField(URLClassLoader.class, classLoader, "ucp");
/*  91 */         unopenedURLs = (Collection<URL>)fetchField(ucp.getClass(), ucp, "unopenedUrls");
/*  92 */         pathURLs = (Collection<URL>)fetchField(ucp.getClass(), ucp, "path");
/*  93 */       } catch (Throwable e) {
/*  94 */         unopenedURLs = null;
/*  95 */         pathURLs = null;
/*     */       } 
/*  97 */       this.unopenedURLs = unopenedURLs;
/*  98 */       this.pathURLs = pathURLs;
/*     */     }
/*     */     
/*     */     private static Object fetchField(Class<?> clazz, Object object, String name) throws NoSuchFieldException {
/* 102 */       Field field = clazz.getDeclaredField(name);
/* 103 */       long offset = UNSAFE.objectFieldOffset(field);
/* 104 */       return UNSAFE.getObject(object, offset);
/*     */     }
/*     */ 
/*     */     
/*     */     public void addURL(@Nonnull URL url) {
/* 109 */       this.unopenedURLs.add(url);
/* 110 */       this.pathURLs.add(url);
/*     */     }
/*     */   }
/*     */   
/*     */   private static class Noop extends URLClassLoaderAccess {
/* 115 */     private static final Noop INSTANCE = new Noop();
/*     */     
/*     */     private Noop() {
/* 118 */       super(null);
/*     */     }
/*     */ 
/*     */     
/*     */     public void addURL(@Nonnull URL url) {
/* 123 */       throw new UnsupportedOperationException();
/*     */     }
/*     */   }
/*     */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/util/URLClassLoaderAccess.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */