package com.google.firebase.database.core;

public interface EventTarget {
   void postEvent(Runnable var1);

   void restart();

   void shutdown();
}
