/*     */ package com.vnpt.xml.base.util;
/*     */ import com.vnpt.xml.base.Content;
/*     */ import com.vnpt.xml.base.io.Sha256CalculatingInputStream;
/*     */ import com.vnpt.xml.base.io.Sha256CalculatingOutputStream;
/*     */ import com.vnpt.xml.base.parser.ParserException;
/*     */ import java.io.File;
/*     */ import java.io.FileInputStream;
/*     */ import java.io.FileOutputStream;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.io.OutputStream;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.UUID;
/*     */ import javax.xml.parsers.DocumentBuilder;
/*     */ import javax.xml.parsers.DocumentBuilderFactory;
/*     */ import org.jdom2.Document;
/*     */ import org.jdom2.Element;
/*     */ import org.jdom2.input.DOMBuilder;
/*     */ import org.jdom2.output.Format;
/*     */ import org.jdom2.output.XMLOutputter;
/*     */ import org.w3c.dom.Document;
/*     */ 
/*     */ public class BaseXmlUtils {
/*     */   public static String getString(Element paramElement, String paramString) {
/*  26 */     if (paramElement == null)
/*  27 */       return null; 
/*  28 */     List localList = paramElement.getChildren();
/*  29 */     if (localList == null)
/*  30 */       return null; 
/*  31 */     Iterator<Element> localIterator = localList.iterator();
/*  32 */     while (localIterator.hasNext()) {
/*  33 */       Element localElement = localIterator.next();
/*  34 */       if (paramString.equals(localElement.getName()))
/*  35 */         return localElement.getText(); 
/*     */     } 
/*  37 */     return null;
/*     */   }
/*     */   
/*     */   public static int getInt(Element paramElement, String paramString, int paramInt) {
/*     */     try {
/*  42 */       String str = getString(paramElement, paramString);
/*  43 */       if (str == null)
/*  44 */         return paramInt; 
/*  45 */       return Integer.valueOf(str).intValue();
/*  46 */     } catch (Exception exception) {
/*     */       
/*  48 */       return paramInt;
/*     */     } 
/*     */   }
/*     */   public static boolean getBoolean(Element paramElement, String paramString, boolean paramBoolean) {
/*     */     try {
/*  53 */       String str = getString(paramElement, paramString);
/*  54 */       if (str == null)
/*  55 */         return paramBoolean; 
/*  56 */       return Boolean.valueOf(str).booleanValue();
/*  57 */     } catch (Exception exception) {
/*     */       
/*  59 */       return paramBoolean;
/*     */     } 
/*     */   }
/*     */   public static void deleteFolder(File paramFile) {
/*  63 */     if (paramFile.isDirectory()) {
/*  64 */       File[] arrayOfFile1 = paramFile.listFiles();
/*  65 */       if (arrayOfFile1 != null && arrayOfFile1.length > 0) {
/*  66 */         byte b; int i; File[] arrayOfFile; for (i = (arrayOfFile = arrayOfFile1).length, b = 0; b < i; ) { File localFile = arrayOfFile[b];
/*  67 */           deleteFolder(localFile); b++; } 
/*  68 */       }  paramFile.delete();
/*     */     } else {
/*  70 */       paramFile.delete();
/*     */     } 
/*     */   }
/*     */   
/*     */   public static String join(List<String> paramList) {
/*  75 */     if (paramList == null || paramList.isEmpty())
/*  76 */       return ""; 
/*  77 */     StringBuffer localStringBuffer = new StringBuffer();
/*  78 */     Iterator<String> localIterator = paramList.iterator();
/*  79 */     while (localIterator.hasNext()) {
/*  80 */       String str = localIterator.next();
/*  81 */       localStringBuffer.append(str);
/*  82 */       localStringBuffer.append(";");
/*     */     } 
/*  84 */     localStringBuffer.deleteCharAt(localStringBuffer.length() - 1);
/*  85 */     return localStringBuffer.toString();
/*     */   }
/*     */   
/*     */   public static String getSha256Content(File paramFile) throws IOException {
/*  89 */     Sha256CalculatingInputStream localSha256CalculatingInputStream = new Sha256CalculatingInputStream(
/*  90 */         new FileInputStream(paramFile)); do {  }
/*  91 */     while (localSha256CalculatingInputStream.read() != -1);
/*  92 */     localSha256CalculatingInputStream.close();
/*  93 */     return localSha256CalculatingInputStream.getHashCode();
/*     */   }
/*     */   
/*     */   public static String resolveContentId(String paramString) {
/*  97 */     if (paramString.startsWith("cid:"))
/*  98 */       paramString = paramString.substring(4); 
/*  99 */     return paramString;
/*     */   }
/*     */ 
/*     */   
/*     */   public static Content buildContent(Document paramDocument, String paramString1, String paramString2) throws IOException {
/* 104 */     File localFile = new File(paramString2, String.valueOf(UUID.randomUUID().toString()) + "." + paramString1);
/* 105 */     XMLOutputter localXMLOutputter = new XMLOutputter(Format.getPrettyFormat());
/* 106 */     Sha256CalculatingOutputStream localSha256CalculatingOutputStream = new Sha256CalculatingOutputStream(
/* 107 */         new FileOutputStream(localFile));
/* 108 */     localXMLOutputter.output(paramDocument, (OutputStream)localSha256CalculatingOutputStream);
/* 109 */     localSha256CalculatingOutputStream.close();
/* 110 */     String str = localSha256CalculatingOutputStream.getHashCode();
/* 111 */     return new Content(localFile, str);
/*     */   }
/*     */   
/*     */   public static Document getDocument(InputStream paramInputStream) throws ParserException {
/*     */     try {
/* 116 */       DocumentBuilderFactory localDocumentBuilderFactory = DocumentBuilderFactory.newInstance();
/* 117 */       DocumentBuilder localDocumentBuilder = localDocumentBuilderFactory.newDocumentBuilder();
/* 118 */       Document localDocument = localDocumentBuilder.parse(paramInputStream);
/* 119 */       DOMBuilder localDOMBuilder = new DOMBuilder();
/* 120 */       return localDOMBuilder.build(localDocument);
/* 121 */     } catch (Exception localException) {
/* 122 */       throw new ParserException("Error occurs during parsing", localException);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              G:\BCY_task\2024\3.DTCB_LGSP\4.VNPT_Adapter\EdXML102-2.0.0.jar!\com\vnpt\xml\bas\\util\BaseXmlUtils.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */