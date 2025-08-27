/*    */ package com.vnpt.xml.ed.header;
/*    */ 
/*    */ import com.google.common.base.Objects;
/*    */ import com.vnpt.xml.base.BaseElement;
/*    */ import com.vnpt.xml.base.util.BaseXmlUtils;
/*    */ import org.jdom2.Element;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class DocumentType
/*    */   extends BaseElement
/*    */ {
/*    */   private int type;
/*    */   private int typeDetail;
/*    */   private String typeName;
/*    */   
/*    */   public DocumentType() {}
/*    */   
/*    */   public DocumentType(int paramInt, String paramString) {
/* 20 */     this.type = paramInt;
/* 21 */     this.typeName = paramString;
/*    */   }
/*    */ 
/*    */   
/*    */   public DocumentType(int paramInt1, int paramInt2, String paramString) {
/* 26 */     this.type = paramInt1;
/* 27 */     this.typeDetail = paramInt2;
/* 28 */     this.typeName = paramString;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getType() {
/* 33 */     return this.type;
/*    */   }
/*    */ 
/*    */   
/*    */   public void setType(int paramInt) {
/* 38 */     this.type = paramInt;
/*    */   }
/*    */ 
/*    */   
/*    */   public int getTypeDetail() {
/* 43 */     return this.typeDetail;
/*    */   }
/*    */ 
/*    */   
/*    */   public void setTypeDetail(int paramInt) {
/* 48 */     this.typeDetail = paramInt;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getTypeName() {
/* 53 */     return this.typeName;
/*    */   }
/*    */ 
/*    */   
/*    */   public void setTypeName(String paramString) {
/* 58 */     this.typeName = paramString;
/*    */   }
/*    */ 
/*    */   
/*    */   public static DocumentType fromContent(Element paramElement) {
/* 63 */     return new DocumentType(BaseXmlUtils.getInt(paramElement, "Type", 2), BaseXmlUtils.getInt(paramElement, "TypeDetail", -1), BaseXmlUtils.getString(paramElement, "TypeName"));
/*    */   }
/*    */ 
/*    */   
/*    */   public void accumulate(Element paramElement) {
/* 68 */     Element localElement = accumulate(paramElement, "DocumentType");
/* 69 */     accumulate(localElement, "Type", this.type);
/* 70 */     accumulate(localElement, "TypeDetail", this.typeDetail);
/* 71 */     accumulate(localElement, "TypeName", this.typeName);
/*    */   }
/*    */ 
/*    */   
/*    */   public String toString() {
/* 76 */     return Objects.toStringHelper(getClass()).add("Type", this.type).add("TypeDetail", this.typeDetail).add("TypeName", this.typeName).toString();
/*    */   }
/*    */ }


/* Location:              G:\BCY_task\2024\3.DTCB_LGSP\4.VNPT_Adapter\EdXML102-2.0.0.jar!\com\vnpt\xml\ed\header\DocumentType.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */