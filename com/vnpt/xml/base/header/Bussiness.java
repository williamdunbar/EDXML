/*     */ package com.vnpt.xml.base.header;
/*     */ 
/*     */ import com.google.common.base.Objects;
/*     */ import com.vnpt.xml.base.BaseElement;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import org.jdom2.Element;
/*     */ 
/*     */ public class Bussiness
/*     */   extends BaseElement
/*     */ {
/*     */   private String documentId;
/*     */   private String bussinessDocType;
/*     */   private String bussinessDocReason;
/*     */   private List<BussinessDocumentInfo> bussinessDocumentInfo;
/*     */   private List<ReplacementInfoList> replacementInfoList;
/*     */   private List<StaffInfo> staffInfo;
/*     */   private String paper;
/*     */   
/*     */   public Bussiness() {}
/*     */   
/*     */   public Bussiness(String paramString1, String paramString2, String paramString3, String paramString4, List<BussinessDocumentInfo> parambussinessDocumentInfo, List<StaffInfo> paramStaffInfo) {
/*  24 */     this.documentId = paramString1;
/*  25 */     this.bussinessDocType = paramString2;
/*  26 */     this.bussinessDocReason = paramString3;
/*  27 */     this.paper = paramString4;
/*  28 */     this.bussinessDocumentInfo = parambussinessDocumentInfo;
/*  29 */     this.staffInfo = paramStaffInfo;
/*     */   }
/*     */   public Bussiness(String paramString1, String paramString2, String paramString3, String paramString4, List<BussinessDocumentInfo> parambussinessDocumentInfo) {
/*  32 */     this.documentId = paramString1;
/*  33 */     this.bussinessDocType = paramString2;
/*  34 */     this.bussinessDocReason = paramString3;
/*  35 */     this.paper = paramString4;
/*  36 */     this.bussinessDocumentInfo = parambussinessDocumentInfo;
/*     */   }
/*     */   public Bussiness(String paramString1, String paramString2, String paramString3, String paramString4) {
/*  39 */     this.documentId = paramString1;
/*  40 */     this.bussinessDocType = paramString2;
/*  41 */     this.bussinessDocReason = paramString3;
/*  42 */     this.paper = paramString4;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<ReplacementInfoList> getReplacementInfoList() {
/*  47 */     return this.replacementInfoList;
/*     */   }
/*     */   
/*     */   public void setReplacementInfoList(List<ReplacementInfoList> replacementInfoList) {
/*  51 */     this.replacementInfoList = replacementInfoList;
/*     */   }
/*     */   
/*     */   public String getDocumentId() {
/*  55 */     return this.documentId;
/*     */   }
/*     */   
/*     */   public void setDocumentId(String documentId) {
/*  59 */     this.documentId = documentId;
/*     */   }
/*     */   
/*     */   public String getBussinessDocType() {
/*  63 */     return this.bussinessDocType;
/*     */   }
/*     */   
/*     */   public void setBussinessDocType(String bussinessDocType) {
/*  67 */     this.bussinessDocType = bussinessDocType;
/*     */   }
/*     */   
/*     */   public String getBussinessDocReason() {
/*  71 */     return this.bussinessDocReason;
/*     */   }
/*     */   
/*     */   public void setBussinessDocReason(String bussinessDocReason) {
/*  75 */     this.bussinessDocReason = bussinessDocReason;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public List<BussinessDocumentInfo> getBussinessDocumentInfo() {
/*  81 */     return this.bussinessDocumentInfo;
/*     */   }
/*     */   
/*     */   public void setBussinessDocumentInfo(List<BussinessDocumentInfo> bussinessDocumentInfo) {
/*  85 */     this.bussinessDocumentInfo = bussinessDocumentInfo;
/*     */   }
/*     */   
/*     */   public List<StaffInfo> getStaffInfo() {
/*  89 */     return this.staffInfo;
/*     */   }
/*     */   
/*     */   public void setStaffInfo(List<StaffInfo> staffInfo) {
/*  93 */     this.staffInfo = staffInfo;
/*     */   }
/*     */   
/*     */   public String getPaper() {
/*  97 */     return this.paper;
/*     */   }
/*     */   
/*     */   public void setPaper(String paper) {
/* 101 */     this.paper = paper;
/*     */   }
/*     */   
/*     */   public void addStaffInfo(StaffInfo paramStaffInfo) {
/* 105 */     if (this.staffInfo == null)
/* 106 */       this.staffInfo = new ArrayList<>(); 
/* 107 */     this.staffInfo.add(paramStaffInfo);
/*     */   }
/*     */   public void addBussinessDocumentInfo(BussinessDocumentInfo paramBussinessDocumentInfo) {
/* 110 */     if (this.bussinessDocumentInfo == null)
/* 111 */       this.bussinessDocumentInfo = new ArrayList<>(); 
/* 112 */     this.bussinessDocumentInfo.add(paramBussinessDocumentInfo);
/*     */   }
/*     */   public void addReplacementInfoList(ReplacementInfoList paramReplacementInfoList) {
/* 115 */     if (this.replacementInfoList == null)
/* 116 */       this.replacementInfoList = new ArrayList<>(); 
/* 117 */     this.replacementInfoList.add(paramReplacementInfoList);
/*     */   }
/*     */   public static Bussiness fromContent(Element paramElement) {
/* 120 */     Bussiness localBussiness = new Bussiness();
/* 121 */     List localList = paramElement.getChildren();
/* 122 */     if (localList == null || localList.size() == 0)
/* 123 */       return localBussiness; 
/* 124 */     Iterator<Element> localIterator = localList.iterator();
/* 125 */     while (localIterator.hasNext()) {
/* 126 */       Element localElement = localIterator.next();
/* 127 */       if ("DocumentId".equals(localElement.getName()))
/* 128 */         localBussiness.setDocumentId(localElement.getText()); 
/* 129 */       if ("BussinessDocType".equals(localElement.getName()))
/* 130 */         localBussiness.setBussinessDocType(localElement.getText()); 
/* 131 */       if ("Paper".equals(localElement.getName()))
/* 132 */         localBussiness.setPaper(localElement.getText()); 
/* 133 */       if ("BussinessDocReason".equals(localElement.getName()))
/* 134 */         localBussiness.setBussinessDocReason(localElement.getText()); 
/* 135 */       if ("StaffInfo".equals(localElement.getName()))
/* 136 */         localBussiness.addStaffInfo(StaffInfo.fromContent(localElement)); 
/* 137 */       if ("BussinessDocumentInfo".equals(localElement.getName()))
/* 138 */         localBussiness.addBussinessDocumentInfo(BussinessDocumentInfo.fromContent(localElement)); 
/* 139 */       if ("ReplacementInfoList".equals(localElement.getName()))
/* 140 */         localBussiness.addReplacementInfoList(ReplacementInfoList.fromContent(localElement)); 
/*     */     } 
/* 142 */     return localBussiness;
/*     */   }
/*     */ 
/*     */   
/*     */   public void accumulate(Element paramElement) {
/* 147 */     Element localElement = accumulate(paramElement, "Bussiness");
/* 148 */     accumulate(localElement, "DocumentId", this.documentId);
/* 149 */     accumulate(localElement, "BussinessDocType", this.bussinessDocType);
/* 150 */     accumulate(localElement, "BussinessDocReason", this.bussinessDocReason);
/* 151 */     accumulate(localElement, "Paper", this.paper);
/* 152 */     if (this.bussinessDocumentInfo != null && !this.bussinessDocumentInfo.isEmpty()) {
/*     */       
/* 154 */       Iterator<BussinessDocumentInfo> localIterator = this.bussinessDocumentInfo.iterator();
/* 155 */       while (localIterator.hasNext()) {
/* 156 */         BussinessDocumentInfo localBussinessDocumentInfo = localIterator.next();
/* 157 */         localBussinessDocumentInfo.accumulate(localElement);
/*     */       } 
/*     */     } 
/* 160 */     if (this.replacementInfoList != null && !this.replacementInfoList.isEmpty()) {
/*     */       
/* 162 */       Iterator<ReplacementInfoList> localIterator3 = this.replacementInfoList.iterator();
/* 163 */       while (localIterator3.hasNext()) {
/* 164 */         ReplacementInfoList localReplacementInfoList = localIterator3.next();
/* 165 */         localReplacementInfoList.accumulate(localElement);
/*     */       } 
/*     */     } 
/* 168 */     if (this.staffInfo == null || this.staffInfo.isEmpty())
/*     */       return; 
/* 170 */     Iterator<StaffInfo> localIterator2 = this.staffInfo.iterator();
/* 171 */     while (localIterator2.hasNext()) {
/* 172 */       StaffInfo localStaffInfo = localIterator2.next();
/* 173 */       localStaffInfo.accumulate(localElement);
/*     */     } 
/*     */   }
/*     */   
/*     */   public String toString() {
/* 178 */     return Objects.toStringHelper(getClass()).add("DocumentId", this.documentId).add("BussinessDocType", this.bussinessDocType)
/* 179 */       .add("BussinessDocReason", this.bussinessDocReason).add("Paper", this.paper).add("BussinessDocumentInfo", this.bussinessDocumentInfo)
/* 180 */       .add("ReplacementInfoList", this.replacementInfoList).add("StaffInfo", this.staffInfo).toString();
/*     */   }
/*     */ }


/* Location:              G:\BCY_task\2024\3.DTCB_LGSP\4.VNPT_Adapter\EdXML102-2.0.0.jar!\com\vnpt\xml\base\header\Bussiness.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */