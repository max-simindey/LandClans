/*    */ package ru.landsproject.api.database.credentials;
/*    */ 
/*    */ import java.lang.reflect.Constructor;
/*    */ import java.lang.reflect.Field;
/*    */ import java.lang.reflect.InvocationTargetException;
/*    */ import java.util.Map;
/*    */ import org.bukkit.plugin.Plugin;
/*    */ import org.jetbrains.annotations.NotNull;
/*    */ import ru.landsproject.api.configuration.ConfigurationSection;
/*    */ import ru.landsproject.api.database.DatabaseType;
/*    */ import ru.landsproject.api.exception.CredentialsParseException;
/*    */ import ru.landsproject.api.util.Reflection;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public final class DatabaseCredentialsParser
/*    */ {
/*    */   public static <T extends DatabaseCredentials> T parse(@NotNull Plugin plugin, @NotNull ConfigurationSection config, @NotNull DatabaseType databaseType) throws CredentialsParseException {
/*    */     DatabaseCredentials databaseCredentials;
/* 23 */     if (plugin == null) $$$reportNull$$$0(0);  if (config == null) $$$reportNull$$$0(1);  if (databaseType == null) $$$reportNull$$$0(2);  Class<T> providingClass = databaseType.getProvidingClass();
/*    */ 
/*    */ 
/*    */     
/*    */     try {
/* 28 */       Constructor<T> constructor = providingClass.getConstructor(new Class[] { Plugin.class });
/* 29 */       databaseCredentials = (DatabaseCredentials)constructor.newInstance(new Object[] { plugin });
/* 30 */     } catch (NoSuchMethodException ignored) {
/*    */       try {
/* 32 */         Constructor<T> constructor = providingClass.getConstructor(new Class[0]);
/* 33 */         databaseCredentials = (DatabaseCredentials)constructor.newInstance(new Object[0]);
/* 34 */       } catch (NoSuchMethodException ex) {
/* 35 */         throw new CredentialsParseException("A valid constructor was not found in " + providingClass.getName() + "!", databaseType);
/* 36 */       } catch (InvocationTargetException|InstantiationException|IllegalAccessException ex) {
/* 37 */         throw new CredentialsParseException("Cannot invoke constructor in " + providingClass.getName() + "!", ex, databaseType);
/*    */       } 
/* 39 */     } catch (InvocationTargetException|IllegalAccessException|InstantiationException ex) {
/* 40 */       throw new CredentialsParseException("Cannot invoke constructor in " + providingClass.getName() + "!", ex, databaseType);
/*    */     } 
/*    */ 
/*    */     
/* 44 */     Map<Field, CredentialField> fields = Reflection.findAnnotatedDeclaredFields(providingClass, CredentialField.class);
/* 45 */     if (!fields.isEmpty()) {
/* 46 */       for (Field field : fields.keySet()) {
/* 47 */         CredentialField annotation = fields.get(field);
/*    */         
/* 49 */         String fieldName = field.getName();
/* 50 */         String configField = annotation.value();
/* 51 */         if (configField == null) {
/*    */           continue;
/*    */         }
/* 54 */         Object configValue = config.getObject(configField);
/* 55 */         if (configValue == null) {
/* 56 */           if (annotation.optional()) {
/*    */             continue;
/*    */           }
/* 59 */           throw new CredentialsParseException("A required credentials field '" + fieldName + "' isn't specified in your config!", databaseType);
/*    */         } 
/*    */ 
/*    */         
/*    */         try {
/* 64 */           field.setAccessible(true);
/* 65 */         } catch (SecurityException ex) {
/* 66 */           throw new CredentialsParseException("Couldn't make field '" + fieldName + "' accessible!", databaseType);
/*    */         } 
/*    */         
/*    */         try {
/* 70 */           field.set(databaseCredentials, configValue);
/* 71 */         } catch (IllegalAccessException ex) {
/* 72 */           throw new CredentialsParseException("Couldn't modify value of field '" + fieldName + "'!", databaseType);
/*    */         } 
/*    */       } 
/*    */     }
/*    */     
/* 77 */     return (T)databaseCredentials;
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/database/credentials/DatabaseCredentialsParser.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */