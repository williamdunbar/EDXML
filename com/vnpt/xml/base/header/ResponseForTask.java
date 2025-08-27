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
/*    */ public class ResponseForTask
/*    */   extends BaseElement
/*    */ {
/* 15 */   private List<String> taskCodes = new ArrayList<>();
/*    */   
/*    */   public List<String> getTaskCodes() {
/* 18 */     return this.taskCodes;
/*    */   }
/*    */ 
/*    */   
/*    */   public ResponseForTask() {}
/*    */   
/*    */   public ResponseForTask(List<String> paramList) {
/* 25 */     this.taskCodes = paramList;
/*    */   }
/*    */   
/*    */   public void setTaskCodes(List<String> paramList) {
/* 29 */     this.taskCodes = paramList;
/*    */   }
/*    */   
/*    */   public ResponseForTask addTaskCode(String paramString) {
/* 33 */     this.taskCodes.add(paramString);
/* 34 */     return this;
/*    */   }
/*    */   
/*    */   public static ResponseForTask fromContent(Element paramElement) {
/* 38 */     ResponseForTask localResponseForTask = new ResponseForTask();
/* 39 */     List localList = paramElement.getChildren();
/* 40 */     if (localList == null || localList.size() == 0)
/* 41 */       return null; 
/* 42 */     Iterator<Element> localIterator = localList.iterator();
/* 43 */     while (localIterator.hasNext()) {
/* 44 */       Element localElement = localIterator.next();
/* 45 */       if ("TaskCode".equals(localElement.getName()))
/* 46 */         localResponseForTask.addTaskCode(localElement.getTextTrim()); 
/*    */     } 
/* 48 */     return localResponseForTask;
/*    */   }
/*    */   
/*    */   public void accumulate(Element paramElement) {
/* 52 */     Element localElement = accumulate(paramElement, "ResponseForTask");
/* 53 */     if (this.taskCodes.size() <= 0)
/*    */       return; 
/* 55 */     Iterator<String> localIterator = this.taskCodes.iterator();
/* 56 */     while (localIterator.hasNext()) {
/* 57 */       String str = localIterator.next();
/* 58 */       accumulate(localElement, "TaskCode", str);
/*    */     } 
/*    */   }
/*    */   
/*    */   public String toString() {
/* 63 */     return Objects.toStringHelper(getClass()).add("taskCodes", this.taskCodes).toString();
/*    */   }
/*    */ }


/* Location:              G:\BCY_task\2024\3.DTCB_LGSP\4.VNPT_Adapter\EdXML102-2.0.0.jar!\com\vnpt\xml\base\header\ResponseForTask.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */