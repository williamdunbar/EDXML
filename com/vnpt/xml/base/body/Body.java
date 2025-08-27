/*    */ package com.vnpt.xml.base.body;
/*    */ 
/*    */ import com.google.common.base.Objects;
/*    */ import com.vnpt.xml.base.BaseElement;
/*    */ import java.util.Iterator;
/*    */ import java.util.List;
/*    */ import org.jdom2.Document;
/*    */ import org.jdom2.Element;
/*    */ import org.jdom2.Namespace;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class Body
/*    */   extends BaseElement
/*    */ {
/*    */   private Manifest manifest;
/*    */   
/*    */   public Body() {}
/*    */   
/*    */   public Body(Manifest paramManifest) {
/* 23 */     this.manifest = paramManifest;
/*    */   }
/*    */   
/*    */   public Manifest getManifest() {
/* 27 */     return this.manifest;
/*    */   }
/*    */   
/*    */   public void setManifest(Manifest paramManifest) {
/* 31 */     this.manifest = paramManifest;
/*    */   }
/*    */   
/*    */   public static Body fromContent(Element paramElement) {
/* 35 */     Body localBody = new Body();
/* 36 */     List localList = paramElement.getChildren();
/* 37 */     if (localList == null || localList.size() == 0)
/* 38 */       return localBody; 
/* 39 */     Iterator<Element> localIterator = localList.iterator();
/* 40 */     while (localIterator.hasNext()) {
/* 41 */       Element localElement = localIterator.next();
/* 42 */       if ("Manifest".equals(localElement.getName())) {
/* 43 */         localBody.setManifest(Manifest.fromContent(localElement)); continue;
/* 44 */       }  if ("edXMLManifest".equals(localElement.getName()))
/* 45 */         localBody.setManifest(Manifest.fromContent(localElement)); 
/*    */     } 
/* 47 */     return localBody;
/*    */   }
/*    */   
/*    */   public static Element getContent(Document paramDocument) {
/* 51 */     Element localElement1 = paramDocument.getRootElement().getChild("edXMLEnvelope", 
/* 52 */         Namespace.getNamespace("http://www.mic.gov.vn/TBT/QCVN_102_2016"));
/* 53 */     if (localElement1 == null)
/* 54 */       return null; 
/* 55 */     List localList = localElement1.getChildren();
/* 56 */     if (localList != null && localList.size() > 0) {
/* 57 */       Iterator<Element> localIterator = localList.iterator();
/* 58 */       while (localIterator.hasNext()) {
/* 59 */         Element localElement2 = localIterator.next();
/* 60 */         if ("edXMLBody".equals(localElement2.getName()))
/* 61 */           return localElement2; 
/*    */       } 
/*    */     } 
/* 64 */     return null;
/*    */   }
/*    */   
/*    */   public void accumulate(Element paramElement) {
/* 68 */     Element localElement = accumulate(paramElement, "edXMLBody");
/* 69 */     if (this.manifest == null)
/*    */       return; 
/* 71 */     this.manifest.accumulate(localElement);
/*    */   }
/*    */   
/*    */   public String toString() {
/* 75 */     return Objects.toStringHelper(getClass()).add("edXMLManifest", this.manifest).toString();
/*    */   }
/*    */ }


/* Location:              G:\BCY_task\2024\3.DTCB_LGSP\4.VNPT_Adapter\EdXML102-2.0.0.jar!\com\vnpt\xml\base\body\Body.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */