package com.google.android.exoplayer2.source.dash.manifest;

import java.util.Collections;
import java.util.List;

public class Period {
   public final List<AdaptationSet> adaptationSets;
   public final Descriptor assetIdentifier;
   public final List<EventStream> eventStreams;
   public final String id;
   public final long startMs;

   public Period(String var1, long var2, List<AdaptationSet> var4) {
      this(var1, var2, var4, Collections.emptyList(), null);
   }

   public Period(String var1, long var2, List<AdaptationSet> var4, List<EventStream> var5) {
      this(var1, var2, var4, var5, null);
   }

   public Period(String var1, long var2, List<AdaptationSet> var4, List<EventStream> var5, Descriptor var6) {
      this.id = var1;
      this.startMs = var2;
      this.adaptationSets = Collections.unmodifiableList(var4);
      this.eventStreams = Collections.unmodifiableList(var5);
      this.assetIdentifier = var6;
   }

   public int getAdaptationSetIndex(int var1) {
      int var3 = this.adaptationSets.size();

      for (int var2 = 0; var2 < var3; var2++) {
         if (this.adaptationSets.get(var2).type == var1) {
            return var2;
         }
      }

      return -1;
   }
}
