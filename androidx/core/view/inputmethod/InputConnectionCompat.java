package androidx.core.view.inputmethod;

import android.content.ClipData;
import android.content.ClipDescription;
import android.content.ClipData.Item;
import android.net.Uri;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.os.Build.VERSION;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;
import androidx.core.util.ObjectsCompat;
import androidx.core.util.Preconditions;
import androidx.core.view.ContentInfoCompat;
import androidx.core.view.ViewCompat;

public final class InputConnectionCompat {
   private static final String COMMIT_CONTENT_ACTION = "androidx.core.view.inputmethod.InputConnectionCompat.COMMIT_CONTENT";
   private static final String COMMIT_CONTENT_CONTENT_URI_INTEROP_KEY = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_URI";
   private static final String COMMIT_CONTENT_CONTENT_URI_KEY = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_URI";
   private static final String COMMIT_CONTENT_DESCRIPTION_INTEROP_KEY = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_DESCRIPTION";
   private static final String COMMIT_CONTENT_DESCRIPTION_KEY = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_DESCRIPTION";
   private static final String COMMIT_CONTENT_FLAGS_INTEROP_KEY = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_FLAGS";
   private static final String COMMIT_CONTENT_FLAGS_KEY = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_FLAGS";
   private static final String COMMIT_CONTENT_INTEROP_ACTION = "android.support.v13.view.inputmethod.InputConnectionCompat.COMMIT_CONTENT";
   private static final String COMMIT_CONTENT_LINK_URI_INTEROP_KEY = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_LINK_URI";
   private static final String COMMIT_CONTENT_LINK_URI_KEY = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_LINK_URI";
   private static final String COMMIT_CONTENT_OPTS_INTEROP_KEY = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_OPTS";
   private static final String COMMIT_CONTENT_OPTS_KEY = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_OPTS";
   private static final String COMMIT_CONTENT_RESULT_INTEROP_RECEIVER_KEY = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_RESULT_RECEIVER";
   private static final String COMMIT_CONTENT_RESULT_RECEIVER_KEY = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_RESULT_RECEIVER";
   private static final String EXTRA_INPUT_CONTENT_INFO = "androidx.core.view.extra.INPUT_CONTENT_INFO";
   public static final int INPUT_CONTENT_GRANT_READ_URI_PERMISSION = 1;
   private static final String LOG_TAG = "InputConnectionCompat";

   public static boolean commitContent(InputConnection var0, EditorInfo var1, InputContentInfoCompat var2, int var3, Bundle var4) {
      ClipDescription var8 = var2.getDescription();
      String[] var9 = EditorInfoCompat.getContentMimeTypes(var1);
      int var7 = var9.length;
      boolean var6 = false;
      int var5 = 0;

      while (true) {
         if (var5 >= var7) {
            var16 = false;
            break;
         }

         if (var8.hasMimeType(var9[var5])) {
            var16 = true;
            break;
         }

         var5++;
      }

      if (!var16) {
         return false;
      } else if (VERSION.SDK_INT >= 25) {
         return var0.commitContent((InputContentInfo)var2.unwrap(), var3, var4);
      } else {
         var7 = EditorInfoCompat.getProtocol(var1);
         boolean var17;
         if (var7 != 2) {
            var17 = var6;
            if (var7 != 3) {
               var17 = var6;
               if (var7 != 4) {
                  return false;
               }
            }
         } else {
            var17 = true;
         }

         Bundle var19 = new Bundle();
         String var10;
         if (var17) {
            var10 = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_URI";
         } else {
            var10 = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_URI";
         }

         var19.putParcelable(var10, var2.getContentUri());
         String var11;
         if (var17) {
            var11 = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_DESCRIPTION";
         } else {
            var11 = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_DESCRIPTION";
         }

         var19.putParcelable(var11, var2.getDescription());
         String var12;
         if (var17) {
            var12 = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_LINK_URI";
         } else {
            var12 = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_LINK_URI";
         }

         var19.putParcelable(var12, var2.getLinkUri());
         String var13;
         if (var17) {
            var13 = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_FLAGS";
         } else {
            var13 = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_FLAGS";
         }

         var19.putInt(var13, var3);
         String var14;
         if (var17) {
            var14 = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_OPTS";
         } else {
            var14 = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_OPTS";
         }

         var19.putParcelable(var14, var4);
         String var15;
         if (var17) {
            var15 = "android.support.v13.view.inputmethod.InputConnectionCompat.COMMIT_CONTENT";
         } else {
            var15 = "androidx.core.view.inputmethod.InputConnectionCompat.COMMIT_CONTENT";
         }

         return var0.performPrivateCommand(var15, var19);
      }
   }

   private static InputConnectionCompat.OnCommitContentListener createOnCommitContentListenerUsingPerformReceiveContent(View var0) {
      Preconditions.checkNotNull(var0);
      return new InputConnectionCompat.OnCommitContentListener(var0) {
         final View val$view;

         {
            this.val$view = var1;
         }

         @Override
         public boolean onCommitContent(InputContentInfoCompat var1, int var2, Bundle var3) {
            int var4 = VERSION.SDK_INT;
            boolean var5 = false;
            Bundle var6 = var3;
            if (var4 >= 25) {
               var6 = var3;
               if ((var2 & 1) != 0) {
                  try {
                     var1.requestPermission();
                  } catch (Exception var7) {
                     Log.w("InputConnectionCompat", "Can't insert content from IME; requestPermission() failed", var7);
                     return false;
                  }

                  InputContentInfo var10 = (InputContentInfo)var1.unwrap();
                  if (var3 == null) {
                     var3 = new Bundle();
                  } else {
                     var3 = new Bundle(var3);
                  }

                  var3.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", var10);
                  var6 = var3;
               }
            }

            ContentInfoCompat var8 = new ContentInfoCompat.Builder(new ClipData(var1.getDescription(), new Item(var1.getContentUri())), 2)
               .setLinkUri(var1.getLinkUri())
               .setExtras(var6)
               .build();
            if (ViewCompat.performReceiveContent(this.val$view, var8) == null) {
               var5 = true;
            }

            return var5;
         }
      };
   }

   public static InputConnection createWrapper(View var0, InputConnection var1, EditorInfo var2) {
      return createWrapper(var1, var2, createOnCommitContentListenerUsingPerformReceiveContent(var0));
   }

   @Deprecated
   public static InputConnection createWrapper(InputConnection var0, EditorInfo var1, InputConnectionCompat.OnCommitContentListener var2) {
      ObjectsCompat.requireNonNull(var0, "inputConnection must be non-null");
      ObjectsCompat.requireNonNull(var1, "editorInfo must be non-null");
      ObjectsCompat.requireNonNull(var2, "onCommitContentListener must be non-null");
      if (VERSION.SDK_INT >= 25) {
         return new InputConnectionWrapper(var0, false, var2) {
            final InputConnectionCompat.OnCommitContentListener val$listener;

            {
               this.val$listener = var3;
            }

            public boolean commitContent(InputContentInfo var1, int var2, Bundle var3) {
               return this.val$listener.onCommitContent(InputContentInfoCompat.wrap(var1), var2, var3) ? true : super.commitContent(var1, var2, var3);
            }
         };
      } else {
         return (InputConnection)(EditorInfoCompat.getContentMimeTypes(var1).length == 0 ? var0 : new InputConnectionWrapper(var0, false, var2) {
            final InputConnectionCompat.OnCommitContentListener val$listener;

            {
               this.val$listener = var3;
            }

            public boolean performPrivateCommand(String var1, Bundle var2) {
               return InputConnectionCompat.handlePerformPrivateCommand(var1, var2, this.val$listener) ? true : super.performPrivateCommand(var1, var2);
            }
         });
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static boolean handlePerformPrivateCommand(String var0, Bundle var1, InputConnectionCompat.OnCommitContentListener var2) {
      byte var4 = 0;
      if (var1 == null) {
         return false;
      } else {
         boolean var3;
         if (TextUtils.equals("androidx.core.view.inputmethod.InputConnectionCompat.COMMIT_CONTENT", var0)) {
            var3 = 0;
         } else {
            if (!TextUtils.equals("android.support.v13.view.inputmethod.InputConnectionCompat.COMMIT_CONTENT", var0)) {
               return false;
            }

            var3 = 1;
         }

         if (var3) {
            var0 = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_RESULT_RECEIVER";
         } else {
            var0 = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_RESULT_RECEIVER";
         }

         ResultReceiver var6;
         try {
            var6 = (ResultReceiver)var1.getParcelable(var0);
         } finally {
            ;
         }

         if (var3) {
            var0 = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_URI";
         } else {
            var0 = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_URI";
         }

         label481: {
            Throwable var10000;
            label482: {
               Uri var7;
               try {
                  var7 = (Uri)var1.getParcelable(var0);
               } catch (Throwable var65) {
                  var10000 = var65;
                  boolean var10001 = false;
                  break label482;
               }

               if (var3) {
                  var0 = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_DESCRIPTION";
               } else {
                  var0 = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_DESCRIPTION";
               }

               ClipDescription var8;
               try {
                  var8 = (ClipDescription)var1.getParcelable(var0);
               } catch (Throwable var64) {
                  var10000 = var64;
                  boolean var76 = false;
                  break label482;
               }

               if (var3) {
                  var0 = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_LINK_URI";
               } else {
                  var0 = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_LINK_URI";
               }

               Uri var9;
               try {
                  var9 = (Uri)var1.getParcelable(var0);
               } catch (Throwable var63) {
                  var10000 = var63;
                  boolean var77 = false;
                  break label482;
               }

               if (var3) {
                  var0 = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_FLAGS";
               } else {
                  var0 = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_FLAGS";
               }

               int var5;
               try {
                  var5 = var1.getInt(var0);
               } catch (Throwable var62) {
                  var10000 = var62;
                  boolean var78 = false;
                  break label482;
               }

               if (var3) {
                  var0 = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_OPTS";
               } else {
                  var0 = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_OPTS";
               }

               try {
                  var72 = (Bundle)var1.getParcelable(var0);
               } catch (Throwable var61) {
                  var10000 = var61;
                  boolean var79 = false;
                  break label482;
               }

               var3 = var4;
               if (var7 == null) {
                  break label481;
               }

               var3 = var4;
               if (var8 == null) {
                  break label481;
               }

               label454:
               try {
                  InputContentInfoCompat var74 = new InputContentInfoCompat(var7, var8, var9);
                  var3 = var2.onCommitContent(var74, var5, var72);
                  break label481;
               } catch (Throwable var60) {
                  var10000 = var60;
                  boolean var80 = false;
                  break label454;
               }
            }

            Throwable var73 = var10000;
            if (var6 != null) {
               var6.send(0, null);
            }

            throw var73;
         }

         if (var6 != null) {
            var6.send(var3, null);
         }

         return (boolean)var3;
      }
   }

   public interface OnCommitContentListener {
      boolean onCommitContent(InputContentInfoCompat var1, int var2, Bundle var3);
   }
}
