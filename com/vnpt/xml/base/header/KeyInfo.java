/*    */ package com.vnpt.xml.base.header;
/*    */ 
/*    */ import com.google.common.base.Objects;
/*    */ import com.google.common.base.Strings;
/*    */ import com.vnpt.xml.base.BaseElement;
/*    */ import java.util.Iterator;
/*    */ import java.util.List;
/*    */ import org.jdom2.Element;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class KeyInfo
/*    */   extends BaseElement
/*    */ {
/*    */   private X509Data x509Data;
/*    */   
/*    */   public KeyInfo() {}
/*    */   
/*    */   public KeyInfo(X509Data paramX509Data) {
/* 22 */     this.x509Data = paramX509Data;
/*    */   }
/*    */   
/*    */   public X509Data getX509Data() {
/* 26 */     return this.x509Data;
/*    */   }
/*    */   
/*    */   public void setX509Data(X509Data paramX509Data) {
/* 30 */     this.x509Data = paramX509Data;
/*    */   }
/*    */   
/*    */   public static KeyInfo fromContent(Element paramElement) {
/* 34 */     KeyInfo localKeyInfo = new KeyInfo();
/* 35 */     List localList = paramElement.getChildren();
/* 36 */     if (localList == null || localList.size() == 0)
/* 37 */       return localKeyInfo; 
/* 38 */     Iterator<Element> localIterator = localList.iterator();
/* 39 */     while (localIterator.hasNext()) {
/* 40 */       Element localElement = localIterator.next();
/* 41 */       if ("X509Data".equals(localElement.getName()))
/* 42 */         localKeyInfo.setX509Data(X509Data.fromContent(localElement)); 
/*    */     } 
/* 44 */     return localKeyInfo;
/*    */   }
/*    */   
/*    */   public void accumulate(Element paramElement) {
/* 48 */     Element localElement = accumulateWithoutPrefix(paramElement, "KeyInfo");
/* 49 */     accumulateWithoutPrefix(localElement, this.x509Data, "X509Data");
/*    */   }
/*    */   
/*    */   private void accumulateWithoutPrefix(Element paramElement, BaseElement paramBaseElement, String paramString) {
/* 53 */     if (paramBaseElement == null)
/*    */       return; 
/* 55 */     if (!Strings.isNullOrEmpty(paramString))
/* 56 */       paramElement = accumulateWithoutPrefix(paramElement, paramString); 
/* 57 */     paramBaseElement.accumulate(paramElement);
/*    */   }
/*    */   
/*    */   public String toString() {
/* 61 */     return Objects.toStringHelper(getClass()).add("X509Data", this.x509Data).toString();
/*    */   }
/*    */ }


/* Location:              G:\BCY_task\2024\3.DTCB_LGSP\4.VNPT_Adapter\EdXML102-2.0.0.jar!\com\vnpt\xml\base\header\KeyInfo.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */