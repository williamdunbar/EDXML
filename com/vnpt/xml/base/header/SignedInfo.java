/*     */ package com.vnpt.xml.base.header;
/*     */ 
/*     */ import com.google.common.base.Objects;
/*     */ import com.google.common.base.Strings;
/*     */ import com.vnpt.xml.base.BaseElement;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import org.jdom2.Element;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class SignedInfo
/*     */   extends BaseElement
/*     */ {
/*  17 */   private String canonicalizationMethod = "http://www.w3.org/2001/10/xml-exc-c14n#";
/*  18 */   private String signatureMethod = "http://www.w3.org/2000/09/xmldsig#rsa-sha1";
/*     */   
/*     */   private List<SignReference> reference;
/*     */   
/*     */   public SignedInfo() {}
/*     */   
/*     */   public SignedInfo(String paramString1, String paramString2, List<SignReference> paramList) {
/*  25 */     this.canonicalizationMethod = paramString1;
/*  26 */     this.signatureMethod = paramString2;
/*  27 */     this.reference = paramList;
/*     */   }
/*     */   
/*     */   public String getCanonicalizationMethod() {
/*  31 */     return this.canonicalizationMethod;
/*     */   }
/*     */   
/*     */   public void setCanonicalizationMethod(String paramString) {
/*  35 */     this.canonicalizationMethod = paramString;
/*     */   }
/*     */   
/*     */   public String getSignatureMethod() {
/*  39 */     return this.signatureMethod;
/*     */   }
/*     */   
/*     */   public void setSignatureMethod(String paramString) {
/*  43 */     this.signatureMethod = paramString;
/*     */   }
/*     */   
/*     */   public List<SignReference> getReference() {
/*  47 */     return this.reference;
/*     */   }
/*     */   
/*     */   public void setReference(List<SignReference> paramList) {
/*  51 */     this.reference = paramList;
/*     */   }
/*     */   
/*     */   public void addReference(SignReference paramSignReference) {
/*  55 */     if (this.reference == null)
/*  56 */       this.reference = new ArrayList<>(); 
/*  57 */     this.reference.add(paramSignReference);
/*     */   }
/*     */   
/*     */   public static SignedInfo fromContent(Element paramElement) {
/*  61 */     SignedInfo localSignedInfo = new SignedInfo();
/*  62 */     List localList = paramElement.getChildren();
/*  63 */     if (localList == null || localList.size() == 0)
/*  64 */       return localSignedInfo; 
/*  65 */     Iterator<Element> localIterator = localList.iterator();
/*  66 */     while (localIterator.hasNext()) {
/*  67 */       Element localElement = localIterator.next();
/*  68 */       if ("CanonicalizationMethod".equals(localElement.getName()))
/*  69 */         localSignedInfo.setCanonicalizationMethod(getAttributeWithRefix(localElement, "Algorithm")); 
/*  70 */       if ("SignatureMethod".equals(localElement.getName()))
/*  71 */         localSignedInfo.setSignatureMethod(getAttributeWithRefix(localElement, "Algorithm")); 
/*  72 */       if ("Reference".equals(localElement.getName()))
/*  73 */         localSignedInfo.addReference(SignReference.fromContent(localElement)); 
/*     */     } 
/*  75 */     return localSignedInfo;
/*     */   }
/*     */   
/*     */   public void accumulate(Element paramElement) {
/*  79 */     Element localElement1 = accumulateWithoutPrefix(paramElement, "SignedInfo");
/*  80 */     Element localElement2 = accumulateWithoutPrefix(localElement1, "CanonicalizationMethod");
/*  81 */     accumulateAttWithoutPrefix(localElement2, "Algorithm", this.canonicalizationMethod);
/*  82 */     Element localElement3 = accumulateWithoutPrefix(localElement1, "SignatureMethod");
/*  83 */     accumulateAttWithoutPrefix(localElement3, "Algorithm", this.signatureMethod);
/*  84 */     Iterator<SignReference> localIterator = this.reference.iterator();
/*  85 */     while (localIterator.hasNext()) {
/*  86 */       SignReference localSignReference = localIterator.next();
/*  87 */       accumulateWithoutPrefix(localElement1, localSignReference, "Reference");
/*     */     } 
/*     */   }
/*     */   
/*     */   private void accumulateWithoutPrefix(Element paramElement, BaseElement paramBaseElement, String paramString) {
/*  92 */     if (paramBaseElement == null)
/*     */       return; 
/*  94 */     if (!Strings.isNullOrEmpty(paramString))
/*  95 */       paramElement = accumulateWithoutPrefix(paramElement, paramString); 
/*  96 */     paramBaseElement.accumulate(paramElement);
/*     */   }
/*     */   
/*     */   public String toString() {
/* 100 */     return Objects.toStringHelper(getClass())
/* 101 */       .add("CanonicalizationMethod Algorithm", this.canonicalizationMethod)
/* 102 */       .add("SignatureMethod Algorithm", this.signatureMethod).add("Reference", this.reference).toString();
/*     */   }
/*     */ }


/* Location:              G:\BCY_task\2024\3.DTCB_LGSP\4.VNPT_Adapter\EdXML102-2.0.0.jar!\com\vnpt\xml\base\header\SignedInfo.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */