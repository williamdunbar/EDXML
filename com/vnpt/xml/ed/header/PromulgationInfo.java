/*    */ package com.vnpt.xml.ed.header;
/*    */ 
/*    */ import com.google.common.base.Objects;
/*    */ import com.vnpt.xml.base.BaseElement;
/*    */ import com.vnpt.xml.base.util.BaseXmlUtils;
/*    */ import com.vnpt.xml.base.util.DateUtils;
/*    */ import java.util.Date;
/*    */ import org.jdom2.Element;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class PromulgationInfo
/*    */   extends BaseElement
/*    */ {
/*    */   private String place;
/*    */   private Date promulgationDate;
/*    */   
/*    */   public PromulgationInfo() {}
/*    */   
/*    */   public PromulgationInfo(String paramString, Date paramDate) {
/* 21 */     this.place = paramString;
/* 22 */     this.promulgationDate = paramDate;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getPlace() {
/* 27 */     return this.place;
/*    */   }
/*    */ 
/*    */   
/*    */   public void setPlace(String paramString) {
/* 32 */     this.place = paramString;
/*    */   }
/*    */ 
/*    */   
/*    */   public Date getPromulgationDate() {
/* 37 */     return this.promulgationDate;
/*    */   }
/*    */ 
/*    */   
/*    */   public void setPromulgationDate(Date paramDate) {
/* 42 */     this.promulgationDate = paramDate;
/*    */   }
/*    */ 
/*    */   
/*    */   public static PromulgationInfo fromContent(Element paramElement) {
/* 47 */     return new PromulgationInfo(BaseXmlUtils.getString(paramElement, "Place"), DateUtils.parse(BaseXmlUtils.getString(paramElement, "PromulgationDate")));
/*    */   }
/*    */ 
/*    */   
/*    */   public void accumulate(Element paramElement) {
/* 52 */     Element localElement = accumulate(paramElement, "PromulgationInfo");
/* 53 */     accumulate(localElement, "Place", this.place);
/* 54 */     accumulate(localElement, "PromulgationDate", DateUtils.format(this.promulgationDate));
/*    */   }
/*    */ 
/*    */   
/*    */   public String toString() {
/* 59 */     return Objects.toStringHelper(getClass()).add("Place", this.place).add("PromulgationDate", this.promulgationDate).toString();
/*    */   }
/*    */ }


/* Location:              G:\BCY_task\2024\3.DTCB_LGSP\4.VNPT_Adapter\EdXML102-2.0.0.jar!\com\vnpt\xml\ed\header\PromulgationInfo.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */