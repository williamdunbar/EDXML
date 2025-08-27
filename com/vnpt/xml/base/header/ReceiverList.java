/*    */ package com.vnpt.xml.base.header;
/*    */ 
/*    */ import com.google.common.base.Objects;
/*    */ import com.vnpt.xml.base.BaseElement;
/*    */ import java.util.ArrayList;
/*    */ import java.util.Iterator;
/*    */ import java.util.List;
/*    */ import org.jdom2.Element;
/*    */ 
/*    */ 
/*    */ public class ReceiverList
/*    */   extends BaseElement
/*    */ {
/*    */   private List<Receiver> receiver;
/*    */   
/*    */   public List<Receiver> getreceiver() {
/* 17 */     return this.receiver;
/*    */   }
/*    */   
/*    */   public List<Receiver> getReceiver() {
/* 21 */     return this.receiver;
/*    */   }
/*    */   
/*    */   public void setReceiver(List<Receiver> paramList) {
/* 25 */     this.receiver = paramList;
/*    */   }
/*    */   public void addReceiver(Receiver paramreceiver) {
/* 28 */     if (this.receiver == null)
/* 29 */       this.receiver = new ArrayList<>(); 
/* 30 */     this.receiver.add(paramreceiver);
/*    */   }
/*    */   public static ReceiverList fromContent(Element paramElement) {
/* 33 */     ReceiverList localreceiverList = new ReceiverList();
/* 34 */     List localList = paramElement.getChildren();
/* 35 */     if (localList == null || localList.size() == 0)
/* 36 */       return localreceiverList; 
/* 37 */     Iterator<Element> localIterator = localList.iterator();
/* 38 */     while (localIterator.hasNext()) {
/* 39 */       Element localElement = localIterator.next();
/* 40 */       if ("Receiver".equals(localElement.getName()))
/* 41 */         localreceiverList.addReceiver(Receiver.fromContent(localElement)); 
/*    */     } 
/* 43 */     return localreceiverList;
/*    */   }
/*    */   
/*    */   public void accumulate(Element paramElement) {
/* 47 */     Element localElement = accumulate(paramElement, "ReceiverList");
/* 48 */     if (this.receiver == null || this.receiver.isEmpty())
/*    */       return; 
/* 50 */     Iterator<Receiver> localIterator = this.receiver.iterator();
/* 51 */     while (localIterator.hasNext()) {
/* 52 */       Receiver localreceiver = localIterator.next();
/* 53 */       localreceiver.accumulate(localElement);
/*    */     } 
/*    */   }
/*    */   
/*    */   public String toString() {
/* 58 */     return Objects.toStringHelper(getClass())
/* 59 */       .add("Receiver", this.receiver)
/* 60 */       .toString();
/*    */   }
/*    */ }


/* Location:              G:\BCY_task\2024\3.DTCB_LGSP\4.VNPT_Adapter\EdXML102-2.0.0.jar!\com\vnpt\xml\base\header\ReceiverList.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */