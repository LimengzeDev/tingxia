package com.google.android.exoplayer2.source.dash.manifest;

import java.util.Collections;
import java.util.List;

public class AdaptationSet {
   public static final int ID_UNSET = -1;
   public final List<Descriptor> accessibilityDescriptors;
   public final List<Descriptor> essentialProperties;
   public final int id;
   public final List<Representation> representations;
   public final List<Descriptor> supplementalProperties;
   public final int type;

   public AdaptationSet(int var1, int var2, List<Representation> var3, List<Descriptor> var4, List<Descriptor> var5, List<Descriptor> var6) {
      this.id = var1;
      this.type = var2;
      this.representations = Collections.unmodifiableList(var3);
      this.accessibilityDescriptors = Collections.unmodifiableList(var4);
      this.essentialProperties = Collections.unmodifiableList(var5);
      this.supplementalProperties = Collections.unmodifiableList(var6);
   }
}
