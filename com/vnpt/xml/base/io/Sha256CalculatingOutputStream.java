/*    */ package com.vnpt.xml.base.io;
/*    */ 
/*    */ import com.google.common.hash.Hasher;
/*    */ import com.google.common.hash.Hashing;
/*    */ import com.google.common.io.BaseEncoding;
/*    */ import java.io.FilterOutputStream;
/*    */ import java.io.IOException;
/*    */ import java.io.OutputStream;
/*    */ 
/*    */ 
/*    */ public class Sha256CalculatingOutputStream
/*    */   extends FilterOutputStream
/*    */ {
/* 14 */   private final Hasher hasher = Hashing.sha256().newHasher();
/*    */   
/*    */   public Sha256CalculatingOutputStream(OutputStream paramOutputStream) {
/* 17 */     super(paramOutputStream);
/*    */   }
/*    */   
/*    */   public void write(byte[] paramArrayOfByte, int paramInt1, int paramInt2) throws IOException {
/* 21 */     this.out.write(paramArrayOfByte, paramInt1, paramInt2);
/* 22 */     this.hasher.putBytes(paramArrayOfByte, paramInt1, paramInt2);
/*    */   }
/*    */   
/*    */   public void write(int paramInt) throws IOException {
/* 26 */     this.out.write(paramInt);
/* 27 */     this.hasher.putByte((byte)(paramInt & 0xFF));
/*    */   }
/*    */   
/*    */   public void close() throws IOException {
/* 31 */     super.close();
/*    */   }
/*    */   
/*    */   public String getHashCode() {
/* 35 */     return BaseEncoding.base16().lowerCase().encode(this.hasher.hash().asBytes());
/*    */   }
/*    */ }


/* Location:              G:\BCY_task\2024\3.DTCB_LGSP\4.VNPT_Adapter\EdXML102-2.0.0.jar!\com\vnpt\xml\base\io\Sha256CalculatingOutputStream.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */