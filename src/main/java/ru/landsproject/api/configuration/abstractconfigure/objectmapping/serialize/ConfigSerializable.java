package ru.landsproject.api.configuration.abstractconfigure.objectmapping.serialize;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.TYPE})
@Documented
public @interface ConfigSerializable {}


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/configuration/abstractconfigure/objectmapping/serialize/ConfigSerializable.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */