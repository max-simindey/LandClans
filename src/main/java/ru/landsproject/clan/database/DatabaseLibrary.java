/*     */ package ru.landsproject.clan.database;
/*     */ import java.io.IOException;
/*     */ import java.nio.file.Files;
/*     */ import java.nio.file.Path;
/*     */ import java.sql.Connection;
/*     */ import java.sql.SQLException;
/*     */ import java.sql.Statement;
/*     */ import java.util.Properties;
/*     */ 
/*     */ public enum DatabaseLibrary {
/*     */   H2_LEGACY_V1, H2, MYSQL, MARIADB, POSTGRESQL, SQLITE;
/*     */   private final BaseLibrary baseLibrary;
/*     */   private final DatabaseConnector connector;
/*     */   private final DatabaseStringGetter stringGetter;
/*     */   
/*     */   static {
/*  17 */     H2_LEGACY_V1 = new DatabaseLibrary("H2_LEGACY_V1", 0, BaseLibrary.H2_V1, (classLoader, dir, jdbc, user, password) -> fromDriver(classLoader.loadClass("org.h2.Driver"), jdbc, null, null, false), (dir, hostname, database) -> "jdbc:h2:" + dir + "/databaseh2");
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  22 */     H2 = new DatabaseLibrary("H2", 1, BaseLibrary.H2_V2, (classLoader, dir, jdbc, user, password) -> {
/*     */           Connection modernConnection = fromDriver(classLoader.loadClass("org.h2.Driver"), jdbc, null, null, true); Path legacyDatabase = dir.resolve("databaseh2.mv.db"); if (Files.exists(legacyDatabase, new java.nio.file.LinkOption[0])) {
/*     */             Path dumpFile = dir.resolve("databaseh2.dump.sql"); Connection legacyConnection = H2_LEGACY_V1.connect(dir, (String)null, (String)null, user, password);
/*     */             
/*     */             try { Statement statement = legacyConnection.createStatement();
/*     */               
/*     */               try { statement.execute("SCRIPT TO '" + dumpFile + "'");
/*     */                 if (statement != null)
/*     */                   statement.close();  }
/*  31 */               catch (Throwable throwable) { if (statement != null) try { statement.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }   throw throwable; }  if (legacyConnection != null)
/*     */                 legacyConnection.close();  } catch (Throwable throwable) { if (legacyConnection != null)
/*     */                 try { legacyConnection.close(); } catch (Throwable throwable1) { throwable.addSuppressed(throwable1); }   throw throwable; }
/*     */              Statement migrateStatement = modernConnection.createStatement(); try { migrateStatement.execute("RUNSCRIPT FROM '" + dumpFile + "'"); if (migrateStatement != null)
/*     */                 migrateStatement.close();  }
/*  36 */             catch (Throwable throwable) { if (migrateStatement != null) try { migrateStatement.close(); } catch (Throwable throwable1)
/*     */                 { throwable.addSuppressed(throwable1); }
/*     */               
/*     */ 
/*     */               
/*     */               throw throwable; }
/*     */             
/*     */             Files.delete(dumpFile);
/*     */             Files.move(legacyDatabase, dir.resolve("databaseh2-v1-backup.mv.db"), new java.nio.file.CopyOption[0]);
/*     */           } 
/*     */           return modernConnection;
/*     */         }(dir, hostname, database) -> "jdbc:h2:" + dir + "/databaseh2-v2");
/*  48 */     MYSQL = new DatabaseLibrary("MYSQL", 2, BaseLibrary.MYSQL, (classLoader, dir, jdbc, user, password) -> fromDriver(classLoader.loadClass("com.mysql.cj.jdbc.NonRegisteringDriver"), jdbc, user, password, true), (dir, hostname, database) -> "jdbc:mysql://" + hostname + "/" + database);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  55 */     MARIADB = new DatabaseLibrary("MARIADB", 3, BaseLibrary.MARIADB, (classLoader, dir, jdbc, user, password) -> fromDriver(classLoader.loadClass("org.mariadb.jdbc.Driver"), jdbc, user, password, true), (dir, hostname, database) -> "jdbc:mariadb://" + hostname + "/" + database);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  62 */     POSTGRESQL = new DatabaseLibrary("POSTGRESQL", 4, BaseLibrary.POSTGRESQL, (classLoader, dir, jdbc, user, password) -> fromDriver(classLoader.loadClass("org.postgresql.Driver"), jdbc, user, password, true), (dir, hostname, database) -> "jdbc:postgresql://" + hostname + "/" + database);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  67 */     SQLITE = new DatabaseLibrary("SQLITE", 5, BaseLibrary.SQLITE, (classLoader, dir, jdbc, user, password) -> fromDriver(classLoader.loadClass("org.sqlite.JDBC"), jdbc, user, password, true), (dir, hostname, database) -> "jdbc:sqlite:" + dir + "/databaseh2.db");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   DatabaseLibrary(BaseLibrary baseLibrary, DatabaseConnector connector, DatabaseStringGetter stringGetter) {
/*  78 */     this.baseLibrary = baseLibrary;
/*  79 */     this.connector = connector;
/*  80 */     this.stringGetter = stringGetter;
/*     */   }
/*     */ 
/*     */   
/*     */   public Connection connect(ClassLoader classLoader, Path dir, String hostname, String database, String user, String password) throws ReflectiveOperationException, SQLException, IOException {
/*  85 */     return connect(classLoader, dir, this.stringGetter.getJdbcString(dir, hostname, database), user, password);
/*     */   }
/*     */ 
/*     */   
/*     */   public Connection connect(Path dir, String hostname, String database, String user, String password) throws ReflectiveOperationException, SQLException, IOException {
/*  90 */     return connect(dir, this.stringGetter.getJdbcString(dir, hostname, database), user, password);
/*     */   }
/*     */ 
/*     */   
/*     */   public Connection connect(ClassLoader classLoader, Path dir, String jdbc, String user, String password) throws ReflectiveOperationException, SQLException, IOException {
/*  95 */     return this.connector.connect(classLoader, dir, jdbc, user, password);
/*     */   }
/*     */   
/*     */   public Connection connect(Path dir, String jdbc, String user, String password) throws IOException, ReflectiveOperationException, SQLException {
/*  99 */     return this.connector.connect(new IsolatedClassLoader(new URL[] { this.baseLibrary.getClassLoaderURL() }, ), dir, jdbc, user, password);
/*     */   }
/*     */ 
/*     */   
/*     */   public BaseContainer connectToORM(Path dir, String hostname, String database, String user, String password) throws ReflectiveOperationException, IOException, SQLException, URISyntaxException {
/* 104 */     String jdbc = this.stringGetter.getJdbcString(dir, hostname, database);
/* 105 */     URL baseLibraryURL = this.baseLibrary.getClassLoaderURL();
/* 106 */     ClassLoader currentClassLoader = DatabaseLibrary.class.getClassLoader();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 116 */     Connection connection = connect(currentClassLoader, dir, jdbc, user, password);
/* 117 */     BaseContainer baseContainer = new BaseContainer(connection, (ConnectionSource)new JdbcSingleConnectionSource(jdbc, connection));
/* 118 */     return baseContainer;
/*     */   }
/*     */   
/*     */   private static Connection fromDriver(Class<?> connectionClass, String jdbc, String user, String password, boolean register) throws ReflectiveOperationException, SQLException {
/* 122 */     Constructor<?> legacyConstructor = connectionClass.getConstructor(new Class[0]);
/*     */     
/* 124 */     Properties info = new Properties();
/* 125 */     if (user != null) {
/* 126 */       info.put("user", user);
/*     */     }
/*     */     
/* 129 */     if (password != null) {
/* 130 */       info.put("password", password);
/*     */     }
/*     */     
/* 133 */     Object driver = legacyConstructor.newInstance(new Object[0]);
/*     */     
/* 135 */     DriverManager.deregisterDriver((Driver)driver);
/* 136 */     if (register) {
/* 137 */       DriverManager.registerDriver((Driver)driver);
/*     */     }
/*     */     
/* 140 */     Method connect = connectionClass.getDeclaredMethod("connect", new Class[] { String.class, Properties.class });
/* 141 */     connect.setAccessible(true);
/* 142 */     return (Connection)connect.invoke(driver, new Object[] { jdbc, info });
/*     */   }
/*     */   
/*     */   public static interface DatabaseStringGetter {
/*     */     String getJdbcString(Path param1Path, String param1String1, String param1String2);
/*     */   }
/*     */   
/*     */   public static interface DatabaseConnector {
/*     */     Connection connect(ClassLoader param1ClassLoader, Path param1Path, String param1String1, String param1String2, String param1String3) throws ReflectiveOperationException, SQLException, IOException;
/*     */   }
/*     */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/clan/database/DatabaseLibrary.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */