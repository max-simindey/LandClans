/*    */ package ru.landsproject.api.configuration.abstractconfigure.transformation;
/*    */ 
/*    */ import java.util.Arrays;
/*    */ import ru.landsproject.api.configuration.abstractconfigure.ConfigurationNode;
/*    */ 
/*    */ public class ChainedConfigurationTransformation
/*    */   extends ConfigurationTransformation {
/*    */   private final ConfigurationTransformation[] transformations;
/*    */   
/*    */   public ChainedConfigurationTransformation(ConfigurationTransformation[] transformations) {
/* 11 */     this.transformations = Arrays.<ConfigurationTransformation>copyOf(transformations, transformations.length);
/*    */   }
/*    */ 
/*    */   
/*    */   public void apply(ConfigurationNode node) {
/* 16 */     for (ConfigurationTransformation transformation : this.transformations)
/* 17 */       transformation.apply(node); 
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/configuration/abstractconfigure/transformation/ChainedConfigurationTransformation.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */