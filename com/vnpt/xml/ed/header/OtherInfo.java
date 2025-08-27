/*     */ package com.vnpt.xml.ed.header;
/*     */ 
/*     */ import com.google.common.base.Objects;
/*     */ import com.vnpt.xml.base.BaseElement;
/*     */ import com.vnpt.xml.base.util.BaseXmlUtils;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import org.jdom2.Element;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class OtherInfo
/*     */   extends BaseElement
/*     */ {
/*     */   private int priority;
/*     */   private String sphereOfPromulgation;
/*     */   private String typerNotation;
/*     */   private int promulgationAmount;
/*     */   private int pageAmount;
/*     */   private List<String> appendixes;
/*     */   private String replyFors;
/*     */   private String referenceCodes;
/*     */   private boolean direction;
/*     */   
/*     */   public OtherInfo() {}
/*     */   
/*     */   public OtherInfo(int paramInt1, String paramString1, String paramString2, int paramInt2, int paramInt3) {
/*  30 */     this.priority = paramInt1;
/*  31 */     this.sphereOfPromulgation = paramString1;
/*  32 */     this.typerNotation = paramString2;
/*  33 */     this.promulgationAmount = paramInt2;
/*  34 */     this.pageAmount = paramInt3;
/*     */   }
/*     */ 
/*     */   
/*     */   public OtherInfo(int paramInt1, String paramString1, String paramString2, int paramInt2, int paramInt3, String paramString3, boolean paramBoolean, String paramString4) {
/*  39 */     this.priority = paramInt1;
/*  40 */     this.sphereOfPromulgation = paramString1;
/*  41 */     this.typerNotation = paramString2;
/*  42 */     this.promulgationAmount = paramInt2;
/*  43 */     this.pageAmount = paramInt3;
/*  44 */     this.replyFors = paramString3;
/*  45 */     this.direction = paramBoolean;
/*  46 */     this.referenceCodes = paramString4;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getPriority() {
/*  51 */     return this.priority;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setPriority(int paramInt) {
/*  56 */     this.priority = paramInt;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getSphereOfPromulgation() {
/*  61 */     return this.sphereOfPromulgation;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setSphereOfPromulgation(String paramString) {
/*  66 */     this.sphereOfPromulgation = paramString;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getTyperNotation() {
/*  71 */     return this.typerNotation;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setTyperNotation(String paramString) {
/*  76 */     this.typerNotation = paramString;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getPromulgationAmount() {
/*  81 */     return this.promulgationAmount;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setPromulgationAmount(int paramInt) {
/*  86 */     this.promulgationAmount = paramInt;
/*     */   }
/*     */ 
/*     */   
/*     */   public int getPageAmount() {
/*  91 */     return this.pageAmount;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setPageAmount(int paramInt) {
/*  96 */     this.pageAmount = paramInt;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getReferenceCodes() {
/* 101 */     return this.referenceCodes;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getReplyFors() {
/* 106 */     return this.replyFors;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setReplyFors(String paramString) {
/* 111 */     this.replyFors = paramString;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setReferenceCodes(String paramString) {
/* 116 */     this.referenceCodes = paramString;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean isDirection() {
/* 121 */     return this.direction;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setDirection(boolean paramBoolean) {
/* 126 */     this.direction = paramBoolean;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<String> getAppendixes() {
/* 131 */     return this.appendixes;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setAppendixes(List<String> paramList) {
/* 136 */     this.appendixes = paramList;
/*     */   }
/*     */ 
/*     */   
/*     */   public static OtherInfo fromContent(Element paramElement) {
/* 141 */     OtherInfo localOtherInfo = new OtherInfo(BaseXmlUtils.getInt(paramElement, "Priority", 0), BaseXmlUtils.getString(paramElement, "SphereOfPromulgation"), BaseXmlUtils.getString(paramElement, "TyperNotation"), BaseXmlUtils.getInt(paramElement, "PromulgationAmount", 1), BaseXmlUtils.getInt(paramElement, "PageAmount", 1), BaseXmlUtils.getString(paramElement, "ReplyFors"), BaseXmlUtils.getBoolean(paramElement, "Direction", false), BaseXmlUtils.getString(paramElement, "ReferenceCodes"));
/* 142 */     List<Element> localList1 = paramElement.getChildren();
/* 143 */     if (localList1 == null || localList1.size() == 0) {
/* 144 */       return localOtherInfo;
/*     */     }
/* 146 */     Element localElement = null;
/* 147 */     for (int i = 0; i < localList1.size(); i++) {
/*     */       
/* 149 */       localElement = localList1.get(i);
/* 150 */       if ("Appendixes".equals(localElement.getName())) {
/*     */         
/* 152 */         ArrayList<String> localArrayList = new ArrayList();
/* 153 */         List<Element> localList2 = localElement.getChildren();
/* 154 */         for (int j = 0; j < localList2.size(); j++) {
/*     */           
/* 156 */           localElement = localList2.get(j);
/* 157 */           if ("Appendix".equals(localElement.getName())) {
/* 158 */             localArrayList.add(localElement.getText());
/*     */           }
/*     */         } 
/* 161 */         localOtherInfo.setAppendixes(localArrayList);
/* 162 */         return localOtherInfo;
/*     */       } 
/*     */     } 
/* 165 */     return localOtherInfo;
/*     */   }
/*     */ 
/*     */   
/*     */   public void accumulate(Element paramElement) {
/* 170 */     Element localElement1 = accumulate(paramElement, "OtherInfo");
/* 171 */     accumulate(localElement1, "Priority", this.priority);
/* 172 */     accumulate(localElement1, "SphereOfPromulgation", this.sphereOfPromulgation);
/* 173 */     accumulate(localElement1, "TyperNotation", this.typerNotation);
/* 174 */     accumulate(localElement1, "PromulgationAmount", this.promulgationAmount);
/* 175 */     accumulate(localElement1, "PageAmount", this.pageAmount);
/* 176 */     accumulate(localElement1, "ReplyFors", this.replyFors);
/* 177 */     accumulate(localElement1, "Direction", String.valueOf(this.direction));
/* 178 */     accumulate(localElement1, "ReferenceCodes", this.referenceCodes);
/* 179 */     if (this.appendixes != null && !this.appendixes.isEmpty()) {
/*     */       
/* 181 */       Element localElement2 = accumulate(localElement1, "Appendixes");
/* 182 */       Iterator<String> localIterator = this.appendixes.iterator();
/* 183 */       while (localIterator.hasNext()) {
/*     */         
/* 185 */         String str = localIterator.next();
/* 186 */         accumulate(localElement2, "Appendix", str);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 193 */     return Objects.toStringHelper(getClass()).add("Priority", this.priority).add("SphereOfPromulgation", this.sphereOfPromulgation).add("TyperNotation", this.typerNotation).add("PromulgationAmount", this.promulgationAmount).add("PageAmount", this.pageAmount).add("ReplyFors", this.replyFors).add("Direction", this.direction).add("ReferenceCodes", this.referenceCodes).add("Appendixes", this.appendixes).toString();
/*     */   }
/*     */ }


/* Location:              G:\BCY_task\2024\3.DTCB_LGSP\4.VNPT_Adapter\EdXML102-2.0.0.jar!\com\vnpt\xml\ed\header\OtherInfo.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */