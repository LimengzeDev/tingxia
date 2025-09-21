package com.google.android.exoplayer2.upstream.crypto;

import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.nio.ByteBuffer;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.ShortBufferException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public final class AesFlushingCipher {
   private final int blockSize;
   private final Cipher cipher;
   private final byte[] flushedBlock;
   private int pendingXorBytes;
   private final byte[] zerosBlock;

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public AesFlushingCipher(int var1, byte[] var2, long var3, long var5) {
      NoSuchAlgorithmException var29;
      label76: {
         label77: {
            label78: {
               label65: {
                  int var7;
                  long var8;
                  Cipher var11;
                  try {
                     var11 = Cipher.getInstance("AES/CTR/NoPadding");
                     this.cipher = var11;
                     var7 = var11.getBlockSize();
                     this.blockSize = var7;
                     this.zerosBlock = new byte[var7];
                     this.flushedBlock = new byte[var7];
                     var8 = var5 / (long)var7;
                  } catch (NoSuchAlgorithmException var20) {
                     var29 = var20;
                     boolean var32 = false;
                     break label76;
                  } catch (NoSuchPaddingException var21) {
                     var28 = var21;
                     boolean var31 = false;
                     break label77;
                  } catch (InvalidKeyException var22) {
                     var27 = var22;
                     boolean var30 = false;
                     break label78;
                  } catch (InvalidAlgorithmParameterException var23) {
                     var10000 = var23;
                     boolean var10001 = false;
                     break label65;
                  }

                  var7 = (int)(var5 % (long)var7);

                  try {
                     SecretKeySpec var10 = new SecretKeySpec(var2, Util.splitAtFirst(var11.getAlgorithm(), "/")[0]);
                     IvParameterSpec var24 = new IvParameterSpec(this.getInitializationVector(var3, var8));
                     var11.init(var1, var10, var24);
                  } catch (NoSuchAlgorithmException var16) {
                     var29 = var16;
                     boolean var36 = false;
                     break label76;
                  } catch (NoSuchPaddingException var17) {
                     var28 = var17;
                     boolean var35 = false;
                     break label77;
                  } catch (InvalidKeyException var18) {
                     var27 = var18;
                     boolean var34 = false;
                     break label78;
                  } catch (InvalidAlgorithmParameterException var19) {
                     var10000 = var19;
                     boolean var33 = false;
                     break label65;
                  }

                  if (var7 == 0) {
                     return;
                  }

                  try {
                     this.updateInPlace(new byte[var7], 0, var7);
                     return;
                  } catch (NoSuchAlgorithmException var12) {
                     var29 = var12;
                     boolean var40 = false;
                     break label76;
                  } catch (NoSuchPaddingException var13) {
                     var28 = var13;
                     boolean var39 = false;
                     break label77;
                  } catch (InvalidKeyException var14) {
                     var27 = var14;
                     boolean var38 = false;
                     break label78;
                  } catch (InvalidAlgorithmParameterException var15) {
                     var10000 = var15;
                     boolean var37 = false;
                  }
               }

               InvalidAlgorithmParameterException var25 = var10000;
               throw new RuntimeException(var25);
            }

            InvalidKeyException var41 = var27;
            throw new RuntimeException(var41);
         }

         NoSuchPaddingException var42 = var28;
         throw new RuntimeException(var42);
      }

      NoSuchAlgorithmException var43 = var29;
      throw new RuntimeException(var43);
   }

   public AesFlushingCipher(int var1, byte[] var2, String var3, long var4) {
      this(var1, var2, getFNV64Hash(var3), var4);
   }

   private static long getFNV64Hash(String var0) {
      long var2 = 0L;
      if (var0 == null) {
         return 0L;
      } else {
         for (int var1 = 0; var1 < var0.length(); var1++) {
            var2 ^= (long)var0.charAt(var1);
            var2 += (var2 << 1) + (var2 << 4) + (var2 << 5) + (var2 << 7) + (var2 << 8) + (var2 << 40);
         }

         return var2;
      }
   }

   private byte[] getInitializationVector(long var1, long var3) {
      return ByteBuffer.allocate(16).putLong(var1).putLong(var3).array();
   }

   private int nonFlushingUpdate(byte[] var1, int var2, int var3, byte[] var4, int var5) {
      try {
         return this.cipher.update(var1, var2, var3, var4, var5);
      } catch (ShortBufferException var6) {
         throw new RuntimeException(var6);
      }
   }

   public void update(byte[] var1, int var2, int var3, byte[] var4, int var5) {
      while (true) {
         int var6 = this.pendingXorBytes;
         if (var6 > 0) {
            var4[var5] = (byte)(var1[var2] ^ this.flushedBlock[this.blockSize - var6]);
            var5++;
            var2++;
            this.pendingXorBytes = var6 - 1;
            var6 = var3 - 1;
            var3 = var6;
            if (var6 != 0) {
               continue;
            }

            return;
         }

         var2 = this.nonFlushingUpdate(var1, var2, var3, var4, var5);
         if (var3 == var2) {
            return;
         }

         var6 = var3 - var2;
         int var7 = this.blockSize;
         var3 = 0;
         boolean var9 = true;
         boolean var8;
         if (var6 < var7) {
            var8 = true;
         } else {
            var8 = false;
         }

         Assertions.checkState(var8);
         var2 = var5 + var2;
         var5 = this.blockSize - var6;
         this.pendingXorBytes = var5;
         if (this.nonFlushingUpdate(this.zerosBlock, 0, var5, this.flushedBlock, 0) == this.blockSize) {
            var8 = var9;
         } else {
            var8 = false;
         }

         Assertions.checkState(var8);

         while (var3 < var6) {
            var4[var2] = this.flushedBlock[var3];
            var3++;
            var2++;
         }

         return;
      }
   }

   public void updateInPlace(byte[] var1, int var2, int var3) {
      this.update(var1, var2, var3, var1, var2);
   }
}
