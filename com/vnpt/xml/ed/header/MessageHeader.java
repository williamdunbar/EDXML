/*     */ package com.vnpt.xml.ed.header;
/*     */ 
/*     */ import com.google.common.base.Objects;
/*     */ import com.vnpt.xml.base.BaseElement;
/*     */ import com.vnpt.xml.base.header.IMessageHeader;
/*     */ import com.vnpt.xml.base.header.Organization;
/*     */ import com.vnpt.xml.base.header.ResponseFor;
/*     */ import com.vnpt.xml.base.header.ResponseForTask;
/*     */ import com.vnpt.xml.base.header.SignedInfo;
/*     */ import com.vnpt.xml.base.header.SignerInfo;
/*     */ import com.vnpt.xml.base.util.DateUtils;
/*     */ import com.vnpt.xml.base.util.UUidUtils;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import org.jdom2.Element;
/*     */ 
/*     */ 
/*     */ public class MessageHeader
/*     */   extends BaseElement
/*     */   implements IMessageHeader
/*     */ {
/*     */   private Organization from;
/*     */   private List<Organization> toes;
/*  26 */   private String documentId = UUidUtils.generate();
/*     */   
/*     */   private Code code;
/*     */   
/*     */   private PromulgationInfo promulgationInfo;
/*     */   
/*     */   private DocumentType documentType;
/*     */   private String subject;
/*     */   private String content;
/*     */   private SignedInfo signedInfo;
/*     */   private SignerInfo signerInfo;
/*     */   private Date dueDate;
/*     */   private List<String> toPlaces;
/*     */   private OtherInfo otherInfo;
/*     */   private List<ResponseFor> responseFor;
/*     */   private int steeringType;
/*     */   private ResponseForTask responseForTask;
/*     */   private String applicationType;
/*     */   
/*     */   public MessageHeader(Organization paramOrganization, List<Organization> paramList, Code paramCode, PromulgationInfo paramPromulgationInfo, DocumentType paramDocumentType, String paramString1, String paramString2, SignedInfo paramSignedInfo, SignerInfo paramSignerInfo, Date paramDate, List<String> paramList1, OtherInfo paramOtherInfo) {
/*  46 */     this.from = paramOrganization;
/*  47 */     this.toes = paramList;
/*  48 */     this.code = paramCode;
/*  49 */     this.promulgationInfo = paramPromulgationInfo;
/*  50 */     this.documentType = paramDocumentType;
/*  51 */     this.subject = paramString1;
/*  52 */     this.content = paramString2;
/*  53 */     this.signedInfo = paramSignedInfo;
/*  54 */     this.signerInfo = paramSignerInfo;
/*  55 */     this.dueDate = paramDate;
/*  56 */     this.toPlaces = paramList1;
/*  57 */     this.otherInfo = paramOtherInfo;
/*     */   }
/*     */   
/*     */   public SignedInfo getSignedInfo() {
/*  61 */     return this.signedInfo;
/*     */   }
/*     */   
/*     */   public void setSignedInfo(SignedInfo signedInfo) {
/*  65 */     this.signedInfo = signedInfo;
/*     */   }
/*     */ 
/*     */   
/*     */   public Organization getFrom() {
/*  70 */     return this.from;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setFrom(Organization paramOrganization) {
/*  75 */     this.from = paramOrganization;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<Organization> getToes() {
/*  80 */     return this.toes;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setToes(List<Organization> paramList) {
/*  85 */     this.toes = paramList;
/*     */   }
/*     */ 
/*     */   
/*     */   public void addTo(Organization paramOrganization) {
/*  90 */     if (this.toes == null) {
/*  91 */       this.toes = new ArrayList<>();
/*     */     }
/*  93 */     this.toes.add(paramOrganization);
/*     */   }
/*     */ 
/*     */   
/*     */   public void addResponseFor(ResponseFor paramResponseFor) {
/*  98 */     if (this.responseFor == null) {
/*  99 */       this.responseFor = new ArrayList<>();
/*     */     }
/* 101 */     this.responseFor.add(paramResponseFor);
/*     */   }
/*     */ 
/*     */   
/*     */   public String getDocumentId() {
/* 106 */     return this.documentId;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setDocumentId(String paramString) {
/* 111 */     this.documentId = paramString;
/*     */   }
/*     */ 
/*     */   
/*     */   public Code getCode() {
/* 116 */     return this.code;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setCode(Code paramCode) {
/* 121 */     this.code = paramCode;
/*     */   }
/*     */ 
/*     */   
/*     */   public PromulgationInfo getPromulgationInfo() {
/* 126 */     return this.promulgationInfo;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setPromulgationInfo(PromulgationInfo paramPromulgationInfo) {
/* 131 */     this.promulgationInfo = paramPromulgationInfo;
/*     */   }
/*     */ 
/*     */   
/*     */   public DocumentType getDocumentType() {
/* 136 */     return this.documentType;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setDocumentType(DocumentType paramDocumentType) {
/* 141 */     this.documentType = paramDocumentType;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getSubject() {
/* 146 */     return this.subject;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getContent() {
/* 151 */     return this.content;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setContent(String paramString) {
/* 156 */     this.content = paramString;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setSubject(String paramString) {
/* 161 */     this.subject = paramString;
/*     */   }
/*     */ 
/*     */   
/*     */   public SignerInfo getSignerInfo() {
/* 166 */     return this.signerInfo;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setSignerInfo(SignerInfo paramSignerInfo) {
/* 171 */     this.signerInfo = paramSignerInfo;
/*     */   }
/*     */ 
/*     */   
/*     */   public Date getDueDate() {
/* 176 */     return this.dueDate;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setDueDate(Date paramDate) {
/* 181 */     this.dueDate = paramDate;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<String> getToPlaces() {
/* 186 */     return this.toPlaces;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setToPlaces(List<String> paramList) {
/* 191 */     this.toPlaces = paramList;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getApplicationType() {
/* 196 */     return this.applicationType;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setApplicationType(String paramString) {
/* 201 */     this.applicationType = paramString;
/*     */   }
/*     */ 
/*     */   
/*     */   public void addToPlace(String paramString) {
/* 206 */     if (this.toPlaces == null) {
/* 207 */       this.toPlaces = new ArrayList<>();
/*     */     }
/* 209 */     this.toPlaces.add(paramString);
/*     */   }
/*     */ 
/*     */   
/*     */   public OtherInfo getOtherInfo() {
/* 214 */     return this.otherInfo;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setOtherInfo(OtherInfo paramOtherInfo) {
/* 219 */     this.otherInfo = paramOtherInfo;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<ResponseFor> getResponseFor() {
/* 224 */     return this.responseFor;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setResponseFor(List<ResponseFor> paramResponseFor) {
/* 229 */     this.responseFor = paramResponseFor;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getSteeringType() {
/* 234 */     return this.steeringType;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setSteeringType(int paramInt) {
/* 239 */     this.steeringType = paramInt;
/*     */   }
/*     */ 
/*     */   
/*     */   public ResponseForTask getResponseForTask() {
/* 244 */     return this.responseForTask;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setResponseForTask(ResponseForTask paramResponseForTask) {
/* 249 */     this.responseForTask = paramResponseForTask;
/*     */   }
/*     */ 
/*     */   
/*     */   public MessageHeader fromContent(Element paramElement) {
/* 254 */     MessageHeader localMessageHeader = new MessageHeader();
/* 255 */     List localList1 = paramElement.getChildren();
/* 256 */     if (localList1 == null || localList1.size() == 0) {
/* 257 */       return localMessageHeader;
/*     */     }
/* 259 */     Iterator<Element> localIterator1 = localList1.iterator();
/* 260 */     while (localIterator1.hasNext()) {
/*     */       
/* 262 */       Element localElement1 = localIterator1.next();
/*     */       
/* 264 */       if ("From".equals(localElement1.getName())) {
/*     */         
/* 266 */         localMessageHeader.setFrom(Organization.fromContent(localElement1)); continue;
/*     */       } 
/* 268 */       if ("To".equals(localElement1.getName())) {
/*     */         
/* 270 */         localMessageHeader.addTo(Organization.fromContent(localElement1)); continue;
/*     */       } 
/* 272 */       if ("DocumentId".equals(localElement1.getName())) {
/*     */         
/* 274 */         localMessageHeader.setDocumentId(localElement1.getText()); continue;
/*     */       } 
/* 276 */       if ("Code".equals(localElement1.getName())) {
/*     */         
/* 278 */         localMessageHeader.setCode(Code.fromContent(localElement1)); continue;
/*     */       } 
/* 280 */       if ("PromulgationInfo".equals(localElement1.getName())) {
/*     */         
/* 282 */         localMessageHeader.setPromulgationInfo(PromulgationInfo.fromContent(localElement1)); continue;
/*     */       } 
/* 284 */       if ("DocumentType".equals(localElement1.getName())) {
/*     */         
/* 286 */         localMessageHeader.setDocumentType(DocumentType.fromContent(localElement1)); continue;
/*     */       } 
/* 288 */       if ("Subject".equals(localElement1.getName())) {
/*     */         
/* 290 */         localMessageHeader.setSubject(localElement1.getText()); continue;
/*     */       } 
/* 292 */       if ("Content".equals(localElement1.getName())) {
/*     */         
/* 294 */         localMessageHeader.setContent(localElement1.getText()); continue;
/*     */       } 
/* 296 */       if ("SignerInfo".equals(localElement1.getName())) {
/*     */         
/* 298 */         localMessageHeader.setSignerInfo(SignerInfo.fromContent(localElement1)); continue;
/*     */       } 
/* 300 */       if ("DueDate".equals(localElement1.getName())) {
/*     */         
/* 302 */         localMessageHeader.setDueDate(DateUtils.parse(localElement1.getText()));
/*     */         
/*     */         continue;
/*     */       } 
/* 306 */       if ("ToPlaces".equals(localElement1.getName())) {
/*     */         
/* 308 */         List localList2 = localElement1.getChildren();
/* 309 */         if (localList2 != null && localList2.size() != 0) {
/*     */           
/* 311 */           Iterator<Element> localIterator2 = localList2.iterator();
/* 312 */           while (localIterator2.hasNext()) {
/*     */             
/* 314 */             Element localElement2 = localIterator2.next();
/* 315 */             if ("Place".equals(localElement2.getName())) {
/* 316 */               localMessageHeader.addToPlace(localElement2.getText());
/*     */             }
/*     */           } 
/*     */           continue;
/*     */         } 
/*     */       } 
/* 322 */       if ("OtherInfo".equals(localElement1.getName())) {
/* 323 */         localMessageHeader.setOtherInfo(OtherInfo.fromContent(localElement1)); continue;
/* 324 */       }  if ("ResponseFor".equals(localElement1.getName())) {
/* 325 */         localMessageHeader.addResponseFor(ResponseFor.fromContent(localElement1)); continue;
/* 326 */       }  if ("SteeringType".equals(localElement1.getName())) {
/* 327 */         localMessageHeader.setSteeringType(Integer.valueOf(localElement1.getText()).intValue()); continue;
/* 328 */       }  if ("ResponseForTask".equals(localElement1.getName())) {
/* 329 */         localMessageHeader.setResponseForTask(ResponseForTask.fromContent(localElement1)); continue;
/* 330 */       }  if ("ApplicationType".equals(localElement1.getName())) {
/* 331 */         localMessageHeader.setApplicationType(localElement1.getText());
/*     */       }
/*     */     } 
/*     */     
/* 335 */     return localMessageHeader;
/*     */   }
/*     */ 
/*     */   
/*     */   public void accumulate(Element paramElement) {
/* 340 */     Element localElement = accumulate(paramElement, "MessageHeader");
/* 341 */     accumulate(localElement, (BaseElement)this.from, "From");
/* 342 */     Object<Organization> localObject1 = (Object<Organization>)this.toes.iterator();
/*     */     
/* 344 */     while (((Iterator)localObject1).hasNext()) {
/*     */       
/* 346 */       Object localObject2 = ((Iterator<Organization>)localObject1).next();
/* 347 */       accumulate(localElement, (BaseElement)localObject2, "To");
/*     */     } 
/* 349 */     accumulate(localElement, "DocumentId", this.documentId);
/* 350 */     accumulate(localElement, this.code, null);
/* 351 */     accumulate(localElement, this.promulgationInfo, null);
/* 352 */     accumulate(localElement, this.documentType, null);
/* 353 */     accumulate(localElement, "Subject", this.subject);
/* 354 */     accumulate(localElement, "Content", this.content);
/* 355 */     accumulate(localElement, (BaseElement)this.signerInfo, null);
/* 356 */     accumulate(localElement, "DueDate", DateUtils.format(this.dueDate));
/* 357 */     accumulate(localElement, this.otherInfo, null);
/* 358 */     System.out.println("***responseFor*****");
/*     */     
/* 360 */     if (this.responseFor != null) {
/* 361 */       Object<ResponseFor> localObject3 = (Object<ResponseFor>)this.responseFor.iterator();
/*     */       
/* 363 */       while (((Iterator)localObject3).hasNext()) {
/*     */         
/* 365 */         Object localObject4 = ((Iterator<ResponseFor>)localObject3).next();
/* 366 */         accumulate(localElement, (BaseElement)localObject4, null);
/*     */       } 
/*     */     } 
/*     */     
/* 370 */     accumulate(localElement, "SteeringType", this.steeringType);
/* 371 */     accumulate(localElement, (BaseElement)this.responseForTask, null);
/* 372 */     accumulate(localElement, "ApplicationType", this.applicationType);
/* 373 */     if (this.toPlaces != null && !this.toPlaces.isEmpty()) {
/*     */       
/* 375 */       Element element = accumulate(localElement, "ToPlaces");
/* 376 */       Object<String> localObject2 = (Object<String>)this.toPlaces.iterator();
/* 377 */       while (((Iterator)localObject2).hasNext()) {
/*     */         
/* 379 */         String str = ((Iterator<String>)localObject2).next();
/* 380 */         accumulate(element, "Place", str);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 387 */     return Objects.toStringHelper(getClass()).add("From", this.from).add("To", this.toes).add("DocumentId", this.documentId).add("Code", this.code).add("PromulgationInfo", this.promulgationInfo).add("DocumentType", this.documentType).add("Subject", this.subject).add("Content", this.content).add("SignerInfo", this.signerInfo).add("DueDate", this.dueDate).add("ToPlaces", this.toPlaces).add("OtherInfo", this.otherInfo).add("ResponseFor", this.responseFor).add("SteeringType", this.steeringType).add("ApplicationType", this.applicationType).toString();
/*     */   }
/*     */   
/*     */   public MessageHeader() {}
/*     */ }


/* Location:              G:\BCY_task\2024\3.DTCB_LGSP\4.VNPT_Adapter\EdXML102-2.0.0.jar!\com\vnpt\xml\ed\header\MessageHeader.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */