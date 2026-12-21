/*     */ package ru.landsproject.api.util;
/*     */ import java.lang.annotation.Annotation;
/*     */ import java.lang.reflect.Field;
/*     */ import java.lang.reflect.Method;
/*     */ import java.util.Collection;
/*     */ import java.util.Collections;
/*     */ import java.util.LinkedHashSet;
/*     */ import java.util.Map;
/*     */ import java.util.Optional;
/*     */ import java.util.Set;
/*     */ import java.util.function.BiFunction;
/*     */ import java.util.function.Consumer;
/*     */ import java.util.regex.Matcher;
/*     */ import java.util.regex.Pattern;
/*     */ import org.jetbrains.annotations.NotNull;
/*     */ import org.jetbrains.annotations.Nullable;
/*     */ 
/*     */ public final class Reflection {
/*  19 */   private static String OBC_PREFIX = Bukkit.getServer().getClass().getPackage().getName();
/*     */   
/*  21 */   private static String NMS_PREFIX = OBC_PREFIX.replace("org.bukkit.craftbukkit", "net.minecraft.server");
/*     */   
/*  23 */   private static String VERSION = OBC_PREFIX.replace("org.bukkit.craftbukkit", "").replace(".", "");
/*     */   
/*  25 */   private static Pattern MATCH_VARIABLE = Pattern.compile("\\{([^\\}]+)\\}");
/*     */   
/*     */   @Nullable
/*     */   public static Method getMethod(@NotNull Class<?> type, @NotNull String methodName, @Nullable Class<?>... parameters) {
/*  29 */     if (type == null) $$$reportNull$$$0(0);  if (methodName == null) $$$reportNull$$$0(1);  try { return type.getMethod(methodName, parameters); }
/*  30 */     catch (Exception ignored)
/*  31 */     { return null; }
/*     */   
/*     */   }
/*     */   
/*     */   @Nullable
/*     */   public static Method getDeclaredMethod(@NotNull Class<?> type, @NotNull String methodName, @Nullable Class<?>... parameters) {
/*  37 */     if (type == null) $$$reportNull$$$0(2);  if (methodName == null) $$$reportNull$$$0(3);  try { Method method = type.getDeclaredMethod(methodName, parameters);
/*  38 */       method.setAccessible(true);
/*  39 */       return method; }
/*  40 */     catch (Exception ignored)
/*  41 */     { return null; }
/*     */   
/*     */   }
/*     */   
/*     */   @NotNull
/*     */   public static <T> Optional<T> invokeMethod(@Nullable Method method, @Nullable Object instance, @Nullable Object... parameters) {
/*     */     try {
/*  48 */       T returnedValue = (T)method.invoke(instance, parameters);
/*  49 */       if (Optional.ofNullable(returnedValue) == null) $$$reportNull$$$0(4);  return Optional.ofNullable(returnedValue);
/*  50 */     } catch (Exception ignored) {
/*  51 */       if (Optional.empty() == null) $$$reportNull$$$0(5);  return (Optional)Optional.empty();
/*     */     } 
/*     */   }
/*     */   
/*     */   public static boolean invokeVoidMethod(@Nullable Method method, @Nullable Object instance, @Nullable Object... parameters) {
/*     */     try {
/*  57 */       method.invoke(instance, parameters);
/*  58 */       return true;
/*  59 */     } catch (Exception ignored) {
/*  60 */       return false;
/*     */     } 
/*     */   }
/*     */   
/*     */   public static <T> FieldAccessor<T> getField(Class<?> target, String name, Class<T> fieldType) {
/*  65 */     return getField(target, name, fieldType, 0);
/*     */   }
/*     */   
/*     */   public static <T> FieldAccessor<T> getField(String className, String name, Class<T> fieldType) {
/*  69 */     return getField(getClass(className), name, fieldType, 0);
/*     */   }
/*     */   
/*     */   public static <T> FieldAccessor<T> getField(Class<?> target, Class<T> fieldType, int index) {
/*  73 */     return getField(target, null, fieldType, index);
/*     */   }
/*     */   
/*     */   public static <T> FieldAccessor<T> getField(String className, Class<T> fieldType, int index) {
/*  77 */     return getField(getClass(className), fieldType, index);
/*     */   }
/*     */   private static Class<?> getCanonicalClass(String canonicalName) {
/*     */     try {
/*  81 */       return Class.forName(canonicalName);
/*  82 */     } catch (ClassNotFoundException e) {
/*  83 */       throw new IllegalArgumentException("Cannot find " + canonicalName, e);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static Class<?> getClass(String lookupName) {
/*  88 */     return getCanonicalClass(expandVariables(lookupName));
/*     */   } public static interface FieldAccessor<T> {
/*     */     T get(Object param1Object); void set(Object param1Object1, Object param1Object2); boolean hasField(Object param1Object); } private static String expandVariables(String name) {
/*  91 */     StringBuffer output = new StringBuffer();
/*  92 */     Matcher matcher = MATCH_VARIABLE.matcher(name);
/*  93 */     while (matcher.find()) {
/*  94 */       String replacement, variable = matcher.group(1);
/*  95 */       if ("nms".equalsIgnoreCase(variable)) {
/*  96 */         replacement = NMS_PREFIX;
/*  97 */       } else if ("obc".equalsIgnoreCase(variable)) {
/*  98 */         replacement = OBC_PREFIX;
/*  99 */       } else if ("version".equalsIgnoreCase(variable)) {
/* 100 */         replacement = VERSION;
/*     */       } else {
/* 102 */         throw new IllegalArgumentException("Unknown variable: " + variable);
/*     */       } 
/* 104 */       if (replacement.length() > 0 && matcher.end() < name.length() && name.charAt(matcher.end()) != '.')
/* 105 */         replacement = replacement + "."; 
/* 106 */       matcher.appendReplacement(output, Matcher.quoteReplacement(replacement));
/*     */     } 
/* 108 */     matcher.appendTail(output);
/* 109 */     return output.toString();
/*     */   } public static interface MethodInvoker {
/*     */     Object invoke(Object param1Object, Object... param1VarArgs); }
/*     */   private static <T> FieldAccessor<T> getField(Class<?> target, String name, Class<T> fieldType, int index) {
/* 113 */     for (Field field : target.getDeclaredFields()) {
/* 114 */       if ((name == null || field.getName().equals(name)) && fieldType.isAssignableFrom(field.getType()) && index-- <= 0) {
/* 115 */         field.setAccessible(true);
/* 116 */         return new FieldAccessor<T>() {
/*     */             public T get(Object target) {
/*     */               try {
/* 119 */                 return (T)field.get(target);
/* 120 */               } catch (IllegalAccessException e) {
/* 121 */                 throw new RuntimeException("Cannot access reflection.", e);
/*     */               } 
/*     */             }
/*     */             
/*     */             public void set(Object target, Object value) {
/*     */               try {
/* 127 */                 field.set(target, value);
/* 128 */               } catch (IllegalAccessException e) {
/* 129 */                 throw new RuntimeException("Cannot access reflection.", e);
/*     */               } 
/*     */             }
/*     */             
/*     */             public boolean hasField(Object target) {
/* 134 */               return field.getDeclaringClass().isAssignableFrom(target.getClass());
/*     */             }
/*     */           };
/*     */       } 
/*     */     } 
/* 139 */     if (target.getSuperclass() != null)
/* 140 */       return getField(target.getSuperclass(), name, fieldType, index); 
/* 141 */     throw new IllegalArgumentException("Cannot find field with type " + fieldType);
/*     */   } public static interface ConstructorInvoker {
/*     */     Object invoke(Object... param1VarArgs); } @NotNull
/*     */   public static Set<Method> findAllMethods(@NotNull Class<?> type) {
/* 145 */     if (type == null) $$$reportNull$$$0(6);  Set<Method> methods = new LinkedHashSet<>();
/* 146 */     walkClassTree(type, t -> Collections.addAll(methods, t.getMethods()));
/* 147 */     if (methods == null) $$$reportNull$$$0(7);  return methods;
/*     */   }
/*     */   @NotNull
/*     */   public static Set<Method> findAllDeclaredMethods(@NotNull Class<?> type) {
/* 151 */     if (type == null) $$$reportNull$$$0(8);  Set<Method> methods = new LinkedHashSet<>();
/* 152 */     walkClassTree(type, t -> Collections.addAll(methods, t.getDeclaredMethods()));
/* 153 */     if (methods == null) $$$reportNull$$$0(9);  return methods;
/*     */   }
/*     */   @NotNull
/*     */   public static Set<Field> findAllFields(@NotNull Class<?> type) {
/* 157 */     if (type == null) $$$reportNull$$$0(10);  Set<Field> fields = new LinkedHashSet<>();
/* 158 */     walkClassTree(type, t -> Collections.addAll(fields, t.getFields()));
/* 159 */     if (fields == null) $$$reportNull$$$0(11);  return fields;
/*     */   }
/*     */   @NotNull
/*     */   public static Set<Field> findAllDeclaredFields(@NotNull Class<?> type) {
/* 163 */     if (type == null) $$$reportNull$$$0(12);  Set<Field> fields = new LinkedHashSet<>();
/* 164 */     walkClassTree(type, t -> Collections.addAll(fields, t.getDeclaredFields()));
/* 165 */     if (fields == null) $$$reportNull$$$0(13);  return fields;
/*     */   }
/*     */   @NotNull
/*     */   public static <A extends Annotation> Map<Method, A> findAnnotatedMethods(@NotNull Class<?> type, @NotNull Class<A> annotationType) {
/* 169 */     if (type == null) $$$reportNull$$$0(14);  if (annotationType == null) $$$reportNull$$$0(15);  return extractAnnotations(findAllMethods(type), annotationType, Method::getAnnotation);
/*     */   }
/*     */   @NotNull
/*     */   public static <A extends Annotation> Map<Method, A> findAnnotatedDeclaredMethods(@NotNull Class<?> type, @NotNull Class<A> annotationType) {
/* 173 */     if (type == null) $$$reportNull$$$0(16);  if (annotationType == null) $$$reportNull$$$0(17);  return extractAnnotations(findAllDeclaredMethods(type), annotationType, Method::getAnnotation);
/*     */   }
/*     */   @NotNull
/*     */   public static <A extends Annotation> Map<Field, A> findAnnotatedFields(@NotNull Class<?> type, @NotNull Class<A> annotationType) {
/* 177 */     if (type == null) $$$reportNull$$$0(18);  if (annotationType == null) $$$reportNull$$$0(19);  return extractAnnotations(findAllFields(type), annotationType, Field::getAnnotation);
/*     */   }
/*     */   @NotNull
/*     */   public static <A extends Annotation> Map<Field, A> findAnnotatedDeclaredFields(@NotNull Class<?> type, @NotNull Class<A> annotationType) {
/* 181 */     if (type == null) $$$reportNull$$$0(20);  if (annotationType == null) $$$reportNull$$$0(21);  return extractAnnotations(findAllDeclaredFields(type), annotationType, Field::getAnnotation);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @NotNull
/*     */   public static <T, A extends Annotation> Map<T, A> extractAnnotations(@NotNull Collection<T> collection, @NotNull Class<A> annotationType, @NotNull BiFunction<T, Class<A>, A> annotationExtractor) {
/* 189 */     if (collection == null) $$$reportNull$$$0(22);  if (annotationType == null) $$$reportNull$$$0(23);  if (annotationExtractor == null) $$$reportNull$$$0(24);  Map<T, A> annotatedElements = new LinkedHashMap<>();
/* 190 */     for (T element : collection) {
/* 191 */       Annotation annotation = (Annotation)annotationExtractor.apply(element, annotationType);
/* 192 */       if (annotation != null) {
/* 193 */         annotatedElements.put(element, (A)annotation);
/*     */       }
/*     */     } 
/*     */     
/* 197 */     if (annotatedElements == null) $$$reportNull$$$0(25);  return annotatedElements;
/*     */   }
/*     */   
/*     */   private static void walkClassTree(@NotNull Class<?> type, @NotNull Consumer<Class<?>> typeConsumer) {
/* 201 */     if (type == null) $$$reportNull$$$0(26);  if (typeConsumer == null) $$$reportNull$$$0(27);  Class<?> clazz = type;
/* 202 */     while (clazz != null) {
/* 203 */       typeConsumer.accept(clazz);
/* 204 */       clazz = clazz.getSuperclass();
/*     */     } 
/*     */   }
/*     */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/util/Reflection.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */