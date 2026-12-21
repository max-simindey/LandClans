package ru.landsproject.api.configuration.abstractconfigure.objectmapping;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.FIELD})
@Documented
public @interface Setting {
  String value() default "";
  
  String comment() default "";
}


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/configuration/abstractconfigure/objectmapping/Setting.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */