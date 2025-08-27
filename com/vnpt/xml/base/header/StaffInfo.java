/*     */ package com.vnpt.xml.base.header;
/*     */ 
/*     */ import com.google.common.base.Objects;
/*     */ import com.vnpt.xml.base.BaseElement;
/*     */ import com.vnpt.xml.base.util.BaseXmlUtils;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import org.jdom2.Element;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class StaffInfo
/*     */   extends BaseElement
/*     */ {
/*     */   private String department;
/*     */   private String departmentId;
/*     */   private String staff;
/*     */   private String staffId;
/*     */   private String email;
/*     */   private String mobile;
/*     */   
/*     */   public StaffInfo() {}
/*     */   
/*     */   public StaffInfo(String paramString1, String paramString2) {
/*  27 */     this.department = paramString1;
/*  28 */     this.staff = paramString2;
/*     */   }
/*     */   
/*     */   public StaffInfo(String paramString1, String paramString2, String paramString3, String paramString4, String paramString5, String paramString6) {
/*  32 */     this.department = paramString1;
/*  33 */     this.departmentId = paramString2;
/*  34 */     this.staff = paramString3;
/*  35 */     this.staffId = paramString4;
/*  36 */     this.email = paramString5;
/*  37 */     this.mobile = paramString6;
/*     */   }
/*     */   
/*     */   public String getDepartment() {
/*  41 */     return this.department;
/*     */   }
/*     */   
/*     */   public void setDepartment(String paramString) {
/*  45 */     this.department = paramString;
/*     */   }
/*     */   
/*     */   public String getStaff() {
/*  49 */     return this.staff;
/*     */   }
/*     */   
/*     */   public void setStaff(String paramString) {
/*  53 */     this.staff = paramString;
/*     */   }
/*     */   
/*     */   public String getStaffId() {
/*  57 */     return this.staffId;
/*     */   }
/*     */   
/*     */   public void setStaffId(String paramString) {
/*  61 */     this.staffId = paramString;
/*     */   }
/*     */   
/*     */   public String getDepartmentId() {
/*  65 */     return this.departmentId;
/*     */   }
/*     */   
/*     */   public void setDepartmentId(String paramString) {
/*  69 */     this.departmentId = paramString;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getEmail() {
/*  75 */     return this.email;
/*     */   }
/*     */   
/*     */   public void setEmail(String email) {
/*  79 */     this.email = email;
/*     */   }
/*     */   
/*     */   public String getMobile() {
/*  83 */     return this.mobile;
/*     */   }
/*     */   
/*     */   public void setMobile(String mobile) {
/*  87 */     this.mobile = mobile;
/*     */   }
/*     */   
/*     */   public static StaffInfo fromNode(Element paramElement) {
/*  91 */     StaffInfo localStaffInfo = new StaffInfo(BaseXmlUtils.getString(paramElement, "Department"), 
/*  92 */         BaseXmlUtils.getString(paramElement, "DepartmentId"), 
/*  93 */         BaseXmlUtils.getString(paramElement, "Staff"), 
/*  94 */         BaseXmlUtils.getString(paramElement, "StaffId"), 
/*  95 */         BaseXmlUtils.getString(paramElement, "Email"), 
/*  96 */         BaseXmlUtils.getString(paramElement, "Mobile"));
/*     */     
/*  98 */     return localStaffInfo;
/*     */   }
/*     */   public static StaffInfo fromContent(Element paramElement) {
/* 101 */     StaffInfo localStaffInfo = new StaffInfo();
/* 102 */     List localList1 = paramElement.getChildren();
/* 103 */     if (localList1 == null || localList1.size() == 0) {
/* 104 */       return localStaffInfo;
/*     */     }
/* 106 */     Iterator<Element> localIterator1 = localList1.iterator();
/* 107 */     while (localIterator1.hasNext()) {
/*     */       
/* 109 */       Element localElement1 = localIterator1.next();
/* 110 */       if ("Department".equals(localElement1.getName())) {
/*     */         
/* 112 */         localStaffInfo.setDepartment(localElement1.getText()); continue;
/*     */       } 
/* 114 */       if ("DepartmentId".equals(localElement1.getName())) {
/*     */         
/* 116 */         localStaffInfo.setDepartmentId(localElement1.getText()); continue;
/*     */       } 
/* 118 */       if ("Staff".equals(localElement1.getName())) {
/*     */         
/* 120 */         localStaffInfo.setStaff(localElement1.getText()); continue;
/*     */       } 
/* 122 */       if ("StaffId".equals(localElement1.getName())) {
/*     */         
/* 124 */         localStaffInfo.setStaffId(localElement1.getText()); continue;
/*     */       } 
/* 126 */       if ("Email".equals(localElement1.getName())) {
/*     */         
/* 128 */         localStaffInfo.setEmail(localElement1.getText()); continue;
/*     */       } 
/* 130 */       if ("Mobile".equals(localElement1.getName()))
/*     */       {
/* 132 */         localStaffInfo.setMobile(localElement1.getText());
/*     */       }
/*     */     } 
/* 135 */     return localStaffInfo;
/*     */   }
/*     */   public void accumulate(Element paramElement) {
/* 138 */     Element localElement = accumulate(paramElement, "StaffInfo");
/* 139 */     accumulate(localElement, "Department", this.department);
/* 140 */     accumulate(localElement, "DepartmentId", this.departmentId);
/* 141 */     accumulate(localElement, "Staff", this.staff);
/* 142 */     accumulate(localElement, "StaffId", this.staffId);
/* 143 */     accumulate(localElement, "Email", this.email);
/* 144 */     accumulate(localElement, "Mobile", this.mobile);
/*     */   }
/*     */   
/*     */   public String toString() {
/* 148 */     return Objects.toStringHelper(getClass()).add("Department", this.department)
/* 149 */       .add("DepartmentId", this.departmentId).add("StaffId", this.staffId).add("Staff", this.staff).add("Email", this.email).add("Mobile", this.mobile)
/* 150 */       .toString();
/*     */   }
/*     */ }


/* Location:              G:\BCY_task\2024\3.DTCB_LGSP\4.VNPT_Adapter\EdXML102-2.0.0.jar!\com\vnpt\xml\base\header\StaffInfo.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */