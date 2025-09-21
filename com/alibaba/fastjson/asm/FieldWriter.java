package com.alibaba.fastjson.asm;

public final class FieldWriter {
   private final int access;
   private final int desc;
   private final int name;
   FieldWriter next;

   public FieldWriter(ClassWriter var1, int var2, String var3, String var4) {
      if (var1.firstField == null) {
         var1.firstField = this;
      } else {
         var1.lastField.next = this;
      }

      var1.lastField = this;
      this.access = var2;
      this.name = var1.newUTF8(var3);
      this.desc = var1.newUTF8(var4);
   }

   int getSize() {
      return 8;
   }

   void put(ByteVector var1) {
      var1.putShort(this.access & -393217).putShort(this.name).putShort(this.desc);
      var1.putShort(0);
   }

   public void visitEnd() {
   }
}
