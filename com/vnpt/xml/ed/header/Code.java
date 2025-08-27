/*    */ package com.vnpt.xml.ed.header;
/*    */ 
/*    */ import com.google.common.base.Strings;
/*    */ import com.vnpt.xml.base.BaseElement;
/*    */ import com.vnpt.xml.base.util.BaseXmlUtils;
/*    */ import org.jdom2.Element;
/*    */ 
/*    */ 
/*    */ public class Code
/*    */   extends BaseElement
/*    */ {
/*    */   private String codeNumber;
/*    */   private String codeNotation;
/*    */   
/*    */   public Code() {}
/*    */   
/*    */   public Code(String paramString1, String paramString2) {
/* 18 */     this.codeNumber = paramString1;
/* 19 */     this.codeNotation = paramString2;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getCodeNumber() {
/* 24 */     return this.codeNumber;
/*    */   }
/*    */ 
/*    */   
/*    */   public void setCodeNumber(String paramString) {
/* 29 */     this.codeNumber = paramString;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getCodeNotation() {
/* 34 */     return this.codeNotation;
/*    */   }
/*    */ 
/*    */   
/*    */   public void setCodeNotation(String paramString) {
/* 39 */     this.codeNotation = paramString;
/*    */   }
/*    */ 
/*    */   
/*    */   public static Code fromContent(Element paramElement) {
/* 44 */     return new Code(BaseXmlUtils.getString(paramElement, "CodeNumber"), BaseXmlUtils.getString(paramElement, "CodeNotation"));
/*    */   }
/*    */ 
/*    */   
/*    */   public void accumulate(Element paramElement) {
/* 49 */     Element localElement = accumulate(paramElement, "Code");
/* 50 */     accumulate(localElement, "CodeNumber", this.codeNumber);
/* 51 */     accumulate(localElement, "CodeNotation", this.codeNotation);
/*    */   }
/*    */ 
/*    */   
/*    */   public String toString() {
/* 56 */     if (Strings.isNullOrEmpty(this.codeNumber)) {
/* 57 */       return this.codeNotation;
/*    */     }
/* 59 */     if (Strings.isNullOrEmpty(this.codeNotation)) {
/* 60 */       return this.codeNumber;
/*    */     }
/* 62 */     String str = "/" + this.codeNotation;
/* 63 */     return String.valueOf(this.codeNumber) + str;
/*    */   }
/*    */ }


/* Location:              G:\BCY_task\2024\3.DTCB_LGSP\4.VNPT_Adapter\EdXML102-2.0.0.jar!\com\vnpt\xml\ed\header\Code.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */