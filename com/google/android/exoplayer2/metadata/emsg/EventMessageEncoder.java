package com.google.android.exoplayer2.metadata.emsg;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;

public final class EventMessageEncoder {
   private final ByteArrayOutputStream byteArrayOutputStream;
   private final DataOutputStream dataOutputStream;

   public EventMessageEncoder() {
      ByteArrayOutputStream var1 = new ByteArrayOutputStream(512);
      this.byteArrayOutputStream = var1;
      this.dataOutputStream = new DataOutputStream(var1);
   }

   private static void writeNullTerminatedString(DataOutputStream var0, String var1) throws IOException {
      var0.writeBytes(var1);
      var0.writeByte(0);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public byte[] encode(EventMessage var1) {
      this.byteArrayOutputStream.reset();

      IOException var10000;
      label33: {
         String var2;
         label27: {
            try {
               writeNullTerminatedString(this.dataOutputStream, var1.schemeIdUri);
               if (var1.value != null) {
                  var2 = var1.value;
                  break label27;
               }
            } catch (IOException var4) {
               var10000 = var4;
               boolean var10001 = false;
               break label33;
            }

            var2 = "";
         }

         try {
            writeNullTerminatedString(this.dataOutputStream, var2);
            this.dataOutputStream.writeLong(var1.durationMs);
            this.dataOutputStream.writeLong(var1.id);
            this.dataOutputStream.write(var1.messageData);
            this.dataOutputStream.flush();
            return this.byteArrayOutputStream.toByteArray();
         } catch (IOException var3) {
            var10000 = var3;
            boolean var6 = false;
         }
      }

      IOException var5 = var10000;
      throw new RuntimeException(var5);
   }
}
