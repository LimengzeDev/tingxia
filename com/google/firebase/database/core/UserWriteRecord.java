package com.google.firebase.database.core;

import com.google.firebase.database.snapshot.Node;

public final class UserWriteRecord {
   private final CompoundWrite merge;
   private final Node overwrite;
   private final Path path;
   private final boolean visible;
   private final long writeId;

   public UserWriteRecord(long var1, Path var3, CompoundWrite var4) {
      this.writeId = var1;
      this.path = var3;
      this.overwrite = null;
      this.merge = var4;
      this.visible = true;
   }

   public UserWriteRecord(long var1, Path var3, Node var4, boolean var5) {
      this.writeId = var1;
      this.path = var3;
      this.overwrite = var4;
      this.merge = null;
      this.visible = var5;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         var1 = var1;
         if (this.writeId != var1.writeId) {
            return false;
         } else if (!this.path.equals(var1.path)) {
            return false;
         } else if (this.visible != var1.visible) {
            return false;
         } else {
            Node var2 = this.overwrite;
            if (var2 != null ? var2.equals(var1.overwrite) : var1.overwrite == null) {
               CompoundWrite var5 = this.merge;
               CompoundWrite var4 = var1.merge;
               return var5 != null ? var5.equals(var4) : var4 == null;
            } else {
               return false;
            }
         }
      } else {
         return false;
      }
   }

   public CompoundWrite getMerge() {
      CompoundWrite var1 = this.merge;
      if (var1 != null) {
         return var1;
      } else {
         throw new IllegalArgumentException("Can't access merge when write is an overwrite!");
      }
   }

   public Node getOverwrite() {
      Node var1 = this.overwrite;
      if (var1 != null) {
         return var1;
      } else {
         throw new IllegalArgumentException("Can't access overwrite when write is a merge!");
      }
   }

   public Path getPath() {
      return this.path;
   }

   public long getWriteId() {
      return this.writeId;
   }

   @Override
   public int hashCode() {
      int var5 = Long.valueOf(this.writeId).hashCode();
      int var3 = Boolean.valueOf(this.visible).hashCode();
      int var4 = this.path.hashCode();
      Node var6 = this.overwrite;
      int var2 = 0;
      int var1;
      if (var6 != null) {
         var1 = var6.hashCode();
      } else {
         var1 = 0;
      }

      CompoundWrite var7 = this.merge;
      if (var7 != null) {
         var2 = var7.hashCode();
      }

      return (((var5 * 31 + var3) * 31 + var4) * 31 + var1) * 31 + var2;
   }

   public boolean isMerge() {
      boolean var1;
      if (this.merge != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isOverwrite() {
      boolean var1;
      if (this.overwrite != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isVisible() {
      return this.visible;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("UserWriteRecord{id=");
      var1.append(this.writeId);
      var1.append(" path=");
      var1.append(this.path);
      var1.append(" visible=");
      var1.append(this.visible);
      var1.append(" overwrite=");
      var1.append(this.overwrite);
      var1.append(" merge=");
      var1.append(this.merge);
      var1.append("}");
      return var1.toString();
   }
}
