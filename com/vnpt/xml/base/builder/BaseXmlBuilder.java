/*    */ package com.vnpt.xml.base.builder;
/*    */ 
/*    */ import com.google.common.base.Strings;
/*    */ import com.google.common.io.Files;
/*    */ import com.vnpt.xml.base.Base;
/*    */ import com.vnpt.xml.base.Content;
/*    */ import com.vnpt.xml.base.attachment.Attachment;
/*    */ import com.vnpt.xml.base.body.Body;
/*    */ import com.vnpt.xml.base.body.Manifest;
/*    */ import com.vnpt.xml.base.body.Reference;
/*    */ import com.vnpt.xml.base.util.BaseXmlUtils;
/*    */ import java.io.File;
/*    */ import java.io.IOException;
/*    */ import java.util.Iterator;
/*    */ import java.util.List;
/*    */ import java.util.UUID;
/*    */ import org.jdom2.Content;
/*    */ import org.jdom2.Document;
/*    */ import org.jdom2.Element;
/*    */ 
/*    */ 
/*    */ public class BaseXmlBuilder
/*    */ {
/*    */   private static final String FILE_EXTENSION = "edxml";
/*    */   
/*    */   protected static Document buildDocument(Base paramBase, String paramString) throws BuildException {
/*    */     try {
/* 28 */       Element localElement1 = new Element("edXML", "http://www.mic.gov.vn/TBT/QCVN_102_2016");
/* 29 */       Document localDocument = new Document(localElement1);
/* 30 */       Element localElement2 = new Element("edXMLEnvelope", "edXML", "http://www.mic.gov.vn/TBT/QCVN_102_2016");
/* 31 */       localElement1.addContent((Content)localElement2);
/* 32 */       paramBase.getHeader().accumulate(localElement2);
/* 33 */       Manifest localManifest = new Manifest();
/* 34 */       if (paramBase.getAttachments() != null && paramBase.getAttachments().size() > 0) {
/* 35 */         Object object = paramBase.getAttachments().iterator();
/* 36 */         while (((Iterator)object).hasNext()) {
/* 37 */           Attachment localAttachment = ((Iterator<Attachment>)object).next();
/* 38 */           if (Strings.isNullOrEmpty(localAttachment.getContentId()))
/* 39 */             localAttachment.setContentId(UUID.randomUUID().toString()); 
/* 40 */           localManifest.addReference(
/* 41 */               new Reference(localAttachment.getContentId(), localAttachment.getContentType(), 
/* 42 */                 localAttachment.getDescription(), localAttachment.getName()));
/*    */         } 
/*    */       } 
/* 45 */       paramBase.setBody(new Body(localManifest));
/* 46 */       paramBase.getBody().accumulate(localElement2);
/* 47 */       Object localObject = new Element("AttachmentEncoded", "http://www.mic.gov.vn/TBT/QCVN_102_2016");
/* 48 */       localElement1.addContent((Content)localObject);
/* 49 */       buildAttachments((Element)localObject, paramBase.getAttachments(), paramString);
/* 50 */       return localDocument;
/* 51 */     } catch (Exception localException) {
/* 52 */       throw new BuildException("Error occurs during building edXML", localException);
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   private static void buildAttachments(Element paramElement, List<Attachment> paramList, String paramString) throws IOException {
/* 58 */     if (paramList == null || paramList.size() <= 0)
/*    */       return; 
/* 60 */     Iterator<Attachment> localIterator = paramList.iterator();
/* 61 */     while (localIterator.hasNext()) {
/* 62 */       Attachment localAttachment = localIterator.next();
/* 63 */       localAttachment.accumulate(paramElement, paramString);
/*    */     } 
/*    */   }
/*    */   
/*    */   public static Content build(Base paramBase, String paramString) throws BuildException {
/* 68 */     File localFile1 = Files.createTempDir();
/* 69 */     Document localDocument = buildDocument(paramBase, localFile1.getPath());
/* 70 */     Content localContent = null;
/*    */     try {
/* 72 */       localContent = BaseXmlUtils.buildContent(localDocument, "edxml", paramString);
/*    */       
/* 74 */       return localContent;
/* 75 */     } catch (Exception localException) {
/* 76 */       return null;
/*    */     } finally {
/* 78 */       File[] arrayOfFile3 = localFile1.listFiles();
/* 79 */       if (arrayOfFile3 != null && arrayOfFile3.length > 0) {
/* 80 */         byte b; int i; File[] arrayOfFile; for (i = (arrayOfFile = arrayOfFile3).length, b = 0; b < i; ) { File localFile3 = arrayOfFile[b];
/* 81 */           localFile3.delete(); b++; } 
/* 82 */       }  localFile1.delete();
/*    */     } 
/*    */   }
/*    */ }


/* Location:              G:\BCY_task\2024\3.DTCB_LGSP\4.VNPT_Adapter\EdXML102-2.0.0.jar!\com\vnpt\xml\base\builder\BaseXmlBuilder.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */