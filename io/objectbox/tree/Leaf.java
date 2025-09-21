package io.objectbox.tree;

import java.nio.charset.StandardCharsets;
import javax.annotation.Nullable;

public class Leaf {
   private final LeafNode node;

   public Leaf(LeafNode var1) {
      this.node = var1;
   }

   private void verifyIsDouble() {
      if (!this.isDouble()) {
         StringBuilder var1 = new StringBuilder();
         var1.append("value is not floating point (");
         var1.append(this.node.valueType);
         var1.append(")");
         throw new IllegalStateException(var1.toString());
      }
   }

   private void verifyIsInt() {
      if (!this.isInt()) {
         StringBuilder var1 = new StringBuilder();
         var1.append("value is not integer (");
         var1.append(this.node.valueType);
         var1.append(")");
         throw new IllegalStateException(var1.toString());
      }
   }

   private void verifyIsString() {
      if (!this.isString()) {
         StringBuilder var1 = new StringBuilder();
         var1.append("value is not string (");
         var1.append(this.node.valueType);
         var1.append(")");
         throw new IllegalStateException(var1.toString());
      }
   }

   private void verifyIsStringArray() {
      if (!this.isStringArray()) {
         throw new IllegalStateException("value is not string array");
      }
   }

   @Nullable
   public Double asDouble() {
      if (this.isDouble()) {
         return this.getDouble();
      } else if (this.isInt()) {
         return (double)this.getInt();
      } else {
         boolean var1 = this.isString();
         Object var3 = null;
         Double var2 = (Double)var3;
         if (var1) {
            String var4 = this.getString();
            var2 = (Double)var3;
            if (var4 != null) {
               try {
                  var2 = Double.valueOf(var4);
               } catch (NumberFormatException var5) {
                  var2 = (Double)var3;
               }
            }
         }

         return var2;
      }
   }

   @Nullable
   public Long asInt() {
      if (this.isInt()) {
         return this.getInt();
      } else if (this.isDouble()) {
         return (long)this.getDouble();
      } else {
         boolean var1 = this.isString();
         Object var3 = null;
         Long var2 = (Long)var3;
         if (var1) {
            String var4 = this.getString();
            var2 = (Long)var3;
            if (var4 != null) {
               try {
                  var2 = Long.valueOf(var4);
               } catch (NumberFormatException var5) {
                  var2 = (Long)var3;
               }
            }
         }

         return var2;
      }
   }

   @Nullable
   public String asString() {
      if (this.isString()) {
         return this.getString();
      } else if (this.isInt()) {
         return String.valueOf(this.getInt());
      } else if (this.isDouble()) {
         return String.valueOf(this.getDouble());
      } else if (this.isStringArray()) {
         String[] var1 = this.getStringArray();
         return var1 == null ? null : Leaf$$ExternalSyntheticBackport0.m(", ", var1);
      } else {
         return null;
      }
   }

   @Nullable
   public String[] asStringArray() {
      if (this.isStringArray()) {
         return this.getStringArray();
      } else {
         String var2 = this.asString();
         String[] var1;
         if (var2 != null) {
            var1 = new String[]{var2};
         } else {
            var1 = null;
         }

         return var1;
      }
   }

   public double getDouble() {
      this.verifyIsDouble();
      return this.node.floatingValue;
   }

   public long getId() {
      return this.node.id;
   }

   public long getInt() {
      this.verifyIsInt();
      return this.node.integerValue;
   }

   public long getMetaId() {
      return this.node.metaId;
   }

   public long getParentBranchId() {
      return this.node.branchId;
   }

   @Nullable
   public String getString() {
      this.verifyIsString();
      return this.node.objectValue instanceof String ? (String)this.node.objectValue : new String((byte[])this.node.objectValue, StandardCharsets.UTF_8);
   }

   @Nullable
   public String[] getStringArray() {
      this.verifyIsStringArray();
      return (String[])this.node.objectValue;
   }

   public short getValueType() {
      return this.node.valueType;
   }

   public boolean isDouble() {
      boolean var1;
      if (this.node.valueType == 8) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isInt() {
      boolean var1;
      if (this.node.valueType == 6) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isString() {
      boolean var1;
      if (this.node.valueType == 23) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isStringArray() {
      boolean var1;
      if (this.node.valueType == 24) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public void setDouble(double var1) {
      this.verifyIsDouble();
      this.node.floatingValue = var1;
   }

   public void setInt(long var1) {
      this.verifyIsInt();
      this.node.integerValue = var1;
   }

   public void setString(@Nullable String var1) {
      this.verifyIsString();
      this.node.objectValue = var1;
   }

   public void setStringArray(@Nullable String[] var1) {
      this.verifyIsStringArray();
      this.node.objectValue = var1;
   }
}
