/*   */ package com.vnpt.xml.base.util;
/*   */ 
/*   */ import java.util.UUID;
/*   */ 
/*   */ public class UUidUtils
/*   */ {
/*   */   public static String generate() {
/* 8 */     UUID localUUID = UUID.randomUUID();
/* 9 */     return localUUID.toString();
/*   */   }
/*   */ }


/* Location:              G:\BCY_task\2024\3.DTCB_LGSP\4.VNPT_Adapter\EdXML102-2.0.0.jar!\com\vnpt\xml\bas\\util\UUidUtils.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */