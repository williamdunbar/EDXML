/*    */ package com.vnpt.xml.ed.parser;
/*    */ 
/*    */ import com.vnpt.xml.base.Base;
/*    */ import com.vnpt.xml.base.body.Body;
/*    */ import com.vnpt.xml.base.header.Header;
/*    */ import com.vnpt.xml.base.header.IMessageHeader;
/*    */ import com.vnpt.xml.base.parser.AbstractXmlParser;
/*    */ import com.vnpt.xml.base.parser.ParserException;
/*    */ import com.vnpt.xml.base.util.BaseXmlUtils;
/*    */ import com.vnpt.xml.ed.Ed;
/*    */ import com.vnpt.xml.ed.header.MessageHeader;
/*    */ import java.io.IOException;
/*    */ import java.io.InputStream;
/*    */ import org.jdom2.Document;
/*    */ import org.jdom2.Element;
/*    */ 
/*    */ public class EdXmlParser
/*    */   extends AbstractXmlParser<Ed> {
/* 19 */   private static final EdXmlParser INSTANCE = new EdXmlParser();
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public static EdXmlParser getInstance() {
/* 25 */     return INSTANCE;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Ed parse(InputStream paramInputStream) throws ParserException {
/*    */     try {
/* 33 */       Document localDocument = BaseXmlUtils.getDocument(paramInputStream);
/* 34 */       MessageHeader localMessageHeader = new MessageHeader();
/* 35 */       Element localElement1 = Header.getContent(localDocument);
/* 36 */       Element localElement2 = Body.getContent(localDocument);
/* 37 */       Ed localEd1 = new Ed(Header.fromContent(localElement1, (IMessageHeader)localMessageHeader), parseAttachment(localDocument));
/* 38 */       if (localElement2 != null) {
/* 39 */         localEd1.setBody(Body.fromContent(localElement2));
/*    */       }
/* 41 */       Ed localEd2 = localEd1;
/* 42 */       return localEd2;
/*    */     } finally {
/*    */ 
/*    */       
/*    */       try {
/*    */         
/* 48 */         paramInputStream.close();
/*    */       }
/* 50 */       catch (IOException localIOException2) {
/*    */         
/* 52 */         throw new ParserException("Error occurs during parsing", localIOException2);
/*    */       } 
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public Class<? extends IMessageHeader> getMessageHeader() {
/* 59 */     return (Class)MessageHeader.class;
/*    */   }
/*    */ }


/* Location:              G:\BCY_task\2024\3.DTCB_LGSP\4.VNPT_Adapter\EdXML102-2.0.0.jar!\com\vnpt\xml\ed\parser\EdXmlParser.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */