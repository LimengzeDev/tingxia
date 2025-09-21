package com.alibaba.fastjson.asm;

public interface MethodVisitor {
   void visitEnd();

   void visitFieldInsn(int var1, String var2, String var3, String var4);

   void visitIincInsn(int var1, int var2);

   void visitInsn(int var1);

   void visitIntInsn(int var1, int var2);

   void visitJumpInsn(int var1, Label var2);

   void visitLabel(Label var1);

   void visitLdcInsn(Object var1);

   void visitMaxs(int var1, int var2);

   void visitMethodInsn(int var1, String var2, String var3, String var4);

   void visitTypeInsn(int var1, String var2);

   void visitVarInsn(int var1, int var2);
}
