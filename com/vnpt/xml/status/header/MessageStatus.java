/*     */ package com.vnpt.xml.status.header;
/*     */ 
/*     */ import com.google.common.base.Objects;
/*     */ import com.vnpt.xml.base.BaseElement;
/*     */ import com.vnpt.xml.base.header.IMessageHeader;
/*     */ import com.vnpt.xml.base.header.Organization;
/*     */ import com.vnpt.xml.base.header.ResponseFor;
/*     */ import com.vnpt.xml.base.header.StaffInfo;
/*     */ import com.vnpt.xml.base.util.DateUtils;
/*     */ import java.util.Date;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import org.jdom2.Element;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class MessageStatus
/*     */   extends BaseElement
/*     */   implements IMessageHeader
/*     */ {
/*     */   private ResponseFor responseFor;
/*     */   private Organization from;
/*     */   private String statusCode;
/*     */   private String description;
/*     */   private Date timestamp;
/*     */   private StaffInfo staffInfo;
/*     */   
/*     */   public MessageStatus() {}
/*     */   
/*     */   public MessageStatus(ResponseFor paramResponseFor, Organization paramOrganization, String paramString1, String paramString2, StaffInfo paramStaffInfo) {
/*  31 */     this.responseFor = paramResponseFor;
/*  32 */     this.from = paramOrganization;
/*  33 */     this.statusCode = paramString1;
/*  34 */     this.description = paramString2;
/*  35 */     this.staffInfo = paramStaffInfo;
/*     */   }
/*     */ 
/*     */   
/*     */   public ResponseFor getResponseFor() {
/*  40 */     return this.responseFor;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setResponseFor(ResponseFor paramResponseFor) {
/*  45 */     this.responseFor = paramResponseFor;
/*     */   }
/*     */ 
/*     */   
/*     */   public Organization getFrom() {
/*  50 */     return this.from;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setFrom(Organization paramOrganization) {
/*  55 */     this.from = paramOrganization;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getStatusCode() {
/*  60 */     return this.statusCode;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setStatusCode(String paramString) {
/*  65 */     this.statusCode = paramString;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getDescription() {
/*  70 */     return this.description;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setDescription(String paramString) {
/*  75 */     this.description = paramString;
/*     */   }
/*     */ 
/*     */   
/*     */   public Date getTimestamp() {
/*  80 */     return this.timestamp;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setTimestamp(Date paramDate) {
/*  85 */     this.timestamp = paramDate;
/*     */   }
/*     */ 
/*     */   
/*     */   public StaffInfo getStaffInfo() {
/*  90 */     return this.staffInfo;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setStaffInfo(StaffInfo paramStaffInfo) {
/*  95 */     this.staffInfo = paramStaffInfo;
/*     */   }
/*     */ 
/*     */   
/*     */   public void accumulate(Element paramElement) {
/* 100 */     Element localElement = accumulate(paramElement, "MessageHeader");
/* 101 */     accumulate(localElement, (BaseElement)this.from, "From");
/* 102 */     accumulate(localElement, (BaseElement)this.responseFor, null);
/* 103 */     accumulate(localElement, (BaseElement)this.staffInfo, null);
/* 104 */     accumulate(localElement, "StatusCode", this.statusCode);
/* 105 */     accumulate(localElement, "Description", this.description);
/* 106 */     accumulate(localElement, "Timestamp", DateUtils.format(this.timestamp, "yyyy/MM/dd HH:mm:ss"));
/*     */   }
/*     */ 
/*     */   
/*     */   public IMessageHeader fromContent(Element paramElement) {
/* 111 */     MessageStatus localMessageStatus = new MessageStatus();
/* 112 */     List localList = paramElement.getChildren();
/* 113 */     if (localList == null || localList.size() == 0) {
/* 114 */       return localMessageStatus;
/*     */     }
/* 116 */     Iterator<Element> localIterator = localList.iterator();
/* 117 */     while (localIterator.hasNext()) {
/*     */       
/* 119 */       Element localElement = localIterator.next();
/* 120 */       if ("ResponseFor".equals(localElement.getName())) {
/* 121 */         localMessageStatus.setResponseFor(ResponseFor.fromContent(localElement)); continue;
/* 122 */       }  if ("From".equals(localElement.getName())) {
/* 123 */         localMessageStatus.setFrom(Organization.fromContent(localElement)); continue;
/* 124 */       }  if ("StatusCode".equals(localElement.getName())) {
/* 125 */         localMessageStatus.setStatusCode(localElement.getTextTrim()); continue;
/* 126 */       }  if ("Description".equals(localElement.getName())) {
/* 127 */         localMessageStatus.setDescription(localElement.getText()); continue;
/* 128 */       }  if ("Timestamp".equals(localElement.getName())) {
/* 129 */         localMessageStatus.setTimestamp(DateUtils.parse(localElement.getTextTrim(), "yyyy/MM/dd HH:mm:ss")); continue;
/* 130 */       }  if ("StaffInfo".equals(localElement.getName())) {
/* 131 */         localMessageStatus.setStaffInfo(StaffInfo.fromNode(localElement));
/*     */       }
/*     */     } 
/* 134 */     return localMessageStatus;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 139 */     return Objects.toStringHelper(getClass()).add("ResponseFor", this.responseFor).add("From", this.from).add("StatusCode", this.statusCode).add("Description", this.description).add("Timestamp", this.timestamp).add("StaffInfo", this.staffInfo).toString();
/*     */   }
/*     */ }


/* Location:              G:\BCY_task\2024\3.DTCB_LGSP\4.VNPT_Adapter\EdXML102-2.0.0.jar!\com\vnpt\xml\status\header\MessageStatus.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */