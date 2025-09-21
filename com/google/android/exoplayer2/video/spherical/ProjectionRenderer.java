package com.google.android.exoplayer2.video.spherical;

import android.opengl.GLES20;
import com.google.android.exoplayer2.util.GlUtil;
import java.nio.FloatBuffer;

final class ProjectionRenderer {
   private static final String FRAGMENT_SHADER = "// This is required since the texture data is GL_TEXTURE_EXTERNAL_OES.\n#extension GL_OES_EGL_image_external : require\nprecision mediump float;\n// Standard texture rendering shader.\nuniform samplerExternalOES uTexture;\nvarying vec2 vTexCoords;\nvoid main() {\n  gl_FragColor = texture2D(uTexture, vTexCoords);\n}\n";
   private static final float[] TEX_MATRIX_BOTTOM = new float[]{1.0F, 0.0F, 0.0F, 0.0F, -0.5F, 0.0F, 0.0F, 1.0F, 1.0F};
   private static final float[] TEX_MATRIX_LEFT = new float[]{0.5F, 0.0F, 0.0F, 0.0F, -1.0F, 0.0F, 0.0F, 1.0F, 1.0F};
   private static final float[] TEX_MATRIX_RIGHT = new float[]{0.5F, 0.0F, 0.0F, 0.0F, -1.0F, 0.0F, 0.5F, 1.0F, 1.0F};
   private static final float[] TEX_MATRIX_TOP = new float[]{1.0F, 0.0F, 0.0F, 0.0F, -0.5F, 0.0F, 0.0F, 0.5F, 1.0F};
   private static final float[] TEX_MATRIX_WHOLE = new float[]{1.0F, 0.0F, 0.0F, 0.0F, -1.0F, 0.0F, 0.0F, 1.0F, 1.0F};
   private static final String VERTEX_SHADER = "uniform mat4 uMvpMatrix;\nuniform mat3 uTexMatrix;\nattribute vec4 aPosition;\nattribute vec2 aTexCoords;\nvarying vec2 vTexCoords;\n// Standard transformation.\nvoid main() {\n  gl_Position = uMvpMatrix * aPosition;\n  vTexCoords = (uTexMatrix * vec3(aTexCoords, 1)).xy;\n}\n";
   private ProjectionRenderer.MeshData leftMeshData;
   private int mvpMatrixHandle;
   private int positionHandle;
   private GlUtil.Program program;
   private ProjectionRenderer.MeshData rightMeshData;
   private int stereoMode;
   private int texCoordsHandle;
   private int textureHandle;
   private int uTexMatrixHandle;

   public static boolean isSupported(Projection var0) {
      Projection.Mesh var4 = var0.leftMesh;
      Projection.Mesh var5 = var0.rightMesh;
      int var1 = var4.getSubMeshCount();
      boolean var3 = false;
      boolean var2 = var3;
      if (var1 == 1) {
         var2 = var3;
         if (var4.getSubMesh(0).textureId == 0) {
            var2 = var3;
            if (var5.getSubMeshCount() == 1) {
               var2 = var3;
               if (var5.getSubMesh(0).textureId == 0) {
                  var2 = true;
               }
            }
         }
      }

      return var2;
   }

   public void draw(int var1, float[] var2, boolean var3) {
      ProjectionRenderer.MeshData var6;
      if (var3) {
         var6 = this.rightMeshData;
      } else {
         var6 = this.leftMeshData;
      }

      if (var6 != null) {
         int var4 = this.stereoMode;
         float[] var5;
         if (var4 == 1) {
            if (var3) {
               var5 = TEX_MATRIX_BOTTOM;
            } else {
               var5 = TEX_MATRIX_TOP;
            }
         } else if (var4 == 2) {
            if (var3) {
               var5 = TEX_MATRIX_RIGHT;
            } else {
               var5 = TEX_MATRIX_LEFT;
            }
         } else {
            var5 = TEX_MATRIX_WHOLE;
         }

         GLES20.glUniformMatrix3fv(this.uTexMatrixHandle, 1, false, var5, 0);
         GLES20.glUniformMatrix4fv(this.mvpMatrixHandle, 1, false, var2, 0);
         GLES20.glActiveTexture(33984);
         GLES20.glBindTexture(36197, var1);
         GLES20.glUniform1i(this.textureHandle, 0);
         GlUtil.checkGlError();
         GLES20.glVertexAttribPointer(this.positionHandle, 3, 5126, false, 12, var6.vertexBuffer);
         GlUtil.checkGlError();
         GLES20.glVertexAttribPointer(this.texCoordsHandle, 2, 5126, false, 8, var6.textureBuffer);
         GlUtil.checkGlError();
         GLES20.glDrawArrays(var6.drawMode, 0, var6.vertexCount);
         GlUtil.checkGlError();
      }
   }

   public void init() {
      GlUtil.Program var1 = new GlUtil.Program(
         "uniform mat4 uMvpMatrix;\nuniform mat3 uTexMatrix;\nattribute vec4 aPosition;\nattribute vec2 aTexCoords;\nvarying vec2 vTexCoords;\n// Standard transformation.\nvoid main() {\n  gl_Position = uMvpMatrix * aPosition;\n  vTexCoords = (uTexMatrix * vec3(aTexCoords, 1)).xy;\n}\n",
         "// This is required since the texture data is GL_TEXTURE_EXTERNAL_OES.\n#extension GL_OES_EGL_image_external : require\nprecision mediump float;\n// Standard texture rendering shader.\nuniform samplerExternalOES uTexture;\nvarying vec2 vTexCoords;\nvoid main() {\n  gl_FragColor = texture2D(uTexture, vTexCoords);\n}\n"
      );
      this.program = var1;
      this.mvpMatrixHandle = var1.getUniformLocation("uMvpMatrix");
      this.uTexMatrixHandle = this.program.getUniformLocation("uTexMatrix");
      this.positionHandle = this.program.getAttributeArrayLocationAndEnable("aPosition");
      this.texCoordsHandle = this.program.getAttributeArrayLocationAndEnable("aTexCoords");
      this.textureHandle = this.program.getUniformLocation("uTexture");
   }

   public void setProjection(Projection var1) {
      if (isSupported(var1)) {
         this.stereoMode = var1.stereoMode;
         this.leftMeshData = new ProjectionRenderer.MeshData(var1.leftMesh.getSubMesh(0));
         ProjectionRenderer.MeshData var2;
         if (var1.singleMesh) {
            var2 = this.leftMeshData;
         } else {
            var2 = new ProjectionRenderer.MeshData(var1.rightMesh.getSubMesh(0));
         }

         this.rightMeshData = var2;
      }
   }

   public void shutdown() {
      GlUtil.Program var1 = this.program;
      if (var1 != null) {
         var1.delete();
      }
   }

   private static class MeshData {
      private final int drawMode;
      private final FloatBuffer textureBuffer;
      private final FloatBuffer vertexBuffer;
      private final int vertexCount;

      public MeshData(Projection.SubMesh var1) {
         this.vertexCount = var1.getVertexCount();
         this.vertexBuffer = GlUtil.createBuffer(var1.vertices);
         this.textureBuffer = GlUtil.createBuffer(var1.textureCoords);
         int var2 = var1.mode;
         if (var2 != 1) {
            if (var2 != 2) {
               this.drawMode = 4;
            } else {
               this.drawMode = 6;
            }
         } else {
            this.drawMode = 5;
         }
      }
   }
}
