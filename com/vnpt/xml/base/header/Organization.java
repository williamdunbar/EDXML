/*     */ package com.vnpt.xml.base.header;
/*     */ 
/*     */ import com.google.common.base.Objects;
/*     */ import com.vnpt.xml.base.BaseElement;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import org.jdom2.Element;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Organization
/*     */   extends BaseElement
/*     */ {
/*     */   private String organId;
/*     */   private String organizationInCharge;
/*     */   private String organName;
/*     */   private String organAdd;
/*     */   private String email;
/*     */   private String telephone;
/*     */   private String fax;
/*     */   private String website;
/*     */   
/*     */   public Organization() {}
/*     */   
/*     */   public Organization(String paramString1, String paramString2, String paramString3) {
/*  27 */     this.organId = paramString1;
/*  28 */     this.organName = paramString2;
/*  29 */     this.email = paramString3;
/*     */   }
/*     */ 
/*     */   
/*     */   public Organization(String paramString1, String paramString2, String paramString3, String paramString4, String paramString5, String paramString6, String paramString7, String paramString8) {
/*  34 */     this.organId = paramString1;
/*  35 */     this.organizationInCharge = paramString2;
/*  36 */     this.organName = paramString3;
/*  37 */     this.organAdd = paramString4;
/*  38 */     this.email = paramString5;
/*  39 */     this.telephone = paramString6;
/*  40 */     this.fax = paramString7;
/*  41 */     this.website = paramString8;
/*     */   }
/*     */   
/*     */   public String getOrganId() {
/*  45 */     return this.organId;
/*     */   }
/*     */   
/*     */   public void setOrganId(String paramString) {
/*  49 */     this.organId = paramString;
/*     */   }
/*     */   
/*     */   public String getOrganizationInCharge() {
/*  53 */     return this.organizationInCharge;
/*     */   }
/*     */   
/*     */   public void setOrganizationInCharge(String paramString) {
/*  57 */     this.organizationInCharge = paramString;
/*     */   }
/*     */   
/*     */   public String getOrganName() {
/*  61 */     return this.organName;
/*     */   }
/*     */   
/*     */   public void setOrganName(String paramString) {
/*  65 */     this.organName = paramString;
/*     */   }
/*     */   
/*     */   public String getOrganAdd() {
/*  69 */     return this.organAdd;
/*     */   }
/*     */   
/*     */   public void setOrganAdd(String paramString) {
/*  73 */     this.organAdd = paramString;
/*     */   }
/*     */   
/*     */   public String getEmail() {
/*  77 */     return this.email;
/*     */   }
/*     */   
/*     */   public void setEmail(String paramString) {
/*  81 */     this.email = paramString;
/*     */   }
/*     */   
/*     */   public String getTelephone() {
/*  85 */     return this.telephone;
/*     */   }
/*     */   
/*     */   public void setTelephone(String paramString) {
/*  89 */     this.telephone = paramString;
/*     */   }
/*     */   
/*     */   public String getFax() {
/*  93 */     return this.fax;
/*     */   }
/*     */   
/*     */   public void setFax(String paramString) {
/*  97 */     this.fax = paramString;
/*     */   }
/*     */   
/*     */   public String getWebsite() {
/* 101 */     return this.website;
/*     */   }
/*     */   
/*     */   public void setWebsite(String paramString) {
/* 105 */     this.website = paramString;
/*     */   }
/*     */   
/*     */   public static Organization fromContent(Element paramElement) {
/* 109 */     if (paramElement == null)
/* 110 */       return null; 
/* 111 */     List localList = paramElement.getChildren();
/* 112 */     if (localList == null || localList.size() == 0)
/* 113 */       return null; 
/* 114 */     Organization localOrganization = new Organization();
/* 115 */     Iterator<Element> localIterator = localList.iterator();
/* 116 */     while (localIterator.hasNext()) {
/* 117 */       Element localElement = localIterator.next();
/* 118 */       if ("OrganId".equals(localElement.getName())) {
/* 119 */         localOrganization.setOrganId(localElement.getTextTrim()); continue;
/* 120 */       }  if ("OrganizationInCharge".equals(localElement.getName())) {
/* 121 */         localOrganization.setOrganizationInCharge(localElement.getTextTrim()); continue;
/* 122 */       }  if ("OrganName".equals(localElement.getName())) {
/* 123 */         localOrganization.setOrganName(localElement.getTextTrim()); continue;
/* 124 */       }  if ("OrganAdd".equals(localElement.getName())) {
/* 125 */         localOrganization.setOrganAdd(localElement.getTextTrim()); continue;
/* 126 */       }  if ("Email".equals(localElement.getName())) {
/* 127 */         localOrganization.setEmail(localElement.getTextTrim()); continue;
/* 128 */       }  if ("Telephone".equals(localElement.getName())) {
/* 129 */         localOrganization.setTelephone(localElement.getTextTrim()); continue;
/* 130 */       }  if ("Fax".equals(localElement.getName())) {
/* 131 */         localOrganization.setFax(localElement.getTextTrim()); continue;
/* 132 */       }  if ("Website".equals(localElement.getName()))
/* 133 */         localOrganization.setWebsite(localElement.getTextTrim()); 
/*     */     } 
/* 135 */     return localOrganization;
/*     */   }
/*     */   
/*     */   public void accumulate(Element paramElement) {
/* 139 */     accumulate(paramElement, "OrganId", this.organId);
/* 140 */     accumulate(paramElement, "OrganizationInCharge", this.organizationInCharge);
/* 141 */     accumulate(paramElement, "OrganName", this.organName);
/* 142 */     accumulate(paramElement, "OrganAdd", this.organAdd);
/* 143 */     accumulate(paramElement, "Email", this.email);
/* 144 */     accumulate(paramElement, "Telephone", this.telephone);
/* 145 */     accumulate(paramElement, "Fax", this.fax);
/* 146 */     accumulate(paramElement, "Website", this.website);
/*     */   }
/*     */   
/*     */   public String toString() {
/* 150 */     return Objects.toStringHelper(getClass()).add("OrganId", this.organId)
/* 151 */       .add("OrganizationInCharge", this.organizationInCharge).add("OrganName", this.organName)
/* 152 */       .add("OrganAdd", this.organAdd).add("Email", this.email).add("Telephone", this.telephone)
/* 153 */       .add("Fax", this.fax).add("Website", this.website).toString();
/*     */   }
/*     */ }


/* Location:              G:\BCY_task\2024\3.DTCB_LGSP\4.VNPT_Adapter\EdXML102-2.0.0.jar!\com\vnpt\xml\base\header\Organization.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */