/*    */ package ru.landsproject.api.configuration.abstractconfigure;
/*    */ 
/*    */ import com.google.common.base.Objects;
/*    */ import com.google.common.base.Preconditions;
/*    */ import java.util.Collections;
/*    */ 
/*    */ class ScalarConfigValue
/*    */   extends ConfigValue {
/*    */   private volatile Object value;
/*    */   
/*    */   ScalarConfigValue(SimpleConfigurationNode holder) {
/* 12 */     super(holder);
/*    */   }
/*    */ 
/*    */   
/*    */   public Object getValue() {
/* 17 */     return this.value;
/*    */   }
/*    */ 
/*    */   
/*    */   public void setValue(Object value) {
/* 22 */     Preconditions.checkNotNull(value);
/*    */     
/* 24 */     if (!this.holder.getOptions().acceptsType(value.getClass())) {
/* 25 */       throw new IllegalArgumentException("Configuration does not accept objects of type " + value
/* 26 */           .getClass());
/*    */     }
/*    */     
/* 29 */     this.value = value;
/*    */   }
/*    */ 
/*    */   
/*    */   SimpleConfigurationNode putChild(Object key, SimpleConfigurationNode value) {
/* 34 */     return null;
/*    */   }
/*    */ 
/*    */   
/*    */   SimpleConfigurationNode putChildIfAbsent(Object key, SimpleConfigurationNode value) {
/* 39 */     return null;
/*    */   }
/*    */ 
/*    */   
/*    */   public SimpleConfigurationNode getChild(Object key) {
/* 44 */     return null;
/*    */   }
/*    */ 
/*    */   
/*    */   public Iterable<SimpleConfigurationNode> iterateChildren() {
/* 49 */     return Collections.emptySet();
/*    */   }
/*    */ 
/*    */   
/*    */   public void clear() {
/* 54 */     this.value = null;
/*    */   }
/*    */ 
/*    */   
/*    */   public boolean equals(Object o) {
/* 59 */     if (this == o) {
/* 60 */       return true;
/*    */     }
/* 62 */     if (o == null || getClass() != o.getClass()) {
/* 63 */       return false;
/*    */     }
/* 65 */     ScalarConfigValue that = (ScalarConfigValue)o;
/* 66 */     return Objects.equal(this.value, that.value);
/*    */   }
/*    */ 
/*    */   
/*    */   public int hashCode() {
/* 71 */     return Objects.hashCode(new Object[] { this.value });
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/configuration/abstractconfigure/ScalarConfigValue.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */