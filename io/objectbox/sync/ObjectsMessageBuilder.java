package io.objectbox.sync;

public interface ObjectsMessageBuilder {
   ObjectsMessageBuilder addBytes(long var1, byte[] var3, boolean var4);

   ObjectsMessageBuilder addString(long var1, String var3);

   boolean send();
}
