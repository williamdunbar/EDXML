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
/*    */ public class ReplacementInfoList
/*    */   extends BaseElement
/*    */ {
/*    */   private List<ReplacementInfo> replacementInfo;
/*    */   
/*    */   public List<ReplacementInfo> getReplacementInfo() {
/* 17 */     return this.replacementInfo;
/*    */   }
/*    */   
/*    */   public void setReplacementInfo(List<ReplacementInfo> replacementInfo) {
/* 21 */     this.replacementInfo = replacementInfo;
/*    */   }
/*    */   
/*    */   public void addReplacementInfo(ReplacementInfo paramreplacementInfo) {
/* 25 */     if (this.replacementInfo == null)
/* 26 */       this.replacementInfo = new ArrayList<>(); 
/* 27 */     this.replacementInfo.add(paramreplacementInfo);
/*    */   }
/*    */   
/*    */   public static ReplacementInfoList fromContent(Element paramElement) {
/* 31 */     ReplacementInfoList localTraceHeaderList = new ReplacementInfoList();
/* 32 */     List localList = paramElement.getChildren();
/* 33 */     if (localList == null || localList.size() == 0)
/* 34 */       return localTraceHeaderList; 
/* 35 */     Iterator<Element> localIterator = localList.iterator();
/* 36 */     while (localIterator.hasNext()) {
/* 37 */       Element localElement = localIterator.next();
/* 38 */       if ("ReplacementInfo".equals(localElement.getName()))
/* 39 */         localTraceHeaderList.addReplacementInfo(ReplacementInfo.fromContent(localElement)); 
/*    */     } 
/* 41 */     return localTraceHeaderList;
/*    */   }
/*    */   
/*    */   public void accumulate(Element paramElement) {
/* 45 */     Element localElement = accumulate(paramElement, "ReplacementInfoList");
/* 46 */     if (this.replacementInfo == null || this.replacementInfo.isEmpty())
/*    */       return; 
/* 48 */     Iterator<ReplacementInfo> localIterator2 = this.replacementInfo.iterator();
/* 49 */     while (localIterator2.hasNext()) {
/* 50 */       ReplacementInfo localreplacementInfo = localIterator2.next();
/* 51 */       localreplacementInfo.accumulate(localElement);
/*    */     } 
/*    */   }
/*    */   
/*    */   public String toString() {
/* 56 */     return Objects.toStringHelper(getClass()).add("ReplacementInfo", this.replacementInfo).toString();
/*    */   }
/*    */ }


/* Location:              G:\BCY_task\2024\3.DTCB_LGSP\4.VNPT_Adapter\EdXML102-2.0.0.jar!\com\vnpt\xml\base\header\ReplacementInfoList.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */