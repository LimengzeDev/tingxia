package androidx.appcompat.widget;

import android.app.SearchableInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.PackageManager.NameNotFoundException;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.Resources.NotFoundException;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Drawable.ConstantState;
import android.net.Uri;
import android.net.Uri.Builder;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.TextAppearanceSpan;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.View.OnClickListener;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.R;
import androidx.core.content.ContextCompat;
import androidx.cursoradapter.widget.ResourceCursorAdapter;
import java.io.FileNotFoundException;
import java.util.List;
import java.util.WeakHashMap;

class SuggestionsAdapter extends ResourceCursorAdapter implements OnClickListener {
   private static final boolean DBG = false;
   static final int INVALID_INDEX = -1;
   private static final String LOG_TAG = "SuggestionsAdapter";
   private static final int QUERY_LIMIT = 50;
   static final int REFINE_ALL = 2;
   static final int REFINE_BY_ENTRY = 1;
   static final int REFINE_NONE = 0;
   private boolean mClosed = false;
   private final int mCommitIconResId;
   private int mFlagsCol;
   private int mIconName1Col;
   private int mIconName2Col;
   private final WeakHashMap<String, ConstantState> mOutsideDrawablesCache;
   private final Context mProviderContext;
   private int mQueryRefinement = 1;
   private final SearchView mSearchView;
   private final SearchableInfo mSearchable;
   private int mText1Col = -1;
   private int mText2Col = -1;
   private int mText2UrlCol = -1;
   private ColorStateList mUrlColor;

   public SuggestionsAdapter(Context var1, SearchView var2, SearchableInfo var3, WeakHashMap<String, ConstantState> var4) {
      super(var1, var2.getSuggestionRowLayout(), null, true);
      this.mIconName1Col = -1;
      this.mIconName2Col = -1;
      this.mFlagsCol = -1;
      this.mSearchView = var2;
      this.mSearchable = var3;
      this.mCommitIconResId = var2.getSuggestionCommitIconResId();
      this.mProviderContext = var1;
      this.mOutsideDrawablesCache = var4;
   }

   private Drawable checkIconCache(String var1) {
      ConstantState var2 = this.mOutsideDrawablesCache.get(var1);
      return var2 == null ? null : var2.newDrawable();
   }

   private CharSequence formatUrl(CharSequence var1) {
      if (this.mUrlColor == null) {
         TypedValue var2 = new TypedValue();
         this.mProviderContext.getTheme().resolveAttribute(R.attr.textColorSearchUrl, var2, true);
         this.mUrlColor = this.mProviderContext.getResources().getColorStateList(var2.resourceId);
      }

      SpannableString var3 = new SpannableString(var1);
      var3.setSpan(new TextAppearanceSpan(null, 0, 0, this.mUrlColor, null), 0, var1.length(), 33);
      return var3;
   }

   private Drawable getActivityIcon(ComponentName var1) {
      PackageManager var4 = this.mProviderContext.getPackageManager();

      ActivityInfo var3;
      try {
         var3 = var4.getActivityInfo(var1, 128);
      } catch (NameNotFoundException var5) {
         Log.w("SuggestionsAdapter", var5.toString());
         return null;
      }

      int var2 = var3.getIconResource();
      if (var2 == 0) {
         return null;
      } else {
         Drawable var6 = var4.getDrawable(var1.getPackageName(), var2, var3.applicationInfo);
         if (var6 == null) {
            StringBuilder var7 = new StringBuilder();
            var7.append("Invalid icon resource ");
            var7.append(var2);
            var7.append(" for ");
            var7.append(var1.flattenToShortString());
            Log.w("SuggestionsAdapter", var7.toString());
            return null;
         } else {
            return var6;
         }
      }
   }

   private Drawable getActivityIconWithCache(ComponentName var1) {
      String var5 = var1.flattenToShortString();
      boolean var2 = this.mOutsideDrawablesCache.containsKey(var5);
      Object var4 = null;
      Drawable var3 = null;
      if (var2) {
         ConstantState var7 = this.mOutsideDrawablesCache.get(var5);
         Drawable var8;
         if (var7 == null) {
            var8 = var3;
         } else {
            var8 = var7.newDrawable(this.mProviderContext.getResources());
         }

         return var8;
      } else {
         var3 = this.getActivityIcon(var1);
         ConstantState var6;
         if (var3 == null) {
            var6 = (ConstantState)var4;
         } else {
            var6 = var3.getConstantState();
         }

         this.mOutsideDrawablesCache.put(var5, var6);
         return var3;
      }
   }

   public static String getColumnString(Cursor var0, String var1) {
      return getStringOrNull(var0, var0.getColumnIndex(var1));
   }

   private Drawable getDefaultIcon1() {
      Drawable var1 = this.getActivityIconWithCache(this.mSearchable.getSearchActivity());
      return var1 != null ? var1 : this.mProviderContext.getPackageManager().getDefaultActivityIcon();
   }

   private Drawable getDrawable(Uri param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: ldc_w "android.resource"
      // 003: aload 1
      // 004: invokevirtual android/net/Uri.getScheme ()Ljava/lang/String;
      // 007: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 00a: istore 2
      // 00b: iload 2
      // 00c: ifeq 041
      // 00f: aload 0
      // 010: aload 1
      // 011: invokevirtual androidx/appcompat/widget/SuggestionsAdapter.getDrawableFromResourceUri (Landroid/net/Uri;)Landroid/graphics/drawable/Drawable;
      // 014: astore 3
      // 015: aload 3
      // 016: areturn
      // 017: astore 3
      // 018: new java/io/FileNotFoundException
      // 01b: astore 3
      // 01c: new java/lang/StringBuilder
      // 01f: astore 4
      // 021: aload 4
      // 023: invokespecial java/lang/StringBuilder.<init> ()V
      // 026: aload 4
      // 028: ldc_w "Resource does not exist: "
      // 02b: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 02e: pop
      // 02f: aload 4
      // 031: aload 1
      // 032: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 035: pop
      // 036: aload 3
      // 037: aload 4
      // 039: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 03c: invokespecial java/io/FileNotFoundException.<init> (Ljava/lang/String;)V
      // 03f: aload 3
      // 040: athrow
      // 041: aload 0
      // 042: getfield androidx/appcompat/widget/SuggestionsAdapter.mProviderContext Landroid/content/Context;
      // 045: invokevirtual android/content/Context.getContentResolver ()Landroid/content/ContentResolver;
      // 048: aload 1
      // 049: invokevirtual android/content/ContentResolver.openInputStream (Landroid/net/Uri;)Ljava/io/InputStream;
      // 04c: astore 4
      // 04e: aload 4
      // 050: ifnull 0c1
      // 053: aload 4
      // 055: aconst_null
      // 056: invokestatic android/graphics/drawable/Drawable.createFromStream (Ljava/io/InputStream;Ljava/lang/String;)Landroid/graphics/drawable/Drawable;
      // 059: astore 3
      // 05a: aload 4
      // 05c: invokevirtual java/io/InputStream.close ()V
      // 05f: goto 08b
      // 062: astore 5
      // 064: new java/lang/StringBuilder
      // 067: astore 4
      // 069: aload 4
      // 06b: invokespecial java/lang/StringBuilder.<init> ()V
      // 06e: aload 4
      // 070: ldc_w "Error closing icon stream for "
      // 073: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 076: pop
      // 077: aload 4
      // 079: aload 1
      // 07a: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 07d: pop
      // 07e: ldc "SuggestionsAdapter"
      // 080: aload 4
      // 082: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 085: aload 5
      // 087: invokestatic android/util/Log.e (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
      // 08a: pop
      // 08b: aload 3
      // 08c: areturn
      // 08d: astore 3
      // 08e: aload 4
      // 090: invokevirtual java/io/InputStream.close ()V
      // 093: goto 0bf
      // 096: astore 4
      // 098: new java/lang/StringBuilder
      // 09b: astore 5
      // 09d: aload 5
      // 09f: invokespecial java/lang/StringBuilder.<init> ()V
      // 0a2: aload 5
      // 0a4: ldc_w "Error closing icon stream for "
      // 0a7: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0aa: pop
      // 0ab: aload 5
      // 0ad: aload 1
      // 0ae: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 0b1: pop
      // 0b2: ldc "SuggestionsAdapter"
      // 0b4: aload 5
      // 0b6: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 0b9: aload 4
      // 0bb: invokestatic android/util/Log.e (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
      // 0be: pop
      // 0bf: aload 3
      // 0c0: athrow
      // 0c1: new java/io/FileNotFoundException
      // 0c4: astore 4
      // 0c6: new java/lang/StringBuilder
      // 0c9: astore 3
      // 0ca: aload 3
      // 0cb: invokespecial java/lang/StringBuilder.<init> ()V
      // 0ce: aload 3
      // 0cf: ldc_w "Failed to open "
      // 0d2: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0d5: pop
      // 0d6: aload 3
      // 0d7: aload 1
      // 0d8: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 0db: pop
      // 0dc: aload 4
      // 0de: aload 3
      // 0df: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 0e2: invokespecial java/io/FileNotFoundException.<init> (Ljava/lang/String;)V
      // 0e5: aload 4
      // 0e7: athrow
      // 0e8: astore 3
      // 0e9: new java/lang/StringBuilder
      // 0ec: dup
      // 0ed: invokespecial java/lang/StringBuilder.<init> ()V
      // 0f0: astore 4
      // 0f2: aload 4
      // 0f4: ldc_w "Icon not found: "
      // 0f7: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0fa: pop
      // 0fb: aload 4
      // 0fd: aload 1
      // 0fe: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 101: pop
      // 102: aload 4
      // 104: ldc_w ", "
      // 107: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 10a: pop
      // 10b: aload 4
      // 10d: aload 3
      // 10e: invokevirtual java/io/FileNotFoundException.getMessage ()Ljava/lang/String;
      // 111: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 114: pop
      // 115: ldc "SuggestionsAdapter"
      // 117: aload 4
      // 119: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 11c: invokestatic android/util/Log.w (Ljava/lang/String;Ljava/lang/String;)I
      // 11f: pop
      // 120: aconst_null
      // 121: areturn
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private Drawable getDrawableFromResourceValue(String var1) {
      Drawable var4 = null;
      Drawable var3 = var4;
      if (var1 != null) {
         var3 = var4;
         if (!var1.isEmpty()) {
            if ("0".equals(var1)) {
               var3 = var4;
            } else {
               label51: {
                  label48: {
                     int var2;
                     try {
                        var2 = Integer.parseInt(var1);
                        StringBuilder var9 = new StringBuilder();
                        var9.append("android.resource://");
                        var9.append(this.mProviderContext.getPackageName());
                        var9.append("/");
                        var9.append(var2);
                        var10 = var9.toString();
                        var4 = this.checkIconCache(var10);
                     } catch (NumberFormatException var7) {
                        boolean var15 = false;
                        break label48;
                     } catch (NotFoundException var8) {
                        boolean var10001 = false;
                        break label51;
                     }

                     if (var4 != null) {
                        return var4;
                     }

                     try {
                        var4 = ContextCompat.getDrawable(this.mProviderContext, var2);
                        this.storeInIconCache(var10, var4);
                        return var4;
                     } catch (NumberFormatException var5) {
                        boolean var17 = false;
                     } catch (NotFoundException var6) {
                        boolean var16 = false;
                        break label51;
                     }
                  }

                  var3 = this.checkIconCache(var1);
                  if (var3 != null) {
                     return var3;
                  }

                  var3 = this.getDrawable(Uri.parse(var1));
                  this.storeInIconCache(var1, var3);
                  return var3;
               }

               StringBuilder var11 = new StringBuilder();
               var11.append("Icon resource not found: ");
               var11.append(var1);
               Log.w("SuggestionsAdapter", var11.toString());
               return null;
            }
         }
      }

      return var3;
   }

   private Drawable getIcon1(Cursor var1) {
      int var2 = this.mIconName1Col;
      if (var2 == -1) {
         return null;
      } else {
         Drawable var3 = this.getDrawableFromResourceValue(var1.getString(var2));
         return var3 != null ? var3 : this.getDefaultIcon1();
      }
   }

   private Drawable getIcon2(Cursor var1) {
      int var2 = this.mIconName2Col;
      return var2 == -1 ? null : this.getDrawableFromResourceValue(var1.getString(var2));
   }

   private static String getStringOrNull(Cursor var0, int var1) {
      if (var1 == -1) {
         return null;
      } else {
         try {
            return var0.getString(var1);
         } catch (Exception var2) {
            Log.e("SuggestionsAdapter", "unexpected error retrieving valid column from cursor, did the remote process die?", var2);
            return null;
         }
      }
   }

   private void setViewDrawable(ImageView var1, Drawable var2, int var3) {
      var1.setImageDrawable(var2);
      if (var2 == null) {
         var1.setVisibility(var3);
      } else {
         var1.setVisibility(0);
         var2.setVisible(false, false);
         var2.setVisible(true, false);
      }
   }

   private void setViewText(TextView var1, CharSequence var2) {
      var1.setText(var2);
      if (TextUtils.isEmpty(var2)) {
         var1.setVisibility(8);
      } else {
         var1.setVisibility(0);
      }
   }

   private void storeInIconCache(String var1, Drawable var2) {
      if (var2 != null) {
         this.mOutsideDrawablesCache.put(var1, var2.getConstantState());
      }
   }

   private void updateSpinnerState(Cursor var1) {
      Bundle var2;
      if (var1 != null) {
         var2 = var1.getExtras();
      } else {
         var2 = null;
      }

      if (var2 != null) {
         var2.getBoolean("in_progress");
      }
   }

   @Override
   public void bindView(View var1, Context var2, Cursor var3) {
      SuggestionsAdapter.ChildViewCache var9 = (SuggestionsAdapter.ChildViewCache)var1.getTag();
      int var4 = this.mFlagsCol;
      if (var4 != -1) {
         var4 = var3.getInt(var4);
      } else {
         var4 = 0;
      }

      if (var9.mText1 != null) {
         String var6 = getStringOrNull(var3, this.mText1Col);
         this.setViewText(var9.mText1, var6);
      }

      if (var9.mText2 != null) {
         String var7 = getStringOrNull(var3, this.mText2UrlCol);
         Object var8;
         if (var7 != null) {
            var8 = this.formatUrl(var7);
         } else {
            var8 = getStringOrNull(var3, this.mText2Col);
         }

         if (TextUtils.isEmpty((CharSequence)var8)) {
            if (var9.mText1 != null) {
               var9.mText1.setSingleLine(false);
               var9.mText1.setMaxLines(2);
            }
         } else if (var9.mText1 != null) {
            var9.mText1.setSingleLine(true);
            var9.mText1.setMaxLines(1);
         }

         this.setViewText(var9.mText2, (CharSequence)var8);
      }

      if (var9.mIcon1 != null) {
         this.setViewDrawable(var9.mIcon1, this.getIcon1(var3), 4);
      }

      if (var9.mIcon2 != null) {
         this.setViewDrawable(var9.mIcon2, this.getIcon2(var3), 8);
      }

      int var5 = this.mQueryRefinement;
      if (var5 == 2 || var5 == 1 && (var4 & 1) != 0) {
         var9.mIconRefine.setVisibility(0);
         var9.mIconRefine.setTag(var9.mText1.getText());
         var9.mIconRefine.setOnClickListener(this);
      } else {
         var9.mIconRefine.setVisibility(8);
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   @Override
   public void changeCursor(Cursor var1) {
      if (this.mClosed) {
         Log.w("SuggestionsAdapter", "Tried to change cursor after adapter was closed.");
         if (var1 != null) {
            var1.close();
         }
      } else {
         Exception var10000;
         label34: {
            try {
               super.changeCursor(var1);
            } catch (Exception var3) {
               var10000 = var3;
               boolean var10001 = false;
               break label34;
            }

            if (var1 == null) {
               return;
            }

            try {
               this.mText1Col = var1.getColumnIndex("suggest_text_1");
               this.mText2Col = var1.getColumnIndex("suggest_text_2");
               this.mText2UrlCol = var1.getColumnIndex("suggest_text_2_url");
               this.mIconName1Col = var1.getColumnIndex("suggest_icon_1");
               this.mIconName2Col = var1.getColumnIndex("suggest_icon_2");
               this.mFlagsCol = var1.getColumnIndex("suggest_flags");
               return;
            } catch (Exception var2) {
               var10000 = var2;
               boolean var5 = false;
            }
         }

         Exception var4 = var10000;
         Log.e("SuggestionsAdapter", "error changing cursor and caching columns", var4);
      }
   }

   public void close() {
      this.changeCursor(null);
      this.mClosed = true;
   }

   @Override
   public CharSequence convertToString(Cursor var1) {
      if (var1 == null) {
         return null;
      } else {
         String var2 = getColumnString(var1, "suggest_intent_query");
         if (var2 != null) {
            return var2;
         } else {
            if (this.mSearchable.shouldRewriteQueryFromData()) {
               var2 = getColumnString(var1, "suggest_intent_data");
               if (var2 != null) {
                  return var2;
               }
            }

            if (this.mSearchable.shouldRewriteQueryFromText()) {
               String var3 = getColumnString(var1, "suggest_text_1");
               if (var3 != null) {
                  return var3;
               }
            }

            return null;
         }
      }
   }

   Drawable getDrawableFromResourceUri(Uri var1) throws FileNotFoundException {
      String var3 = var1.getAuthority();
      if (!TextUtils.isEmpty(var3)) {
         Resources var4;
         try {
            var4 = this.mProviderContext.getPackageManager().getResourcesForApplication(var3);
         } catch (NameNotFoundException var7) {
            StringBuilder var10 = new StringBuilder();
            var10.append("No package found for authority: ");
            var10.append(var1);
            throw new FileNotFoundException(var10.toString());
         }

         List var5 = var1.getPathSegments();
         if (var5 != null) {
            int var2 = var5.size();
            if (var2 == 1) {
               try {
                  var2 = Integer.parseInt((String)var5.get(0));
               } catch (NumberFormatException var6) {
                  StringBuilder var12 = new StringBuilder();
                  var12.append("Single path segment is not a resource ID: ");
                  var12.append(var1);
                  throw new FileNotFoundException(var12.toString());
               }
            } else {
               if (var2 != 2) {
                  StringBuilder var14 = new StringBuilder();
                  var14.append("More than two path segments: ");
                  var14.append(var1);
                  throw new FileNotFoundException(var14.toString());
               }

               var2 = var4.getIdentifier((String)var5.get(1), (String)var5.get(0), var3);
            }

            if (var2 != 0) {
               return var4.getDrawable(var2);
            } else {
               StringBuilder var13 = new StringBuilder();
               var13.append("No resource found for: ");
               var13.append(var1);
               throw new FileNotFoundException(var13.toString());
            }
         } else {
            StringBuilder var11 = new StringBuilder();
            var11.append("No path: ");
            var11.append(var1);
            throw new FileNotFoundException(var11.toString());
         }
      } else {
         StringBuilder var9 = new StringBuilder();
         var9.append("No authority: ");
         var9.append(var1);
         throw new FileNotFoundException(var9.toString());
      }
   }

   @Override
   public View getDropDownView(int var1, View var2, ViewGroup var3) {
      try {
         return super.getDropDownView(var1, var2, var3);
      } catch (RuntimeException var4) {
         Log.w("SuggestionsAdapter", "Search suggestions cursor threw exception.", var4);
         View var5 = this.newDropDownView(this.mProviderContext, this.getCursor(), var3);
         if (var5 != null) {
            ((SuggestionsAdapter.ChildViewCache)var5.getTag()).mText1.setText(var4.toString());
         }

         return var5;
      }
   }

   public int getQueryRefinement() {
      return this.mQueryRefinement;
   }

   Cursor getSearchManagerSuggestions(SearchableInfo var1, String var2, int var3) {
      Object var4 = null;
      if (var1 == null) {
         return null;
      } else {
         String var5 = var1.getSuggestAuthority();
         if (var5 == null) {
            return null;
         } else {
            Builder var9 = new Builder().scheme("content").authority(var5).query("").fragment("");
            String var6 = var1.getSuggestPath();
            if (var6 != null) {
               var9.appendEncodedPath(var6);
            }

            var9.appendPath("search_suggest_query");
            var6 = var1.getSuggestSelection();
            String[] var7;
            if (var6 != null) {
               var7 = new String[]{var2};
            } else {
               var9.appendPath(var2);
               var7 = (String[])var4;
            }

            if (var3 > 0) {
               var9.appendQueryParameter("limit", String.valueOf(var3));
            }

            Uri var8 = var9.build();
            return this.mProviderContext.getContentResolver().query(var8, null, var6, var7, null);
         }
      }
   }

   @Override
   public View getView(int var1, View var2, ViewGroup var3) {
      try {
         return super.getView(var1, var2, var3);
      } catch (RuntimeException var4) {
         Log.w("SuggestionsAdapter", "Search suggestions cursor threw exception.", var4);
         View var5 = this.newView(this.mProviderContext, this.getCursor(), var3);
         if (var5 != null) {
            ((SuggestionsAdapter.ChildViewCache)var5.getTag()).mText1.setText(var4.toString());
         }

         return var5;
      }
   }

   @Override
   public boolean hasStableIds() {
      return false;
   }

   @Override
   public View newView(Context var1, Cursor var2, ViewGroup var3) {
      View var4 = super.newView(var1, var2, var3);
      var4.setTag(new SuggestionsAdapter.ChildViewCache(var4));
      ((ImageView)var4.findViewById(R.id.edit_query)).setImageResource(this.mCommitIconResId);
      return var4;
   }

   public void notifyDataSetChanged() {
      super.notifyDataSetChanged();
      this.updateSpinnerState(this.getCursor());
   }

   public void notifyDataSetInvalidated() {
      super.notifyDataSetInvalidated();
      this.updateSpinnerState(this.getCursor());
   }

   public void onClick(View var1) {
      Object var2 = var1.getTag();
      if (var2 instanceof CharSequence) {
         this.mSearchView.onQueryRefine((CharSequence)var2);
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   @Override
   public Cursor runQueryOnBackgroundThread(CharSequence var1) {
      String var4;
      if (var1 == null) {
         var4 = "";
      } else {
         var4 = var1.toString();
      }

      if (this.mSearchView.getVisibility() == 0 && this.mSearchView.getWindowVisibility() == 0) {
         RuntimeException var10000;
         label37: {
            try {
               var5 = this.getSearchManagerSuggestions(this.mSearchable, var4, 50);
            } catch (RuntimeException var3) {
               var10000 = var3;
               boolean var10001 = false;
               break label37;
            }

            if (var5 == null) {
               return null;
            }

            try {
               var5.getCount();
               return var5;
            } catch (RuntimeException var2) {
               var10000 = var2;
               boolean var7 = false;
            }
         }

         RuntimeException var6 = var10000;
         Log.w("SuggestionsAdapter", "Search suggestions query threw an exception.", var6);
      }

      return null;
   }

   public void setQueryRefinement(int var1) {
      this.mQueryRefinement = var1;
   }

   private static final class ChildViewCache {
      public final ImageView mIcon1;
      public final ImageView mIcon2;
      public final ImageView mIconRefine;
      public final TextView mText1;
      public final TextView mText2;

      public ChildViewCache(View var1) {
         this.mText1 = (TextView)var1.findViewById(16908308);
         this.mText2 = (TextView)var1.findViewById(16908309);
         this.mIcon1 = (ImageView)var1.findViewById(16908295);
         this.mIcon2 = (ImageView)var1.findViewById(16908296);
         this.mIconRefine = (ImageView)var1.findViewById(R.id.edit_query);
      }
   }
}
