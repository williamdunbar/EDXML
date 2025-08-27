/*    */ package com.vnpt.xml.base.header;
/*    */ 
/*    */ import com.vnpt.xml.base.BaseElement;
/*    */ import java.util.ArrayList;
/*    */ import java.util.Iterator;
/*    */ import java.util.List;
/*    */ import org.jdom2.Element;
/*    */ 
/*    */ 
/*    */ public class BaseMessageHeader
/*    */   extends BaseElement
/*    */   implements IMessageHeader
/*    */ {
/*    */   private Organization from;
/*    */   private List<Organization> toes;
/*    */   private String subject;
/*    */   private List<ResponseFor> responseFors;
/*    */   
/*    */   public Organization getFrom() {
/* 20 */     return this.from;
/*    */   }
/*    */   
/*    */   public List<ResponseFor> getResponseFors() {
/* 24 */     return this.responseFors;
/*    */   }
/*    */   
/*    */   public void setResponseFors(List<ResponseFor> responseFors) {
/* 28 */     this.responseFors = responseFors;
/*    */   }
/*    */   
/*    */   public void setFrom(Organization paramOrganization) {
/* 32 */     this.from = paramOrganization;
/*    */   }
/*    */   
/*    */   public List<Organization> getToes() {
/* 36 */     return this.toes;
/*    */   }
/*    */   
/*    */   public void setToes(List<Organization> paramList) {
/* 40 */     this.toes = paramList;
/*    */   }
/*    */   
/*    */   public void addTo(Organization paramOrganization) {
/* 44 */     if (this.toes == null)
/* 45 */       this.toes = new ArrayList<>(); 
/* 46 */     this.toes.add(paramOrganization);
/*    */   }
/*    */   
/*    */   public String getSubject() {
/* 50 */     return this.subject;
/*    */   }
/*    */   
/*    */   public void setSubject(String paramString) {
/* 54 */     this.subject = paramString;
/*    */   }
/*    */   
/*    */   public BaseMessageHeader fromContent(Element paramElement) {
/* 58 */     BaseMessageHeader localBaseMessageHeader = new BaseMessageHeader();
/* 59 */     List localList = paramElement.getChildren();
/* 60 */     if (localList == null || localList.size() == 0)
/* 61 */       return localBaseMessageHeader; 
/* 62 */     Iterator<Element> localIterator = localList.iterator();
/* 63 */     while (localIterator.hasNext()) {
/* 64 */       Element localElement = localIterator.next();
/* 65 */       if ("From".equals(localElement.getName()))
/* 66 */         localBaseMessageHeader.setFrom(Organization.fromContent(localElement)); 
/* 67 */       if ("To".equals(localElement.getName()))
/* 68 */         localBaseMessageHeader.addTo(Organization.fromContent(localElement)); 
/* 69 */       if ("Subject".equals(localElement.getName()))
/* 70 */         localBaseMessageHeader.setSubject(localElement.getText()); 
/*    */     } 
/* 72 */     return localBaseMessageHeader;
/*    */   }
/*    */   
/*    */   public void accumulate(Element paramElement) {
/* 76 */     Element localElement = accumulate(paramElement, "MessageHeader");
/* 77 */     accumulate(localElement, this.from, "From");
/* 78 */     Iterator<Organization> localIterator = this.toes.iterator();
/* 79 */     while (localIterator.hasNext()) {
/* 80 */       Organization localOrganization = localIterator.next();
/* 81 */       accumulate(localElement, localOrganization, "To");
/*    */     } 
/* 83 */     accumulate(localElement, "Subject", this.subject);
/*    */   }
/*    */ }


/* Location:              G:\BCY_task\2024\3.DTCB_LGSP\4.VNPT_Adapter\EdXML102-2.0.0.jar!\com\vnpt\xml\base\header\BaseMessageHeader.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */