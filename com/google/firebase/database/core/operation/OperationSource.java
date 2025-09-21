package com.google.firebase.database.core.operation;

import com.google.firebase.database.core.utilities.Utilities;
import com.google.firebase.database.core.view.QueryParams;

public class OperationSource {
   public static final OperationSource SERVER = new OperationSource(OperationSource.Source.Server, null, false);
   public static final OperationSource USER = new OperationSource(OperationSource.Source.User, null, false);
   private final QueryParams queryParams;
   private final OperationSource.Source source;
   private final boolean tagged;

   public OperationSource(OperationSource.Source var1, QueryParams var2, boolean var3) {
      this.source = var1;
      this.queryParams = var2;
      this.tagged = var3;
      if (var3 && !this.isFromServer()) {
         var3 = false;
      } else {
         var3 = true;
      }

      Utilities.hardAssert(var3);
   }

   public static OperationSource forServerTaggedQuery(QueryParams var0) {
      return new OperationSource(OperationSource.Source.Server, var0, true);
   }

   public QueryParams getQueryParams() {
      return this.queryParams;
   }

   public boolean isFromServer() {
      boolean var1;
      if (this.source == OperationSource.Source.Server) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isFromUser() {
      boolean var1;
      if (this.source == OperationSource.Source.User) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isTagged() {
      return this.tagged;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("OperationSource{source=");
      var1.append(this.source);
      var1.append(", queryParams=");
      var1.append(this.queryParams);
      var1.append(", tagged=");
      var1.append(this.tagged);
      var1.append('}');
      return var1.toString();
   }

   private static enum Source {
      Server,
      User;
      private static final OperationSource.Source[] $VALUES;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         OperationSource.Source var1 = new OperationSource.Source();
         User = var1;
         OperationSource.Source var0 = new OperationSource.Source();
         Server = var0;
         $VALUES = new OperationSource.Source[]{var1, var0};
      }
   }
}
