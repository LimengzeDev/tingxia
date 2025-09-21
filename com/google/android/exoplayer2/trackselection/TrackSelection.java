package com.google.android.exoplayer2.trackselection;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.TrackGroup;

public interface TrackSelection {
   int TYPE_CUSTOM_BASE = 10000;
   int TYPE_UNSET = 0;

   Format getFormat(int var1);

   int getIndexInTrackGroup(int var1);

   TrackGroup getTrackGroup();

   int getType();

   int indexOf(int var1);

   int indexOf(Format var1);

   int length();
}
