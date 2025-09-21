package com.google.android.exoplayer2.source.dash;

import com.google.android.exoplayer2.source.dash.manifest.RangedUri;

public interface DashSegmentIndex {
   int INDEX_UNBOUNDED = -1;

   long getAvailableSegmentCount(long var1, long var3);

   long getDurationUs(long var1, long var3);

   long getFirstAvailableSegmentNum(long var1, long var3);

   long getFirstSegmentNum();

   long getNextSegmentAvailableTimeUs(long var1, long var3);

   long getSegmentCount(long var1);

   long getSegmentNum(long var1, long var3);

   RangedUri getSegmentUrl(long var1);

   long getTimeUs(long var1);

   boolean isExplicit();
}
