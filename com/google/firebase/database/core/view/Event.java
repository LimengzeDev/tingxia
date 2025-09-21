package com.google.firebase.database.core.view;

import com.google.firebase.database.core.Path;

public interface Event {
   void fire();

   Path getPath();

   @Override
   String toString();

   public static enum EventType {
      CHILD_ADDED,
      CHILD_CHANGED,
      CHILD_MOVED,
      CHILD_REMOVED,
      VALUE;
      private static final Event.EventType[] $VALUES;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         Event.EventType var3 = new Event.EventType();
         CHILD_REMOVED = var3;
         Event.EventType var1 = new Event.EventType();
         CHILD_ADDED = var1;
         Event.EventType var2 = new Event.EventType();
         CHILD_MOVED = var2;
         Event.EventType var0 = new Event.EventType();
         CHILD_CHANGED = var0;
         Event.EventType var4 = new Event.EventType();
         VALUE = var4;
         $VALUES = new Event.EventType[]{var3, var1, var2, var0, var4};
      }
   }
}
