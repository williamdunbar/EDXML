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
/*    */ 
/*    */ public class Signature
/*    */   extends BaseElement
/*    */ {
/*    */   private SignedInfo signedInfo;
/*    */   private String signatureValue;
/*    */   private KeyInfo keyInfo;
/*    */   
/*    */   public Signature() {}
/*    */   
/*    */   public Signature(SignedInfo paramSignedInfo, String paramString, KeyInfo paramKeyInfo) {
/* 25 */     this.signedInfo = paramSignedInfo;
/* 26 */     this.signatureValue = paramString;
/* 27 */     this.keyInfo = paramKeyInfo;
/*    */   }
/*    */   
/*    */   public SignedInfo getSignedInfo() {
/* 31 */     return this.signedInfo;
/*    */   }
/*    */   
/*    */   public void setSignedInfo(SignedInfo paramSignedInfo) {
/* 35 */     this.signedInfo = paramSignedInfo;
/*    */   }
/*    */   
/*    */   public String getSignatureValue() {
/* 39 */     return this.signatureValue;
/*    */   }
/*    */   
/*    */   public void setSignatureValue(String paramString) {
/* 43 */     this.signatureValue = paramString;
/*    */   }
/*    */   
/*    */   public KeyInfo getKeyInfo() {
/* 47 */     return this.keyInfo;
/*    */   }
/*    */   
/*    */   public void setKeyInfo(KeyInfo paramKeyInfo) {
/* 51 */     this.keyInfo = paramKeyInfo;
/*    */   }
/*    */   
/*    */   public static Signature fromContent(Element paramElement) {
/* 55 */     Signature localSignature = new Signature();
/* 56 */     List localList = paramElement.getChildren();
/* 57 */     if (localList == null || localList.size() == 0)
/* 58 */       return localSignature; 
/* 59 */     Iterator<Element> localIterator = localList.iterator();
/* 60 */     while (localIterator.hasNext()) {
/* 61 */       Element localElement = localIterator.next();
/* 62 */       if ("SignedInfo".equals(localElement.getName()))
/* 63 */         localSignature.setSignedInfo(SignedInfo.fromContent(localElement)); 
/* 64 */       if ("SignatureValue".equals(localElement.getName()))
/* 65 */         localSignature.setSignatureValue(localElement.getText()); 
/* 66 */       if ("KeyInfo".equals(localElement.getName()))
/* 67 */         localSignature.setKeyInfo(KeyInfo.fromContent(localElement)); 
/*    */     } 
/* 69 */     return localSignature;
/*    */   }
/*    */   
/*    */   public void accumulate(Element paramElement) {
/* 73 */     Element localElement = accumulateWithoutPrefix(paramElement, "Signature");
/* 74 */     accumulateWithoutPrefix(localElement, this.signedInfo, (String)null);
/* 75 */     accumulateWithoutPrefix(localElement, "SignatureValue", this.signatureValue);
/* 76 */     accumulateWithoutPrefix(localElement, this.keyInfo, (String)null);
/*    */   }
/*    */   
/*    */   private void accumulateWithoutPrefix(Element paramElement, BaseElement paramBaseElement, String paramString) {
/* 80 */     if (paramBaseElement == null)
/*    */       return; 
/* 82 */     if (!Strings.isNullOrEmpty(paramString))
/* 83 */       paramElement = accumulateWithoutPrefix(paramElement, paramString); 
/* 84 */     paramBaseElement.accumulate(paramElement);
/*    */   }
/*    */   
/*    */   public String toString() {
/* 88 */     return Objects.toStringHelper(getClass()).add("SignedInfo", this.signedInfo)
/* 89 */       .add("SignatureValue", this.signatureValue).add("KeyInfo", this.keyInfo).toString();
/*    */   }
/*    */ }


/* Location:              G:\BCY_task\2024\3.DTCB_LGSP\4.VNPT_Adapter\EdXML102-2.0.0.jar!\com\vnpt\xml\base\header\Signature.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */