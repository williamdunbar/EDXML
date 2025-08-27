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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class OrganIdList
/*    */   extends BaseElement
/*    */ {
/*    */   private List<String> organId;
/*    */   
/*    */   public List<String> getOrganId() {
/* 21 */     return this.organId;
/*    */   }
/*    */   public void setOrganId(List<String> organId) {
/* 24 */     this.organId = organId;
/*    */   }
/*    */   public void addOrganId(String paramOrganId) {
/* 27 */     if (this.organId == null)
/* 28 */       this.organId = new ArrayList<>(); 
/* 29 */     this.organId.add(paramOrganId);
/*    */   }
/*    */   public static OrganIdList fromContent(Element paramElement) {
/* 32 */     OrganIdList localOrganIdList = new OrganIdList();
/* 33 */     List localList = paramElement.getChildren();
/* 34 */     if (localList == null || localList.size() == 0)
/* 35 */       return localOrganIdList; 
/* 36 */     Iterator<Element> localIterator = localList.iterator();
/* 37 */     while (localIterator.hasNext()) {
/* 38 */       Element localElement = localIterator.next();
/* 39 */       if ("OrganId".equals(localElement.getName()))
/* 40 */         localOrganIdList.addOrganId(localElement.getText()); 
/*    */     } 
/* 42 */     return localOrganIdList;
/*    */   }
/*    */   
/*    */   public void accumulate(Element paramElement) {
/* 46 */     Iterator<String> localIterator = this.organId.iterator();
/* 47 */     while (localIterator.hasNext()) {
/* 48 */       String str = localIterator.next();
/* 49 */       accumulate(paramElement, "OrganId", str);
/*    */     } 
/*    */   }
/*    */   
/*    */   public String toString() {
/* 54 */     return Objects.toStringHelper(getClass()).add("OrganIdList", this.organId)
/* 55 */       .toString();
/*    */   }
/*    */ }


/* Location:              G:\BCY_task\2024\3.DTCB_LGSP\4.VNPT_Adapter\EdXML102-2.0.0.jar!\com\vnpt\xml\base\header\OrganIdList.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */