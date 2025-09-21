package com.google.android.exoplayer2.util;

import android.content.Context;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.opengl.GLU;
import java.io.IOException;
import java.io.InputStream;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.util.HashMap;
import java.util.Map;

public final class GlUtil {
   private static final int[] EGL_CONFIG_ATTRIBUTES_RGBA_1010102 = new int[]{12352, 4, 12324, 10, 12323, 10, 12322, 10, 12321, 2, 12325, 0, 12326, 0, 12344};
   private static final int[] EGL_CONFIG_ATTRIBUTES_RGBA_8888 = new int[]{12352, 4, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12326, 0, 12344};
   private static final int EGL_GL_COLORSPACE_BT2020_PQ_EXT = 13120;
   private static final int EGL_GL_COLORSPACE_KHR = 12445;
   private static final int[] EGL_WINDOW_SURFACE_ATTRIBUTES_BT2020_PQ = new int[]{12445, 13120, 12344};
   private static final int[] EGL_WINDOW_SURFACE_ATTRIBUTES_NONE = new int[]{12344};
   private static final String EXTENSION_PROTECTED_CONTENT = "EGL_EXT_protected_content";
   private static final String EXTENSION_SURFACELESS_CONTEXT = "EGL_KHR_surfaceless_context";
   private static final int GL_SAMPLER_EXTERNAL_2D_Y2Y_EXT = 35815;
   public static final int RECTANGLE_VERTICES_COUNT = 4;
   private static final String TAG = "GlUtil";
   public static boolean glAssertionsEnabled;

   private GlUtil() {
   }

   private static void addShader(int var0, int var1, String var2) {
      var1 = GLES20.glCreateShader(var1);
      GLES20.glShaderSource(var1, var2);
      GLES20.glCompileShader(var1);
      int[] var3 = new int[]{0};
      GLES20.glGetShaderiv(var1, 35713, var3, 0);
      if (var3[0] != 1) {
         String var6 = GLES20.glGetShaderInfoLog(var1);
         StringBuilder var4 = new StringBuilder(String.valueOf(var6).length() + 10 + String.valueOf(var2).length());
         var4.append(var6);
         var4.append(", source: ");
         var4.append(var2);
         throwGlException(var4.toString());
      }

      GLES20.glAttachShader(var0, var1);
      GLES20.glDeleteShader(var1);
      checkGlError();
   }

   private static void checkEglException(boolean var0, String var1) {
      if (!var0) {
         throwGlException(var1);
      }
   }

   public static void checkGlError() {
      int var0 = 0;

      while (true) {
         int var1 = GLES20.glGetError();
         if (var1 == 0) {
            if (var0 != 0) {
               String var4 = String.valueOf(GLU.gluErrorString(var0));
               if (var4.length() != 0) {
                  var4 = "glError: ".concat(var4);
               } else {
                  var4 = new String("glError: ");
               }

               throwGlException(var4);
            }

            return;
         }

         String var2 = String.valueOf(GLU.gluErrorString(var1));
         if (var2.length() != 0) {
            var2 = "glError: ".concat(var2);
         } else {
            var2 = new String("glError: ");
         }

         Log.e("GlUtil", var2);
         var0 = var1;
      }
   }

   public static FloatBuffer createBuffer(int var0) {
      return ByteBuffer.allocateDirect(var0 * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
   }

   public static FloatBuffer createBuffer(float[] var0) {
      return (FloatBuffer)((Buffer)createBuffer(var0.length).put(var0)).flip();
   }

   public static EGLContext createEglContext(EGLDisplay var0) {
      return GlUtil.Api17.createEglContext(var0, 2, EGL_CONFIG_ATTRIBUTES_RGBA_8888);
   }

   public static EGLContext createEglContextEs3Rgba1010102(EGLDisplay var0) {
      return GlUtil.Api17.createEglContext(var0, 3, EGL_CONFIG_ATTRIBUTES_RGBA_1010102);
   }

   public static EGLDisplay createEglDisplay() {
      return GlUtil.Api17.createEglDisplay();
   }

   public static int createExternalTexture() {
      int[] var0 = new int[1];
      GLES20.glGenTextures(1, IntBuffer.wrap(var0));
      GLES20.glBindTexture(36197, var0[0]);
      GLES20.glTexParameteri(36197, 10241, 9729);
      GLES20.glTexParameteri(36197, 10240, 9729);
      GLES20.glTexParameteri(36197, 10242, 33071);
      GLES20.glTexParameteri(36197, 10243, 33071);
      checkGlError();
      return var0[0];
   }

   public static void deleteTexture(int var0) {
      GLES20.glDeleteTextures(1, new int[]{var0}, 0);
      checkGlError();
   }

   public static void destroyEglContext(EGLDisplay var0, EGLContext var1) {
      GlUtil.Api17.destroyEglContext(var0, var1);
   }

   public static void focusSurface(EGLDisplay var0, EGLContext var1, EGLSurface var2, int var3, int var4) {
      GlUtil.Api17.focusSurface(var0, var1, var2, var3, var4);
   }

   private static int getAttributeLocation(int var0, String var1) {
      return GLES20.glGetAttribLocation(var0, var1);
   }

   public static EGLSurface getEglSurface(EGLDisplay var0, Object var1) {
      return GlUtil.Api17.getEglSurface(var0, var1, EGL_CONFIG_ATTRIBUTES_RGBA_8888, EGL_WINDOW_SURFACE_ATTRIBUTES_NONE);
   }

   public static EGLSurface getEglSurfaceBt2020Pq(EGLDisplay var0, Object var1) {
      return GlUtil.Api17.getEglSurface(var0, var1, EGL_CONFIG_ATTRIBUTES_RGBA_1010102, EGL_WINDOW_SURFACE_ATTRIBUTES_BT2020_PQ);
   }

   public static float[] getNormalizedCoordinateBounds() {
      return new float[]{-1.0F, -1.0F, 0.0F, 1.0F, 1.0F, -1.0F, 0.0F, 1.0F, -1.0F, 1.0F, 0.0F, 1.0F, 1.0F, 1.0F, 0.0F, 1.0F};
   }

   public static float[] getTextureCoordinateBounds() {
      return new float[]{0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 0.0F, 0.0F, 1.0F, 0.0F, 1.0F, 0.0F, 1.0F, 1.0F, 1.0F, 0.0F, 1.0F};
   }

   private static int getUniformLocation(int var0, String var1) {
      return GLES20.glGetUniformLocation(var0, var1);
   }

   public static boolean isProtectedContentExtensionSupported(Context var0) {
      int var1 = Util.SDK_INT;
      boolean var3 = false;
      if (var1 < 24) {
         return false;
      } else if (Util.SDK_INT >= 26 || !"samsung".equals(Util.MANUFACTURER) && !"XT1650".equals(Util.MODEL)) {
         if (Util.SDK_INT < 26 && !var0.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance")) {
            return false;
         } else {
            String var4 = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373);
            boolean var2 = var3;
            if (var4 != null) {
               var2 = var3;
               if (var4.contains("EGL_EXT_protected_content")) {
                  var2 = true;
               }
            }

            return var2;
         }
      } else {
         return false;
      }
   }

   public static boolean isSurfacelessContextExtensionSupported() {
      int var0 = Util.SDK_INT;
      boolean var2 = false;
      if (var0 < 17) {
         return false;
      } else {
         String var3 = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373);
         boolean var1 = var2;
         if (var3 != null) {
            var1 = var2;
            if (var3.contains("EGL_KHR_surfaceless_context")) {
               var1 = true;
            }
         }

         return var1;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String loadAsset(Context var0, String var1) throws IOException {
      InputStream var2 = null;

      label52: {
         Throwable var10000;
         label56: {
            try {
               var9 = var0.getAssets().open(var1);
            } catch (Throwable var8) {
               var10000 = var8;
               boolean var10001 = false;
               break label56;
            }

            var2 = var9;

            label47:
            try {
               var1 = Util.fromUtf8Bytes(Util.toByteArray(var9));
               break label52;
            } catch (Throwable var7) {
               var10000 = var7;
               boolean var12 = false;
               break label47;
            }
         }

         Throwable var10 = var10000;
         Util.closeQuietly(var2);
         throw var10;
      }

      Util.closeQuietly(var9);
      return var1;
   }

   private static int strlen(byte[] var0) {
      for (int var1 = 0; var1 < var0.length; var1++) {
         if (var0[var1] == 0) {
            return var1;
         }
      }

      return var0.length;
   }

   private static void throwGlException(String var0) {
      Log.e("GlUtil", var0);
      if (glAssertionsEnabled) {
         throw new GlUtil.GlException(var0);
      }
   }

   private static final class Api17 {
      public static EGLContext createEglContext(EGLDisplay var0, int var1, int[] var2) {
         EGLContext var4 = EGL14.eglCreateContext(var0, getEglConfig(var0, var2), EGL14.EGL_NO_CONTEXT, new int[]{12440, var1, 12344}, 0);
         if (var4 == null) {
            EGL14.eglTerminate(var0);
            StringBuilder var3 = new StringBuilder(103);
            var3.append("eglCreateContext() failed to create a valid context. The device may not support EGL version ");
            var3.append(var1);
            GlUtil.throwGlException(var3.toString());
         }

         GlUtil.checkGlError();
         return var4;
      }

      public static EGLDisplay createEglDisplay() {
         EGLDisplay var0 = EGL14.eglGetDisplay(0);
         GlUtil.checkEglException(var0.equals(EGL14.EGL_NO_DISPLAY) ^ true, "No EGL display.");
         if (!EGL14.eglInitialize(var0, new int[1], 0, new int[1], 0)) {
            GlUtil.throwGlException("Error in eglInitialize.");
         }

         GlUtil.checkGlError();
         return var0;
      }

      public static void destroyEglContext(EGLDisplay var0, EGLContext var1) {
         if (var0 != null) {
            EGL14.eglMakeCurrent(var0, EGL14.EGL_NO_SURFACE, EGL14.EGL_NO_SURFACE, EGL14.EGL_NO_CONTEXT);
            int var2 = EGL14.eglGetError();
            boolean var4 = true;
            boolean var3;
            if (var2 == 12288) {
               var3 = true;
            } else {
               var3 = false;
            }

            StringBuilder var5 = new StringBuilder(36);
            var5.append("Error releasing context: ");
            var5.append(var2);
            GlUtil.checkEglException(var3, var5.toString());
            if (var1 != null) {
               EGL14.eglDestroyContext(var0, var1);
               var2 = EGL14.eglGetError();
               if (var2 == 12288) {
                  var3 = true;
               } else {
                  var3 = false;
               }

               StringBuilder var7 = new StringBuilder(37);
               var7.append("Error destroying context: ");
               var7.append(var2);
               GlUtil.checkEglException(var3, var7.toString());
            }

            EGL14.eglReleaseThread();
            var2 = EGL14.eglGetError();
            if (var2 == 12288) {
               var3 = true;
            } else {
               var3 = false;
            }

            StringBuilder var8 = new StringBuilder(35);
            var8.append("Error releasing thread: ");
            var8.append(var2);
            GlUtil.checkEglException(var3, var8.toString());
            EGL14.eglTerminate(var0);
            var2 = EGL14.eglGetError();
            if (var2 == 12288) {
               var3 = var4;
            } else {
               var3 = false;
            }

            StringBuilder var6 = new StringBuilder(38);
            var6.append("Error terminating display: ");
            var6.append(var2);
            GlUtil.checkEglException(var3, var6.toString());
         }
      }

      public static void focusSurface(EGLDisplay var0, EGLContext var1, EGLSurface var2, int var3, int var4) {
         int[] var5 = new int[1];
         GLES20.glGetIntegerv(36006, var5, 0);
         if (var5[0] != 0) {
            GLES20.glBindFramebuffer(36160, 0);
         }

         EGL14.eglMakeCurrent(var0, var2, var2, var1);
         GLES20.glViewport(0, 0, var3, var4);
      }

      private static EGLConfig getEglConfig(EGLDisplay var0, int[] var1) {
         EGLConfig[] var2 = new EGLConfig[1];
         if (!EGL14.eglChooseConfig(var0, var1, 0, var2, 0, 1, new int[1], 0)) {
            GlUtil.throwGlException("eglChooseConfig failed.");
         }

         return var2[0];
      }

      public static EGLSurface getEglSurface(EGLDisplay var0, Object var1, int[] var2, int[] var3) {
         return EGL14.eglCreateWindowSurface(var0, getEglConfig(var0, var2), var1, var3, 0);
      }
   }

   private static final class Attribute {
      private Buffer buffer;
      private final int index;
      private final int location;
      public final String name;
      private int size;

      private Attribute(String var1, int var2, int var3) {
         this.name = var1;
         this.index = var2;
         this.location = var3;
      }

      public static GlUtil.Attribute create(int var0, int var1) {
         int[] var2 = new int[1];
         GLES20.glGetProgramiv(var0, 35722, var2, 0);
         byte[] var3 = new byte[var2[0]];
         GLES20.glGetActiveAttrib(var0, var1, var2[0], new int[1], 0, new int[1], 0, new int[1], 0, var3, 0);
         String var4 = new String(var3, 0, GlUtil.strlen(var3));
         return new GlUtil.Attribute(var4, var1, GlUtil.getAttributeLocation(var0, var4));
      }

      public void bind() {
         Buffer var1 = Assertions.checkNotNull(this.buffer, "call setBuffer before bind");
         GLES20.glBindBuffer(34962, 0);
         GLES20.glVertexAttribPointer(this.location, this.size, 5126, false, 0, var1);
         GLES20.glEnableVertexAttribArray(this.index);
         GlUtil.checkGlError();
      }

      public void setBuffer(float[] var1, int var2) {
         this.buffer = GlUtil.createBuffer(var1);
         this.size = var2;
      }
   }

   public static final class GlException extends RuntimeException {
      public GlException(String var1) {
         super(var1);
      }
   }

   public static final class Program {
      private final Map<String, GlUtil.Attribute> attributeByName;
      private final GlUtil.Attribute[] attributes;
      private final int programId;
      private final Map<String, GlUtil.Uniform> uniformByName;
      private final GlUtil.Uniform[] uniforms;

      public Program(Context var1, String var2, String var3) throws IOException {
         this(GlUtil.loadAsset(var1, var2), GlUtil.loadAsset(var1, var3));
      }

      public Program(String var1, String var2) {
         int var3 = GLES20.glCreateProgram();
         this.programId = var3;
         GlUtil.checkGlError();
         GlUtil.addShader(var3, 35633, var1);
         GlUtil.addShader(var3, 35632, var2);
         GLES20.glLinkProgram(var3);
         int[] var4 = new int[]{0};
         GLES20.glGetProgramiv(var3, 35714, var4, 0);
         if (var4[0] != 1) {
            var1 = String.valueOf(GLES20.glGetProgramInfoLog(var3));
            if (var1.length() != 0) {
               var1 = "Unable to link shader program: \n".concat(var1);
            } else {
               var1 = new String("Unable to link shader program: \n");
            }

            GlUtil.throwGlException(var1);
         }

         GLES20.glUseProgram(var3);
         this.attributeByName = new HashMap<>();
         int[] var7 = new int[1];
         GLES20.glGetProgramiv(var3, 35721, var7, 0);
         this.attributes = new GlUtil.Attribute[var7[0]];

         for (int var11 = 0; var11 < var7[0]; var11++) {
            GlUtil.Attribute var9 = GlUtil.Attribute.create(this.programId, var11);
            this.attributes[var11] = var9;
            this.attributeByName.put(var9.name, var9);
         }

         this.uniformByName = new HashMap<>();
         int[] var10 = new int[1];
         GLES20.glGetProgramiv(this.programId, 35718, var10, 0);
         this.uniforms = new GlUtil.Uniform[var10[0]];

         for (int var12 = 0; var12 < var10[0]; var12++) {
            GlUtil.Uniform var8 = GlUtil.Uniform.create(this.programId, var12);
            this.uniforms[var12] = var8;
            this.uniformByName.put(var8.name, var8);
         }

         GlUtil.checkGlError();
      }

      private int getAttributeLocation(String var1) {
         return GlUtil.getAttributeLocation(this.programId, var1);
      }

      public void bindAttributesAndUniforms() {
         GlUtil.Attribute[] var4 = this.attributes;
         int var3 = var4.length;
         byte var2 = 0;

         for (int var1 = 0; var1 < var3; var1++) {
            var4[var1].bind();
         }

         GlUtil.Uniform[] var7 = this.uniforms;
         var3 = var7.length;

         for (int var5 = var2; var5 < var3; var5++) {
            var7[var5].bind();
         }
      }

      public void delete() {
         GLES20.glDeleteProgram(this.programId);
         GlUtil.checkGlError();
      }

      public int getAttributeArrayLocationAndEnable(String var1) {
         int var2 = this.getAttributeLocation(var1);
         GLES20.glEnableVertexAttribArray(var2);
         GlUtil.checkGlError();
         return var2;
      }

      public int getUniformLocation(String var1) {
         return GlUtil.getUniformLocation(this.programId, var1);
      }

      public void setBufferAttribute(String var1, float[] var2, int var3) {
         Assertions.checkNotNull(this.attributeByName.get(var1)).setBuffer(var2, var3);
      }

      public void setFloatUniform(String var1, float var2) {
         Assertions.checkNotNull(this.uniformByName.get(var1)).setFloat(var2);
      }

      public void setFloatsUniform(String var1, float[] var2) {
         Assertions.checkNotNull(this.uniformByName.get(var1)).setFloats(var2);
      }

      public void setSamplerTexIdUniform(String var1, int var2, int var3) {
         Assertions.checkNotNull(this.uniformByName.get(var1)).setSamplerTexId(var2, var3);
      }

      public void use() {
         GLES20.glUseProgram(this.programId);
         GlUtil.checkGlError();
      }
   }

   private static final class Uniform {
      private final int location;
      public final String name;
      private int texId;
      private final int type;
      private int unit;
      private final float[] value;

      private Uniform(String var1, int var2, int var3) {
         this.name = var1;
         this.location = var2;
         this.type = var3;
         this.value = new float[16];
      }

      public static GlUtil.Uniform create(int var0, int var1) {
         int[] var3 = new int[1];
         GLES20.glGetProgramiv(var0, 35719, var3, 0);
         int[] var2 = new int[1];
         byte[] var4 = new byte[var3[0]];
         GLES20.glGetActiveUniform(var0, var1, var3[0], new int[1], 0, new int[1], 0, var2, 0, var4, 0);
         String var5 = new String(var4, 0, GlUtil.strlen(var4));
         return new GlUtil.Uniform(var5, GlUtil.getUniformLocation(var0, var5), var2[0]);
      }

      public void bind() {
         int var1 = this.type;
         if (var1 == 5126) {
            GLES20.glUniform1fv(this.location, 1, this.value, 0);
            GlUtil.checkGlError();
         } else if (var1 == 35675) {
            GLES20.glUniformMatrix3fv(this.location, 1, false, this.value, 0);
            GlUtil.checkGlError();
         } else if (var1 == 35676) {
            GLES20.glUniformMatrix4fv(this.location, 1, false, this.value, 0);
            GlUtil.checkGlError();
         } else if (this.texId == 0) {
            throw new IllegalStateException("No call to setSamplerTexId() before bind.");
         } else {
            GLES20.glActiveTexture(this.unit + 33984);
            var1 = this.type;
            if (var1 != 36198 && var1 != 35815) {
               if (var1 != 35678) {
                  var1 = this.type;
                  StringBuilder var2 = new StringBuilder(36);
                  var2.append("Unexpected uniform type: ");
                  var2.append(var1);
                  throw new IllegalStateException(var2.toString());
               }

               GLES20.glBindTexture(3553, this.texId);
            } else {
               GLES20.glBindTexture(36197, this.texId);
            }

            GLES20.glUniform1i(this.location, this.unit);
            GLES20.glTexParameteri(3553, 10240, 9729);
            GLES20.glTexParameteri(3553, 10241, 9729);
            GLES20.glTexParameteri(3553, 10242, 33071);
            GLES20.glTexParameteri(3553, 10243, 33071);
            GlUtil.checkGlError();
         }
      }

      public void setFloat(float var1) {
         this.value[0] = var1;
      }

      public void setFloats(float[] var1) {
         System.arraycopy(var1, 0, this.value, 0, var1.length);
      }

      public void setSamplerTexId(int var1, int var2) {
         this.texId = var1;
         this.unit = var2;
      }
   }
}
