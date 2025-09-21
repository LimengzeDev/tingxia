package com.google.android.exoplayer2.upstream.cache;

import com.google.common.base.Charsets;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;

public final class DefaultContentMetadata implements ContentMetadata {
   public static final DefaultContentMetadata EMPTY = new DefaultContentMetadata(Collections.emptyMap());
   private int hashCode;
   private final Map<String, byte[]> metadata;

   public DefaultContentMetadata() {
      this(Collections.emptyMap());
   }

   public DefaultContentMetadata(Map<String, byte[]> var1) {
      this.metadata = Collections.unmodifiableMap(var1);
   }

   private static void addValues(HashMap<String, byte[]> var0, Map<String, Object> var1) {
      for (Entry var3 : var1.entrySet()) {
         var0.put((String)var3.getKey(), getBytes(var3.getValue()));
      }
   }

   private static Map<String, byte[]> applyMutations(Map<String, byte[]> var0, ContentMetadataMutations var1) {
      HashMap var2 = new HashMap(var0);
      removeValues(var2, var1.getRemovedValues());
      addValues(var2, var1.getEditedValues());
      return var2;
   }

   private static byte[] getBytes(Object var0) {
      if (var0 instanceof Long) {
         return ByteBuffer.allocate(8).putLong((Long)var0).array();
      } else if (var0 instanceof String) {
         return ((String)var0).getBytes(Charsets.UTF_8);
      } else if (var0 instanceof byte[]) {
         return (byte[])var0;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static boolean isMetadataEqual(Map<String, byte[]> var0, Map<String, byte[]> var1) {
      if (var0.size() != var1.size()) {
         return false;
      } else {
         for (Entry var3 : var0.entrySet()) {
            if (!Arrays.equals((byte[])var3.getValue(), (byte[])var1.get(var3.getKey()))) {
               return false;
            }
         }

         return true;
      }
   }

   private static void removeValues(HashMap<String, byte[]> var0, List<String> var1) {
      for (int var2 = 0; var2 < var1.size(); var2++) {
         var0.remove(var1.get(var2));
      }
   }

   @Override
   public final boolean contains(String var1) {
      return this.metadata.containsKey(var1);
   }

   public DefaultContentMetadata copyWithMutationsApplied(ContentMetadataMutations var1) {
      Map var2 = applyMutations(this.metadata, var1);
      return isMetadataEqual(this.metadata, var2) ? this : new DefaultContentMetadata(var2);
   }

   public Set<Entry<String, byte[]>> entrySet() {
      return this.metadata.entrySet();
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else {
         return var1 != null && this.getClass() == var1.getClass() ? isMetadataEqual(this.metadata, ((DefaultContentMetadata)var1).metadata) : false;
      }
   }

   @Override
   public final long get(String var1, long var2) {
      byte[] var4 = this.metadata.get(var1);
      return var4 != null ? ByteBuffer.wrap(var4).getLong() : var2;
   }

   @Override
   public final String get(String var1, String var2) {
      byte[] var3 = this.metadata.get(var1);
      if (var3 != null) {
         var2 = new String(var3, Charsets.UTF_8);
      }

      return var2;
   }

   @Override
   public final byte[] get(String var1, byte[] var2) {
      byte[] var3 = this.metadata.get(var1);
      return var3 != null ? Arrays.copyOf(var3, var3.length) : var2;
   }

   @Override
   public int hashCode() {
      if (this.hashCode == 0) {
         int var1 = 0;

         for (Entry var4 : this.metadata.entrySet()) {
            int var2 = ((String)var4.getKey()).hashCode();
            var1 += Arrays.hashCode((byte[])var4.getValue()) ^ var2;
         }

         this.hashCode = var1;
      }

      return this.hashCode;
   }
}
