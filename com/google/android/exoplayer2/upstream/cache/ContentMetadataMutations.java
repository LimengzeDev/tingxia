package com.google.android.exoplayer2.upstream.cache;

import android.net.Uri;
import com.google.android.exoplayer2.util.Assertions;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

public class ContentMetadataMutations {
   private final Map<String, Object> editedValues = new HashMap<>();
   private final List<String> removedValues = new ArrayList<>();

   private ContentMetadataMutations checkAndSet(String var1, Object var2) {
      this.editedValues.put(Assertions.checkNotNull(var1), Assertions.checkNotNull(var2));
      this.removedValues.remove(var1);
      return this;
   }

   public static ContentMetadataMutations setContentLength(ContentMetadataMutations var0, long var1) {
      return var0.set("exo_len", var1);
   }

   public static ContentMetadataMutations setRedirectedUri(ContentMetadataMutations var0, Uri var1) {
      return var1 == null ? var0.remove("exo_redir") : var0.set("exo_redir", var1.toString());
   }

   public Map<String, Object> getEditedValues() {
      HashMap var2 = new HashMap<>(this.editedValues);

      for (Entry var1 : var2.entrySet()) {
         Object var4 = var1.getValue();
         if (var4 instanceof byte[]) {
            var4 = (byte[])var4;
            var1.setValue(Arrays.copyOf((byte[])var4, ((Object[])var4).length));
         }
      }

      return Collections.unmodifiableMap(var2);
   }

   public List<String> getRemovedValues() {
      return Collections.unmodifiableList(new ArrayList<>(this.removedValues));
   }

   public ContentMetadataMutations remove(String var1) {
      this.removedValues.add(var1);
      this.editedValues.remove(var1);
      return this;
   }

   public ContentMetadataMutations set(String var1, long var2) {
      return this.checkAndSet(var1, var2);
   }

   public ContentMetadataMutations set(String var1, String var2) {
      return this.checkAndSet(var1, var2);
   }

   public ContentMetadataMutations set(String var1, byte[] var2) {
      return this.checkAndSet(var1, Arrays.copyOf(var2, var2.length));
   }
}
