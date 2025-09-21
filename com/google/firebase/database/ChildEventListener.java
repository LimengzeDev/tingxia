package com.google.firebase.database;

public interface ChildEventListener {
   void onCancelled(DatabaseError var1);

   void onChildAdded(DataSnapshot var1, String var2);

   void onChildChanged(DataSnapshot var1, String var2);

   void onChildMoved(DataSnapshot var1, String var2);

   void onChildRemoved(DataSnapshot var1);
}
