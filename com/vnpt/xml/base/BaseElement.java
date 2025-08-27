/*    */ package com.vnpt.xml.base;
/*    */ 
/*    */ import com.google.common.base.Strings;
/*    */ import org.jdom2.Attribute;
/*    */ import org.jdom2.Content;
/*    */ import org.jdom2.Element;
/*    */ 
/*    */ public abstract class BaseElement {
/*    */   public static final String PREFIX = "edXML";
/*    */   public static final String NAMESPACE_URI = "http://www.mic.gov.vn/TBT/QCVN_102_2016";
/*    */   
/*    */   public abstract void accumulate(Element paramElement);
/*    */   
/*    */   protected Element accumulate(Element paramElement, String paramString) {
/* 15 */     Element localElement = new Element(paramString, "edXML", "http://www.mic.gov.vn/TBT/QCVN_102_2016");
/* 16 */     paramElement.addContent((Content)localElement);
/* 17 */     return localElement;
/*    */   }
/*    */   
/*    */   protected Element accumulate(Element paramElement, String paramString1, String paramString2) {
/* 21 */     if (Strings.isNullOrEmpty(paramString2))
/* 22 */       return null; 
/* 23 */     Element localElement = new Element(paramString1, "edXML", "http://www.mic.gov.vn/TBT/QCVN_102_2016");
/* 24 */     localElement.setText(paramString2);
/* 25 */     paramElement.addContent((Content)localElement);
/* 26 */     return localElement;
/*    */   }
/*    */   
/*    */   protected Element accumulateWithoutPrefix(Element paramElement, String paramString1, String paramString2) {
/* 30 */     if (Strings.isNullOrEmpty(paramString2))
/* 31 */       return null; 
/* 32 */     Element localElement = new Element(paramString1, "http://www.mic.gov.vn/TBT/QCVN_102_2016");
/* 33 */     localElement.setText(paramString2);
/* 34 */     paramElement.addContent((Content)localElement);
/* 35 */     return localElement;
/*    */   }
/*    */   
/*    */   protected Element accumulateWithoutPrefix(Element paramElement, String paramString) {
/* 39 */     Element localElement = new Element(paramString, "http://www.mic.gov.vn/TBT/QCVN_102_2016");
/* 40 */     paramElement.addContent((Content)localElement);
/* 41 */     return localElement;
/*    */   }
/*    */   
/*    */   protected Element accumulate(Element paramElement, String paramString, int paramInt) {
/* 45 */     if (paramInt < 0)
/* 46 */       return null; 
/* 47 */     Element localElement = new Element(paramString, "edXML", "http://www.mic.gov.vn/TBT/QCVN_102_2016");
/* 48 */     localElement.setText(String.valueOf(paramInt));
/* 49 */     paramElement.addContent((Content)localElement);
/* 50 */     return localElement;
/*    */   }
/*    */   
/*    */   protected void accumulate(Element paramElement, BaseElement paramBaseElement, String paramString) {
/* 54 */     if (paramBaseElement == null)
/*    */       return; 
/* 56 */     if (!Strings.isNullOrEmpty(paramString))
/* 57 */       paramElement = accumulate(paramElement, paramString); 
/* 58 */     paramBaseElement.accumulate(paramElement);
/*    */   }
/*    */   
/*    */   protected void accumulateAttribute(Element paramElement, String paramString1, String paramString2) {
/* 62 */     if (Strings.isNullOrEmpty(paramString2))
/*    */       return; 
/* 64 */     paramElement.setAttribute(paramString1, paramString2);
/*    */   }
/*    */   
/*    */   protected void accumulateAttWithoutPrefix(Element paramElement, String paramString1, String paramString2) {
/* 68 */     if (Strings.isNullOrEmpty(paramString2))
/*    */       return; 
/* 70 */     paramElement.setAttribute(paramString1, paramString2);
/*    */   }
/*    */   
/*    */   protected static String getAttribute(Element paramElement, String paramString) {
/* 74 */     Attribute localAttribute = paramElement.getAttribute("edXML:" + paramString);
/* 75 */     return (localAttribute == null) ? null : localAttribute.getValue();
/*    */   }
/*    */   
/*    */   protected static String getAttributeWithRefix(Element paramElement, String paramString) {
/* 79 */     Attribute localAttribute = paramElement.getAttribute(paramString);
/* 80 */     return (localAttribute == null) ? null : localAttribute.getValue();
/*    */   }
/*    */ }


/* Location:              G:\BCY_task\2024\3.DTCB_LGSP\4.VNPT_Adapter\EdXML102-2.0.0.jar!\com\vnpt\xml\base\BaseElement.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */