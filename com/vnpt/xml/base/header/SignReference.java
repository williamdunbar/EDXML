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
/*     */ public class SignReference
/*     */   extends BaseElement
/*     */ {
/*     */   private String URI;
/*     */   private List<String> transforms;
/*     */   private String digestMethod;
/*     */   private String digestValue;
/*     */   
/*     */   public SignReference() {}
/*     */   
/*     */   public SignReference(String paramString1, String paramString2, String paramString3) {
/*  25 */     if (!Strings.isNullOrEmpty(paramString1))
/*  26 */       this.URI = "cid:" + paramString1; 
/*  27 */     this.digestMethod = paramString2;
/*  28 */     this.digestValue = paramString3;
/*     */   }
/*     */   
/*     */   public String getURI() {
/*  32 */     return this.URI;
/*     */   }
/*     */   
/*     */   public void setURI(String paramString) {
/*  36 */     this.URI = paramString;
/*     */   }
/*     */   
/*     */   public List<String> getTransforms() {
/*  40 */     return this.transforms;
/*     */   }
/*     */   
/*     */   public void setTransforms(List<String> paramList) {
/*  44 */     this.transforms = paramList;
/*     */   }
/*     */   
/*     */   public void addToTransform(String paramString) {
/*  48 */     if (this.transforms == null)
/*  49 */       this.transforms = new ArrayList<>(); 
/*  50 */     this.transforms.add(paramString);
/*     */   }
/*     */   
/*     */   public String getDigestMethod() {
/*  54 */     return this.digestMethod;
/*     */   }
/*     */   
/*     */   public void setDigestMethod(String paramString) {
/*  58 */     this.digestMethod = paramString;
/*     */   }
/*     */   
/*     */   public String getDigestValue() {
/*  62 */     return this.digestValue;
/*     */   }
/*     */   
/*     */   public void setDigestValue(String paramString) {
/*  66 */     this.digestValue = paramString;
/*     */   }
/*     */   
/*     */   public static SignReference fromContent(Element paramElement) {
/*  70 */     SignReference localSignReference = new SignReference();
/*  71 */     localSignReference.setURI(getAttributeWithRefix(paramElement, "URI"));
/*  72 */     List<Element> localList1 = paramElement.getChildren();
/*  73 */     if (localList1 == null || localList1.size() == 0)
/*  74 */       return localSignReference; 
/*  75 */     Element localElement1 = null;
/*  76 */     for (int i = 0; i < localList1.size(); i++) {
/*  77 */       localElement1 = localList1.get(i);
/*  78 */       if ("Transforms".equals(localElement1.getName())) {
/*  79 */         List<Element> localList2 = localElement1.getChildren();
/*  80 */         if (localList2 != null && localList2.size() != 0) {
/*  81 */           Element localElement2 = null;
/*  82 */           for (int j = 0; j < localList2.size(); j++) {
/*  83 */             localElement2 = localList2.get(j);
/*  84 */             if ("Transform".equals(localElement2.getName()))
/*     */             {
/*  86 */               localSignReference.addToTransform(getAttributeWithRefix(localElement2, "Algorithm")); } 
/*     */           } 
/*     */         } 
/*  89 */       } else if ("DigestMethod".equals(localElement1.getName())) {
/*  90 */         localSignReference.setDigestMethod(getAttributeWithRefix(localElement1, "Algorithm"));
/*     */       }
/*  92 */       else if ("DigestValue".equals(localElement1.getName())) {
/*     */         
/*  94 */         localSignReference.setDigestValue(localElement1.getText());
/*     */       } 
/*     */     } 
/*  97 */     return localSignReference;
/*     */   }
/*     */   
/*     */   public void accumulate(Element paramElement) {
/* 101 */     paramElement.setAttribute("URI", Strings.nullToEmpty(this.URI));
/* 102 */     if (this.transforms != null && !this.transforms.isEmpty()) {
/* 103 */       Element element = accumulateWithoutPrefix(paramElement, "Transforms");
/* 104 */       Iterator<String> localIterator = this.transforms.iterator();
/* 105 */       while (localIterator.hasNext()) {
/* 106 */         String str = localIterator.next();
/* 107 */         Element localElement2 = accumulateWithoutPrefix(element, "Transform");
/* 108 */         accumulateAttWithoutPrefix(localElement2, "Algorithm", str);
/*     */       } 
/*     */     } 
/* 111 */     Element localElement1 = accumulateWithoutPrefix(paramElement, "DigestMethod");
/* 112 */     accumulateAttWithoutPrefix(localElement1, "Algorithm", this.digestMethod);
/* 113 */     accumulateWithoutPrefix(paramElement, "DigestValue", this.digestValue);
/*     */   }
/*     */   
/*     */   public String toString() {
/* 117 */     return Objects.toStringHelper(getClass()).add("URI", this.URI).add("Transforms", this.transforms)
/* 118 */       .add("DigestMethod Algorithm", this.digestMethod).add("DigestValue", this.digestValue).toString();
/*     */   }
/*     */ }


/* Location:              G:\BCY_task\2024\3.DTCB_LGSP\4.VNPT_Adapter\EdXML102-2.0.0.jar!\com\vnpt\xml\base\header\SignReference.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */