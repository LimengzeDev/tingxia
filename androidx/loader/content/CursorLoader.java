package androidx.loader.content;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import androidx.core.os.CancellationSignal;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Arrays;

public class CursorLoader extends AsyncTaskLoader<Cursor> {
   CancellationSignal mCancellationSignal;
   Cursor mCursor;
   final Loader<Cursor>.ForceLoadContentObserver mObserver = new Loader.ForceLoadContentObserver(this);
   String[] mProjection;
   String mSelection;
   String[] mSelectionArgs;
   String mSortOrder;
   Uri mUri;

   public CursorLoader(Context var1) {
      super(var1);
   }

   public CursorLoader(Context var1, Uri var2, String[] var3, String var4, String[] var5, String var6) {
      super(var1);
      this.mUri = var2;
      this.mProjection = var3;
      this.mSelection = var4;
      this.mSelectionArgs = var5;
      this.mSortOrder = var6;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void cancelLoadInBackground() {
      super.cancelLoadInBackground();
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label128: {
         CancellationSignal var1;
         try {
            var1 = this.mCancellationSignal;
         } catch (Throwable var21) {
            var10000 = var21;
            boolean var10001 = false;
            break label128;
         }

         if (var1 != null) {
            try {
               var1.cancel();
            } catch (Throwable var20) {
               var10000 = var20;
               boolean var23 = false;
               break label128;
            }
         }

         label117:
         try {
            // $VF: monitorexit
            return;
         } catch (Throwable var19) {
            var10000 = var19;
            boolean var24 = false;
            break label117;
         }
      }

      while (true) {
         Throwable var22 = var10000;

         try {
            // $VF: monitorexit
            throw var22;
         } catch (Throwable var18) {
            var10000 = var18;
            boolean var25 = false;
            continue;
         }
      }
   }

   public void deliverResult(Cursor var1) {
      if (this.isReset()) {
         if (var1 != null) {
            var1.close();
         }
      } else {
         Cursor var2 = this.mCursor;
         this.mCursor = var1;
         if (this.isStarted()) {
            super.deliverResult(var1);
         }

         if (var2 != null && var2 != var1 && !var2.isClosed()) {
            var2.close();
         }
      }
   }

   @Deprecated
   @Override
   public void dump(String var1, FileDescriptor var2, PrintWriter var3, String[] var4) {
      super.dump(var1, var2, var3, var4);
      var3.print(var1);
      var3.print("mUri=");
      var3.println(this.mUri);
      var3.print(var1);
      var3.print("mProjection=");
      var3.println(Arrays.toString((Object[])this.mProjection));
      var3.print(var1);
      var3.print("mSelection=");
      var3.println(this.mSelection);
      var3.print(var1);
      var3.print("mSelectionArgs=");
      var3.println(Arrays.toString((Object[])this.mSelectionArgs));
      var3.print(var1);
      var3.print("mSortOrder=");
      var3.println(this.mSortOrder);
      var3.print(var1);
      var3.print("mCursor=");
      var3.println(this.mCursor);
      var3.print(var1);
      var3.print("mContentChanged=");
      var3.println(this.mContentChanged);
   }

   public String[] getProjection() {
      return this.mProjection;
   }

   public String getSelection() {
      return this.mSelection;
   }

   public String[] getSelectionArgs() {
      return this.mSelectionArgs;
   }

   public String getSortOrder() {
      return this.mSortOrder;
   }

   public Uri getUri() {
      return this.mUri;
   }

   public Cursor loadInBackground() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: monitorenter
      // 02: aload 0
      // 03: invokevirtual androidx/loader/content/CursorLoader.isLoadInBackgroundCanceled ()Z
      // 06: ifne 7d
      // 09: new androidx/core/os/CancellationSignal
      // 0c: astore 1
      // 0d: aload 1
      // 0e: invokespecial androidx/core/os/CancellationSignal.<init> ()V
      // 11: aload 0
      // 12: aload 1
      // 13: putfield androidx/loader/content/CursorLoader.mCancellationSignal Landroidx/core/os/CancellationSignal;
      // 16: aload 0
      // 17: monitorexit
      // 18: aload 0
      // 19: invokevirtual androidx/loader/content/CursorLoader.getContext ()Landroid/content/Context;
      // 1c: invokevirtual android/content/Context.getContentResolver ()Landroid/content/ContentResolver;
      // 1f: aload 0
      // 20: getfield androidx/loader/content/CursorLoader.mUri Landroid/net/Uri;
      // 23: aload 0
      // 24: getfield androidx/loader/content/CursorLoader.mProjection [Ljava/lang/String;
      // 27: aload 0
      // 28: getfield androidx/loader/content/CursorLoader.mSelection Ljava/lang/String;
      // 2b: aload 0
      // 2c: getfield androidx/loader/content/CursorLoader.mSelectionArgs [Ljava/lang/String;
      // 2f: aload 0
      // 30: getfield androidx/loader/content/CursorLoader.mSortOrder Ljava/lang/String;
      // 33: aload 0
      // 34: getfield androidx/loader/content/CursorLoader.mCancellationSignal Landroidx/core/os/CancellationSignal;
      // 37: invokestatic androidx/core/content/ContentResolverCompat.query (Landroid/content/ContentResolver;Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Landroidx/core/os/CancellationSignal;)Landroid/database/Cursor;
      // 3a: astore 1
      // 3b: aload 1
      // 3c: ifnull 5c
      // 3f: aload 1
      // 40: invokeinterface android/database/Cursor.getCount ()I 1
      // 45: pop
      // 46: aload 1
      // 47: aload 0
      // 48: getfield androidx/loader/content/CursorLoader.mObserver Landroidx/loader/content/Loader$ForceLoadContentObserver;
      // 4b: invokeinterface android/database/Cursor.registerContentObserver (Landroid/database/ContentObserver;)V 2
      // 50: goto 5c
      // 53: astore 2
      // 54: aload 1
      // 55: invokeinterface android/database/Cursor.close ()V 1
      // 5a: aload 2
      // 5b: athrow
      // 5c: aload 0
      // 5d: monitorenter
      // 5e: aload 0
      // 5f: aconst_null
      // 60: putfield androidx/loader/content/CursorLoader.mCancellationSignal Landroidx/core/os/CancellationSignal;
      // 63: aload 0
      // 64: monitorexit
      // 65: aload 1
      // 66: areturn
      // 67: astore 1
      // 68: aload 0
      // 69: monitorexit
      // 6a: aload 1
      // 6b: athrow
      // 6c: astore 1
      // 6d: aload 0
      // 6e: monitorenter
      // 6f: aload 0
      // 70: aconst_null
      // 71: putfield androidx/loader/content/CursorLoader.mCancellationSignal Landroidx/core/os/CancellationSignal;
      // 74: aload 0
      // 75: monitorexit
      // 76: aload 1
      // 77: athrow
      // 78: astore 1
      // 79: aload 0
      // 7a: monitorexit
      // 7b: aload 1
      // 7c: athrow
      // 7d: new androidx/core/os/OperationCanceledException
      // 80: astore 1
      // 81: aload 1
      // 82: invokespecial androidx/core/os/OperationCanceledException.<init> ()V
      // 85: aload 1
      // 86: athrow
      // 87: astore 1
      // 88: aload 0
      // 89: monitorexit
      // 8a: aload 1
      // 8b: athrow
   }

   public void onCanceled(Cursor var1) {
      if (var1 != null && !var1.isClosed()) {
         var1.close();
      }
   }

   @Override
   protected void onReset() {
      super.onReset();
      this.onStopLoading();
      Cursor var1 = this.mCursor;
      if (var1 != null && !var1.isClosed()) {
         this.mCursor.close();
      }

      this.mCursor = null;
   }

   @Override
   protected void onStartLoading() {
      Cursor var1 = this.mCursor;
      if (var1 != null) {
         this.deliverResult(var1);
      }

      if (this.takeContentChanged() || this.mCursor == null) {
         this.forceLoad();
      }
   }

   @Override
   protected void onStopLoading() {
      this.cancelLoad();
   }

   public void setProjection(String[] var1) {
      this.mProjection = var1;
   }

   public void setSelection(String var1) {
      this.mSelection = var1;
   }

   public void setSelectionArgs(String[] var1) {
      this.mSelectionArgs = var1;
   }

   public void setSortOrder(String var1) {
      this.mSortOrder = var1;
   }

   public void setUri(Uri var1) {
      this.mUri = var1;
   }
}
