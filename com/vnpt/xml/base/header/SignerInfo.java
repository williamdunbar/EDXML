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
/*    */ public class SignerInfo
/*    */   extends BaseElement
/*    */ {
/*    */   private String competence;
/*    */   private String position;
/*    */   private String fullName;
/*    */   
/*    */   public SignerInfo() {}
/*    */   
/*    */   public SignerInfo(String paramString1, String paramString2, String paramString3) {
/* 21 */     this.competence = paramString1;
/* 22 */     this.position = paramString2;
/* 23 */     this.fullName = paramString3;
/*    */   }
/*    */   
/*    */   public String getCompetence() {
/* 27 */     return this.competence;
/*    */   }
/*    */   
/*    */   public void setCompetence(String paramString) {
/* 31 */     this.competence = paramString;
/*    */   }
/*    */   
/*    */   public String getPosition() {
/* 35 */     return this.position;
/*    */   }
/*    */   
/*    */   public void setPosition(String paramString) {
/* 39 */     this.position = paramString;
/*    */   }
/*    */   
/*    */   public String getFullName() {
/* 43 */     return this.fullName;
/*    */   }
/*    */   
/*    */   public void setFullName(String paramString) {
/* 47 */     this.fullName = paramString;
/*    */   }
/*    */   
/*    */   public static SignerInfo fromContent(Element paramElement) {
/* 51 */     return new SignerInfo(BaseXmlUtils.getString(paramElement, "Competence"), 
/* 52 */         BaseXmlUtils.getString(paramElement, "Position"), BaseXmlUtils.getString(paramElement, "FullName"));
/*    */   }
/*    */   
/*    */   public void accumulate(Element paramElement) {
/* 56 */     Element localElement = accumulate(paramElement, "SignerInfo");
/* 57 */     accumulate(localElement, "Competence", this.competence);
/* 58 */     accumulate(localElement, "Position", this.position);
/* 59 */     accumulate(localElement, "FullName", this.fullName);
/*    */   }
/*    */   
/*    */   public String toString() {
/* 63 */     return Objects.toStringHelper(getClass()).add("Competence", this.competence)
/* 64 */       .add("Position", this.position).add("FullName", this.fullName).toString();
/*    */   }
/*    */ }


/* Location:              G:\BCY_task\2024\3.DTCB_LGSP\4.VNPT_Adapter\EdXML102-2.0.0.jar!\com\vnpt\xml\base\header\SignerInfo.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */