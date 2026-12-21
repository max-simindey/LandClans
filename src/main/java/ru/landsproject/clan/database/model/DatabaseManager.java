/*    */ package ru.landsproject.clan.database.model;
/*    */ import com.j256.ormlite.dao.Dao;
/*    */ import com.j256.ormlite.dao.GenericRawResults;
/*    */ import com.j256.ormlite.db.DatabaseType;
/*    */ import com.j256.ormlite.field.FieldType;
/*    */ import com.j256.ormlite.table.TableInfo;
/*    */ import java.sql.SQLException;
/*    */ import java.util.List;
/*    */ import java.util.Set;
/*    */ import ru.landsproject.clan.database.DatabaseLibrary;
/*    */ 
/*    */ public class DatabaseManager {
/*    */   public static void migrateDb(Dao<?, ?> dao, DatabaseLibrary databaseLibrary, String database) {
/*    */     String findSql;
/* 15 */     TableInfo<?, ?> tableInfo = dao.getTableInfo();
/*    */     
/* 17 */     Set<FieldType> tables = new HashSet<>();
/* 18 */     Collections.addAll(tables, tableInfo.getFieldTypes());
/*    */ 
/*    */     
/* 21 */     String tableName = tableInfo.getTableName();
/* 22 */     switch (databaseLibrary) {
/*    */       case SQLITE:
/* 24 */         findSql = "SELECT name FROM PRAGMA_TABLE_INFO('" + tableName + "')";
/*    */         break;
/*    */       
/*    */       case H2:
/* 28 */         findSql = "SELECT COLUMN_NAME FROM INFORMATION_SCHEMA.COLUMNS WHERE TABLE_NAME = '" + tableName + "';";
/*    */         break;
/*    */       
/*    */       case H2_LEGACY_V1:
/* 32 */         findSql = "SELECT COLUMN_NAME FROM INFORMATION_SCHEMA.COLUMNS WHERE TABLE_NAME = '" + tableName + "';";
/*    */         break;
/*    */       
/*    */       case POSTGRESQL:
/* 36 */         findSql = "SELECT COLUMN_NAME FROM INFORMATION_SCHEMA.COLUMNS WHERE TABLE_CATALOG = '" + database + "' AND TABLE_NAME = '" + tableName + "';";
/*    */         break;
/*    */       
/*    */       case MARIADB:
/*    */       case MYSQL:
/* 41 */         findSql = "SELECT COLUMN_NAME FROM INFORMATION_SCHEMA.COLUMNS WHERE TABLE_SCHEMA = '" + database + "' AND TABLE_NAME = '" + tableName + "';";
/*    */         break;
/*    */       
/*    */       default:
/* 45 */         System.out.println("WRONG DATABASE TYPE.");
/*    */         return;
/*    */     } 
/*    */ 
/*    */     
/* 50 */     try { GenericRawResults<String[]> queryResult = dao.queryRaw(findSql, new String[0]); 
/* 51 */       try { queryResult.forEach(result -> tables.removeIf(()));
/*    */         
/* 53 */         tables.forEach(table -> {
/*    */               try {
/*    */                 StringBuilder builder = new StringBuilder("ALTER TABLE ");
/*    */                 
/*    */                 if (databaseLibrary == DatabaseLibrary.POSTGRESQL) {
/*    */                   builder.append('"');
/*    */                 }
/*    */                 builder.append(tableName);
/*    */                 if (databaseLibrary == DatabaseLibrary.POSTGRESQL) {
/*    */                   builder.append('"');
/*    */                 }
/*    */                 builder.append(" ADD ");
/*    */                 String columnDefinition = table.getColumnDefinition();
/*    */                 DatabaseType databaseType = dao.getConnectionSource().getDatabaseType();
/*    */                 if (columnDefinition == null) {
/*    */                   List<String> dummy = new ArrayList<>();
/*    */                   databaseType.appendColumnArg(table.getTableName(), builder, table, dummy, dummy, dummy, dummy);
/*    */                 } else {
/*    */                   databaseType.appendEscapedEntityName(builder, table.getColumnName());
/*    */                   builder.append(" ").append(columnDefinition).append(" ");
/*    */                 } 
/*    */                 dao.executeRawNoArgs(builder.toString());
/* 75 */               } catch (SQLException sQLException) {}
/*    */             });
/*    */         
/* 78 */         if (queryResult != null) queryResult.close();  } catch (Throwable throwable) { if (queryResult != null) try { queryResult.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }   throw throwable; }  } catch (Exception exception) {}
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/clan/database/model/DatabaseManager.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */