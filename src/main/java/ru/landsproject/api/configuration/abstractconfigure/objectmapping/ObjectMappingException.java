/*    */ package ru.landsproject.api.configuration.abstractconfigure.objectmapping;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ObjectMappingException
/*    */   extends Exception
/*    */ {
/*    */   public ObjectMappingException() {}
/*    */   
/*    */   public ObjectMappingException(String message) {
/* 11 */     super(message);
/*    */   }
/*    */   
/*    */   public ObjectMappingException(String message, Throwable cause) {
/* 15 */     super(message, cause);
/*    */   }
/*    */   
/*    */   public ObjectMappingException(Throwable cause) {
/* 19 */     super(cause);
/*    */   }
/*    */   
/*    */   protected ObjectMappingException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
/* 23 */     super(message, cause, enableSuppression, writableStackTrace);
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/configuration/abstractconfigure/objectmapping/ObjectMappingException.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */