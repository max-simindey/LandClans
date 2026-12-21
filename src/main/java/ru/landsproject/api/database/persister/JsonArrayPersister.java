/*    */ package ru.landsproject.api.database.persister;
/*    */ 
/*    */ import com.google.gson.Gson;
/*    */ import com.google.gson.GsonBuilder;
/*    */ import com.google.gson.JsonParseException;
/*    */ import com.google.gson.JsonSyntaxException;
/*    */ import com.google.gson.internal.;
/*    */ import com.j256.ormlite.field.FieldType;
/*    */ import com.j256.ormlite.field.SqlType;
/*    */ import com.j256.ormlite.field.types.LongStringType;
/*    */ import java.lang.reflect.Type;
/*    */ import java.sql.SQLException;
/*    */ import java.util.List;
/*    */ import org.jetbrains.annotations.NotNull;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public final class JsonArrayPersister
/*    */   extends LongStringType {
/* 19 */   private static final JsonArrayPersister SINGLETON = new JsonArrayPersister();
/*    */   
/*    */   private final Gson gson;
/*    */   private final Type genericType;
/*    */   
/*    */   private JsonArrayPersister() {
/* 25 */     super(SqlType.LONG_STRING, new Class[] { List.class });
/*    */     
/* 27 */     this
/*    */       
/* 29 */       .gson = (new GsonBuilder()).disableHtmlEscaping().create();
/*    */     
/* 31 */     this.genericType = .Gson.Types.newParameterizedTypeWithOwner(null, List.class, new Type[] { String.class });
/*    */   }
/*    */   @NotNull
/*    */   public static JsonArrayPersister getSingleton() {
/* 35 */     if (SINGLETON == null) $$$reportNull$$$0(0);  return SINGLETON;
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public String javaToSqlArg(@NotNull FieldType fieldType, @Nullable Object javaObject) {
/* 41 */     if (fieldType == null) $$$reportNull$$$0(1);  try { if (javaObject instanceof List) {
/* 42 */         List<?> asList = (List)javaObject;
/* 43 */         return this.gson.toJson(asList);
/*    */       }  }
/* 45 */     catch (JsonSyntaxException jsonSyntaxException) {}
/*    */ 
/*    */     
/* 48 */     return null;
/*    */   }
/*    */ 
/*    */   
/*    */   @Nullable
/*    */   public List<String> sqlArgToJava(@NotNull FieldType fieldType, @Nullable Object sqlArg, int columnPos) {
/* 54 */     if (fieldType == null) $$$reportNull$$$0(2);  try { if (sqlArg instanceof String) {
/* 55 */         String asString = (String)sqlArg;
/* 56 */         return (List<String>)this.gson.fromJson(asString, this.genericType);
/*    */       }  }
/* 58 */     catch (JsonParseException jsonParseException) {}
/*    */ 
/*    */     
/* 61 */     return null;
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/database/persister/JsonArrayPersister.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */