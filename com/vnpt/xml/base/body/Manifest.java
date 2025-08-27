/*    */ package com.vnpt.xml.base.body;
/*    */ 
/*    */ import com.google.common.base.Objects;
/*    */ import com.vnpt.xml.base.BaseElement;
/*    */ import java.util.ArrayList;
/*    */ import java.util.Iterator;
/*    */ import java.util.List;
/*    */ import org.jdom2.Element;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class Manifest
/*    */   extends BaseElement
/*    */ {
/* 16 */   private String version = "1.0";
/*    */   
/*    */   private List<Reference> references;
/*    */   
/*    */   public Manifest() {}
/*    */   
/*    */   public Manifest(Reference paramReference) {
/* 23 */     this.references = new ArrayList<>();
/* 24 */     this.references.add(paramReference);
/*    */   }
/*    */   
/*    */   public String getVersion() {
/* 28 */     return this.version;
/*    */   }
/*    */   
/*    */   public void setVersion(String paramString) {
/* 32 */     this.version = paramString;
/*    */   }
/*    */   
/*    */   public List<Reference> getReferences() {
/* 36 */     return this.references;
/*    */   }
/*    */   
/*    */   public void setReferences(List<Reference> paramList) {
/* 40 */     this.references = paramList;
/*    */   }
/*    */   
/*    */   public void addReference(Reference paramReference) {
/* 44 */     if (this.references == null)
/* 45 */       this.references = new ArrayList<>(); 
/* 46 */     this.references.add(paramReference);
/*    */   }
/*    */   
/*    */   public static Manifest fromContent(Element paramElement) {
/* 50 */     Manifest localManifest = new Manifest();
/* 51 */     List localList = paramElement.getChildren();
/* 52 */     if (localList == null || localList.size() == 0)
/* 53 */       return localManifest; 
/* 54 */     Iterator<Element> localIterator = localList.iterator();
/* 55 */     while (localIterator.hasNext()) {
/* 56 */       Element localElement = localIterator.next();
/* 57 */       if ("Reference".equals(localElement.getName())) {
/* 58 */         Reference localReference = Reference.fromContent(localElement);
/* 59 */         if (localReference != null)
/* 60 */           localManifest.addReference(localReference); 
/*    */       } 
/*    */     } 
/* 63 */     return localManifest;
/*    */   }
/*    */   
/*    */   public void accumulate(Element paramElement) {
/* 67 */     Element localElement = accumulate(paramElement, "edXMLManifest");
/* 68 */     accumulateAttribute(localElement, "version", this.version);
/* 69 */     if (this.references == null || this.references.isEmpty())
/*    */       return; 
/* 71 */     Iterator<Reference> localIterator = this.references.iterator();
/* 72 */     while (localIterator.hasNext()) {
/* 73 */       Reference localReference = localIterator.next();
/* 74 */       localReference.accumulate(localElement);
/*    */     } 
/*    */   }
/*    */   
/*    */   public String toString() {
/* 79 */     return Objects.toStringHelper(getClass()).add("version", this.version).add("Reference", this.references)
/* 80 */       .toString();
/*    */   }
/*    */ }


/* Location:              G:\BCY_task\2024\3.DTCB_LGSP\4.VNPT_Adapter\EdXML102-2.0.0.jar!\com\vnpt\xml\base\body\Manifest.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */