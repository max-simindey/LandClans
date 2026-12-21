/*    */ package ru.landsproject.api.util;
/*    */ 
/*    */ import java.util.function.Function;
/*    */ import org.jetbrains.annotations.NotNull;
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class ForwardingFunction<T>
/*    */   implements Function<T, T>
/*    */ {
/*    */   @NotNull
/*    */   public static <T> ForwardingFunction<T> create() {
/* 13 */     return new ForwardingFunction<>();
/*    */   }
/*    */ 
/*    */   
/*    */   public T apply(T object) {
/* 18 */     return object;
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/util/ForwardingFunction.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */