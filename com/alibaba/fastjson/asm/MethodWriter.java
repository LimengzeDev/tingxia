package com.alibaba.fastjson.asm;

public class MethodWriter implements MethodVisitor {
   private int access;
   private ByteVector code = new ByteVector();
   final ClassWriter cw;
   private final int desc;
   int exceptionCount;
   int[] exceptions;
   private int maxLocals;
   private int maxStack;
   private final int name;
   MethodWriter next;

   public MethodWriter(ClassWriter var1, int var2, String var3, String var4, String var5, String[] var6) {
      if (var1.firstMethod == null) {
         var1.firstMethod = this;
      } else {
         var1.lastMethod.next = this;
      }

      var1.lastMethod = this;
      this.cw = var1;
      this.access = var2;
      this.name = var1.newUTF8(var3);
      this.desc = var1.newUTF8(var4);
      if (var6 != null && var6.length > 0) {
         var2 = var6.length;
         this.exceptionCount = var2;
         this.exceptions = new int[var2];

         for (int var8 = 0; var8 < this.exceptionCount; var8++) {
            this.exceptions[var8] = var1.newClassItem(var6[var8]).index;
         }
      }
   }

   final int getSize() {
      int var1;
      if (this.code.length > 0) {
         this.cw.newUTF8("Code");
         var1 = this.code.length + 18 + 0 + 8;
      } else {
         var1 = 8;
      }

      int var2 = var1;
      if (this.exceptionCount > 0) {
         this.cw.newUTF8("Exceptions");
         var2 = var1 + this.exceptionCount * 2 + 8;
      }

      return var2;
   }

   final void put(ByteVector var1) {
      var1.putShort(this.access & -393217).putShort(this.name).putShort(this.desc);
      int var2 = this.code.length;
      byte var4 = 0;
      byte var5;
      if (var2 > 0) {
         var5 = 1;
      } else {
         var5 = 0;
      }

      int var3 = var5;
      if (this.exceptionCount > 0) {
         var3 = var5 + 1;
      }

      var1.putShort(var3);
      if (this.code.length > 0) {
         var5 = this.code.length;
         var1.putShort(this.cw.newUTF8("Code")).putInt(var5 + 12 + 0);
         var1.putShort(this.maxStack).putShort(this.maxLocals);
         var1.putInt(this.code.length).putByteArray(this.code.data, 0, this.code.length);
         var1.putShort(0);
         var1.putShort(0);
      }

      if (this.exceptionCount > 0) {
         var1.putShort(this.cw.newUTF8("Exceptions")).putInt(this.exceptionCount * 2 + 2);
         var1.putShort(this.exceptionCount);

         for (int var7 = var4; var7 < this.exceptionCount; var7++) {
            var1.putShort(this.exceptions[var7]);
         }
      }
   }

   @Override
   public void visitEnd() {
   }

   @Override
   public void visitFieldInsn(int var1, String var2, String var3, String var4) {
      Item var5 = this.cw.newFieldItem(var2, var3, var4);
      this.code.put12(var1, var5.index);
   }

   @Override
   public void visitIincInsn(int var1, int var2) {
      this.code.putByte(132).put11(var1, var2);
   }

   @Override
   public void visitInsn(int var1) {
      this.code.putByte(var1);
   }

   @Override
   public void visitIntInsn(int var1, int var2) {
      this.code.put11(var1, var2);
   }

   @Override
   public void visitJumpInsn(int var1, Label var2) {
      if ((var2.status & 2) != 0 && var2.position - this.code.length < -32768) {
         throw new UnsupportedOperationException();
      } else {
         this.code.putByte(var1);
         ByteVector var5 = this.code;
         int var3 = var5.length;
         boolean var4 = true;
         if (var1 != 200) {
            var4 = false;
         }

         var2.put(this, var5, var3 - 1, var4);
      }
   }

   @Override
   public void visitLabel(Label var1) {
      var1.resolve(this, this.code.length, this.code.data);
   }

   @Override
   public void visitLdcInsn(Object var1) {
      var1 = this.cw.newConstItem(var1);
      int var2 = var1.index;
      if (var1.type == 5 || var1.type == 6) {
         this.code.put12(20, var2);
      } else if (var2 >= 256) {
         this.code.put12(19, var2);
      } else {
         this.code.put11(18, var2);
      }
   }

   @Override
   public void visitMaxs(int var1, int var2) {
      this.maxStack = var1;
      this.maxLocals = var2;
   }

   @Override
   public void visitMethodInsn(int var1, String var2, String var3, String var4) {
      boolean var6;
      if (var1 == 185) {
         var6 = true;
      } else {
         var6 = false;
      }

      Item var8 = this.cw.newMethodItem(var2, var3, var4, var6);
      int var5 = var8.intVal;
      if (var6) {
         var1 = var5;
         if (var5 == 0) {
            var1 = Type.getArgumentsAndReturnSizes(var4);
            var8.intVal = var1;
         }

         this.code.put12(185, var8.index).put11(var1 >> 2, 0);
      } else {
         this.code.put12(var1, var8.index);
      }
   }

   @Override
   public void visitTypeInsn(int var1, String var2) {
      Item var3 = this.cw.newClassItem(var2);
      this.code.put12(var1, var3.index);
   }

   @Override
   public void visitVarInsn(int var1, int var2) {
      if (var2 < 4 && var1 != 169) {
         if (var1 < 54) {
            var1 = (var1 - 21 << 2) + 26;
         } else {
            var1 = (var1 - 54 << 2) + 59;
         }

         this.code.putByte(var1 + var2);
      } else if (var2 >= 256) {
         this.code.putByte(196).put12(var1, var2);
      } else {
         this.code.put11(var1, var2);
      }
   }
}
