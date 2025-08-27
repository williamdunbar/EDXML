/*    */ package com.vnpt.xml.status.parser;
/*    */ 
/*    */ import com.vnpt.xml.base.header.Header;
/*    */ import com.vnpt.xml.base.header.IMessageHeader;
/*    */ import com.vnpt.xml.base.parser.ParserException;
/*    */ import com.vnpt.xml.base.util.BaseXmlUtils;
/*    */ import com.vnpt.xml.status.Status;
/*    */ import com.vnpt.xml.status.header.MessageStatus;
/*    */ import java.io.IOException;
/*    */ import java.io.InputStream;
/*    */ import org.jdom2.Document;
/*    */ import org.jdom2.Element;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class StatusXmlParser
/*    */ {
/*    */   public static Header parseHeader(InputStream paramInputStream) throws ParserException {
/*    */     try {
/* 22 */       Document localDocument = BaseXmlUtils.getDocument(paramInputStream);
/* 23 */       MessageStatus localMessageStatus = new MessageStatus();
/* 24 */       Element localElement = Header.getContent(localDocument);
/* 25 */       Header localHeader = Header.fromContent(localElement, (IMessageHeader)localMessageStatus);
/* 26 */       return localHeader;
/*    */     } finally {
/*    */ 
/*    */       
/*    */       try {
/*    */         
/* 32 */         paramInputStream.close();
/*    */       }
/* 34 */       catch (IOException localIOException2) {
/*    */         
/* 36 */         throw new ParserException("Error occurs during parsing", localIOException2);
/*    */       } 
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static Status parse(InputStream paramInputStream) throws ParserException {
/*    */     try {
/* 46 */       Document localDocument = BaseXmlUtils.getDocument(paramInputStream);
/* 47 */       Element localElement = Header.getContent(localDocument);
/* 48 */       Status localStatus = new Status(Header.fromContent(localElement, (IMessageHeader)new MessageStatus()));
/* 49 */       return localStatus;
/*    */     } finally {
/*    */ 
/*    */       
/*    */       try {
/*    */         
/* 55 */         paramInputStream.close();
/*    */       }
/* 57 */       catch (IOException localIOException2) {
/*    */         
/* 59 */         throw new ParserException("Error occurs during parsing", localIOException2);
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              G:\BCY_task\2024\3.DTCB_LGSP\4.VNPT_Adapter\EdXML102-2.0.0.jar!\com\vnpt\xml\status\parser\StatusXmlParser.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */