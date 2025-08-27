/*    */ package com.vnpt.xml.base.io;
/*    */ 
/*    */ import com.google.common.hash.Hasher;
/*    */ import com.google.common.hash.Hashing;
/*    */ import com.google.common.io.BaseEncoding;
/*    */ import java.io.FilterInputStream;
/*    */ import java.io.IOException;
/*    */ import java.io.InputStream;
/*    */ 
/*    */ 
/*    */ public class Sha256CalculatingInputStream
/*    */   extends FilterInputStream
/*    */ {
/* 14 */   private final Hasher hasher = Hashing.sha256().newHasher();
/*    */   
/*    */   public Sha256CalculatingInputStream(InputStream paramInputStream) {
/* 17 */     super(paramInputStream);
/*    */   }
/*    */   
/*    */   public int read() throws IOException {
/* 21 */     int i = this.in.read();
/* 22 */     if (i != -1)
/* 23 */       this.hasher.putByte((byte)(i & 0xFF)); 
/* 24 */     return i;
/*    */   }
/*    */   
/*    */   public int read(byte[] paramArrayOfByte, int paramInt1, int paramInt2) throws IOException {
/* 28 */     int i = this.in.read(paramArrayOfByte, paramInt1, paramInt2);
/* 29 */     this.hasher.putBytes(paramArrayOfByte, paramInt1, paramInt2);
/* 30 */     return i;
/*    */   }
/*    */   
/*    */   public String getHashCode() {
/* 34 */     return BaseEncoding.base16().lowerCase().encode(this.hasher.hash().asBytes());
/*    */   }
/*    */ }


/* Location:              G:\BCY_task\2024\3.DTCB_LGSP\4.VNPT_Adapter\EdXML102-2.0.0.jar!\com\vnpt\xml\base\io\Sha256CalculatingInputStream.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */