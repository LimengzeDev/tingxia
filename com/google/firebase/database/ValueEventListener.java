package com.google.firebase.database;

public interface ValueEventListener {
   void onCancelled(DatabaseError var1);

   void onDataChange(DataSnapshot var1);
}
