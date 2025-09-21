package androidx.activity.result.contract

import android.content.ClipData
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.net.Uri
import android.os.Parcelable
import android.os.Build.VERSION
import androidx.activity.result.ActivityResult
import androidx.activity.result.IntentSenderRequest
import androidx.activity.result.contract.ActivityResultContract.SynchronousResult
import androidx.core.content.ContextCompat
import java.util.ArrayList
import java.util.LinkedHashMap
import java.util.LinkedHashSet

class ActivityResultContracts private constructor() {
   open class CaptureVideo : ActivityResultContract<Uri, java.lang.Boolean> {
      public open fun createIntent(context: Context, input: Uri): Intent {
         var var3: Intent = new Intent("android.media.action.VIDEO_CAPTURE").putExtra("output", var2 as Parcelable);
         return var3;
      }

      public fun getSynchronousResult(context: Context, input: Uri): SynchronousResult<Boolean>? {
         return null;
      }

      public fun parseResult(resultCode: Int, intent: Intent?): Boolean {
         var var3: Boolean;
         if (var1 == -1) {
            var3 = true;
         } else {
            var3 = false;
         }

         return var3;
      }
   }

   open class CreateDocument : ActivityResultContract<java.lang.String, Uri> {
      public open fun createIntent(context: Context, input: String): Intent {
         var var3: Intent = new Intent("android.intent.action.CREATE_DOCUMENT").setType("*/*").putExtra("android.intent.extra.TITLE", var2);
         return var3;
      }

      public fun getSynchronousResult(context: Context, input: String): SynchronousResult<Uri?>? {
         return null;
      }

      public fun parseResult(resultCode: Int, intent: Intent?): Uri? {
         var var4: Boolean;
         if (var1 == -1) {
            var4 = true;
         } else {
            var4 = false;
         }

         if (!var4) {
            var2 = null;
         }

         var var5: Uri;
         if (var2 == null) {
            var5 = null;
         } else {
            var5 = var2.getData();
         }

         return var5;
      }
   }

   open class GetContent : ActivityResultContract<java.lang.String, Uri> {
      public open fun createIntent(context: Context, input: String): Intent {
         var var3: Intent = new Intent("android.intent.action.GET_CONTENT").addCategory("android.intent.category.OPENABLE").setType(var2);
         return var3;
      }

      public fun getSynchronousResult(context: Context, input: String): SynchronousResult<Uri?>? {
         return null;
      }

      public fun parseResult(resultCode: Int, intent: Intent?): Uri? {
         var var4: Boolean;
         if (var1 == -1) {
            var4 = true;
         } else {
            var4 = false;
         }

         if (!var4) {
            var2 = null;
         }

         var var5: Uri;
         if (var2 == null) {
            var5 = null;
         } else {
            var5 = var2.getData();
         }

         return var5;
      }
   }

   open class GetMultipleContents : ActivityResultContract<java.lang.String, java.util.List<Uri>> {
      @JvmStatic
      public ActivityResultContracts.GetMultipleContents.Companion Companion = new ActivityResultContracts.GetMultipleContents.Companion(null);


      public open fun createIntent(context: Context, input: String): Intent {
         var var3: Intent = new Intent("android.intent.action.GET_CONTENT")
            .addCategory("android.intent.category.OPENABLE")
            .setType(var2)
            .putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
         return var3;
      }

      public fun getSynchronousResult(context: Context, input: String): SynchronousResult<List<Uri>>? {
         return null;
      }

      public fun parseResult(resultCode: Int, intent: Intent?): List<Uri> {
         var var3: Boolean;
         if (var1 == -1) {
            var3 = true;
         } else {
            var3 = false;
         }

         if (!var3) {
            var2 = null;
         }

         var var4: java.util.List;
         if (var2 == null) {
            var4 = CollectionsKt.emptyList();
         } else {
            var4 = Companion.getClipDataUris$activity_release(var2);
         }

         return var4;
      }

      internal companion object Companion private constructor() {
         internal fun Intent.getClipDataUris(): List<Uri> {
            var var5: LinkedHashSet = new LinkedHashSet();
            var var6: Uri = var1.getData();
            if (var6 != null) {
               var5.add(var6);
            }

            var var7: ClipData = var1.getClipData();
            if (var7 == null && var5.isEmpty()) {
               return CollectionsKt.emptyList();
            } else {
               if (var7 != null) {
                  var var2: Int = 0;
                  var var4: Int = var7.getItemCount();
                  if (var4 > 0) {
                     while (true) {
                        var var3: Int = var2 + 1;
                        var6 = var7.getItemAt(var2).getUri();
                        if (var6 != null) {
                           var5.add(var6);
                        }

                        if (var3 >= var4) {
                           break;
                        }

                        var2 = var3;
                     }
                  }
               }

               return new ArrayList<>(var5);
            }
         }
      }
   }

   open class OpenDocument : ActivityResultContract<java.lang.String[], Uri> {
      public open fun createIntent(context: Context, input: Array<String>): Intent {
         var var3: Intent = new Intent("android.intent.action.OPEN_DOCUMENT").putExtra("android.intent.extra.MIME_TYPES", var2).setType("*/*");
         return var3;
      }

      public fun getSynchronousResult(context: Context, input: Array<String>): SynchronousResult<Uri?>? {
         return null;
      }

      public fun parseResult(resultCode: Int, intent: Intent?): Uri? {
         var var4: Boolean;
         if (var1 == -1) {
            var4 = true;
         } else {
            var4 = false;
         }

         if (!var4) {
            var2 = null;
         }

         var var5: Uri;
         if (var2 == null) {
            var5 = null;
         } else {
            var5 = var2.getData();
         }

         return var5;
      }
   }

   open class OpenDocumentTree : ActivityResultContract<Uri, Uri> {
      public open fun createIntent(context: Context, input: Uri?): Intent {
         var var3: Intent = new Intent("android.intent.action.OPEN_DOCUMENT_TREE");
         if (VERSION.SDK_INT >= 26 && var2 != null) {
            var3.putExtra("android.provider.extra.INITIAL_URI", var2 as Parcelable);
         }

         return var3;
      }

      public fun getSynchronousResult(context: Context, input: Uri?): SynchronousResult<Uri?>? {
         return null;
      }

      public fun parseResult(resultCode: Int, intent: Intent?): Uri? {
         var var4: Boolean;
         if (var1 == -1) {
            var4 = true;
         } else {
            var4 = false;
         }

         if (!var4) {
            var2 = null;
         }

         var var5: Uri;
         if (var2 == null) {
            var5 = null;
         } else {
            var5 = var2.getData();
         }

         return var5;
      }
   }

   open class OpenMultipleDocuments : ActivityResultContract<java.lang.String[], java.util.List<Uri>> {
      public open fun createIntent(context: Context, input: Array<String>): Intent {
         var var3: Intent = new Intent("android.intent.action.OPEN_DOCUMENT")
            .putExtra("android.intent.extra.MIME_TYPES", var2)
            .putExtra("android.intent.extra.ALLOW_MULTIPLE", true)
            .setType("*/*");
         return var3;
      }

      public fun getSynchronousResult(context: Context, input: Array<String>): SynchronousResult<List<Uri>>? {
         return null;
      }

      public fun parseResult(resultCode: Int, intent: Intent?): List<Uri> {
         var var3: Boolean;
         if (var1 == -1) {
            var3 = true;
         } else {
            var3 = false;
         }

         if (!var3) {
            var2 = null;
         }

         var var4: java.util.List;
         if (var2 == null) {
            var4 = CollectionsKt.emptyList();
         } else {
            var4 = ActivityResultContracts.GetMultipleContents.Companion.getClipDataUris$activity_release(var2);
         }

         return var4;
      }
   }

   class PickContact : ActivityResultContract<Void, Uri> {
      public open fun createIntent(context: Context, input: Void?): Intent {
         var var3: Intent = new Intent("android.intent.action.PICK").setType("vnd.android.cursor.dir/contact");
         return var3;
      }

      public open fun parseResult(resultCode: Int, intent: Intent?): Uri? {
         var var4: Boolean;
         if (var1 == -1) {
            var4 = true;
         } else {
            var4 = false;
         }

         if (!var4) {
            var2 = null;
         }

         var var5: Uri;
         if (var2 == null) {
            var5 = null;
         } else {
            var5 = var2.getData();
         }

         return var5;
      }
   }

   class RequestMultiplePermissions : ActivityResultContract<java.lang.String[], java.util.Map<java.lang.String, java.lang.Boolean>> {
      @JvmStatic
      public java.lang.String ACTION_REQUEST_PERMISSIONS = "androidx.activity.result.contract.action.REQUEST_PERMISSIONS";
      @JvmStatic
      public ActivityResultContracts.RequestMultiplePermissions.Companion Companion = new ActivityResultContracts.RequestMultiplePermissions.Companion(null);
      @JvmStatic
      public java.lang.String EXTRA_PERMISSIONS = "androidx.activity.result.contract.extra.PERMISSIONS";
      @JvmStatic
      public java.lang.String EXTRA_PERMISSION_GRANT_RESULTS = "androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS";


      public open fun createIntent(context: Context, input: Array<String>): Intent {
         return Companion.createIntent$activity_release(var2);
      }

      public open fun getSynchronousResult(context: Context, input: Array<String>): SynchronousResult<Map<String, Boolean>>? {
         var var10: Boolean;
         if (var2.length == 0) {
            var10 = 1;
         } else {
            var10 = 0;
         }

         if (var10) {
            return new ActivityResultContract.SynchronousResult<>(MapsKt.emptyMap());
         } else {
            var var6: Int = var2.length;
            var10 = 0;

            while (true) {
               if (var10 >= var6) {
                  var12 = true;
                  break;
               }

               var var4: Boolean;
               if (ContextCompat.checkSelfPermission(var1, var2[var10]) == 0) {
                  var4 = true;
               } else {
                  var4 = false;
               }

               if (!var4) {
                  var12 = false;
                  break;
               }

               var10++;
            }

            var var9: ActivityResultContract.SynchronousResult;
            if (var12) {
               var var7: java.util.Map = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(var2.length), 16));
               var var14: Int = var2.length;

               for (int var13 = 0; var13 < var14; var13++) {
                  var var8: Pair = TuplesKt.to(var2[var13], true);
                  var7.put(var8.getFirst(), var8.getSecond());
               }

               var9 = new ActivityResultContract.SynchronousResult<>(var7);
            } else {
               var9 = null;
            }

            return var9;
         }
      }

      public open fun parseResult(resultCode: Int, intent: Intent?): Map<String, Boolean> {
         if (var1 != -1) {
            return MapsKt.emptyMap();
         } else if (var2 == null) {
            return MapsKt.emptyMap();
         } else {
            var var5: Array<java.lang.String> = var2.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
            var var8: IntArray = var2.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
            if (var8 != null && var5 != null) {
               var var6: java.util.Collection = new ArrayList(var8.length);
               var var3: Int = var8.length;

               for (int var7 = 0; var7 < var3; var7++) {
                  var var4: Boolean;
                  if (var8[var7] == 0) {
                     var4 = true;
                  } else {
                     var4 = false;
                  }

                  var6.add(var4);
               }

               return MapsKt.toMap(CollectionsKt.zip(ArraysKt.filterNotNull(var5), var6 as java.util.List));
            } else {
               return MapsKt.emptyMap();
            }
         }
      }

      companion object Companion private constructor() {
         public const val ACTION_REQUEST_PERMISSIONS: String
         public const val EXTRA_PERMISSIONS: String
         public const val EXTRA_PERMISSION_GRANT_RESULTS: String


         internal fun createIntent(input: Array<String>): Intent {
            var var2: Intent = new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS")
               .putExtra("androidx.activity.result.contract.extra.PERMISSIONS", var1);
            return var2;
         }
      }
   }

   class RequestPermission : ActivityResultContract<java.lang.String, java.lang.Boolean> {
      public open fun createIntent(context: Context, input: String): Intent {
         return ActivityResultContracts.RequestMultiplePermissions.Companion.createIntent$activity_release(new java.lang.String[]{var2});
      }

      public open fun getSynchronousResult(context: Context, input: String): SynchronousResult<Boolean>? {
         var var3: Boolean;
         if (ContextCompat.checkSelfPermission(var1, var2) == 0) {
            var3 = true;
         } else {
            var3 = false;
         }

         var var4: ActivityResultContract.SynchronousResult;
         if (var3) {
            var4 = new ActivityResultContract.SynchronousResult<>(true);
         } else {
            var4 = null as ActivityResultContract.SynchronousResult;
         }

         return var4;
      }

      public open fun parseResult(resultCode: Int, intent: Intent?): Boolean {
         var var5: Boolean = false;
         if (var2 != null && var1 == -1) {
            var var8: IntArray = var2.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
            if (var8 != null) {
               var var4: Int = var8.length;

               label32: {
                  for (int var6 = 0; var6 < var4; var6++) {
                     var var3: Boolean;
                     if (var8[var6] == 0) {
                        var3 = true;
                     } else {
                        var3 = false;
                     }

                     if (var3) {
                        var7 = true;
                        break label32;
                     }
                  }

                  var7 = false;
               }

               if (var7) {
                  var5 = true;
               }
            }

            return var5;
         } else {
            return false;
         }
      }
   }

   class StartActivityForResult : ActivityResultContract<Intent, ActivityResult> {
      @JvmStatic
      public ActivityResultContracts.StartActivityForResult.Companion Companion = new ActivityResultContracts.StartActivityForResult.Companion(null);
      @JvmStatic
      public java.lang.String EXTRA_ACTIVITY_OPTIONS_BUNDLE = "androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE";


      public open fun createIntent(context: Context, input: Intent): Intent {
         return var2;
      }

      public open fun parseResult(resultCode: Int, intent: Intent?): ActivityResult {
         return new ActivityResult(var1, var2);
      }

      companion object Companion private constructor() {
         public const val EXTRA_ACTIVITY_OPTIONS_BUNDLE: String

      }
   }

   class StartIntentSenderForResult : ActivityResultContract<IntentSenderRequest, ActivityResult> {
      @JvmStatic
      public java.lang.String ACTION_INTENT_SENDER_REQUEST = "androidx.activity.result.contract.action.INTENT_SENDER_REQUEST";
      @JvmStatic
      public ActivityResultContracts.StartIntentSenderForResult.Companion Companion = new ActivityResultContracts.StartIntentSenderForResult.Companion(null);
      @JvmStatic
      public java.lang.String EXTRA_INTENT_SENDER_REQUEST = "androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST";
      @JvmStatic
      public java.lang.String EXTRA_SEND_INTENT_EXCEPTION = "androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION";


      public open fun createIntent(context: Context, input: IntentSenderRequest): Intent {
         var var3: Intent = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST")
            .putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", var2);
         return var3;
      }

      public open fun parseResult(resultCode: Int, intent: Intent?): ActivityResult {
         return new ActivityResult(var1, var2);
      }

      companion object Companion private constructor() {
         public const val ACTION_INTENT_SENDER_REQUEST: String
         public const val EXTRA_INTENT_SENDER_REQUEST: String
         public const val EXTRA_SEND_INTENT_EXCEPTION: String

      }
   }

   open class TakePicture : ActivityResultContract<Uri, java.lang.Boolean> {
      public open fun createIntent(context: Context, input: Uri): Intent {
         var var3: Intent = new Intent("android.media.action.IMAGE_CAPTURE").putExtra("output", var2 as Parcelable);
         return var3;
      }

      public fun getSynchronousResult(context: Context, input: Uri): SynchronousResult<Boolean>? {
         return null;
      }

      public fun parseResult(resultCode: Int, intent: Intent?): Boolean {
         var var3: Boolean;
         if (var1 == -1) {
            var3 = true;
         } else {
            var3 = false;
         }

         return var3;
      }
   }

   open class TakePicturePreview : ActivityResultContract<Void, Bitmap> {
      public open fun createIntent(context: Context, input: Void?): Intent {
         return new Intent("android.media.action.IMAGE_CAPTURE");
      }

      public fun getSynchronousResult(context: Context, input: Void?): SynchronousResult<Bitmap?>? {
         return null;
      }

      public fun parseResult(resultCode: Int, intent: Intent?): Bitmap? {
         var var4: Boolean;
         if (var1 == -1) {
            var4 = true;
         } else {
            var4 = false;
         }

         if (!var4) {
            var2 = null;
         }

         var var5: Bitmap;
         if (var2 == null) {
            var5 = null;
         } else {
            var5 = var2.getParcelableExtra("data") as Bitmap;
         }

         return var5;
      }
   }

   @Deprecated(message = "The thumbnail bitmap is rarely returned and is not a good signal to determine\n      whether the video was actually successfully captured. Use {@link CaptureVideo} instead.")
   open class TakeVideo : ActivityResultContract<Uri, Bitmap> {
      public open fun createIntent(context: Context, input: Uri): Intent {
         var var3: Intent = new Intent("android.media.action.VIDEO_CAPTURE").putExtra("output", var2 as Parcelable);
         return var3;
      }

      public fun getSynchronousResult(context: Context, input: Uri): SynchronousResult<Bitmap?>? {
         return null;
      }

      public fun parseResult(resultCode: Int, intent: Intent?): Bitmap? {
         var var4: Boolean;
         if (var1 == -1) {
            var4 = true;
         } else {
            var4 = false;
         }

         if (!var4) {
            var2 = null;
         }

         var var5: Bitmap;
         if (var2 == null) {
            var5 = null;
         } else {
            var5 = var2.getParcelableExtra("data") as Bitmap;
         }

         return var5;
      }
   }
}
