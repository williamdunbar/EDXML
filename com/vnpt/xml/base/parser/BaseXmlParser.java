/*    */ package com.vnpt.xml.base.parser;
/*    */ 
/*    */ import com.vnpt.xml.base.Base;
/*    */ import com.vnpt.xml.base.body.Body;
/*    */ import com.vnpt.xml.base.header.BaseMessageHeader;
/*    */ import com.vnpt.xml.base.header.Header;
/*    */ import com.vnpt.xml.base.header.IMessageHeader;
/*    */ import com.vnpt.xml.base.util.BaseXmlUtils;
/*    */ import java.io.IOException;
/*    */ import java.io.InputStream;
/*    */ import org.jdom2.Document;
/*    */ import org.jdom2.Element;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class BaseXmlParser
/*    */   extends AbstractXmlParser
/*    */ {
/* 20 */   private static final BaseXmlParser INSTANCE = new BaseXmlParser();
/*    */   
/*    */   public static BaseXmlParser getInstance() {
/* 23 */     return INSTANCE;
/*    */   }
/*    */   
/*    */   public Base parse(InputStream paramInputStream) throws ParserException, ParserException {
/*    */     try {
/* 28 */       Document localDocument = BaseXmlUtils.getDocument(paramInputStream);
/* 29 */       Element localElement1 = Header.getContent(localDocument);
/* 30 */       Base localBase1 = new Base(Header.fromContent(localElement1, (IMessageHeader)new BaseMessageHeader()), 
/* 31 */           parseAttachment(localDocument));
/* 32 */       Element localElement2 = Body.getContent(localDocument);
/* 33 */       if (localElement2 != null)
/* 34 */         localBase1.setBody(Body.fromContent(localElement2)); 
/* 35 */       Base localBase2 = localBase1;
/* 36 */       return localBase2;
/*    */     } finally {
/*    */       try {
/* 39 */         paramInputStream.close();
/* 40 */       } catch (IOException localIOException2) {
/* 41 */         throw new ParserException("Error occurs during parsing", localIOException2);
/*    */       } 
/*    */     } 
/*    */   }
/*    */   
/*    */   public Class<? extends IMessageHeader> getMessageHeader() {
/* 47 */     return (Class)BaseMessageHeader.class;
/*    */   }
/*    */ }


/* Location:              G:\BCY_task\2024\3.DTCB_LGSP\4.VNPT_Adapter\EdXML102-2.0.0.jar!\com\vnpt\xml\base\parser\BaseXmlParser.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */