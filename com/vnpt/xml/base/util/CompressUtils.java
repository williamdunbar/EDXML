/*    */ package com.vnpt.xml.base.util;
/*    */ 
/*    */ import com.google.common.io.ByteStreams;
/*    */ import java.io.File;
/*    */ import java.io.FileOutputStream;
/*    */ import java.io.IOException;
/*    */ import java.io.InputStream;
/*    */ import java.util.Enumeration;
/*    */ import java.util.UUID;
/*    */ import java.util.zip.ZipEntry;
/*    */ import java.util.zip.ZipFile;
/*    */ import java.util.zip.ZipOutputStream;
/*    */ 
/*    */ public class CompressUtils
/*    */ {
/*    */   public static File unzip(File paramFile) throws IOException {
/* 17 */     ZipFile localZipFile = new ZipFile(paramFile);
/* 18 */     Enumeration<? extends ZipEntry> localEnumeration = localZipFile.entries();
/* 19 */     if (!localEnumeration.hasMoreElements())
/* 20 */       return null; 
/* 21 */     ZipEntry localZipEntry = localEnumeration.nextElement();
/* 22 */     File localFile1 = new File(paramFile.getParentFile(), localZipEntry.getName());
/* 23 */     FileOutputStream localFileOutputStream = new FileOutputStream(localFile1);
/* 24 */     InputStream localInputStream = localZipFile.getInputStream(localZipEntry);
/*    */     try {
/* 26 */       ByteStreams.copy(localInputStream, localFileOutputStream);
/* 27 */       File localFile2 = localFile1;
/* 28 */       return localFile2;
/*    */     } finally {
/* 30 */       localInputStream.close();
/* 31 */       localFileOutputStream.close();
/*    */     } 
/*    */   }
/*    */   
/*    */   public static File zip(InputStream paramInputStream, String paramString1, String paramString2) throws IOException {
/* 36 */     String str = UUID.randomUUID().toString();
/* 37 */     File localFile = new File(paramString2, String.valueOf(str) + ".zip");
/* 38 */     ZipOutputStream localZipOutputStream = new ZipOutputStream(new FileOutputStream(localFile));
/* 39 */     ZipEntry localZipEntry = new ZipEntry(String.valueOf(str) + "." + paramString1);
/* 40 */     localZipOutputStream.putNextEntry(localZipEntry);
/* 41 */     ByteStreams.copy(paramInputStream, localZipOutputStream);
/* 42 */     localZipOutputStream.close();
/* 43 */     return localFile;
/*    */   }
/*    */ }


/* Location:              G:\BCY_task\2024\3.DTCB_LGSP\4.VNPT_Adapter\EdXML102-2.0.0.jar!\com\vnpt\xml\bas\\util\CompressUtils.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */