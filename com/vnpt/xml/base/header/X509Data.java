/*    */ package com.vnpt.xml.base.header;
/*    */ 
/*    */ import com.google.common.base.Objects;
/*    */ import com.vnpt.xml.base.BaseElement;
/*    */ import com.vnpt.xml.base.util.BaseXmlUtils;
/*    */ import org.jdom2.Element;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class X509Data
/*    */   extends BaseElement
/*    */ {
/*    */   private String x509SubjectName;
/*    */   private String x509Certificate;
/*    */   
/*    */   public X509Data() {}
/*    */   
/*    */   public X509Data(String paramString1, String paramString2) {
/* 20 */     this.x509SubjectName = paramString1;
/* 21 */     this.x509Certificate = paramString2;
/*    */   }
/*    */   
/*    */   public String getX509SubjectName() {
/* 25 */     return this.x509SubjectName;
/*    */   }
/*    */   
/*    */   public void setX509SubjectName(String paramString) {
/* 29 */     this.x509SubjectName = paramString;
/*    */   }
/*    */   
/*    */   public String getX509Certificate() {
/* 33 */     return this.x509Certificate;
/*    */   }
/*    */   
/*    */   public void setX509Certificate(String paramString) {
/* 37 */     this.x509Certificate = paramString;
/*    */   }
/*    */   
/*    */   public static X509Data fromContent(Element paramElement) {
/* 41 */     return new X509Data(BaseXmlUtils.getString(paramElement, "X509SubjectName"), 
/* 42 */         BaseXmlUtils.getString(paramElement, "X509Certificate"));
/*    */   }
/*    */   
/*    */   public void accumulate(Element paramElement) {
/* 46 */     accumulateWithoutPrefix(paramElement, "X509SubjectName", this.x509SubjectName);
/* 47 */     accumulateWithoutPrefix(paramElement, "X509Certificate", this.x509Certificate);
/*    */   }
/*    */   
/*    */   public String toString() {
/* 51 */     return Objects.toStringHelper(getClass()).add("X509SubjectName", this.x509SubjectName)
/* 52 */       .add("X509Certificate", this.x509Certificate).toString();
/*    */   }
/*    */ }


/* Location:              G:\BCY_task\2024\3.DTCB_LGSP\4.VNPT_Adapter\EdXML102-2.0.0.jar!\com\vnpt\xml\base\header\X509Data.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */