/*    */ package com.vnpt.xml.base;
/*    */ 
/*    */ import java.io.File;
/*    */ 
/*    */ public class Content
/*    */ {
/*    */   private File content;
/*    */   private String hashCode;
/*    */   
/*    */   public Content(File paramFile, String paramString) {
/* 11 */     this.content = paramFile;
/* 12 */     this.hashCode = paramString;
/*    */   }
/*    */   
/*    */   public File getContent() {
/* 16 */     return this.content;
/*    */   }
/*    */   
/*    */   public void setContent(File paramFile) {
/* 20 */     this.content = paramFile;
/*    */   }
/*    */   
/*    */   public String getHashCode() {
/* 24 */     return this.hashCode;
/*    */   }
/*    */   
/*    */   public void setHashCode(String paramString) {
/* 28 */     this.hashCode = paramString;
/*    */   }
/*    */   
/*    */   public String toString() {
/* 32 */     return "Content{content=" + this.content + ", hashCode='" + this.hashCode + '\'' + '}';
/*    */   }
/*    */ }


/* Location:              G:\BCY_task\2024\3.DTCB_LGSP\4.VNPT_Adapter\EdXML102-2.0.0.jar!\com\vnpt\xml\base\Content.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */