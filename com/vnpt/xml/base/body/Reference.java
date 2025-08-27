/*     */ package com.vnpt.xml.base.body;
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
/*     */ public class Reference
/*     */   extends BaseElement
/*     */ {
/*     */   private String contentId;
/*     */   private String contentType;
/*     */   private String attachmentName;
/*     */   private String description;
/*     */   
/*     */   public Reference() {}
/*     */   
/*     */   public Reference(String paramString1, String paramString2, String paramString3, String paramString4) {
/*  24 */     this.contentId = paramString1;
/*  25 */     this.contentType = paramString2;
/*  26 */     this.attachmentName = paramString4;
/*  27 */     this.description = paramString3;
/*     */   }
/*     */   
/*     */   public String getContentId() {
/*  31 */     return this.contentId;
/*     */   }
/*     */   
/*     */   public void setContentId(String paramString) {
/*  35 */     this.contentId = paramString;
/*     */   }
/*     */   
/*     */   public String getContentType() {
/*  39 */     return this.contentType;
/*     */   }
/*     */   
/*     */   public void setContentType(String paramString) {
/*  43 */     this.contentType = paramString;
/*     */   }
/*     */   
/*     */   public String getAttachmentName() {
/*  47 */     return this.attachmentName;
/*     */   }
/*     */   
/*     */   public void setAttachmentName(String paramString) {
/*  51 */     this.attachmentName = paramString;
/*     */   }
/*     */   
/*     */   public String getDescription() {
/*  55 */     return this.description;
/*     */   }
/*     */   
/*     */   public void setDescription(String paramString) {
/*  59 */     this.description = paramString;
/*     */   }
/*     */   
/*     */   public static Reference fromContent(Element paramElement) {
/*  63 */     Reference localReference = new Reference();
/*  64 */     List localList = paramElement.getChildren();
/*  65 */     if (localList == null || localList.size() == 0)
/*  66 */       return null; 
/*  67 */     Iterator<Element> localIterator = localList.iterator();
/*  68 */     while (localIterator.hasNext()) {
/*  69 */       Element localElement = localIterator.next();
/*  70 */       if ("Description".equals(localElement.getName()))
/*  71 */         localReference.setDescription(localElement.getText()); 
/*  72 */       if ("AttachmentName".equals(localElement.getName()))
/*  73 */         localReference.setAttachmentName(localElement.getText()); 
/*  74 */       if ("ContentId".equals(localElement.getName()))
/*  75 */         localReference.setContentId(BaseXmlUtils.resolveContentId(localElement.getText())); 
/*  76 */       if ("ContentType".equals(localElement.getName()))
/*  77 */         localReference.setContentType(localElement.getText()); 
/*     */     } 
/*  79 */     return localReference;
/*     */   }
/*     */   
/*     */   public void accumulate(Element paramElement) {
/*  83 */     Element localElement = accumulate(paramElement, "Reference");
/*  84 */     String str = "";
/*  85 */     if (this.contentId.matches("cid")) {
/*  86 */       str = "cid:" + this.contentId;
/*     */     } else {
/*     */       
/*  89 */       str = this.contentId;
/*     */     } 
/*  91 */     accumulate(localElement, "ContentId", str);
/*  92 */     accumulate(localElement, "ContentType", this.contentType);
/*  93 */     accumulate(localElement, "Description", this.description);
/*  94 */     accumulate(localElement, "AttachmentName", this.attachmentName);
/*     */   }
/*     */   
/*     */   public String toString() {
/*  98 */     return Objects.toStringHelper(getClass()).add("contentId", this.contentId)
/*  99 */       .add("contentType", this.contentType).add("attachmentName", this.attachmentName)
/* 100 */       .add("Description", this.description).toString();
/*     */   }
/*     */ }


/* Location:              G:\BCY_task\2024\3.DTCB_LGSP\4.VNPT_Adapter\EdXML102-2.0.0.jar!\com\vnpt\xml\base\body\Reference.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */