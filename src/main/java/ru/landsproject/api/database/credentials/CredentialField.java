package ru.landsproject.api.database.credentials;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface CredentialField {
  String value() default "";
  
  boolean optional() default false;
}


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/database/credentials/CredentialField.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */