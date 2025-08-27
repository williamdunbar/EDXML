/*     */ package com.vnpt.xml.base.header;
/*     */ 
/*     */ import com.google.common.base.Objects;
/*     */ import com.vnpt.xml.base.BaseElement;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import org.jdom2.Document;
/*     */ import org.jdom2.Element;
/*     */ import org.jdom2.Namespace;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Header
/*     */   extends BaseElement
/*     */ {
/*     */   private IMessageHeader messageHeader;
/*     */   private TraceHeaderList traceHeaderList;
/*     */   private Signature signature;
/*     */   
/*     */   public Header() {}
/*     */   
/*     */   public Header(IMessageHeader paramIMessageHeader) {
/*  27 */     this.messageHeader = paramIMessageHeader;
/*     */   }
/*     */   
/*     */   public Header(IMessageHeader paramIMessageHeader, TraceHeaderList paramTraceHeaderList) {
/*  31 */     this.messageHeader = paramIMessageHeader;
/*  32 */     this.traceHeaderList = paramTraceHeaderList;
/*     */   }
/*     */ 
/*     */   
/*     */   public Header(IMessageHeader paramIMessageHeader, TraceHeaderList paramTraceHeaderList, Signature paramSignature) {
/*  37 */     this.messageHeader = paramIMessageHeader;
/*  38 */     this.traceHeaderList = paramTraceHeaderList;
/*  39 */     this.signature = paramSignature;
/*     */   }
/*     */   
/*     */   public IMessageHeader getMessageHeader() {
/*  43 */     return this.messageHeader;
/*     */   }
/*     */   
/*     */   public void setMessageHeader(IMessageHeader paramIMessageHeader) {
/*  47 */     this.messageHeader = paramIMessageHeader;
/*     */   }
/*     */   
/*     */   public TraceHeaderList getTraceHeaderList() {
/*  51 */     return this.traceHeaderList;
/*     */   }
/*     */   
/*     */   public void setTraceHeaderList(TraceHeaderList paramTraceHeaderList) {
/*  55 */     this.traceHeaderList = paramTraceHeaderList;
/*     */   }
/*     */   
/*     */   public Signature getSignature() {
/*  59 */     return this.signature;
/*     */   }
/*     */   
/*     */   public void setSignature(Signature paramSignature) {
/*  63 */     this.signature = paramSignature;
/*     */   }
/*     */   
/*     */   public static Header fromContent(Element paramElement, IMessageHeader paramIMessageHeader) {
/*  67 */     Header localHeader = new Header();
/*  68 */     List localList = paramElement.getChildren();
/*  69 */     if (localList == null || localList.size() == 0)
/*  70 */       return localHeader; 
/*  71 */     Iterator<Element> localIterator = localList.iterator();
/*  72 */     while (localIterator.hasNext()) {
/*  73 */       Element localElement = localIterator.next();
/*  74 */       if ("MessageHeader".equals(localElement.getName()))
/*  75 */         localHeader.setMessageHeader(paramIMessageHeader.fromContent(localElement)); 
/*  76 */       if ("TraceHeaderList".equals(localElement.getName()))
/*  77 */         localHeader.setTraceHeaderList(TraceHeaderList.fromContent(localElement)); 
/*  78 */       if ("Signature".equals(localElement.getName()))
/*  79 */         localHeader.setSignature(Signature.fromContent(localElement)); 
/*     */     } 
/*  81 */     return localHeader;
/*     */   }
/*     */   
/*     */   public static Element getContent(Document paramDocument) {
/*  85 */     Element localElement1 = paramDocument.getRootElement().getChild("edXMLEnvelope", 
/*  86 */         Namespace.getNamespace("http://www.mic.gov.vn/TBT/QCVN_102_2016"));
/*  87 */     if (localElement1 == null)
/*  88 */       return null; 
/*  89 */     List localList = localElement1.getChildren();
/*  90 */     if (localList != null && localList.size() > 0) {
/*  91 */       Iterator<Element> localIterator = localList.iterator();
/*  92 */       while (localIterator.hasNext()) {
/*  93 */         Element localElement2 = localIterator.next();
/*  94 */         if ("edXMLHeader".equals(localElement2.getName()))
/*  95 */           return localElement2; 
/*     */       } 
/*     */     } 
/*  98 */     return null;
/*     */   }
/*     */   
/*     */   public void accumulate(Element paramElement) {
/* 102 */     Element localElement = accumulate(paramElement, "edXMLHeader");
/* 103 */     accumulate(localElement, (BaseElement)this.messageHeader);
/* 104 */     accumulate(localElement, this.traceHeaderList);
/* 105 */     accumulate(localElement, this.signature);
/*     */   }
/*     */   
/*     */   private void accumulate(Element paramElement, BaseElement paramBaseElement) {
/* 109 */     if (paramBaseElement == null)
/*     */       return; 
/* 111 */     paramBaseElement.accumulate(paramElement);
/*     */   }
/*     */   
/*     */   public String toString() {
/* 115 */     return Objects.toStringHelper(getClass()).add("MessageHeader", this.messageHeader)
/* 116 */       .add("TraceHeaderList", this.traceHeaderList).add("Signature", this.signature)
/* 117 */       .toString();
/*     */   }
/*     */ }


/* Location:              G:\BCY_task\2024\3.DTCB_LGSP\4.VNPT_Adapter\EdXML102-2.0.0.jar!\com\vnpt\xml\base\header\Header.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */