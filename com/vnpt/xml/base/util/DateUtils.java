/*    */ package com.vnpt.xml.base.util;
/*    */ 
/*    */ import com.google.common.base.Strings;
/*    */ import java.text.ParseException;
/*    */ import java.text.SimpleDateFormat;
/*    */ import java.util.Date;
/*    */ import org.slf4j.Logger;
/*    */ import org.slf4j.LoggerFactory;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class DateUtils
/*    */ {
/* 14 */   private static final Logger LOG = LoggerFactory.getLogger(DateUtils.class);
/*    */   public static final String DEFAULT_DATE_FORMAT = "yyyy/MM/dd";
/*    */   public static final String DEFAULT_DATETIME_FORMAT = "yyyy/MM/dd HH:mm:ss";
/*    */   
/*    */   public static Date parse(String paramString1, String paramString2) {
/* 19 */     if (Strings.isNullOrEmpty(paramString1))
/* 20 */       return null; 
/* 21 */     if (Strings.isNullOrEmpty(paramString2))
/* 22 */       paramString2 = "yyyy/MM/dd"; 
/* 23 */     SimpleDateFormat localSimpleDateFormat = new SimpleDateFormat(paramString2);
/*    */     try {
/* 25 */       return localSimpleDateFormat.parse(paramString1);
/* 26 */     } catch (ParseException localParseException) {
/* 27 */       LOG.warn("Could not parse [{" + paramString1 + "}] to date with given format [{" + paramString2 + 
/* 28 */           "}] to date", localParseException);
/*    */       
/* 30 */       return null;
/*    */     } 
/*    */   }
/*    */   public static Date parse(String paramString) {
/* 34 */     return parse(paramString, "yyyy/MM/dd");
/*    */   }
/*    */   
/*    */   public static String format(Date paramDate, String paramString) {
/* 38 */     if (paramDate == null)
/* 39 */       return null; 
/* 40 */     if (Strings.isNullOrEmpty(paramString))
/* 41 */       paramString = "yyyy/MM/dd"; 
/* 42 */     SimpleDateFormat localSimpleDateFormat = new SimpleDateFormat(paramString);
/* 43 */     return localSimpleDateFormat.format(paramDate);
/*    */   }
/*    */   
/*    */   public static String format(Date paramDate) {
/* 47 */     return format(paramDate, "yyyy/MM/dd");
/*    */   }
/*    */ }


/* Location:              G:\BCY_task\2024\3.DTCB_LGSP\4.VNPT_Adapter\EdXML102-2.0.0.jar!\com\vnpt\xml\bas\\util\DateUtils.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */