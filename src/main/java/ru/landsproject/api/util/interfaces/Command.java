package ru.landsproject.api.util.interfaces;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.TYPE})
public @interface Command {
  @NotNull
  String name();
  
  @NotNull
  String identifier() default "landsapi";
  
  @Nullable
  String[] aliases() default {"landsapi"};
  
  @Nullable
  String permission() default "";
  
  @Nullable
  String permissionMessage() default "";
}


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/util/interfaces/Command.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */