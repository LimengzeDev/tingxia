package com.google.android.exoplayer2.offline;

import java.io.Closeable;

public interface DownloadCursor extends Closeable {
   @Override
   void close();

   int getCount();

   Download getDownload();

   int getPosition();

   boolean isAfterLast();

   boolean isBeforeFirst();

   boolean isClosed();

   boolean isFirst();

   boolean isLast();

   boolean moveToFirst();

   boolean moveToLast();

   boolean moveToNext();

   boolean moveToPosition(int var1);

   boolean moveToPrevious();
}
