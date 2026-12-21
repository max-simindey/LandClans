/*    */ package ru.landsproject.api.configuration.abstractconfigure.loader;
/*    */ 
/*    */ import java.io.File;
/*    */ import java.io.IOException;
/*    */ import ru.landsproject.api.configuration.abstractconfigure.ConfigurationNode;
/*    */ import ru.landsproject.api.configuration.abstractconfigure.ConfigurationOptions;
/*    */ 
/*    */ 
/*    */ public interface ConfigurationLoader<NodeType extends ConfigurationNode>
/*    */ {
/*    */   ConfigurationOptions getDefaultOptions();
/*    */   
/*    */   default NodeType load() throws IOException {
/* 14 */     return load(getDefaultOptions());
/*    */   }
/*    */   
/*    */   NodeType load(ConfigurationOptions paramConfigurationOptions) throws IOException;
/*    */   
/*    */   void save(ConfigurationNode paramConfigurationNode, File paramFile) throws IOException;
/*    */   
/*    */   default NodeType createEmptyNode() {
/* 22 */     return createEmptyNode(getDefaultOptions());
/*    */   }
/*    */   
/*    */   NodeType createEmptyNode(ConfigurationOptions paramConfigurationOptions);
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/configuration/abstractconfigure/loader/ConfigurationLoader.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */