/*    */ package ru.landsproject.clan.database;
/*    */ 
/*    */ import java.net.URL;
/*    */ import java.net.URLClassLoader;
/*    */ 
/*    */ public class IsolatedClassLoader
/*    */   extends URLClassLoader
/*    */ {
/*    */   public IsolatedClassLoader(URL[] urls) {
/* 10 */     super(urls, ClassLoader.getSystemClassLoader().getParent());
/*    */   }
/*    */   
/*    */   static {
/* 14 */     ClassLoader.registerAsParallelCapable();
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/clan/database/IsolatedClassLoader.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */