/*    */ package com.vnpt.xml.base.header;
/*    */ 
/*    */ import com.google.common.base.Objects;
/*    */ import com.vnpt.xml.base.BaseElement;
/*    */ import java.util.Iterator;
/*    */ import java.util.List;
/*    */ import org.jdom2.Element;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ReplacementInfo
/*    */   extends BaseElement
/*    */ {
/*    */   private String documentId;
/*    */   private OrganIdList organIdList;
/*    */   
/*    */   public ReplacementInfo() {}
/*    */   
/*    */   public String getDocumentId() {
/* 21 */     return this.documentId;
/*    */   }
/*    */   
/*    */   public void setDocumentId(String documentId) {
/* 25 */     this.documentId = documentId;
/*    */   }
/*    */   
/*    */   public OrganIdList getOrganIdList() {
/* 29 */     return this.organIdList;
/*    */   }
/*    */   
/*    */   public void setOrganIdList(OrganIdList organIdList) {
/* 33 */     this.organIdList = organIdList;
/*    */   }
/*    */   
/*    */   public ReplacementInfo(String paramString, OrganIdList paramOrganIdList) {
/* 37 */     this.documentId = paramString;
/* 38 */     this.organIdList = paramOrganIdList;
/*    */   }
/*    */   
/*    */   public static ReplacementInfo fromContent(Element paramElement) {
/* 42 */     ReplacementInfo localReplacementInfo = new ReplacementInfo();
/* 43 */     List localList = paramElement.getChildren();
/* 44 */     if (localList == null || localList.size() == 0)
/* 45 */       return localReplacementInfo; 
/* 46 */     Iterator<Element> localIterator = localList.iterator();
/* 47 */     while (localIterator.hasNext()) {
/* 48 */       Element localElement = localIterator.next();
/* 49 */       if ("DocumentId".equals(localElement.getName()))
/* 50 */         localReplacementInfo.setDocumentId(localElement.getText()); 
/* 51 */       if ("OrganIdList".equals(localElement.getName()))
/* 52 */         localReplacementInfo.setOrganIdList(OrganIdList.fromContent(localElement)); 
/*    */     } 
/* 54 */     return localReplacementInfo;
/*    */   }
/*    */   
/*    */   public void accumulate(Element paramElement) {
/* 58 */     Element localElement = accumulate(paramElement, "ReplacementInfo");
/* 59 */     accumulate(localElement, "DocumentId", this.documentId);
/* 60 */     accumulate(localElement, this.organIdList, "OrganIdList");
/*    */   }
/*    */   
/*    */   public String toString() {
/* 64 */     return Objects.toStringHelper(getClass()).add("DocumentId", this.documentId).add("OrganIdList", this.organIdList)
/* 65 */       .toString();
/*    */   }
/*    */ }


/* Location:              G:\BCY_task\2024\3.DTCB_LGSP\4.VNPT_Adapter\EdXML102-2.0.0.jar!\com\vnpt\xml\base\header\ReplacementInfo.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */