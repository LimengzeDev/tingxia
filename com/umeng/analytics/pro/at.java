package com.umeng.analytics.pro;

import java.io.Serializable;

public interface at<T extends at<?, ?>, F extends ba> extends Serializable {
   void clear();

   at<T, F> deepCopy();

   F fieldForId(int var1);

   void read(bs var1) throws az;

   void write(bs var1) throws az;
}
