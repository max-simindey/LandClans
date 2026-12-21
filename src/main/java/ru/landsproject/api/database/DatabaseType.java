/*    */ package ru.landsproject.api.database;
/*    */ 
/*    */ import org.jetbrains.annotations.NotNull;
/*    */ import org.jetbrains.annotations.Nullable;
/*    */ import ru.landsproject.api.database.credentials.DatabaseCredentials;
/*    */ import ru.landsproject.api.database.credentials.local.H2DatabaseCredentials;
/*    */ import ru.landsproject.api.database.credentials.local.SQLiteDatabaseCredentials;
/*    */ import ru.landsproject.api.database.credentials.remote.MySQLDatabaseCredentials;
/*    */ import ru.landsproject.api.database.credentials.remote.PostgreSQLDatabaseCredentials;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public enum DatabaseType
/*    */ {
/* 17 */   MYSQL("mysql", "MySQL", (Class)MySQLDatabaseCredentials.class),
/* 18 */   SQLITE("sqlite", "SQLite", (Class)SQLiteDatabaseCredentials.class),
/* 19 */   H2("h2", "H2", (Class)H2DatabaseCredentials.class),
/* 20 */   POSTGRESQL("postgresql", "PostgreSQL", (Class)PostgreSQLDatabaseCredentials.class),
/* 21 */   UNKNOWN("unknown", "Unknown", null);
/*    */   
/*    */   private final String key;
/*    */   private final String name;
/*    */   private final Class<? extends DatabaseCredentials> providingClass;
/*    */   
/*    */   DatabaseType(String key, String name, Class<? extends DatabaseCredentials> providingClass) {
/* 28 */     this.key = key;
/* 29 */     this.name = name;
/* 30 */     this.providingClass = providingClass;
/*    */   }
/*    */   @NotNull
/*    */   public static DatabaseType getByKey(@Nullable String key) {
/* 34 */     if (key != null && !key.isEmpty())
/* 35 */       for (DatabaseType databaseType : values()) {
/* 36 */         if (databaseType.getKey().equalsIgnoreCase(key)) {
/* 37 */           if (databaseType == null) $$$reportNull$$$0(0);  return databaseType;
/*    */         } 
/* 39 */       }   if (UNKNOWN == null) $$$reportNull$$$0(1);  return UNKNOWN;
/*    */   }
/*    */   
/*    */   public boolean isUnknown() {
/* 43 */     return (this == UNKNOWN);
/*    */   }
/*    */   
/*    */   public String getName() {
/* 47 */     return this.name;
/*    */   }
/*    */   
/*    */   public String getKey() {
/* 51 */     return this.key;
/*    */   }
/*    */   
/*    */   public Class<? extends DatabaseCredentials> getProvidingClass() {
/* 55 */     return this.providingClass;
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/database/DatabaseType.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */