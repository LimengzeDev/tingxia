package com.alibaba.fastjson.asm;

public class ClassWriter {
   private int access;
   FieldWriter firstField;
   MethodWriter firstMethod;
   int index = 1;
   private int interfaceCount;
   private int[] interfaces;
   Item[] items;
   final Item key;
   final Item key2;
   final Item key3;
   FieldWriter lastField;
   MethodWriter lastMethod;
   private int name;
   final ByteVector pool = new ByteVector();
   private int superName;
   String thisName;
   int threshold;
   Item[] typeTable;
   int version;

   public ClassWriter() {
      this(0);
   }

   private ClassWriter(int var1) {
      Item[] var2 = new Item[256];
      this.items = var2;
      this.threshold = (int)((double)var2.length * 0.75);
      this.key = new Item();
      this.key2 = new Item();
      this.key3 = new Item();
   }

   private Item get(Item var1) {
      Item var2 = this.items[var1.hashCode % this.items.length];

      while (var2 != null && (var2.type != var1.type || !var1.isEqualTo(var2))) {
         var2 = var2.next;
      }

      return var2;
   }

   private Item newString(String var1) {
      this.key2.set(8, var1, null, null);
      Item var4 = this.get(this.key2);
      Item var3 = var4;
      if (var4 == null) {
         this.pool.put12(8, this.newUTF8(var1));
         int var2 = this.index++;
         var3 = new Item(var2, this.key2);
         this.put(var3);
      }

      return var3;
   }

   private void put(Item var1) {
      if (this.index > this.threshold) {
         int var2 = this.items.length;
         int var3 = var2 * 2 + 1;
         Item[] var7 = new Item[var3];
         var2--;

         while (var2 >= 0) {
            Item var5 = this.items[var2];

            while (var5 != null) {
               int var4 = var5.hashCode % var3;
               Item var6 = var5.next;
               var5.next = var7[var4];
               var7[var4] = var5;
               var5 = var6;
            }

            var2--;
         }

         this.items = var7;
         this.threshold = (int)((double)var3 * 0.75);
      }

      int var9 = var1.hashCode;
      Item[] var11 = this.items;
      var9 %= var11.length;
      var1.next = var11[var9];
      this.items[var9] = var1;
   }

   public Item newClassItem(String var1) {
      this.key2.set(7, var1, null, null);
      Item var4 = this.get(this.key2);
      Item var3 = var4;
      if (var4 == null) {
         this.pool.put12(7, this.newUTF8(var1));
         int var2 = this.index++;
         var3 = new Item(var2, this.key2);
         this.put(var3);
      }

      return var3;
   }

   Item newConstItem(Object var1) {
      if (var1 instanceof Integer) {
         int var2 = (Integer)var1;
         this.key.set(var2);
         Item var8 = this.get(this.key);
         var1 = var8;
         if (var8 == null) {
            this.pool.putByte(3).putInt(var2);
            var2 = this.index++;
            var1 = new Item(var2, this.key);
            this.put(var1);
         }

         return var1;
      } else if (var1 instanceof String) {
         return this.newString((String)var1);
      } else if (var1 instanceof Type) {
         Type var4 = (Type)var1;
         String var5;
         if (var4.sort == 10) {
            var5 = var4.getInternalName();
         } else {
            var5 = var4.getDescriptor();
         }

         return this.newClassItem(var5);
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("value ");
         var3.append(var1);
         throw new IllegalArgumentException(var3.toString());
      }
   }

   Item newFieldItem(String var1, String var2, String var3) {
      this.key3.set(9, var1, var2, var3);
      Item var7 = this.get(this.key3);
      Item var6 = var7;
      if (var7 == null) {
         int var5 = this.newClassItem(var1).index;
         int var4 = this.newNameTypeItem(var2, var3).index;
         this.pool.put12(9, var5).putShort(var4);
         var4 = this.index++;
         var6 = new Item(var4, this.key3);
         this.put(var6);
      }

      return var6;
   }

   Item newMethodItem(String var1, String var2, String var3, boolean var4) {
      byte var5;
      if (var4) {
         var5 = 11;
      } else {
         var5 = 10;
      }

      this.key3.set(var5, var1, var2, var3);
      Item var9 = this.get(this.key3);
      Item var8 = var9;
      if (var9 == null) {
         int var6 = this.newClassItem(var1).index;
         int var7 = this.newNameTypeItem(var2, var3).index;
         this.pool.put12(var5, var6).putShort(var7);
         var5 = this.index++;
         var8 = new Item(var5, this.key3);
         this.put(var8);
      }

      return var8;
   }

   public Item newNameTypeItem(String var1, String var2) {
      this.key2.set(12, var1, var2, null);
      Item var6 = this.get(this.key2);
      Item var5 = var6;
      if (var6 == null) {
         int var4 = this.newUTF8(var1);
         int var3 = this.newUTF8(var2);
         this.pool.put12(12, var4).putShort(var3);
         var3 = this.index++;
         var5 = new Item(var3, this.key2);
         this.put(var5);
      }

      return var5;
   }

   public int newUTF8(String var1) {
      this.key.set(1, var1, null, null);
      Item var4 = this.get(this.key);
      Item var3 = var4;
      if (var4 == null) {
         this.pool.putByte(1).putUTF8(var1);
         int var2 = this.index++;
         var3 = new Item(var2, this.key);
         this.put(var3);
      }

      return var3.index;
   }

   public byte[] toByteArray() {
      int var1 = this.interfaceCount * 2 + 24;
      FieldWriter var4 = this.firstField;

      int var2;
      for (var2 = 0; var4 != null; var4 = var4.next) {
         var2++;
         var1 += var4.getSize();
      }

      MethodWriter var7 = this.firstMethod;

      int var3;
      for (var3 = 0; var7 != null; var7 = var7.next) {
         var3++;
         var1 += var7.getSize();
      }

      ByteVector var5 = new ByteVector(var1 + this.pool.length);
      var5.putInt(-889275714).putInt(this.version);
      var5.putShort(this.index).putByteArray(this.pool.data, 0, this.pool.length);
      var5.putShort(this.access & -393217).putShort(this.name).putShort(this.superName);
      var5.putShort(this.interfaceCount);

      for (int var6 = 0; var6 < this.interfaceCount; var6++) {
         var5.putShort(this.interfaces[var6]);
      }

      var5.putShort(var2);

      for (FieldWriter var8 = this.firstField; var8 != null; var8 = var8.next) {
         var8.put(var5);
      }

      var5.putShort(var3);

      for (MethodWriter var9 = this.firstMethod; var9 != null; var9 = var9.next) {
         var9.put(var5);
      }

      var5.putShort(0);
      return var5.data;
   }

   public void visit(int var1, int var2, String var3, String var4, String[] var5) {
      this.version = var1;
      this.access = var2;
      this.name = this.newClassItem(var3).index;
      this.thisName = var3;
      byte var9 = 0;
      if (var4 == null) {
         var1 = 0;
      } else {
         var1 = this.newClassItem(var4).index;
      }

      this.superName = var1;
      if (var5 != null && var5.length > 0) {
         var1 = var5.length;
         this.interfaceCount = var1;
         this.interfaces = new int[var1];

         for (int var8 = var9; var8 < this.interfaceCount; var8++) {
            this.interfaces[var8] = this.newClassItem(var5[var8]).index;
         }
      }
   }
}
