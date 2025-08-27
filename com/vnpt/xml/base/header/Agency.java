/*     */ package com.vnpt.xml.base.header;
/*     */ 
/*     */ import com.vnpt.xml.base.BaseElement;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import org.jdom2.Element;
/*     */ 
/*     */ 
/*     */ public class Agency
/*     */   extends BaseElement
/*     */ {
/*     */   private String organId;
/*     */   private String organName;
/*     */   private String departmentId;
/*     */   private String departmentName;
/*  16 */   private int executeRole = 1;
/*     */ 
/*     */   
/*     */   public Agency() {}
/*     */   
/*     */   public Agency(String paramString1, String paramString2, String paramString3, int paramInt) {
/*  22 */     this.organId = paramString1;
/*  23 */     this.organName = paramString2;
/*  24 */     this.departmentName = paramString3;
/*  25 */     this.executeRole = paramInt;
/*     */   }
/*     */   
/*     */   public Agency(String paramString1, String paramString2, String paramString3, String paramString4, int paramInt) {
/*  29 */     this.organId = paramString1;
/*  30 */     this.organName = paramString2;
/*  31 */     this.departmentName = paramString4;
/*  32 */     this.departmentId = paramString3;
/*  33 */     this.executeRole = paramInt;
/*     */   }
/*     */   
/*     */   public String getOrganId() {
/*  37 */     return this.organId;
/*     */   }
/*     */   
/*     */   public void setOrganId(String paramString) {
/*  41 */     this.organId = paramString;
/*     */   }
/*     */   
/*     */   public String getOrganName() {
/*  45 */     return this.organName;
/*     */   }
/*     */   
/*     */   public void setOrganName(String paramString) {
/*  49 */     this.organName = paramString;
/*     */   }
/*     */   
/*     */   public String getDepartmentId() {
/*  53 */     return this.departmentId;
/*     */   }
/*     */   
/*     */   public void setDepartmentId(String paramString) {
/*  57 */     this.departmentId = paramString;
/*     */   }
/*     */   
/*     */   public String getDepartmentName() {
/*  61 */     return this.departmentName;
/*     */   }
/*     */   
/*     */   public void setDepartmentName(String paramString) {
/*  65 */     this.departmentName = paramString;
/*     */   }
/*     */   
/*     */   public int getExecuteRole() {
/*  69 */     return this.executeRole;
/*     */   }
/*     */   
/*     */   public void setExecuteRole(int paramInt) {
/*  73 */     this.executeRole = paramInt;
/*     */   }
/*     */   
/*     */   public void accumulate(Element paramElement) {
/*  77 */     Element localElement = accumulate(paramElement, "Agency");
/*  78 */     accumulate(localElement, "OrganId", this.organId);
/*  79 */     accumulate(localElement, "OrganName", this.organName);
/*  80 */     accumulate(localElement, "DepartmentId", this.departmentId);
/*  81 */     accumulate(localElement, "DepartmentName", this.departmentName);
/*  82 */     accumulate(localElement, "ExecuteRole", this.executeRole);
/*     */   }
/*     */   
/*     */   public static Agency fromContent(Element paramElement) {
/*  86 */     List localList = paramElement.getChildren();
/*  87 */     if (localList == null || localList.size() == 0)
/*  88 */       return null; 
/*  89 */     Agency localAgency = new Agency();
/*  90 */     Iterator<Element> localIterator = localList.iterator();
/*  91 */     while (localIterator.hasNext()) {
/*  92 */       Element localElement = localIterator.next();
/*  93 */       if ("OrganId".equals(localElement.getName()))
/*  94 */         localAgency.setOrganId(localElement.getTextTrim()); 
/*  95 */       if ("OrganName".equals(localElement.getName()))
/*  96 */         localAgency.setOrganName(localElement.getTextTrim()); 
/*  97 */       if ("DepartmentId".equals(localElement.getName()))
/*  98 */         localAgency.setDepartmentId(localElement.getTextTrim()); 
/*  99 */       if ("DepartmentName".equals(localElement.getName()))
/* 100 */         localAgency.setDepartmentName(localElement.getTextTrim()); 
/* 101 */       if ("ExecuteRole".equals(localElement.getName()))
/* 102 */         localAgency.setExecuteRole(Integer.parseInt(localElement.getTextTrim())); 
/*     */     } 
/* 104 */     return localAgency;
/*     */   }
/*     */   
/*     */   public String toString() {
/* 108 */     return "Agency{organId='" + this.organId + '\'' + ", organName='" + this.organName + '\'' + ", departmentId='" + 
/* 109 */       this.departmentId + '\'' + ", departmentName='" + this.departmentName + '\'' + ", executeRole=" + 
/* 110 */       this.executeRole + '}';
/*     */   }
/*     */ }


/* Location:              G:\BCY_task\2024\3.DTCB_LGSP\4.VNPT_Adapter\EdXML102-2.0.0.jar!\com\vnpt\xml\base\header\Agency.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */