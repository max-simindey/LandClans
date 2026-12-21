/*   */ package ru.landsproject.api.configuration.abstractconfigure.objectmapping;
/*   */ 
/*   */ import com.google.common.reflect.TypeToken;
/*   */ 
/*   */ public class InvalidTypeException
/*   */   extends ObjectMappingException {
/*   */   public InvalidTypeException(TypeToken<?> received) {
/* 8 */     super("Invalid type presented to serializer: " + received);
/*   */   }
/*   */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/configuration/abstractconfigure/objectmapping/InvalidTypeException.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */