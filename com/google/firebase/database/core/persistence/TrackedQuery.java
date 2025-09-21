package com.google.firebase.database.core.persistence;

import com.google.firebase.database.core.view.QuerySpec;

public final class TrackedQuery {
   public final boolean active;
   public final boolean complete;
   public final long id;
   public final long lastUse;
   public final QuerySpec querySpec;

   public TrackedQuery(long var1, QuerySpec var3, long var4, boolean var6, boolean var7) {
      this.id = var1;
      if (var3.loadsAllData() && !var3.isDefault()) {
         throw new IllegalArgumentException("Can't create TrackedQuery for a non-default query that loads all data");
      } else {
         this.querySpec = var3;
         this.lastUse = var4;
         this.complete = var6;
         this.active = var7;
      }
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = true;
      if (var1 == this) {
         return true;
      } else if (var1 != null && var1.getClass() == this.getClass()) {
         var1 = var1;
         if (this.id != var1.id
            || !this.querySpec.equals(var1.querySpec)
            || this.lastUse != var1.lastUse
            || this.complete != var1.complete
            || this.active != var1.active) {
            var2 = false;
         }

         return var2;
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return (
               ((Long.valueOf(this.id).hashCode() * 31 + this.querySpec.hashCode()) * 31 + Long.valueOf(this.lastUse).hashCode()) * 31
                  + Boolean.valueOf(this.complete).hashCode()
            )
            * 31
         + Boolean.valueOf(this.active).hashCode();
   }

   public TrackedQuery setActiveState(boolean var1) {
      return new TrackedQuery(this.id, this.querySpec, this.lastUse, this.complete, var1);
   }

   public TrackedQuery setComplete() {
      return new TrackedQuery(this.id, this.querySpec, this.lastUse, true, this.active);
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("TrackedQuery{id=");
      var1.append(this.id);
      var1.append(", querySpec=");
      var1.append(this.querySpec);
      var1.append(", lastUse=");
      var1.append(this.lastUse);
      var1.append(", complete=");
      var1.append(this.complete);
      var1.append(", active=");
      var1.append(this.active);
      var1.append("}");
      return var1.toString();
   }

   public TrackedQuery updateLastUse(long var1) {
      return new TrackedQuery(this.id, this.querySpec, var1, this.complete, this.active);
   }
}
