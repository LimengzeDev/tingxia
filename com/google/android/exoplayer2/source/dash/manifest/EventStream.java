package com.google.android.exoplayer2.source.dash.manifest;

import com.google.android.exoplayer2.metadata.emsg.EventMessage;

public final class EventStream {
   public final EventMessage[] events;
   public final long[] presentationTimesUs;
   public final String schemeIdUri;
   public final long timescale;
   public final String value;

   public EventStream(String var1, String var2, long var3, long[] var5, EventMessage[] var6) {
      this.schemeIdUri = var1;
      this.value = var2;
      this.timescale = var3;
      this.presentationTimesUs = var5;
      this.events = var6;
   }

   public String id() {
      String var1 = this.schemeIdUri;
      String var3 = this.value;
      StringBuilder var2 = new StringBuilder(String.valueOf(var1).length() + 1 + String.valueOf(var3).length());
      var2.append(var1);
      var2.append("/");
      var2.append(var3);
      return var2.toString();
   }
}
