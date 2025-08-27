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
/*    */ public class Receiver
/*    */   extends BaseElement
/*    */ {
/*    */   private String organId;
/*    */   private String receiverType;
/*    */   
/*    */   public Receiver() {}
/*    */   
/*    */   public String getReceiverType() {
/* 21 */     return this.receiverType;
/*    */   }
/*    */   
/*    */   public void setReceiverType(String receiverType) {
/* 25 */     this.receiverType = receiverType;
/*    */   }
/*    */   
/*    */   public Receiver(String paramString, String paramString1) {
/* 29 */     this.organId = paramString;
/* 30 */     this.receiverType = paramString1;
/*    */   }
/*    */   public String getOrganId() {
/* 33 */     return this.organId;
/*    */   }
/*    */   
/*    */   public void setOrganId(String paramString) {
/* 37 */     this.organId = paramString;
/*    */   }
/*    */   
/*    */   public String getreceiverType() {
/* 41 */     return this.receiverType;
/*    */   }
/*    */   
/*    */   public void setreceiverType(String paramString) {
/* 45 */     this.receiverType = paramString;
/*    */   }
/*    */   
/*    */   public static Receiver fromContent(Element paramElement) {
/* 49 */     Receiver localTraceHeader = new Receiver();
/* 50 */     List localList = paramElement.getChildren();
/* 51 */     if (localList == null || localList.size() == 0)
/* 52 */       return localTraceHeader; 
/* 53 */     Iterator<Element> localIterator = localList.iterator();
/* 54 */     while (localIterator.hasNext()) {
/* 55 */       Element localElement = localIterator.next();
/* 56 */       if ("OrganId".equals(localElement.getName()))
/* 57 */         localTraceHeader.setOrganId(localElement.getText()); 
/* 58 */       if ("ReceiverType".equals(localElement.getName()))
/* 59 */         localTraceHeader.setreceiverType(localElement.getText()); 
/*    */     } 
/* 61 */     return localTraceHeader;
/*    */   }
/*    */   
/*    */   public void accumulate(Element paramElement) {
/* 65 */     Element localElement = accumulate(paramElement, "Receiver");
/* 66 */     accumulate(localElement, "OrganId", this.organId);
/* 67 */     accumulate(localElement, "ReceiverType", this.receiverType);
/*    */   }
/*    */   
/*    */   public String toString() {
/* 71 */     return Objects.toStringHelper(getClass()).add("OrganId", this.organId).add("ReceiverType", this.receiverType)
/* 72 */       .toString();
/*    */   }
/*    */ }


/* Location:              G:\BCY_task\2024\3.DTCB_LGSP\4.VNPT_Adapter\EdXML102-2.0.0.jar!\com\vnpt\xml\base\header\Receiver.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */