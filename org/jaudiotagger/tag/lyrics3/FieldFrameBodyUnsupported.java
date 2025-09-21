package org.jaudiotagger.tag.lyrics3;

import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.util.Arrays;
import org.jaudiotagger.tag.InvalidTagException;

public class FieldFrameBodyUnsupported extends AbstractLyrics3v2FieldFrameBody {
   private byte[] value = null;

   public FieldFrameBodyUnsupported() {
   }

   public FieldFrameBodyUnsupported(ByteBuffer var1) throws InvalidTagException {
      this.read(var1);
   }

   public FieldFrameBodyUnsupported(FieldFrameBodyUnsupported var1) {
      super(var1);
      this.value = (byte[])var1.value.clone();
   }

   public FieldFrameBodyUnsupported(byte[] var1) {
      this.value = var1;
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = var1 instanceof FieldFrameBodyUnsupported;
      boolean var3 = false;
      if (!var2) {
         return false;
      } else {
         FieldFrameBodyUnsupported var4 = (FieldFrameBodyUnsupported)var1;
         var2 = var3;
         if (Arrays.equals(this.value, var4.value)) {
            var2 = var3;
            if (super.equals(var1)) {
               var2 = true;
            }
         }

         return var2;
      }
   }

   @Override
   public String getIdentifier() {
      return "ZZZ";
   }

   @Override
   public boolean isSubsetOf(Object var1) {
      boolean var2 = var1 instanceof FieldFrameBodyUnsupported;
      boolean var3 = false;
      if (!var2) {
         return false;
      } else {
         FieldFrameBodyUnsupported var5 = (FieldFrameBodyUnsupported)var1;
         String var4 = new String(this.value);
         var2 = var3;
         if (new String(var5.value).contains(var4)) {
            var2 = var3;
            if (super.isSubsetOf(var1)) {
               var2 = true;
            }
         }

         return var2;
      }
   }

   @Override
   public void read(ByteBuffer var1) throws InvalidTagException {
      byte[] var2 = new byte[5];
      var1.get(var2, 0, 5);
      var2 = new byte[Integer.parseInt(new String(var2, 0, 5))];
      this.value = var2;
      var1.get(var2);
   }

   @Override
   protected void setupObjectList() {
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(this.getIdentifier());
      var1.append(" : ");
      var1.append(new String(this.value));
      return var1.toString();
   }

   @Override
   public void write(RandomAccessFile var1) throws IOException {
      byte[] var6 = new byte[5];
      String var5 = Integer.toString(this.value.length);
      byte var3 = 0;

      for (int var2 = 0; var2 < 5 - var5.length(); var2++) {
         var6[var2] = 48;
      }

      int var4 = var5.length();

      for (int var7 = var3; var7 < var5.length(); var7++) {
         var6[var7 + 5 - var4 + 0] = (byte)var5.charAt(var7);
      }

      var1.write(var6);
      var1.write(this.value);
   }
}
