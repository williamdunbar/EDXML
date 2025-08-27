/*    */ package com.vnpt.xml.base.header;
/*    */ 
/*    */ import com.google.common.base.Objects;
/*    */ import com.vnpt.xml.base.BaseElement;
/*    */ import java.util.ArrayList;
/*    */ import java.util.Iterator;
/*    */ import java.util.List;
/*    */ import org.jdom2.Element;
/*    */ 
/*    */ public class BussinessDocumentInfo
/*    */   extends BaseElement
/*    */ {
/*    */   private String documentInfo;
/*    */   private String documentReceiver;
/*    */   private List<ReceiverList> receiverList;
/*    */   
/*    */   public String getdocumentInfo() {
/* 18 */     return this.documentInfo;
/*    */   }
/*    */   
/*    */   public void setdocumentInfo(String paramString) {
/* 22 */     this.documentInfo = paramString;
/*    */   }
/*    */   
/*    */   public List<ReceiverList> getreceiverList() {
/* 26 */     return this.receiverList;
/*    */   }
/*    */   
/*    */   public void setreceiverList(List<ReceiverList> receiverList) {
/* 30 */     this.receiverList = receiverList;
/*    */   }
/*    */   
/*    */   public void addreceiverList(ReceiverList paramreceiverList) {
/* 34 */     if (this.receiverList == null)
/* 35 */       this.receiverList = new ArrayList<>(); 
/* 36 */     this.receiverList.add(paramreceiverList);
/*    */   }
/*    */   
/*    */   public String getdocumentReceiver() {
/* 40 */     return this.documentReceiver;
/*    */   }
/*    */   
/*    */   public void setdocumentReceiver(String documentReceiver) {
/* 44 */     this.documentReceiver = documentReceiver;
/*    */   }
/*    */   
/*    */   public static BussinessDocumentInfo fromContent(Element paramElement) {
/* 48 */     BussinessDocumentInfo localBussinessDocumentInfo = new BussinessDocumentInfo();
/* 49 */     List localList = paramElement.getChildren();
/* 50 */     if (localList == null || localList.size() == 0)
/* 51 */       return localBussinessDocumentInfo; 
/* 52 */     Iterator<Element> localIterator = localList.iterator();
/* 53 */     while (localIterator.hasNext()) {
/* 54 */       Element localElement = localIterator.next();
/* 55 */       if ("DocumentInfo".equals(localElement.getName()))
/* 56 */         localBussinessDocumentInfo.setdocumentInfo(localElement.getText()); 
/* 57 */       if ("DocumentReceiver".equals(localElement.getName()))
/* 58 */         localBussinessDocumentInfo.setdocumentReceiver(localElement.getText()); 
/* 59 */       if ("ReceiverList".equals(localElement.getName()))
/* 60 */         localBussinessDocumentInfo.addreceiverList(ReceiverList.fromContent(localElement)); 
/*    */     } 
/* 62 */     return localBussinessDocumentInfo;
/*    */   }
/*    */   
/*    */   public void accumulate(Element paramElement) {
/* 66 */     Element localElement = accumulate(paramElement, "BussinessDocumentInfo");
/* 67 */     accumulate(localElement, "DocumentInfo", this.documentInfo);
/* 68 */     accumulate(localElement, "DocumentReceiver", this.documentReceiver);
/* 69 */     if (this.receiverList == null || this.receiverList.isEmpty())
/*    */       return; 
/* 71 */     Iterator<ReceiverList> localIterator2 = this.receiverList.iterator();
/* 72 */     while (localIterator2.hasNext()) {
/* 73 */       ReceiverList localreceiverList = localIterator2.next();
/* 74 */       localreceiverList.accumulate(localElement);
/*    */     } 
/*    */   }
/*    */   
/*    */   public String toString() {
/* 79 */     return Objects.toStringHelper(getClass()).add("DocumentInfo", this.documentInfo)
/* 80 */       .add("DocumentReceiver", this.documentReceiver).add("ReceiverList", this.receiverList)
/* 81 */       .toString();
/*    */   }
/*    */ }


/* Location:              G:\BCY_task\2024\3.DTCB_LGSP\4.VNPT_Adapter\EdXML102-2.0.0.jar!\com\vnpt\xml\base\header\BussinessDocumentInfo.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */