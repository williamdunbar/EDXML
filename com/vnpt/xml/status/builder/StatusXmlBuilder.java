/*    */ package com.vnpt.xml.status.builder;
/*    */ 
/*    */ import com.google.common.io.Files;
/*    */ import com.vnpt.xml.base.Content;
/*    */ import com.vnpt.xml.base.builder.BuildException;
/*    */ import com.vnpt.xml.base.util.BaseXmlUtils;
/*    */ import com.vnpt.xml.status.Status;
/*    */ import java.io.File;
/*    */ import org.jdom2.Content;
/*    */ import org.jdom2.Document;
/*    */ import org.jdom2.Element;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class StatusXmlBuilder
/*    */ {
/*    */   private static final String FILE_EXTENSION = "edxml";
/*    */   
/*    */   protected static Document buildDocument(Status paramStatus, String paramString) throws BuildException {
/*    */     try {
/* 24 */       Element localElement1 = new Element("edXML", "http://www.mic.gov.vn/TBT/QCVN_102_2016");
/* 25 */       Document localDocument = new Document(localElement1);
/* 26 */       Element localElement2 = new Element("edXMLEnvelope", "edXML", "http://www.mic.gov.vn/TBT/QCVN_102_2016");
/* 27 */       localElement1.addContent((Content)localElement2);
/* 28 */       paramStatus.getHeader().accumulate(localElement2);
/* 29 */       return localDocument;
/*    */     }
/* 31 */     catch (Exception localException) {
/*    */       
/* 33 */       throw new BuildException("Error occurs during building edXML", localException);
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public static Content build(Status paramStatus, String paramString) throws BuildException {
/* 40 */     File localFile1 = Files.createTempDir();
/* 41 */     Document localDocument = buildDocument(paramStatus, localFile1.getPath());
/*    */     
/*    */     try {
/* 44 */       Content localContent = BaseXmlUtils.buildContent(localDocument, "edxml", paramString);
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */       
/* 50 */       return localContent;
/*    */     }
/* 52 */     catch (Exception localException) {
/*    */       
/* 54 */       throw new BuildException("Error occurs during write content to file", localException);
/*    */     }
/*    */     finally {
/*    */       
/* 58 */       File[] arrayOfFile3 = localFile1.listFiles();
/* 59 */       if (arrayOfFile3 != null && arrayOfFile3.length > 0) {
/* 60 */         byte b; int i; File[] arrayOfFile; for (i = (arrayOfFile = arrayOfFile3).length, b = 0; b < i; ) { File localFile3 = arrayOfFile[b];
/* 61 */           localFile3.delete(); b++; }
/*    */       
/*    */       } 
/* 64 */       localFile1.delete();
/*    */     } 
/*    */   }
/*    */ }


/* Location:              G:\BCY_task\2024\3.DTCB_LGSP\4.VNPT_Adapter\EdXML102-2.0.0.jar!\com\vnpt\xml\status\builder\StatusXmlBuilder.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */