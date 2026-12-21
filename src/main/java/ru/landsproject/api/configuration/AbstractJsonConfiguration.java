/*    */ package ru.landsproject.api.configuration;
/*    */ 
/*    */ import java.io.File;
/*    */ import java.io.IOException;
/*    */ import java.util.logging.Level;
/*    */ import java.util.logging.Logger;
/*    */ import ru.landsproject.api.configuration.abstractconfigure.ConfigurationNode;
/*    */ import ru.landsproject.api.configuration.abstractconfigure.objectmapping.ObjectMapper;
/*    */ import ru.landsproject.api.configuration.abstractconfigure.objectmapping.ObjectMappingException;
/*    */ import ru.landsproject.api.configuration.json.JSONConfigurationLoader;
/*    */ import ru.landsproject.api.util.interfaces.Initable;
/*    */ 
/*    */ 
/*    */ public abstract class AbstractJsonConfiguration
/*    */   implements AutoCloseable, Initable
/*    */ {
/* 17 */   private static final Logger LOG = Logger.getLogger(AbstractJsonConfiguration.class.getName());
/*    */   
/*    */   protected final File configFile;
/*    */   protected ObjectMapper<?> objectMapper;
/*    */   protected ConfigurationNode configNode;
/*    */   
/*    */   public AbstractJsonConfiguration(String path) {
/* 24 */     this.configFile = new File(path);
/*    */   }
/*    */ 
/*    */   
/*    */   public void init() {
/*    */     try {
/* 30 */       this.objectMapper = ObjectMapper.forClass(getClass());
/* 31 */     } catch (ObjectMappingException e) {
/* 32 */       throw new RuntimeException(e);
/*    */     } 
/*    */     
/* 35 */     if (this.configFile.exists()) {
/*    */       try {
/* 37 */         loadConfiguration();
/* 38 */       } catch (Exception ex) {
/* 39 */         LOG.log(Level.SEVERE, "Failed to load configuration, create default...", ex);
/* 40 */         createDefaultConfiguration();
/*    */       } 
/*    */     } else {
/* 43 */       createDefaultConfiguration();
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   protected void createDefaultConfiguration() {
/* 50 */     JSONConfigurationLoader loader = ((JSONConfigurationLoader.Builder)JSONConfigurationLoader.builder().setPath(this.configFile.toPath())).build();
/*    */     
/* 52 */     ConfigurationNode rootNode = loader.createEmptyNode();
/*    */     
/*    */     try {
/* 55 */       ObjectMapper<AbstractJsonConfiguration>.BoundInstance boundInstance = ObjectMapper.forObject(this);
/* 56 */       boundInstance.serialize(rootNode);
/* 57 */     } catch (ObjectMappingException e) {
/* 58 */       throw new RuntimeException(e);
/*    */     } 
/*    */     
/*    */     try {
/* 62 */       loader.save(rootNode, this.configFile);
/* 63 */     } catch (IOException e) {
/* 64 */       e.printStackTrace();
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void loadConfiguration() throws Exception {
/* 71 */     JSONConfigurationLoader loader = ((JSONConfigurationLoader.Builder)JSONConfigurationLoader.builder().setPath(this.configFile.toPath())).build();
/*    */     
/* 73 */     this.configNode = loader.load();
/* 74 */     ObjectMapper<AbstractJsonConfiguration>.BoundInstance boundInstance = ObjectMapper.forObject(this);
/* 75 */     boundInstance.populate(this.configNode);
/*    */   }
/*    */   
/*    */   public void saveConfiguration() throws Exception {
/* 79 */     createDefaultConfiguration();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void close() {
/*    */     try {
/* 91 */       saveConfiguration();
/* 92 */     } catch (Exception ex) {
/* 93 */       LOG.log(Level.SEVERE, "Failed to load configuration, create default...", ex);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/configuration/AbstractJsonConfiguration.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */