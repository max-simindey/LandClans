/*     */ package ru.landsproject.api.configuration.abstractconfigure;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Types
/*     */ {
/*     */   public static String asString(Object value) {
/*   9 */     return (value == null) ? null : value.toString();
/*     */   }
/*     */   
/*     */   public static String strictAsString(Object value) {
/*  13 */     return (value instanceof String) ? (String)value : null;
/*     */   }
/*     */ 
/*     */   
/*     */   public static Float asFloat(Object value) {
/*  18 */     if (value == null) {
/*  19 */       return null;
/*     */     }
/*     */     
/*  22 */     if (value instanceof Float)
/*  23 */       return (Float)value; 
/*  24 */     if (value instanceof Integer) {
/*  25 */       return Float.valueOf(((Number)value).floatValue());
/*     */     }
/*     */     
/*     */     try {
/*  29 */       return Float.valueOf(Float.parseFloat(value.toString()));
/*  30 */     } catch (IllegalArgumentException ex) {
/*  31 */       return null;
/*     */     } 
/*     */   }
/*     */   
/*     */   public static Float strictAsFloat(Object value) {
/*  36 */     if (value == null) {
/*  37 */       return null;
/*     */     }
/*     */     
/*  40 */     if (value instanceof Float || value instanceof Integer)
/*     */     {
/*  42 */       return Float.valueOf(((Number)value).floatValue());
/*     */     }
/*  44 */     return null;
/*     */   }
/*     */   
/*     */   public static Double asDouble(Object value) {
/*  48 */     if (value == null) {
/*  49 */       return null;
/*     */     }
/*     */     
/*  52 */     if (value instanceof Double)
/*  53 */       return (Double)value; 
/*  54 */     if (value instanceof Integer || value instanceof Long || value instanceof Float)
/*     */     {
/*     */       
/*  57 */       return Double.valueOf(((Number)value).doubleValue());
/*     */     }
/*     */     
/*     */     try {
/*  61 */       return Double.valueOf(Double.parseDouble(value.toString()));
/*  62 */     } catch (IllegalArgumentException ex) {
/*  63 */       return null;
/*     */     } 
/*     */   }
/*     */   
/*     */   public static Double strictAsDouble(Object value) {
/*  68 */     if (value == null) {
/*  69 */       return null;
/*     */     }
/*     */     
/*  72 */     if (value instanceof Double || value instanceof Float || value instanceof Integer || value instanceof Long)
/*     */     {
/*     */ 
/*     */       
/*  76 */       return Double.valueOf(((Number)value).doubleValue());
/*     */     }
/*  78 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public static Integer asInt(Object value) {
/*  83 */     if (value == null) {
/*  84 */       return null;
/*     */     }
/*     */     
/*  87 */     if (value instanceof Integer) {
/*  88 */       return (Integer)value;
/*     */     }
/*  90 */     if (value instanceof Float || value instanceof Double) {
/*     */       
/*  92 */       double val = ((Number)value).doubleValue();
/*  93 */       if (val == Math.floor(val)) {
/*  94 */         return Integer.valueOf((int)val);
/*     */       }
/*     */     } 
/*     */     
/*     */     try {
/*  99 */       return Integer.valueOf(Integer.parseInt(value.toString()));
/* 100 */     } catch (IllegalArgumentException ex) {
/* 101 */       return null;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static Integer strictAsInt(Object value) {
/* 107 */     if (value == null) {
/* 108 */       return null;
/*     */     }
/*     */     
/* 111 */     return (value instanceof Integer) ? (Integer)value : null;
/*     */   }
/*     */   
/*     */   public static Long asLong(Object value) {
/* 115 */     if (value == null) {
/* 116 */       return null;
/*     */     }
/*     */     
/* 119 */     if (value instanceof Long)
/* 120 */       return (Long)value; 
/* 121 */     if (value instanceof Integer) {
/* 122 */       return Long.valueOf(((Number)value).longValue());
/*     */     }
/*     */     
/* 125 */     if (value instanceof Float || value instanceof Double) {
/*     */       
/* 127 */       double val = ((Number)value).doubleValue();
/* 128 */       if (val == Math.floor(val)) {
/* 129 */         return Long.valueOf((long)val);
/*     */       }
/*     */     } 
/*     */     
/*     */     try {
/* 134 */       return Long.valueOf(Long.parseLong(value.toString()));
/* 135 */     } catch (IllegalArgumentException ex) {
/* 136 */       return null;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public static Long strictAsLong(Object value) {
/* 142 */     if (value == null) {
/* 143 */       return null;
/*     */     }
/*     */     
/* 146 */     if (value instanceof Long)
/* 147 */       return (Long)value; 
/* 148 */     if (value instanceof Integer) {
/* 149 */       return Long.valueOf(((Number)value).longValue());
/*     */     }
/* 151 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static Boolean asBoolean(Object value) {
/* 167 */     if (value == null) {
/* 168 */       return null;
/*     */     }
/*     */     
/* 171 */     if (value instanceof Boolean) {
/* 172 */       return (Boolean)value;
/*     */     }
/* 174 */     if (value instanceof Number) {
/* 175 */       return Boolean.valueOf(!value.equals(Integer.valueOf(0)));
/*     */     }
/* 177 */     String potential = value.toString();
/* 178 */     if (potential.equals("true") || potential
/* 179 */       .equals("t") || potential
/* 180 */       .equals("yes") || potential
/* 181 */       .equals("y") || potential
/* 182 */       .equals("1"))
/* 183 */       return Boolean.valueOf(true); 
/* 184 */     if (potential.equals("false") || potential
/* 185 */       .equals("f") || potential
/* 186 */       .equals("no") || potential
/* 187 */       .equals("n") || potential
/* 188 */       .equals("0")) {
/* 189 */       return Boolean.valueOf(false);
/*     */     }
/* 191 */     return null;
/*     */   }
/*     */   
/*     */   public static Boolean strictAsBoolean(Object value) {
/* 195 */     if (value == null) {
/* 196 */       return null;
/*     */     }
/*     */     
/* 199 */     return (value instanceof Boolean) ? (Boolean)value : null;
/*     */   }
/*     */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/configuration/abstractconfigure/Types.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */