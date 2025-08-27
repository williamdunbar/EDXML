/*     */ package com.vnpt.xml.base.parser;
/*     */ 
/*     */ import com.google.common.io.Files;
/*     */ import com.vnpt.xml.base.Base;
/*     */ import com.vnpt.xml.base.attachment.Attachment;
/*     */ import com.vnpt.xml.base.body.Body;
/*     */ import com.vnpt.xml.base.header.Header;
/*     */ import com.vnpt.xml.base.header.IMessageHeader;
/*     */ import com.vnpt.xml.base.util.BaseXmlUtils;
/*     */ import java.io.File;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import org.jdom2.Document;
/*     */ import org.jdom2.Element;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public abstract class AbstractXmlParser<T extends Base>
/*     */ {
/*     */   public static final String LINE_SEPARATOR = "\n";
/*     */   
/*     */   public abstract T parse(InputStream paramInputStream) throws ParserException, ParserException;
/*     */   
/*     */   public Header parseHeader(InputStream paramInputStream) throws ParserException, IllegalAccessException, InstantiationException, ParserException {
/*     */     try {
/*  30 */       Document localDocument = BaseXmlUtils.getDocument(paramInputStream);
/*  31 */       Element localElement = Header.getContent(localDocument);
/*  32 */       Header localHeader = Header.fromContent(localElement, getMessageHeader().newInstance());
/*  33 */       return localHeader;
/*     */     } finally {
/*     */       try {
/*  36 */         paramInputStream.close();
/*  37 */       } catch (IOException localIOException2) {
/*  38 */         throw new ParserException("Error occurs during parsing", localIOException2);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public abstract Class<? extends IMessageHeader> getMessageHeader();
/*     */   
/*     */   public Body parseBody(InputStream paramInputStream) throws ParserException, ParserException {
/*  46 */     Document localDocument = BaseXmlUtils.getDocument(paramInputStream);
/*     */     try {
/*  48 */       Element localElement = Body.getContent(localDocument);
/*  49 */       if (localElement == null) {
/*  50 */         Body body = null;
/*  51 */         return body;
/*     */       } 
/*  53 */       Body localBody = Body.fromContent(localElement);
/*  54 */       return localBody;
/*  55 */     } catch (Exception localException) {
/*  56 */       return null;
/*     */     } finally {
/*     */       try {
/*  59 */         paramInputStream.close();
/*  60 */       } catch (IOException localIOException3) {
/*  61 */         throw new ParserException("Error occurs during parsing", localIOException3);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public List<Attachment> parseAttachment(InputStream paramInputStream) throws ParserException, ParserException {
/*  67 */     Document localDocument = BaseXmlUtils.getDocument(paramInputStream);
/*  68 */     return parseAttachment(localDocument);
/*     */   }
/*     */   
/*     */   public List<Attachment> parseAttachment(Document paramDocument) throws ParserException {
/*  72 */     Element localElement = paramDocument.getRootElement();
/*  73 */     if (localElement == null)
/*  74 */       return null; 
/*  75 */     List localList = localElement.getChildren();
/*  76 */     if (localList == null || localList.size() == 0)
/*  77 */       return null; 
/*  78 */     Object localObject1 = null;
/*  79 */     Object localObject2 = localList.iterator();
/*     */     
/*  81 */     while (((Iterator)localObject2).hasNext()) {
/*  82 */       Object localObject3 = ((Iterator<Element>)localObject2).next();
/*  83 */       if ("AttachmentEncoded".equals(((Element)localObject3).getName()))
/*  84 */         localObject1 = localObject3; 
/*     */     } 
/*  86 */     if (localObject1 == null || ((Element)localObject1).getChildren() == null || ((Element)localObject1).getChildren().size() == 0)
/*  87 */       return null; 
/*  88 */     localObject2 = Files.createTempDir();
/*     */     try {
/*  90 */       Object localObject3 = ((Element)localObject1).getChildren();
/*  91 */       ArrayList<Attachment> localArrayList = new ArrayList();
/*  92 */       Attachment localAttachment = null;
/*  93 */       Iterator<Element> localIterator = ((List)localObject3).iterator();
/*  94 */       while (localIterator.hasNext()) {
/*  95 */         localAttachment = Attachment.fromContent(localIterator.next(), (
/*  96 */             (File)localObject2).getPath());
/*  97 */         if (localAttachment == null)
/*     */           continue; 
/*  99 */         localArrayList.add(localAttachment);
/*     */       } 
/* 101 */       return localArrayList;
/* 102 */     } catch (Exception localException) {
/* 103 */       BaseXmlUtils.deleteFolder((File)localObject2);
/* 104 */       throw new ParserException("Error occurs during parsing attachment", localException);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static int indexOfBytes(byte[] paramArrayOfByte1, byte[] paramArrayOfByte2, int paramInt) {
/* 109 */     if (paramArrayOfByte1 == null || paramArrayOfByte1.length == 0 || paramArrayOfByte2 == null || 
/* 110 */       paramArrayOfByte2.length == 0)
/* 111 */       return -1; 
/* 112 */     int i = 0;
/* 113 */     int j = 0;
/* 114 */     int k = paramArrayOfByte2[i];
/* 115 */     while (paramInt < paramArrayOfByte1.length) {
/* 116 */       if (k == paramArrayOfByte1[paramInt]) {
/* 117 */         if (i == 0) {
/* 118 */           j = paramInt;
/* 119 */         } else if (i == paramArrayOfByte2.length - 1) {
/* 120 */           return j;
/* 121 */         }  k = paramArrayOfByte2[++i];
/*     */       } else {
/* 123 */         j = -1;
/* 124 */         i = 0;
/* 125 */         k = paramArrayOfByte2[i];
/*     */       } 
/* 127 */       paramInt++;
/*     */     } 
/* 129 */     return j;
/*     */   }
/*     */ }


/* Location:              G:\BCY_task\2024\3.DTCB_LGSP\4.VNPT_Adapter\EdXML102-2.0.0.jar!\com\vnpt\xml\base\parser\AbstractXmlParser.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */