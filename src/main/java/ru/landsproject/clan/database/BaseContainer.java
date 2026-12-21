/*    */ package ru.landsproject.clan.database;
/*    */ 
/*    */ import com.j256.ormlite.support.ConnectionSource;
/*    */ import java.sql.Connection;
/*    */ 
/*    */ public class BaseContainer
/*    */ {
/*    */   private Connection connection;
/*    */   private ConnectionSource connectionSource;
/*    */   
/*    */   public BaseContainer(Connection connection, ConnectionSource connectionSource) {
/* 12 */     this.connection = connection;
/* 13 */     this.connectionSource = connectionSource;
/*    */   }
/*    */   
/*    */   public Connection getConnection() {
/* 17 */     return this.connection;
/*    */   }
/*    */   
/*    */   public void setConnection(Connection connection) {
/* 21 */     this.connection = connection;
/*    */   }
/*    */   
/*    */   public ConnectionSource getConnectionSource() {
/* 25 */     return this.connectionSource;
/*    */   }
/*    */   
/*    */   public void setConnectionSource(ConnectionSource connectionSource) {
/* 29 */     this.connectionSource = connectionSource;
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/clan/database/BaseContainer.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */