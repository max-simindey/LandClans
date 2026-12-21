/*     */ package ru.landsproject.api.configuration.abstractconfigure.commented;
/*     */ 
/*     */ import java.util.List;
/*     */ import java.util.Map;
/*     */ import java.util.Optional;
/*     */ import java.util.concurrent.atomic.AtomicReference;
/*     */ import ru.landsproject.api.configuration.abstractconfigure.ConfigurationNode;
/*     */ import ru.landsproject.api.configuration.abstractconfigure.ConfigurationOptions;
/*     */ import ru.landsproject.api.configuration.abstractconfigure.SimpleConfigurationNode;
/*     */ 
/*     */ public class SimpleCommentedConfigurationNode
/*     */   extends SimpleConfigurationNode
/*     */   implements CommentedConfigurationNode
/*     */ {
/*  15 */   private final AtomicReference<String> comment = new AtomicReference<>();
/*     */   
/*     */   public static SimpleCommentedConfigurationNode root() {
/*  18 */     return root(ConfigurationOptions.defaults());
/*     */   }
/*     */   
/*     */   public static SimpleCommentedConfigurationNode root(ConfigurationOptions options) {
/*  22 */     return new SimpleCommentedConfigurationNode(null, null, options);
/*     */   }
/*     */   
/*     */   protected SimpleCommentedConfigurationNode(Object path, SimpleConfigurationNode parent, ConfigurationOptions options) {
/*  26 */     super(path, parent, options);
/*     */   }
/*     */ 
/*     */   
/*     */   public Optional<String> getComment() {
/*  31 */     return Optional.ofNullable(this.comment.get());
/*     */   }
/*     */ 
/*     */   
/*     */   public SimpleCommentedConfigurationNode setComment(String comment) {
/*  36 */     attachIfNecessary();
/*  37 */     this.comment.set(comment);
/*  38 */     return this;
/*     */   }
/*     */ 
/*     */   
/*     */   public SimpleCommentedConfigurationNode getParent() {
/*  43 */     return (SimpleCommentedConfigurationNode)super.getParent();
/*     */   }
/*     */ 
/*     */   
/*     */   protected SimpleCommentedConfigurationNode createNode(Object path) {
/*  48 */     return new SimpleCommentedConfigurationNode(path, this, getOptions());
/*     */   }
/*     */ 
/*     */   
/*     */   public SimpleCommentedConfigurationNode setValue(Object value) {
/*  53 */     if (value instanceof CommentedConfigurationNode && ((CommentedConfigurationNode)value).getComment().isPresent()) {
/*  54 */       setComment(((CommentedConfigurationNode)value).getComment().get());
/*     */     }
/*  56 */     return (SimpleCommentedConfigurationNode)super.setValue(value);
/*     */   }
/*     */ 
/*     */   
/*     */   public SimpleCommentedConfigurationNode mergeValuesFrom(ConfigurationNode other) {
/*  61 */     if (other instanceof CommentedConfigurationNode) {
/*  62 */       Optional<String> otherComment = ((CommentedConfigurationNode)other).getComment();
/*  63 */       if (otherComment.isPresent()) {
/*  64 */         this.comment.compareAndSet(null, otherComment.get());
/*     */       }
/*     */     } 
/*  67 */     return (SimpleCommentedConfigurationNode)super.mergeValuesFrom(other);
/*     */   }
/*     */ 
/*     */   
/*     */   public SimpleCommentedConfigurationNode getNode(Object... path) {
/*  72 */     return (SimpleCommentedConfigurationNode)super.getNode(path);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public List<? extends SimpleCommentedConfigurationNode> getChildrenList() {
/*  78 */     return super.getChildrenList();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Map<Object, ? extends SimpleCommentedConfigurationNode> getChildrenMap() {
/*  84 */     return super.getChildrenMap();
/*     */   }
/*     */ 
/*     */   
/*     */   public SimpleCommentedConfigurationNode getAppendedNode() {
/*  89 */     return (SimpleCommentedConfigurationNode)super.getAppendedNode();
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean equals(Object o) {
/*  94 */     if (this == o) return true; 
/*  95 */     if (!(o instanceof SimpleCommentedConfigurationNode)) return false; 
/*  96 */     if (!super.equals(o)) return false;
/*     */     
/*  98 */     SimpleCommentedConfigurationNode that = (SimpleCommentedConfigurationNode)o;
/*     */     
/* 100 */     if (!this.comment.equals(that.comment)) return false;
/*     */     
/* 102 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 107 */     int result = super.hashCode();
/* 108 */     result = 31 * result + this.comment.hashCode();
/* 109 */     return result;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 114 */     return "SimpleCommentedConfigurationNode{super=" + super
/* 115 */       .toString() + "comment=" + this.comment + "}";
/*     */   }
/*     */ }


/* Location:              /home/user/Downloads/LandsClans.jar!/ru/landsproject/api/configuration/abstractconfigure/commented/SimpleCommentedConfigurationNode.class
 * Java compiler version: 11 (55.0)
 * JD-Core Version:       1.1.3
 */