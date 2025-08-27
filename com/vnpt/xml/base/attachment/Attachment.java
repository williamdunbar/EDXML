/*     */ package com.vnpt.xml.base.attachment;
/*     */ 
/*     */ import com.google.common.base.Objects;
/*     */ import com.google.common.base.Strings;
/*     */ import com.google.common.io.BaseEncoding;
/*     */ import com.google.common.io.ByteStreams;
/*     */ import com.google.common.io.Files;
/*     */ import com.vnpt.xml.base.util.BaseXmlUtils;
/*     */ import com.vnpt.xml.base.util.CompressUtils;
/*     */ import java.io.File;
/*     */ import java.io.FileInputStream;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.UUID;
/*     */ import org.apache.commons.codec.binary.Base64;
/*     */ import org.jdom2.Content;
/*     */ import org.jdom2.Element;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class Attachment
/*     */ {
/*  25 */   private String contentType = "application/zip";
/*     */   
/*     */   private String contentTransferEncoded;
/*     */   private String contentId;
/*     */   private String name;
/*     */   private String description;
/*     */   private File content;
/*     */   private String format;
/*     */   private String fieldName;
/*     */   private String mimeType;
/*     */   
/*     */   public Attachment() {}
/*     */   
/*     */   public Attachment(String paramString, File paramFile) {
/*  39 */     if (Strings.isNullOrEmpty(paramString))
/*  40 */       paramString = Files.getNameWithoutExtension(paramFile.getName()); 
/*  41 */     this.format = Files.getFileExtension(paramFile.getName());
/*  42 */     this.name = paramString;
/*  43 */     this.content = paramFile;
/*     */   }
/*     */   
/*     */   public Attachment(String paramString1, String paramString2, File paramFile) {
/*  47 */     if (Strings.isNullOrEmpty(paramString2))
/*  48 */       paramString2 = Files.getNameWithoutExtension(paramFile.getName()); 
/*  49 */     this.format = Files.getFileExtension(paramFile.getName());
/*  50 */     this.name = paramString2;
/*  51 */     this.content = paramFile;
/*  52 */     this.contentId = paramString1;
/*     */   }
/*     */   
/*     */   public Attachment(String paramString1, String paramString2, String paramString3, File paramFile) {
/*  56 */     if (Strings.isNullOrEmpty(paramString2))
/*  57 */       paramString2 = Files.getNameWithoutExtension(paramFile.getName()); 
/*  58 */     this.format = Files.getFileExtension(paramFile.getName());
/*  59 */     this.name = paramString2;
/*  60 */     this.description = paramString3;
/*  61 */     this.content = paramFile;
/*  62 */     this.contentId = paramString1;
/*     */   }
/*     */   
/*     */   public String getContentType() {
/*  66 */     return this.contentType;
/*     */   }
/*     */   
/*     */   public void setContentType(String paramString) {
/*  70 */     this.contentType = paramString;
/*     */   }
/*     */   
/*     */   public String getContentTransferEncoded() {
/*  74 */     return this.contentTransferEncoded;
/*     */   }
/*     */   
/*     */   public void setContentTransferEncoded(String paramString) {
/*  78 */     this.contentTransferEncoded = paramString;
/*     */   }
/*     */   
/*     */   public String getName() {
/*  82 */     return this.name;
/*     */   }
/*     */   
/*     */   public void setName(String paramString) {
/*  86 */     this.name = paramString;
/*     */   }
/*     */   
/*     */   public File getContent() {
/*  90 */     return this.content;
/*     */   }
/*     */   
/*     */   public void setContent(File paramFile) {
/*  94 */     this.content = paramFile;
/*     */   }
/*     */   
/*     */   public String getFieldName() {
/*  98 */     return this.fieldName;
/*     */   }
/*     */   
/*     */   public void setFieldName(String paramString) {
/* 102 */     this.fieldName = paramString;
/*     */   }
/*     */   
/*     */   public InputStream getInputStream() throws IOException {
/* 106 */     if (this.content != null)
/* 107 */       return new FileInputStream(this.content); 
/* 108 */     return null;
/*     */   }
/*     */   
/*     */   public void setFormat(String paramString) {
/* 112 */     this.format = paramString;
/*     */   }
/*     */   
/*     */   public String getFormat() {
/* 116 */     if (Strings.isNullOrEmpty(this.format))
/* 117 */       this.format = "unk"; 
/* 118 */     return this.format;
/*     */   }
/*     */   
/*     */   public String getMimeType() {
/* 122 */     return this.mimeType;
/*     */   }
/*     */   
/*     */   public void setMimeType(String paramString) {
/* 126 */     this.mimeType = paramString;
/*     */   }
/*     */   
/*     */   public String getContentId() {
/* 130 */     return this.contentId;
/*     */   }
/*     */   
/*     */   public void setContentId(String paramString) {
/* 134 */     if (Strings.isNullOrEmpty(paramString))
/*     */       return; 
/* 136 */     this.contentId = "cid:" + paramString;
/*     */   }
/*     */   
/*     */   public String getDescription() {
/* 140 */     return this.description;
/*     */   }
/*     */   
/*     */   public void setDescription(String paramString) {
/* 144 */     this.description = paramString;
/*     */   }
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
/*     */ 
/*     */ 
/*     */   
/*     */   public void accumulate(Element paramElement, String paramString) throws IOException {
/* 190 */     Element localElement = accumulateWithoutPrefix(paramElement, "Attachment");
/* 191 */     if (this.contentId == null) {
/* 192 */       this.contentId = UUID.randomUUID().toString();
/*     */     }
/* 194 */     String str = "";
/* 195 */     if (this.contentId.matches("cid")) {
/* 196 */       str = "cid:" + this.contentId;
/*     */     } else {
/*     */       
/* 199 */       str = this.contentId;
/*     */     } 
/* 201 */     accumulateWithoutPrefix(localElement, "ContentId", str);
/* 202 */     accumulateWithoutPrefix(localElement, "AttachmentName", this.name);
/* 203 */     accumulateWithoutPrefix(localElement, "Description", this.description);
/* 204 */     accumulateWithoutPrefix(localElement, "FieldName", this.fieldName);
/* 205 */     accumulateWithoutPrefix(localElement, "MimeType", this.mimeType);
/* 206 */     Object localObject = null;
/* 207 */     if ("pdf".equals(getFormat())) {
/*     */       
/* 209 */       this.contentType = "application/pdf";
/* 210 */       localObject = getInputStream();
/*     */     }
/* 212 */     else if ("zip".equals(getFormat())) {
/*     */       
/* 214 */       this.contentType = "application/zip";
/* 215 */       localObject = getInputStream();
/*     */     }
/*     */     else {
/*     */       
/* 219 */       this.contentType = "application/zip";
/* 220 */       localObject = new FileInputStream(CompressUtils.zip(getInputStream(), getFormat(), paramString));
/*     */     } 
/* 222 */     accumulateWithoutPrefix(localElement, "ContentType", this.contentType);
/* 223 */     this.contentTransferEncoded = BaseEncoding.base64().encode(ByteStreams.toByteArray((InputStream)localObject));
/* 224 */     accumulate(localElement, "ContentTransferEncoded", this.contentTransferEncoded);
/* 225 */     ((InputStream)localObject).close();
/*     */   }
/*     */   
/*     */   public static Attachment fromContent(Element paramElement, String paramString) throws IOException {
/* 229 */     Attachment localAttachment = new Attachment();
/* 230 */     List localList = paramElement.getChildren();
/* 231 */     if (localList == null || localList.size() == 0)
/* 232 */       return null; 
/* 233 */     Object localObject = localList.iterator();
/* 234 */     while (((Iterator)localObject).hasNext()) {
/* 235 */       Element localElement = ((Iterator<Element>)localObject).next();
/* 236 */       if ("ContentType".equals(localElement.getName()))
/* 237 */         localAttachment.setContentType(localElement.getText()); 
/* 238 */       if ("ContentTransferEncoded".equals(localElement.getName()))
/* 239 */         localAttachment.setContentTransferEncoded(localElement.getText()); 
/* 240 */       if ("ContentId".equals(localElement.getName()))
/* 241 */         localAttachment.setContentId(BaseXmlUtils.resolveContentId(localElement.getText())); 
/* 242 */       if ("AttachmentName".equals(localElement.getName()))
/* 243 */         localAttachment.setName(localElement.getText()); 
/* 244 */       if ("Description".equals(localElement.getName()))
/* 245 */         localAttachment.setDescription(localElement.getText()); 
/* 246 */       if ("Format".equals(localElement.getName()))
/* 247 */         localAttachment.setFormat(localElement.getText()); 
/* 248 */       if ("FieldName".equals(localElement.getName()))
/* 249 */         localAttachment.setFieldName(localElement.getText()); 
/* 250 */       if ("MimeType".equals(localElement.getName()))
/* 251 */         localAttachment.setMimeType(localElement.getText()); 
/*     */     } 
/* 253 */     localObject = localAttachment.getFormat();
/* 254 */     if (Strings.isNullOrEmpty((String)localObject) || "unk".equals(localObject))
/* 255 */       localAttachment.setFormat(getFormat(localAttachment.getName())); 
/* 256 */     parseContentFile(localAttachment, paramString);
/* 257 */     return localAttachment;
/*     */   }
/*     */   
/*     */   private static String getFormat(String paramString) {
/* 261 */     String str = Files.getFileExtension(paramString);
/* 262 */     if (Strings.isNullOrEmpty(str))
/* 263 */       return "unk"; 
/* 264 */     if (str.charAt(str.length() - 1) == '>')
/* 265 */       str = str.substring(0, str.length() - 1); 
/* 266 */     if (Strings.isNullOrEmpty(str))
/* 267 */       return "unk"; 
/* 268 */     return str;
/*     */   }
/*     */   
/*     */   private static void parseContentFile(Attachment paramAttachment, String paramString) throws IOException {
/* 272 */     File localFile = new File(paramString, String.valueOf(UUID.randomUUID().toString()) + "." + paramAttachment.getFormat());
/* 273 */     Files.write(Base64.decodeBase64(paramAttachment.getContentTransferEncoded()), localFile);
/* 274 */     if ("application/zip".equals(paramAttachment.getContentType()) && 
/* 275 */       !"zip".equals(paramAttachment.getFormat()))
/* 276 */       localFile = CompressUtils.unzip(localFile); 
/* 277 */     paramAttachment.setContent(localFile);
/*     */   }
/*     */   
/*     */   public String toString() {
/* 281 */     return Objects.toStringHelper(getClass()).add("contentType", this.contentType).add("name", this.name)
/* 282 */       .add("format", this.format).add("description", this.description).add("content", this.content)
/* 283 */       .add("fieldName", this.fieldName).toString();
/*     */   }
/*     */   
/*     */   protected Element accumulateWithoutPrefix(Element paramElement, String paramString1, String paramString2) {
/* 287 */     if (Strings.isNullOrEmpty(paramString2))
/* 288 */       return null; 
/* 289 */     Element localElement = new Element(paramString1, "http://www.mic.gov.vn/TBT/QCVN_102_2016");
/* 290 */     localElement.setText(paramString2);
/* 291 */     paramElement.addContent((Content)localElement);
/* 292 */     return localElement;
/*     */   }
/*     */   
/*     */   protected Element accumulateWithoutPrefix(Element paramElement, String paramString) {
/* 296 */     Element localElement = new Element(paramString, "http://www.mic.gov.vn/TBT/QCVN_102_2016");
/* 297 */     paramElement.addContent((Content)localElement);
/* 298 */     return localElement;
/*     */   }
/*     */   
/*     */   protected Element accumulate(Element paramElement, String paramString1, String paramString2) {
/* 302 */     if (Strings.isNullOrEmpty(paramString2))
/* 303 */       return null; 
/* 304 */     Element localElement = new Element(paramString1, "edXML", "http://www.mic.gov.vn/TBT/QCVN_102_2016");
/* 305 */     localElement.setText(paramString2);
/* 306 */     paramElement.addContent((Content)localElement);
/* 307 */     return localElement;
/*     */   }
/*     */ }


/* Location:              G:\BCY_task\2024\3.DTCB_LGSP\4.VNPT_Adapter\EdXML102-2.0.0.jar!\com\vnpt\xml\base\attachment\Attachment.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */