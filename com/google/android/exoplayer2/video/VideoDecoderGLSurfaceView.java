package com.google.android.exoplayer2.video;

import android.content.Context;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.util.AttributeSet;
import com.google.android.exoplayer2.decoder.VideoDecoderOutputBuffer;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.GlUtil;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.util.concurrent.atomic.AtomicReference;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

public final class VideoDecoderGLSurfaceView extends GLSurfaceView implements VideoDecoderOutputBufferRenderer {
   private final VideoDecoderGLSurfaceView.Renderer renderer;

   public VideoDecoderGLSurfaceView(Context var1) {
      this(var1, null);
   }

   public VideoDecoderGLSurfaceView(Context var1, AttributeSet var2) {
      super(var1, var2);
      VideoDecoderGLSurfaceView.Renderer var3 = new VideoDecoderGLSurfaceView.Renderer(this);
      this.renderer = var3;
      this.setPreserveEGLContextOnPause(true);
      this.setEGLContextClientVersion(2);
      this.setRenderer(var3);
      this.setRenderMode(0);
   }

   @Deprecated
   public VideoDecoderOutputBufferRenderer getVideoDecoderOutputBufferRenderer() {
      return this;
   }

   @Override
   public void setOutputBuffer(VideoDecoderOutputBuffer var1) {
      this.renderer.setOutputBuffer(var1);
   }

   private static final class Renderer implements android.opengl.GLSurfaceView.Renderer {
      private static final String FRAGMENT_SHADER = "precision mediump float;\nvarying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nuniform sampler2D y_tex;\nuniform sampler2D u_tex;\nuniform sampler2D v_tex;\nuniform mat3 mColorConversion;\nvoid main() {\n  vec3 yuv;\n  yuv.x = texture2D(y_tex, interp_tc_y).r - 0.0625;\n  yuv.y = texture2D(u_tex, interp_tc_u).r - 0.5;\n  yuv.z = texture2D(v_tex, interp_tc_v).r - 0.5;\n  gl_FragColor = vec4(mColorConversion * yuv, 1.0);\n}\n";
      private static final String[] TEXTURE_UNIFORMS = new String[]{"y_tex", "u_tex", "v_tex"};
      private static final FloatBuffer TEXTURE_VERTICES = GlUtil.createBuffer(new float[]{-1.0F, 1.0F, -1.0F, -1.0F, 1.0F, 1.0F, 1.0F, -1.0F});
      private static final String VERTEX_SHADER = "varying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nattribute vec4 in_pos;\nattribute vec2 in_tc_y;\nattribute vec2 in_tc_u;\nattribute vec2 in_tc_v;\nvoid main() {\n  gl_Position = in_pos;\n  interp_tc_y = in_tc_y;\n  interp_tc_u = in_tc_u;\n  interp_tc_v = in_tc_v;\n}\n";
      private static final float[] kColorConversion2020 = new float[]{1.168F, 1.168F, 1.168F, 0.0F, -0.188F, 2.148F, 1.683F, -0.652F, 0.0F};
      private static final float[] kColorConversion601 = new float[]{1.164F, 1.164F, 1.164F, 0.0F, -0.392F, 2.017F, 1.596F, -0.813F, 0.0F};
      private static final float[] kColorConversion709 = new float[]{1.164F, 1.164F, 1.164F, 0.0F, -0.213F, 2.112F, 1.793F, -0.533F, 0.0F};
      private int colorMatrixLocation;
      private final AtomicReference<VideoDecoderOutputBuffer> pendingOutputBufferReference;
      private final int[] previousStrides;
      private final int[] previousWidths;
      private GlUtil.Program program;
      private VideoDecoderOutputBuffer renderedOutputBuffer;
      private final GLSurfaceView surfaceView;
      private final int[] texLocations;
      private final FloatBuffer[] textureCoords;
      private final int[] yuvTextures;

      public Renderer(GLSurfaceView var1) {
         this.surfaceView = var1;
         this.yuvTextures = new int[3];
         this.texLocations = new int[3];
         this.previousWidths = new int[3];
         this.previousStrides = new int[3];
         this.pendingOutputBufferReference = new AtomicReference<>();
         this.textureCoords = new FloatBuffer[3];

         for (int var2 = 0; var2 < 3; var2++) {
            int[] var3 = this.previousWidths;
            this.previousStrides[var2] = -1;
            var3[var2] = -1;
         }
      }

      @RequiresNonNull({"program"})
      private void setupTextures() {
         int[] var2 = this.yuvTextures;
         int var1 = 0;
         GLES20.glGenTextures(3, var2, 0);

         while (var1 < 3) {
            GLES20.glUniform1i(this.program.getUniformLocation(TEXTURE_UNIFORMS[var1]), var1);
            GLES20.glActiveTexture(33984 + var1);
            GLES20.glBindTexture(3553, this.yuvTextures[var1]);
            GLES20.glTexParameterf(3553, 10241, 9729.0F);
            GLES20.glTexParameterf(3553, 10240, 9729.0F);
            GLES20.glTexParameterf(3553, 10242, 33071.0F);
            GLES20.glTexParameterf(3553, 10243, 33071.0F);
            var1++;
         }

         GlUtil.checkGlError();
      }

      public void onDrawFrame(GL10 var1) {
         VideoDecoderOutputBuffer var6 = this.pendingOutputBufferReference.getAndSet(null);
         if (var6 != null || this.renderedOutputBuffer != null) {
            if (var6 != null) {
               VideoDecoderOutputBuffer var8 = this.renderedOutputBuffer;
               if (var8 != null) {
                  var8.release();
               }

               this.renderedOutputBuffer = var6;
            }

            var6 = Assertions.checkNotNull(this.renderedOutputBuffer);
            float[] var9 = kColorConversion709;
            int var3 = var6.colorspace;
            if (var3 != 1) {
               if (var3 == 3) {
                  var9 = kColorConversion2020;
               }
            } else {
               var9 = kColorConversion601;
            }

            GLES20.glUniformMatrix3fv(this.colorMatrixLocation, 1, false, var9, 0);
            int[] var10 = Assertions.checkNotNull(var6.yuvStrides);
            ByteBuffer[] var7 = Assertions.checkNotNull(var6.yuvPlanes);

            for (int var11 = 0; var11 < 3; var11++) {
               int var4;
               if (var11 == 0) {
                  var4 = var6.height;
               } else {
                  var4 = (var6.height + 1) / 2;
               }

               GLES20.glActiveTexture(33984 + var11);
               GLES20.glBindTexture(3553, this.yuvTextures[var11]);
               GLES20.glPixelStorei(3317, 1);
               GLES20.glTexImage2D(3553, 0, 6409, var10[var11], var4, 0, 6409, 5121, var7[var11]);
            }

            int[] var15 = new int[]{var6.width, 0, 0};
            var3 = (var15[0] + 1) / 2;
            var15[2] = var3;
            var15[1] = var3;

            for (int var13 = 0; var13 < 3; var13++) {
               if (this.previousWidths[var13] != var15[var13] || this.previousStrides[var13] != var10[var13]) {
                  boolean var5;
                  if (var10[var13] != 0) {
                     var5 = true;
                  } else {
                     var5 = false;
                  }

                  Assertions.checkState(var5);
                  float var2 = (float)var15[var13] / (float)var10[var13];
                  this.textureCoords[var13] = GlUtil.createBuffer(new float[]{0.0F, 0.0F, 0.0F, 1.0F, var2, 0.0F, var2, 1.0F});
                  GLES20.glVertexAttribPointer(this.texLocations[var13], 2, 5126, false, 0, this.textureCoords[var13]);
                  this.previousWidths[var13] = var15[var13];
                  this.previousStrides[var13] = var10[var13];
               }
            }

            GLES20.glClear(16384);
            GLES20.glDrawArrays(5, 0, 4);
            GlUtil.checkGlError();
         }
      }

      public void onSurfaceChanged(GL10 var1, int var2, int var3) {
         GLES20.glViewport(0, 0, var2, var3);
      }

      public void onSurfaceCreated(GL10 var1, EGLConfig var2) {
         GlUtil.Program var3 = new GlUtil.Program(
            "varying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nattribute vec4 in_pos;\nattribute vec2 in_tc_y;\nattribute vec2 in_tc_u;\nattribute vec2 in_tc_v;\nvoid main() {\n  gl_Position = in_pos;\n  interp_tc_y = in_tc_y;\n  interp_tc_u = in_tc_u;\n  interp_tc_v = in_tc_v;\n}\n",
            "precision mediump float;\nvarying vec2 interp_tc_y;\nvarying vec2 interp_tc_u;\nvarying vec2 interp_tc_v;\nuniform sampler2D y_tex;\nuniform sampler2D u_tex;\nuniform sampler2D v_tex;\nuniform mat3 mColorConversion;\nvoid main() {\n  vec3 yuv;\n  yuv.x = texture2D(y_tex, interp_tc_y).r - 0.0625;\n  yuv.y = texture2D(u_tex, interp_tc_u).r - 0.5;\n  yuv.z = texture2D(v_tex, interp_tc_v).r - 0.5;\n  gl_FragColor = vec4(mColorConversion * yuv, 1.0);\n}\n"
         );
         this.program = var3;
         GLES20.glVertexAttribPointer(var3.getAttributeArrayLocationAndEnable("in_pos"), 2, 5126, false, 0, TEXTURE_VERTICES);
         this.texLocations[0] = this.program.getAttributeArrayLocationAndEnable("in_tc_y");
         this.texLocations[1] = this.program.getAttributeArrayLocationAndEnable("in_tc_u");
         this.texLocations[2] = this.program.getAttributeArrayLocationAndEnable("in_tc_v");
         this.colorMatrixLocation = this.program.getUniformLocation("mColorConversion");
         GlUtil.checkGlError();
         this.setupTextures();
         GlUtil.checkGlError();
      }

      public void setOutputBuffer(VideoDecoderOutputBuffer var1) {
         var1 = this.pendingOutputBufferReference.getAndSet(var1);
         if (var1 != null) {
            var1.release();
         }

         this.surfaceView.requestRender();
      }
   }
}
