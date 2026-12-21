/*    */ package ru.landsproject.api.configuration.json;
/*    */ 
/*    */ import com.fasterxml.jackson.core.JsonGenerator;
/*    */ import com.fasterxml.jackson.core.util.DefaultIndenter;
/*    */ import com.fasterxml.jackson.core.util.DefaultPrettyPrinter;
/*    */ import com.google.common.base.Strings;
/*    */ import java.io.IOException;
/*    */ 
/*    */ public class ConfiguratePrettyPrinter
/*    */   extends DefaultPrettyPrinter
/*    */ {
/*    */   private final FieldValueSeparatorStyle style;
/*    */   
/*    */   public ConfiguratePrettyPrinter(int indent, FieldValueSeparatorStyle style) {
/* 15 */     this._objectIndenter = (indent == 0) ? (Indenter) NopIndenter.instance : (Indenter)DefaultIndenter.SYSTEM_LINEFEED_INSTANCE.withIndent(Strings.repeat(" ", indent));
/* 16 */     this.style = style;
/*    */   }
/*    */ 
/*    */   
/*    */   public void writeObjectFieldValueSeparator(JsonGenerator jg) throws IOException {
/* 21 */     jg.writeRaw(this.style.getValue());
/*    */   }
/*    */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/configuration/json/ConfiguratePrettyPrinter.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */