/*    */ package com.vnpt.xml.base.header;
/*    */ 
/*    */ import com.google.common.base.Objects;
/*    */ import com.vnpt.xml.base.BaseElement;
/*    */ import com.vnpt.xml.base.util.DateUtils;
/*    */ import java.util.Date;
/*    */ import java.util.Iterator;
/*    */ import java.util.List;
/*    */ import org.jdom2.Element;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class TraceHeader
/*    */   extends BaseElement
/*    */ {
/*    */   private String organId;
/*    */   private Date timestamp;
/*    */   
/*    */   public TraceHeader() {}
/*    */   
/*    */   public TraceHeader(String paramString, Date paramDate) {
/* 22 */     this.organId = paramString;
/* 23 */     this.timestamp = paramDate;
/*    */   }
/*    */   public String getOrganId() {
/* 26 */     return this.organId;
/*    */   }
/*    */   
/*    */   public void setOrganId(String paramString) {
/* 30 */     this.organId = paramString;
/*    */   }
/*    */   
/*    */   public Date getTimestamp() {
/* 34 */     return this.timestamp;
/*    */   }
/*    */   
/*    */   public void setTimestamp(Date paramDate) {
/* 38 */     this.timestamp = paramDate;
/*    */   }
/*    */   
/*    */   public static TraceHeader fromContent(Element paramElement) {
/* 42 */     TraceHeader localTraceHeader = new TraceHeader();
/* 43 */     List localList = paramElement.getChildren();
/* 44 */     if (localList == null || localList.size() == 0)
/* 45 */       return localTraceHeader; 
/* 46 */     Iterator<Element> localIterator = localList.iterator();
/* 47 */     while (localIterator.hasNext()) {
/* 48 */       Element localElement = localIterator.next();
/* 49 */       if ("OrganId".equals(localElement.getName()))
/* 50 */         localTraceHeader.setOrganId(localElement.getText()); 
/* 51 */       if ("Timestamp".equals(localElement.getName()))
/* 52 */         localTraceHeader.setTimestamp(DateUtils.parse(localElement.getText(), "yyyy/MM/dd HH:mm:ss")); 
/*    */     } 
/* 54 */     return localTraceHeader;
/*    */   }
/*    */   
/*    */   public void accumulate(Element paramElement) {
/* 58 */     Element localElement = accumulate(paramElement, "TraceHeader");
/* 59 */     accumulate(localElement, "OrganId", this.organId);
/* 60 */     accumulate(localElement, "Timestamp", DateUtils.format(this.timestamp, "yyyy/MM/dd HH:mm:ss"));
/*    */   }
/*    */   
/*    */   public String toString() {
/* 64 */     return Objects.toStringHelper(getClass()).add("OrganId", this.organId).add("Timestamp", this.timestamp)
/* 65 */       .toString();
/*    */   }
/*    */ }


/* Location:              G:\BCY_task\2024\3.DTCB_LGSP\4.VNPT_Adapter\EdXML102-2.0.0.jar!\com\vnpt\xml\base\header\TraceHeader.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */