/*     */ package com.vnpt.xml.base.header;
/*     */ 
/*     */ import com.google.common.base.Objects;
/*     */ import com.vnpt.xml.base.BaseElement;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import org.jdom2.Element;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class TraceHeaderList
/*     */   extends BaseElement
/*     */ {
/*     */   private String id;
/*     */   private String version;
/*     */   private String paper;
/*     */   private List<TraceHeader> traceHeaders;
/*     */   private Bussiness bussiness;
/*     */   
/*     */   public String getId() {
/*  23 */     return this.id;
/*     */   }
/*     */   
/*     */   public void setId(String paramString) {
/*  27 */     this.id = paramString;
/*     */   }
/*     */   
/*     */   public String getVersion() {
/*  31 */     return this.version;
/*     */   }
/*     */   
/*     */   public void setVersion(String paramString) {
/*  35 */     this.version = paramString;
/*     */   }
/*     */   
/*     */   public List<TraceHeader> getTraceHeaders() {
/*  39 */     return this.traceHeaders;
/*     */   }
/*     */   
/*     */   public void setTraceHeaders(List<TraceHeader> paramList) {
/*  43 */     this.traceHeaders = paramList;
/*     */   }
/*     */   
/*     */   public Bussiness getBussiness() {
/*  47 */     return this.bussiness;
/*     */   }
/*     */   
/*     */   public void setBussiness(Bussiness bussiness) {
/*  51 */     this.bussiness = bussiness;
/*     */   }
/*     */   
/*     */   public void addTraceHeader(TraceHeader paramTraceHeader) {
/*  55 */     if (this.traceHeaders == null)
/*  56 */       this.traceHeaders = new ArrayList<>(); 
/*  57 */     this.traceHeaders.add(paramTraceHeader);
/*     */   }
/*     */   
/*     */   public String getPaper() {
/*  61 */     return this.paper;
/*     */   }
/*     */   
/*     */   public void setPaper(String paper) {
/*  65 */     this.paper = paper;
/*     */   }
/*     */   
/*     */   public static TraceHeaderList fromContent(Element paramElement) {
/*  69 */     TraceHeaderList localTraceHeaderList = new TraceHeaderList();
/*  70 */     localTraceHeaderList.setId(getAttribute(paramElement, "id"));
/*  71 */     localTraceHeaderList.setVersion(getAttribute(paramElement, "version"));
/*  72 */     List<?> localList = paramElement.getChildren();
/*  73 */     if (localList == null || localList.size() == 0)
/*  74 */       return localTraceHeaderList; 
/*  75 */     Iterator<?> localIterator = localList.iterator();
/*  76 */     while (localIterator.hasNext()) {
/*  77 */       Element localElement = (Element)localIterator.next();
/*  78 */       if ("TraceHeader".equals(localElement.getName()))
/*  79 */         localTraceHeaderList.addTraceHeader(TraceHeader.fromContent(localElement)); 
/*  80 */       if ("Bussiness".equals(localElement.getName()))
/*  81 */         localTraceHeaderList.setBussiness(Bussiness.fromContent(localElement)); 
/*     */     } 
/*  83 */     return localTraceHeaderList;
/*     */   }
/*     */   
/*     */   public void accumulate(Element paramElement) {
/*  87 */     Element localElement = accumulate(paramElement, "TraceHeaderList");
/*  88 */     accumulateAttribute(localElement, "id", this.id);
/*  89 */     accumulateAttribute(localElement, "version", this.version);
/*  90 */     accumulate(localElement, "Paper", this.paper);
/*  91 */     accumulate(localElement, this.bussiness);
/*  92 */     if (this.traceHeaders == null || this.traceHeaders.isEmpty())
/*     */       return; 
/*  94 */     Iterator<TraceHeader> localIterator = this.traceHeaders.iterator();
/*  95 */     while (localIterator.hasNext()) {
/*  96 */       TraceHeader localTraceHeader = localIterator.next();
/*  97 */       localTraceHeader.accumulate(localElement);
/*     */     } 
/*     */   }
/*     */   
/*     */   private void accumulate(Element paramElement, BaseElement paramBaseElement) {
/* 102 */     if (paramBaseElement == null)
/*     */       return; 
/* 104 */     paramBaseElement.accumulate(paramElement);
/*     */   }
/*     */   
/*     */   public String toString() {
/* 108 */     return Objects.toStringHelper(getClass()).add("Id", this.id).add("Version", this.version)
/* 109 */       .add("TraceHeader", this.traceHeaders).add("Paper", this.paper).add("Bussiness", this.bussiness)
/* 110 */       .toString();
/*     */   }
/*     */ }


/* Location:              G:\BCY_task\2024\3.DTCB_LGSP\4.VNPT_Adapter\EdXML102-2.0.0.jar!\com\vnpt\xml\base\header\TraceHeaderList.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */