/*    */ package ru.landsproject.api.database.persister;
/*    */ 
/*    */ import com.j256.ormlite.field.FieldType;
/*    */ import com.j256.ormlite.field.SqlType;
/*    */ import com.j256.ormlite.field.types.StringType;
/*    */ import java.sql.SQLException;
/*    */ import java.time.LocalDateTime;
/*    */ import java.time.format.DateTimeFormatter;
/*    */ import org.jetbrains.annotations.NotNull;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ 
/*    */ public final class LocalDateTimePersister
/*    */   extends StringType {
/* 14 */   private static final LocalDateTimePersister SINGLETON = new LocalDateTimePersister();
/* 15 */   private static final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS");
/*    */   
/*    */   private LocalDateTimePersister() {
/* 18 */     super(SqlType.STRING, new Class[] { LocalDateTime.class });
/*    */   }
/*    */   @NotNull
/*    */   public static LocalDateTimePersister getSingleton() {
/* 22 */     if (SINGLETON == null) $$$reportNull$$$0(0);  return SINGLETON;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public String javaToSqlArg(@NotNull FieldType fieldType, @Nullable Object javaObject) {
/* 27 */     if (fieldType == null) $$$reportNull$$$0(1);  if (javaObject instanceof LocalDateTime) {
/* 28 */       LocalDateTime asLocalDateTime = (LocalDateTime)javaObject;
/* 29 */       return DATE_TIME_FORMATTER.format(asLocalDateTime);
/*    */     } 
/*    */     
/* 32 */     return null;
/*    */   }
/*    */   
/*    */   @Nullable
/*    */   public LocalDateTime sqlArgToJava(@NotNull FieldType fieldType, @Nullable Object sqlArg, int columnPos) {
/* 37 */     if (fieldType == null) $$$reportNull$$$0(2);  if (sqlArg instanceof String) {
/* 38 */       String asString = (String)sqlArg;
/* 39 */       return LocalDateTime.from(DATE_TIME_FORMATTER.parse(asString));
/*    */     } 
/*    */     
/* 42 */     return null;
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/database/persister/LocalDateTimePersister.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */