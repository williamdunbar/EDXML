/*    */ package com.vnpt.xml.base.header;
/*    */ 
/*    */ import com.vnpt.xml.base.util.DateUtils;
/*    */ import java.util.Date;
/*    */ import org.jdom2.Element;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class Feedback
/*    */   extends ResponseFor
/*    */ {
/*    */   public Feedback() {}
/*    */   
/*    */   public Feedback(String paramString1, String paramString2, Date paramDate) {
/* 15 */     super(paramString1, paramString2, paramDate);
/*    */   }
/*    */   
/*    */   public Feedback(String paramString1, String paramString2, Date paramDate, String paramString3) {
/* 19 */     super(paramString1, paramString2, paramDate, paramString3);
/*    */   }
/*    */   
/*    */   public void accumulate(Element paramElement) {
/* 23 */     Element localElement = accumulate(paramElement, "Feedback");
/* 24 */     accumulate(localElement, "OrganId", getOrganId());
/* 25 */     accumulate(localElement, "Code", getCode());
/* 26 */     accumulate(localElement, "DocumentId", getDocumentId());
/* 27 */     accumulate(localElement, "PromulgationDate", DateUtils.format(getPromulgationDate()));
/*    */   }
/*    */ }


/* Location:              G:\BCY_task\2024\3.DTCB_LGSP\4.VNPT_Adapter\EdXML102-2.0.0.jar!\com\vnpt\xml\base\header\Feedback.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */