/*    */ package ru.landsproject.api.configuration.abstractconfigure.transformation;
/*    */ 
/*    */ import java.util.Comparator;
/*    */ 
/*    */ 
/*    */ 
/*    */ class NodePathComparator
/*    */   implements Comparator<Object[]>
/*    */ {
/*    */   public int compare(Object[] a, Object[] b) {
/* 11 */     for (int i = 0; i < Math.min(a.length, b.length); i++) {
/* 12 */       if (a[i] == ConfigurationTransformation.WILDCARD_OBJECT || b[i] == ConfigurationTransformation.WILDCARD_OBJECT) {
/* 13 */         if (a[i] != ConfigurationTransformation.WILDCARD_OBJECT || b[i] != ConfigurationTransformation.WILDCARD_OBJECT) {
/* 14 */           return (a[i] == ConfigurationTransformation.WILDCARD_OBJECT) ? 1 : -1;
/*    */         }
/*    */       }
/* 17 */       else if (a[i] instanceof Comparable) {
/*    */         
/* 19 */         int comp = ((Comparable<Object>)a[i]).compareTo(b[i]);
/* 20 */         switch (comp) {
/*    */           case 0:
/*    */             break;
/*    */           default:
/* 24 */             return comp;
/*    */         } 
/*    */       } else {
/* 27 */         return a[i].equals(b[i]) ? 0 : Integer.valueOf(a[i].hashCode()).compareTo(Integer.valueOf(b[i].hashCode()));
/*    */       } 
/*    */     } 
/* 30 */     if (a.length > b.length)
/* 31 */       return -1; 
/* 32 */     if (b.length > a.length) {
/* 33 */       return 1;
/*    */     }
/* 35 */     return 0;
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/configuration/abstractconfigure/transformation/NodePathComparator.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */