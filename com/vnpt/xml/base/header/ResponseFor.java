/*    */ package com.vnpt.xml.base.header;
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
/*    */ 
/*    */ public class ResponseFor
/*    */   extends BaseElement
/*    */ {
/*    */   private String organId;
/*    */   private String code;
/*    */   private Date promulgationDate;
/*    */   private String documentId;
/*    */   
/*    */   public ResponseFor() {}
/*    */   
/*    */   public ResponseFor(String paramString1, String paramString2, Date paramDate) {
/* 24 */     this.organId = paramString1;
/* 25 */     this.code = paramString2;
/* 26 */     this.promulgationDate = paramDate;
/*    */   }
/*    */   
/*    */   public ResponseFor(String paramString1, String paramString2, Date paramDate, String paramString3) {
/* 30 */     this.organId = paramString1;
/* 31 */     this.code = paramString2;
/* 32 */     this.promulgationDate = paramDate;
/* 33 */     this.documentId = paramString3;
/*    */   }
/*    */   
/*    */   public String getOrganId() {
/* 37 */     return this.organId;
/*    */   }
/*    */   
/*    */   public void setOrganId(String paramString) {
/* 41 */     this.organId = paramString;
/*    */   }
/*    */   
/*    */   public String getCode() {
/* 45 */     return this.code;
/*    */   }
/*    */   
/*    */   public void setCode(String paramString) {
/* 49 */     this.code = paramString;
/*    */   }
/*    */   
/*    */   public Date getPromulgationDate() {
/* 53 */     return this.promulgationDate;
/*    */   }
/*    */   
/*    */   public void setPromulgationDate(Date paramDate) {
/* 57 */     this.promulgationDate = paramDate;
/*    */   }
/*    */   
/*    */   public String getDocumentId() {
/* 61 */     return this.documentId;
/*    */   }
/*    */   
/*    */   public void setDocumentId(String paramString) {
/* 65 */     this.documentId = paramString;
/*    */   }
/*    */   
/*    */   public static ResponseFor fromContent(Element paramElement) {
/* 69 */     return new ResponseFor(BaseXmlUtils.getString(paramElement, "OrganId"), 
/* 70 */         BaseXmlUtils.getString(paramElement, "Code"), 
/* 71 */         DateUtils.parse(BaseXmlUtils.getString(paramElement, "PromulgationDate")), 
/* 72 */         BaseXmlUtils.getString(paramElement, "DocumentId"));
/*    */   }
/*    */   
/*    */   public void accumulate(Element paramElement) {
/* 76 */     Element localElement = accumulate(paramElement, "ResponseFor");
/* 77 */     accumulate(localElement, "OrganId", this.organId);
/* 78 */     accumulate(localElement, "Code", this.code);
/* 79 */     accumulate(localElement, "DocumentId", this.documentId);
/* 80 */     accumulate(localElement, "PromulgationDate", DateUtils.format(this.promulgationDate));
/*    */   }
/*    */   
/*    */   public String toString() {
/* 84 */     return Objects.toStringHelper(getClass()).add("OrganId", this.organId).add("Code", this.code)
/* 85 */       .add("DocumentId", this.documentId).add("PromulgationDate", this.promulgationDate).toString();
/*    */   }
/*    */ }


/* Location:              G:\BCY_task\2024\3.DTCB_LGSP\4.VNPT_Adapter\EdXML102-2.0.0.jar!\com\vnpt\xml\base\header\ResponseFor.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */