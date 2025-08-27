/*     */ package com.vnpt.xml.base.util;
/*     */ 
/*     */ import com.google.common.base.Charsets;
/*     */ import com.google.common.io.BaseEncoding;
/*     */ import java.io.InputStream;
/*     */ import java.io.InputStreamReader;
/*     */ import java.io.OutputStream;
/*     */ import java.io.OutputStreamWriter;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public final class Encoders
/*     */ {
/*  21 */   private static final char[] HEX_DIGIT = new char[] { '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F' };
/*     */   
/*     */   private static final String LINE_SEPARATORS = "\r\n";
/*     */   
/*     */   private Encoders() {
/*  26 */     throw new AssertionError("The Encoders utility must not be instantiated.");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static byte[] utf8encode(String source) {
/*  33 */     if (source == null) return null; 
/*  34 */     if (source.length() == 0) return new byte[0];
/*     */     
/*  36 */     return source.getBytes(Charsets.UTF_8);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String utf8decode(byte[] source) {
/*  43 */     if (source == null) return null; 
/*  44 */     if (source.length == 0) return "";
/*     */     
/*  46 */     return new String(source, Charsets.UTF_8);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static byte[] base64Encode(byte[] source) {
/*  53 */     return utf8encode(BaseEncoding.base64().encode(source));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static byte[] base64Decode(byte[] source) {
/*  60 */     return BaseEncoding.base64().decode(utf8decode(source));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String base64EncodeText(byte[] source) {
/*  67 */     return BaseEncoding.base64().encode(source);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String base64UrlEncodeText(byte[] source) {
/*  74 */     return BaseEncoding.base64Url().encode(source);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static byte[] base64DecodeText(String source) {
/*  81 */     return BaseEncoding.base64().decode(source);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static byte[] base64UrlDecodeText(String source) {
/*  88 */     return BaseEncoding.base64Url().decode(source);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String bytesToHex(byte[] bytes) {
/*  95 */     return bytesToHex(bytes, true);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static OutputStream createMimeEncodingStream(OutputStream output) {
/* 105 */     return BaseEncoding.base64().withSeparator("\r\n", 76).encodingStream(new OutputStreamWriter(output));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static InputStream createMimeDecodingStream(InputStream input) {
/* 115 */     return BaseEncoding.base64().withSeparator("\r\n", 76).decodingStream(new InputStreamReader(input));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static OutputStream createPemEncodingStream(OutputStream output) {
/* 125 */     return BaseEncoding.base64().withSeparator("\r\n", 64).encodingStream(new OutputStreamWriter(output));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static InputStream createPemDecodingStream(InputStream input) {
/* 135 */     return BaseEncoding.base64().withSeparator("\r\n", 64).decodingStream(new InputStreamReader(input));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static String bytesToHex(byte[] bytes, boolean lowercase) {
/* 142 */     char[] hexChars = new char[bytes.length * 2];
/*     */ 
/*     */ 
/*     */     
/* 146 */     int ms = lowercase ? 0 : 16;
/*     */     
/* 148 */     for (int index = 0; index < bytes.length; index++) {
/* 149 */       int value = bytes[index] & 0xFF;
/* 150 */       hexChars[index * 2] = HEX_DIGIT[value >>> 4 | ms];
/* 151 */       hexChars[index * 2 + 1] = HEX_DIGIT[value & 0xF | ms];
/*     */     } 
/*     */     
/* 154 */     return new String(hexChars);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static byte[] hexToBytes(String hex) {
/* 161 */     int len = hex.length();
/* 162 */     if (len % 2 != 0) throw new IllegalArgumentException("The hex value: [" + hex + "] is not valid.");
/*     */     
/* 164 */     byte[] bytes = new byte[len / 2];
/*     */     
/* 166 */     for (int index = 0; index < len; index += 2) {
/* 167 */       bytes[index / 2] = (byte)(Character.digit(hex.charAt(index), 16) << 4 | Character.digit(hex.charAt(index + 1), 16));
/*     */     }
/*     */     
/* 170 */     return bytes;
/*     */   }
/*     */ }


/* Location:              G:\BCY_task\2024\3.DTCB_LGSP\4.VNPT_Adapter\EdXML102-2.0.0.jar!\com\vnpt\xml\bas\\util\Encoders.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */