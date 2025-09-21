package com.google.firebase.database;

import com.google.firebase.database.snapshot.Node;

public class Transaction {
   public static Transaction.Result abort() {
      return new Transaction.Result(false, null);
   }

   public static Transaction.Result success(MutableData var0) {
      return new Transaction.Result(true, var0.getNode());
   }

   public interface Handler {
      Transaction.Result doTransaction(MutableData var1);

      void onComplete(DatabaseError var1, boolean var2, DataSnapshot var3);
   }

   public static class Result {
      private Node data;
      private boolean success;

      private Result(boolean var1, Node var2) {
         this.success = var1;
         this.data = var2;
      }

      public Node getNode() {
         return this.data;
      }

      public boolean isSuccess() {
         return this.success;
      }
   }
}
