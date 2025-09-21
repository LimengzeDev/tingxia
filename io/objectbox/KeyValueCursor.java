package io.objectbox;

import java.io.Closeable;

public class KeyValueCursor implements Closeable {
   private static final int PUT_FLAG_COMPLETE = 2;
   private static final int PUT_FLAG_FIRST = 1;
   private static final int PUT_FLAG_INSERT_NEW = 4;
   private final long cursor;

   public KeyValueCursor(long var1) {
      this.cursor = var1;
   }

   static native void nativeDestroy(long var0);

   static native byte[] nativeGetCurrent(long var0);

   static native byte[] nativeGetEqualOrGreater(long var0, long var2);

   static native byte[] nativeGetFirst(long var0);

   static native long nativeGetKey(long var0);

   static native void nativeGetKey(long var0, long var2);

   static native byte[] nativeGetLast(long var0);

   static native byte[] nativeGetLongKey(long var0, long var2);

   static native byte[] nativeGetNext(long var0);

   static native byte[] nativeGetPrev(long var0);

   static native void nativePutLongKey(long var0, long var2, byte[] var4);

   static native boolean nativeRemoveAt(long var0, long var2);

   static native boolean nativeSeek(long var0, long var2);

   @Override
   public void close() {
      nativeDestroy(this.cursor);
   }

   public byte[] get(long var1) {
      return nativeGetLongKey(this.cursor, var1);
   }

   public byte[] getCurrent() {
      return nativeGetCurrent(this.cursor);
   }

   public byte[] getEqualOrGreater(long var1) {
      return nativeGetEqualOrGreater(this.cursor, var1);
   }

   public byte[] getFirst() {
      return nativeGetFirst(this.cursor);
   }

   public long getKey() {
      return nativeGetKey(this.cursor);
   }

   public byte[] getLast() {
      return nativeGetLast(this.cursor);
   }

   public byte[] getNext() {
      return nativeGetNext(this.cursor);
   }

   public byte[] getPrev() {
      return nativeGetPrev(this.cursor);
   }

   public void put(long var1, byte[] var3) {
      nativePutLongKey(this.cursor, var1, var3);
   }

   public boolean removeAt(long var1) {
      return nativeRemoveAt(this.cursor, var1);
   }

   public boolean seek(long var1) {
      return nativeSeek(this.cursor, var1);
   }
}
