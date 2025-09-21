package com.google.firebase.database.core;

import java.lang.Thread.UncaughtExceptionHandler;

public interface ThreadInitializer {
   ThreadInitializer defaultInstance = new ThreadInitializer() {
      @Override
      public void setDaemon(Thread var1, boolean var2) {
         var1.setDaemon(var2);
      }

      @Override
      public void setName(Thread var1, String var2) {
         var1.setName(var2);
      }

      @Override
      public void setUncaughtExceptionHandler(Thread var1, UncaughtExceptionHandler var2) {
         var1.setUncaughtExceptionHandler(var2);
      }
   };

   void setDaemon(Thread var1, boolean var2);

   void setName(Thread var1, String var2);

   void setUncaughtExceptionHandler(Thread var1, UncaughtExceptionHandler var2);
}
