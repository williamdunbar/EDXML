/*    */ package com.vnpt.xml.base;
/*    */ 
/*    */ import com.google.common.base.Objects;
/*    */ import com.vnpt.xml.base.attachment.Attachment;
/*    */ import com.vnpt.xml.base.body.Body;
/*    */ import com.vnpt.xml.base.header.Header;
/*    */ import java.io.File;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class Base
/*    */ {
/*    */   private Header header;
/*    */   private Body body;
/* 17 */   private List<Attachment> attachments = new ArrayList<>();
/*    */ 
/*    */   
/*    */   public Base() {}
/*    */   
/*    */   public Base(Header paramHeader, List<Attachment> paramList) {
/* 23 */     this.header = paramHeader;
/* 24 */     this.attachments = paramList;
/*    */   }
/*    */   
/*    */   public Header getHeader() {
/* 28 */     return this.header;
/*    */   }
/*    */   
/*    */   public void setHeader(Header paramHeader) {
/* 32 */     this.header = paramHeader;
/*    */   }
/*    */   
/*    */   public List<Attachment> getAttachments() {
/* 36 */     return this.attachments;
/*    */   }
/*    */   
/*    */   public void setAttachments(List<Attachment> paramList) {
/* 40 */     this.attachments = paramList;
/*    */   }
/*    */   
/*    */   public void addAttachment(Attachment paramAttachment) {
/* 44 */     if (this.attachments == null)
/* 45 */       this.attachments = new ArrayList<>(); 
/* 46 */     this.attachments.add(paramAttachment);
/*    */   }
/*    */   
/*    */   public void clean() {
/* 50 */     if (getAttachments() == null || getAttachments().size() <= 0)
/*    */       return; 
/* 52 */     Attachment localAttachment = getAttachments().get(0);
/* 53 */     if (localAttachment.getContent() == null)
/*    */       return; 
/* 55 */     deleteFolder(localAttachment.getContent().getParentFile());
/*    */   }
/*    */   
/*    */   public Body getBody() {
/* 59 */     return this.body;
/*    */   }
/*    */   
/*    */   public void setBody(Body paramBody) {
/* 63 */     this.body = paramBody;
/*    */   }
/*    */   
/*    */   private void deleteFolder(File paramFile) {
/* 67 */     if (paramFile.isDirectory()) {
/* 68 */       File[] arrayOfFile1 = paramFile.listFiles();
/* 69 */       if (arrayOfFile1 != null && arrayOfFile1.length > 0) {
/* 70 */         byte b; int i; File[] arrayOfFile; for (i = (arrayOfFile = arrayOfFile1).length, b = 0; b < i; ) { File localFile = arrayOfFile[b];
/* 71 */           deleteFolder(localFile); b++; } 
/* 72 */       }  paramFile.delete();
/*    */     } else {
/* 74 */       paramFile.delete();
/*    */     } 
/*    */   }
/*    */   
/*    */   public String toString() {
/* 79 */     return Objects.toStringHelper(getClass()).add("header", this.header).add("attachments", this.attachments)
/* 80 */       .toString();
/*    */   }
/*    */ }


/* Location:              G:\BCY_task\2024\3.DTCB_LGSP\4.VNPT_Adapter\EdXML102-2.0.0.jar!\com\vnpt\xml\base\Base.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */