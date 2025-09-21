package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.content.res.Resources.Theme;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuff.Mode;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Drawable.ConstantState;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat;
import androidx.appcompat.resources.Compatibility;
import androidx.appcompat.resources.R;
import androidx.collection.LongSparseArray;
import androidx.collection.LruCache;
import androidx.collection.SimpleArrayMap;
import androidx.collection.SparseArrayCompat;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat;
import androidx.vectordrawable.graphics.drawable.VectorDrawableCompat;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

public final class ResourceManagerInternal {
   private static final ResourceManagerInternal.ColorFilterLruCache COLOR_FILTER_CACHE = new ResourceManagerInternal.ColorFilterLruCache(6);
   private static final boolean DEBUG = false;
   private static final Mode DEFAULT_MODE = Mode.SRC_IN;
   private static ResourceManagerInternal INSTANCE;
   private static final String PLATFORM_VD_CLAZZ = "android.graphics.drawable.VectorDrawable";
   private static final String SKIP_DRAWABLE_TAG = "appcompat_skip_skip";
   private static final String TAG = "ResourceManagerInternal";
   private SimpleArrayMap<String, ResourceManagerInternal.InflateDelegate> mDelegates;
   private final WeakHashMap<Context, LongSparseArray<WeakReference<ConstantState>>> mDrawableCaches = new WeakHashMap<>(0);
   private boolean mHasCheckedVectorDrawableSetup;
   private ResourceManagerInternal.ResourceManagerHooks mHooks;
   private SparseArrayCompat<String> mKnownDrawableIdTags;
   private WeakHashMap<Context, SparseArrayCompat<ColorStateList>> mTintLists;
   private TypedValue mTypedValue;

   private void addDelegate(String var1, ResourceManagerInternal.InflateDelegate var2) {
      if (this.mDelegates == null) {
         this.mDelegates = new SimpleArrayMap<>();
      }

      this.mDelegates.put(var1, var2);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private boolean addDrawableToCache(Context var1, long var2, Drawable var4) {
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label134: {
         ConstantState var6;
         try {
            var6 = var4.getConstantState();
         } catch (Throwable var26) {
            var10000 = var26;
            boolean var10001 = false;
            break label134;
         }

         if (var6 == null) {
            // $VF: monitorexit
            return false;
         }

         LongSparseArray var5;
         try {
            var5 = this.mDrawableCaches.get(var1);
         } catch (Throwable var25) {
            var10000 = var25;
            boolean var30 = false;
            break label134;
         }

         LongSparseArray var29 = var5;
         if (var5 == null) {
            try {
               var29 = new LongSparseArray();
               this.mDrawableCaches.put(var1, var29);
            } catch (Throwable var24) {
               var10000 = var24;
               boolean var31 = false;
               break label134;
            }
         }

         try {
            WeakReference var28 = new WeakReference<>(var6);
            var29.put(var2, var28);
         } catch (Throwable var23) {
            var10000 = var23;
            boolean var32 = false;
            break label134;
         }

         // $VF: monitorexit
         return true;
      }

      Throwable var27 = var10000;
      // $VF: monitorexit
      throw var27;
   }

   private void addTintListToCache(Context var1, int var2, ColorStateList var3) {
      if (this.mTintLists == null) {
         this.mTintLists = new WeakHashMap<>();
      }

      SparseArrayCompat var5 = this.mTintLists.get(var1);
      SparseArrayCompat var4 = var5;
      if (var5 == null) {
         var4 = new SparseArrayCompat();
         this.mTintLists.put(var1, var4);
      }

      var4.append(var2, var3);
   }

   private void checkVectorDrawableSetup(Context var1) {
      if (!this.mHasCheckedVectorDrawableSetup) {
         this.mHasCheckedVectorDrawableSetup = true;
         Drawable var2 = this.getDrawable(var1, R.drawable.abc_vector_test);
         if (var2 == null || !isVectorDrawable(var2)) {
            this.mHasCheckedVectorDrawableSetup = false;
            throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
         }
      }
   }

   private static long createCacheKey(TypedValue var0) {
      return (long)var0.assetCookie << 32 | (long)var0.data;
   }

   private Drawable createDrawableIfNeeded(Context var1, int var2) {
      if (this.mTypedValue == null) {
         this.mTypedValue = new TypedValue();
      }

      TypedValue var6 = this.mTypedValue;
      var1.getResources().getValue(var2, var6, true);
      long var3 = createCacheKey(var6);
      Drawable var5 = this.getCachedDrawable(var1, var3);
      if (var5 != null) {
         return var5;
      } else {
         ResourceManagerInternal.ResourceManagerHooks var7 = this.mHooks;
         if (var7 == null) {
            var5 = null;
         } else {
            var5 = var7.createDrawableFor(this, var1, var2);
         }

         if (var5 != null) {
            var5.setChangingConfigurations(var6.changingConfigurations);
            this.addDrawableToCache(var1, var3, var5);
         }

         return var5;
      }
   }

   private static PorterDuffColorFilter createTintFilter(ColorStateList var0, Mode var1, int[] var2) {
      return var0 != null && var1 != null ? getPorterDuffColorFilter(var0.getColorForState(var2, 0), var1) : null;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static ResourceManagerInternal get() {
      Class<ResourceManagerInternal> var0 = ResourceManagerInternal.class;
      synchronized (var0){} // $VF: monitorenter 

      ResourceManagerInternal var4;
      try {
         if (INSTANCE == null) {
            var4 = new ResourceManagerInternal();
            INSTANCE = var4;
            installDefaultInflateDelegates(var4);
         }

         var4 = INSTANCE;
      } finally {
         // $VF: monitorexit
      }

      return var4;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private Drawable getCachedDrawable(Context var1, long var2) {
      synchronized (this){} // $VF: monitorenter 

      label205: {
         Throwable var10000;
         label210: {
            LongSparseArray var4;
            try {
               var4 = this.mDrawableCaches.get(var1);
            } catch (Throwable var35) {
               var10000 = var35;
               boolean var10001 = false;
               break label210;
            }

            if (var4 == null) {
               // $VF: monitorexit
               return null;
            }

            WeakReference var5;
            try {
               var5 = (WeakReference)var4.get(var2);
            } catch (Throwable var34) {
               var10000 = var34;
               boolean var39 = false;
               break label210;
            }

            if (var5 == null) {
               break label205;
            }

            try {
               var38 = (ConstantState)var5.get();
            } catch (Throwable var33) {
               var10000 = var33;
               boolean var40 = false;
               break label210;
            }

            label193:
            if (var38 != null) {
               try {
                  var36 = var38.newDrawable(var1.getResources());
               } catch (Throwable var31) {
                  var10000 = var31;
                  boolean var41 = false;
                  break label193;
               }

               // $VF: monitorexit
               return var36;
            } else {
               label192:
               try {
                  var4.remove(var2);
                  break label205;
               } catch (Throwable var32) {
                  var10000 = var32;
                  boolean var42 = false;
                  break label192;
               }
            }
         }

         Throwable var37 = var10000;
         // $VF: monitorexit
         throw var37;
      }

      // $VF: monitorexit
      return null;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static PorterDuffColorFilter getPorterDuffColorFilter(int var0, Mode var1) {
      Class<ResourceManagerInternal> var4 = ResourceManagerInternal.class;
      synchronized (var4){} // $VF: monitorenter 

      PorterDuffColorFilter var2;
      label55: {
         Throwable var10000;
         label59: {
            PorterDuffColorFilter var3;
            ResourceManagerInternal.ColorFilterLruCache var5;
            try {
               var5 = COLOR_FILTER_CACHE;
               var3 = var5.get(var0, var1);
            } catch (Throwable var11) {
               var10000 = var11;
               boolean var10001 = false;
               break label59;
            }

            var2 = var3;
            if (var3 != null) {
               break label55;
            }

            label50:
            try {
               var2 = new PorterDuffColorFilter(var0, var1);
               var5.put(var0, var1, var2);
               break label55;
            } catch (Throwable var10) {
               var10000 = var10;
               boolean var13 = false;
               break label50;
            }
         }

         Throwable var12 = var10000;
         // $VF: monitorexit
         throw var12;
      }

      // $VF: monitorexit
      return var2;
   }

   private ColorStateList getTintListFromCache(Context var1, int var2) {
      WeakHashMap var5 = this.mTintLists;
      Object var4 = null;
      ColorStateList var3 = (ColorStateList)var4;
      if (var5 != null) {
         SparseArrayCompat var6 = (SparseArrayCompat)var5.get(var1);
         var3 = (ColorStateList)var4;
         if (var6 != null) {
            var3 = (ColorStateList)var6.get(var2);
         }
      }

      return var3;
   }

   private static void installDefaultInflateDelegates(ResourceManagerInternal var0) {
      if (VERSION.SDK_INT < 24) {
         var0.addDelegate("vector", new ResourceManagerInternal.VdcInflateDelegate());
         var0.addDelegate("animated-vector", new ResourceManagerInternal.AvdcInflateDelegate());
         var0.addDelegate("animated-selector", new ResourceManagerInternal.AsldcInflateDelegate());
         var0.addDelegate("drawable", new ResourceManagerInternal.DrawableDelegate());
      }
   }

   private static boolean isVectorDrawable(Drawable var0) {
      boolean var1;
      if (!(var0 instanceof VectorDrawableCompat) && !"android.graphics.drawable.VectorDrawable".equals(var0.getClass().getName())) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private Drawable loadDrawableFromDelegates(Context var1, int var2) {
      SimpleArrayMap var6 = this.mDelegates;
      if (var6 != null && !var6.isEmpty()) {
         SparseArrayCompat var27 = this.mKnownDrawableIdTags;
         if (var27 != null) {
            String var28 = (String)var27.get(var2);
            if ("appcompat_skip_skip".equals(var28) || var28 != null && this.mDelegates.get(var28) == null) {
               return null;
            }
         } else {
            this.mKnownDrawableIdTags = new SparseArrayCompat<>();
         }

         if (this.mTypedValue == null) {
            this.mTypedValue = new TypedValue();
         }

         TypedValue var9 = this.mTypedValue;
         Resources var29 = var1.getResources();
         var29.getValue(var2, var9, true);
         long var4 = createCacheKey(var9);
         Drawable var8 = this.getCachedDrawable(var1, var4);
         if (var8 != null) {
            return var8;
         } else {
            Drawable var7 = var8;
            if (var9.string != null) {
               var7 = var8;
               label141:
               if (var9.string.toString().endsWith(".xml")) {
                  var7 = var8;

                  Exception var10000;
                  label161: {
                     XmlResourceParser var11;
                     try {
                        var11 = var29.getXml(var2);
                     } catch (Exception var24) {
                        var10000 = var24;
                        boolean var10001 = false;
                        break label161;
                     }

                     var7 = var8;

                     AttributeSet var10;
                     try {
                        var10 = Xml.asAttributeSet(var11);
                     } catch (Exception var23) {
                        var10000 = var23;
                        boolean var32 = false;
                        break label161;
                     }

                     while (true) {
                        var7 = var8;

                        int var3;
                        try {
                           var3 = var11.next();
                        } catch (Exception var22) {
                           var10000 = var22;
                           boolean var33 = false;
                           break;
                        }

                        if (var3 == 2 || var3 == 1) {
                           if (var3 == 2) {
                              var7 = var8;

                              try {
                                 var30 = var11.getName();
                              } catch (Exception var21) {
                                 var10000 = var21;
                                 boolean var34 = false;
                                 break;
                              }

                              var7 = var8;

                              try {
                                 this.mKnownDrawableIdTags.append(var2, var30);
                              } catch (Exception var20) {
                                 var10000 = var20;
                                 boolean var35 = false;
                                 break;
                              }

                              var7 = var8;

                              ResourceManagerInternal.InflateDelegate var12;
                              try {
                                 var12 = this.mDelegates.get(var30);
                              } catch (Exception var19) {
                                 var10000 = var19;
                                 boolean var36 = false;
                                 break;
                              }

                              Drawable var31 = var8;
                              if (var12 != null) {
                                 var7 = var8;

                                 try {
                                    var31 = var12.createFromXmlInner(var1, var11, var10, var1.getTheme());
                                 } catch (Exception var18) {
                                    var10000 = var18;
                                    boolean var37 = false;
                                    break;
                                 }
                              }

                              var7 = var31;
                              if (var31 == null) {
                                 break label141;
                              }

                              var7 = var31;

                              try {
                                 var31.setChangingConfigurations(var9.changingConfigurations);
                              } catch (Exception var17) {
                                 var10000 = var17;
                                 boolean var38 = false;
                                 break;
                              }

                              var7 = var31;

                              try {
                                 this.addDrawableToCache(var1, var4, var31);
                              } catch (Exception var16) {
                                 var10000 = var16;
                                 boolean var39 = false;
                                 break;
                              }

                              var7 = var31;
                              break label141;
                           } else {
                              var7 = var8;

                              try {
                                 var25 = new XmlPullParserException;
                              } catch (Exception var15) {
                                 var10000 = var15;
                                 boolean var40 = false;
                                 break;
                              }

                              var7 = var8;

                              try {
                                 var25./* $VF: Unable to resugar constructor */<init>("No start tag found");
                              } catch (Exception var14) {
                                 var10000 = var14;
                                 boolean var41 = false;
                                 break;
                              }

                              var7 = var8;

                              try {
                                 throw var25;
                              } catch (Exception var13) {
                                 var10000 = var13;
                                 boolean var42 = false;
                                 break;
                              }
                           }
                        }
                     }
                  }

                  Exception var26 = var10000;
                  Log.e("ResourceManagerInternal", "Exception while inflating drawable", var26);
               }
            }

            if (var7 == null) {
               this.mKnownDrawableIdTags.append(var2, "appcompat_skip_skip");
            }

            return var7;
         }
      } else {
         return null;
      }
   }

   private Drawable tintDrawable(Context var1, int var2, boolean var3, Drawable var4) {
      ColorStateList var5 = this.getTintList(var1, var2);
      Drawable var9;
      if (var5 != null) {
         Drawable var6 = var4;
         if (DrawableUtils.canSafelyMutateDrawable(var4)) {
            var6 = var4.mutate();
         }

         Drawable var7 = DrawableCompat.wrap(var6);
         DrawableCompat.setTintList(var7, var5);
         Mode var8 = this.getTintMode(var2);
         var9 = var7;
         if (var8 != null) {
            DrawableCompat.setTintMode(var7, var8);
            var9 = var7;
         }
      } else {
         ResourceManagerInternal.ResourceManagerHooks var10 = this.mHooks;
         if (var10 != null && var10.tintDrawable(var1, var2, var4)) {
            var9 = var4;
         } else {
            var9 = var4;
            if (!this.tintDrawableUsingColorFilter(var1, var2, var4)) {
               var9 = var4;
               if (var3) {
                  var9 = null;
               }
            }
         }
      }

      return var9;
   }

   static void tintDrawable(Drawable var0, TintInfo var1, int[] var2) {
      if (DrawableUtils.canSafelyMutateDrawable(var0) && var0.mutate() != var0) {
         Log.d("ResourceManagerInternal", "Mutated drawable is not the same instance as the input.");
      } else {
         if (!var1.mHasTintList && !var1.mHasTintMode) {
            var0.clearColorFilter();
         } else {
            ColorStateList var3;
            if (var1.mHasTintList) {
               var3 = var1.mTintList;
            } else {
               var3 = null;
            }

            Mode var4;
            if (var1.mHasTintMode) {
               var4 = var1.mTintMode;
            } else {
               var4 = DEFAULT_MODE;
            }

            var0.setColorFilter(createTintFilter(var3, var4, var2));
         }

         if (VERSION.SDK_INT <= 23) {
            var0.invalidateSelf();
         }
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public Drawable getDrawable(Context var1, int var2) {
      synchronized (this){} // $VF: monitorenter 

      try {
         var5 = this.getDrawable(var1, var2, false);
      } finally {
         // $VF: monitorexit
      }

      return var5;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   Drawable getDrawable(Context var1, int var2, boolean var3) {
      synchronized (this){} // $VF: monitorenter 

      Drawable var37;
      label187: {
         Throwable var10000;
         label191: {
            Drawable var5;
            try {
               this.checkVectorDrawableSetup(var1);
               var5 = this.loadDrawableFromDelegates(var1, var2);
            } catch (Throwable var35) {
               var10000 = var35;
               boolean var10001 = false;
               break label191;
            }

            var37 = var5;
            if (var5 == null) {
               try {
                  var37 = this.createDrawableIfNeeded(var1, var2);
               } catch (Throwable var34) {
                  var10000 = var34;
                  boolean var39 = false;
                  break label191;
               }
            }

            var5 = var37;
            if (var37 == null) {
               try {
                  var5 = ContextCompat.getDrawable(var1, var2);
               } catch (Throwable var33) {
                  var10000 = var33;
                  boolean var40 = false;
                  break label191;
               }
            }

            var37 = var5;
            if (var5 != null) {
               try {
                  var37 = this.tintDrawable(var1, var2, var3, var5);
               } catch (Throwable var32) {
                  var10000 = var32;
                  boolean var41 = false;
                  break label191;
               }
            }

            if (var37 == null) {
               break label187;
            }

            label170:
            try {
               DrawableUtils.fixDrawable(var37);
               break label187;
            } catch (Throwable var31) {
               var10000 = var31;
               boolean var42 = false;
               break label170;
            }
         }

         Throwable var36 = var10000;
         // $VF: monitorexit
         throw var36;
      }

      // $VF: monitorexit
      return var37;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   ColorStateList getTintList(Context var1, int var2) {
      synchronized (this){} // $VF: monitorenter 

      ColorStateList var4;
      label152: {
         ColorStateList var27;
         label151: {
            Throwable var10000;
            label156: {
               try {
                  var27 = this.getTintListFromCache(var1, var2);
               } catch (Throwable var24) {
                  var10000 = var24;
                  boolean var10001 = false;
                  break label156;
               }

               var4 = var27;
               if (var27 != null) {
                  break label152;
               }

               try {
                  var26 = this.mHooks;
               } catch (Throwable var23) {
                  var10000 = var23;
                  boolean var28 = false;
                  break label156;
               }

               if (var26 == null) {
                  var27 = null;
               } else {
                  try {
                     var27 = var26.getTintListForDrawableRes(var1, var2);
                  } catch (Throwable var22) {
                     var10000 = var22;
                     boolean var29 = false;
                     break label156;
                  }
               }

               var4 = var27;
               if (var27 == null) {
                  break label152;
               }

               label138:
               try {
                  this.addTintListToCache(var1, var2, var27);
                  break label151;
               } catch (Throwable var21) {
                  var10000 = var21;
                  boolean var30 = false;
                  break label138;
               }
            }

            Throwable var25 = var10000;
            // $VF: monitorexit
            throw var25;
         }

         var4 = var27;
      }

      // $VF: monitorexit
      return var4;
   }

   Mode getTintMode(int var1) {
      ResourceManagerInternal.ResourceManagerHooks var2 = this.mHooks;
      Mode var3;
      if (var2 == null) {
         var3 = null;
      } else {
         var3 = var2.getTintModeForDrawableRes(var1);
      }

      return var3;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void onConfigurationChanged(Context var1) {
      synchronized (this){} // $VF: monitorenter 

      label55: {
         Throwable var10000;
         label59: {
            try {
               var8 = this.mDrawableCaches.get(var1);
            } catch (Throwable var7) {
               var10000 = var7;
               boolean var10001 = false;
               break label59;
            }

            if (var8 == null) {
               break label55;
            }

            label50:
            try {
               var8.clear();
               break label55;
            } catch (Throwable var6) {
               var10000 = var6;
               boolean var10 = false;
               break label50;
            }
         }

         Throwable var9 = var10000;
         // $VF: monitorexit
         throw var9;
      }

      // $VF: monitorexit
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   Drawable onDrawableLoadedFromResources(Context var1, VectorEnabledTintResources var2, int var3) {
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label96: {
         Drawable var5;
         try {
            var5 = this.loadDrawableFromDelegates(var1, var3);
         } catch (Throwable var17) {
            var10000 = var17;
            boolean var10001 = false;
            break label96;
         }

         Drawable var4 = var5;
         if (var5 == null) {
            try {
               var4 = var2.getDrawableCanonical(var3);
            } catch (Throwable var16) {
               var10000 = var16;
               boolean var20 = false;
               break label96;
            }
         }

         if (var4 == null) {
            // $VF: monitorexit
            return null;
         }

         try {
            var19 = this.tintDrawable(var1, var3, false, var4);
         } catch (Throwable var15) {
            var10000 = var15;
            boolean var21 = false;
            break label96;
         }

         // $VF: monitorexit
         return var19;
      }

      Throwable var18 = var10000;
      // $VF: monitorexit
      throw var18;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void setHooks(ResourceManagerInternal.ResourceManagerHooks var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.mHooks = var1;
      } finally {
         // $VF: monitorexit
      }
   }

   boolean tintDrawableUsingColorFilter(Context var1, int var2, Drawable var3) {
      ResourceManagerInternal.ResourceManagerHooks var5 = this.mHooks;
      boolean var4;
      if (var5 != null && var5.tintDrawableUsingColorFilter(var1, var2, var3)) {
         var4 = true;
      } else {
         var4 = false;
      }

      return var4;
   }

   static class AsldcInflateDelegate implements ResourceManagerInternal.InflateDelegate {
      @Override
      public Drawable createFromXmlInner(Context var1, XmlPullParser var2, AttributeSet var3, Theme var4) {
         try {
            return AnimatedStateListDrawableCompat.createFromXmlInner(var1, var1.getResources(), var2, var3, var4);
         } catch (Exception var5) {
            Log.e("AsldcInflateDelegate", "Exception while inflating <animated-selector>", var5);
            return null;
         }
      }
   }

   private static class AvdcInflateDelegate implements ResourceManagerInternal.InflateDelegate {
      AvdcInflateDelegate() {
      }

      @Override
      public Drawable createFromXmlInner(Context var1, XmlPullParser var2, AttributeSet var3, Theme var4) {
         try {
            return AnimatedVectorDrawableCompat.createFromXmlInner(var1, var1.getResources(), var2, var3, var4);
         } catch (Exception var5) {
            Log.e("AvdcInflateDelegate", "Exception while inflating <animated-vector>", var5);
            return null;
         }
      }
   }

   private static class ColorFilterLruCache extends LruCache<Integer, PorterDuffColorFilter> {
      public ColorFilterLruCache(int var1) {
         super(var1);
      }

      private static int generateCacheKey(int var0, Mode var1) {
         return (var0 + 31) * 31 + var1.hashCode();
      }

      PorterDuffColorFilter get(int var1, Mode var2) {
         return this.get(Integer.valueOf(generateCacheKey(var1, var2)));
      }

      PorterDuffColorFilter put(int var1, Mode var2, PorterDuffColorFilter var3) {
         return this.put(Integer.valueOf(generateCacheKey(var1, var2)), var3);
      }
   }

   static class DrawableDelegate implements ResourceManagerInternal.InflateDelegate {
      @Override
      public Drawable createFromXmlInner(Context var1, XmlPullParser var2, AttributeSet var3, Theme var4) {
         String var5 = var3.getClassAttribute();
         if (var5 != null) {
            try {
               Drawable var7 = ResourceManagerInternal.DrawableDelegate.class
                  .getClassLoader()
                  .loadClass(var5)
                  .asSubclass(Drawable.class)
                  .getDeclaredConstructor()
                  .newInstance();
               if (VERSION.SDK_INT >= 21) {
                  Compatibility.Api21Impl.inflate(var7, var1.getResources(), var2, var3, var4);
               } else {
                  var7.inflate(var1.getResources(), var2, var3);
               }

               return var7;
            } catch (Exception var6) {
               Log.e("DrawableDelegate", "Exception while inflating <drawable>", var6);
            }
         }

         return null;
      }
   }

   private interface InflateDelegate {
      Drawable createFromXmlInner(Context var1, XmlPullParser var2, AttributeSet var3, Theme var4);
   }

   public interface ResourceManagerHooks {
      Drawable createDrawableFor(ResourceManagerInternal var1, Context var2, int var3);

      ColorStateList getTintListForDrawableRes(Context var1, int var2);

      Mode getTintModeForDrawableRes(int var1);

      boolean tintDrawable(Context var1, int var2, Drawable var3);

      boolean tintDrawableUsingColorFilter(Context var1, int var2, Drawable var3);
   }

   private static class VdcInflateDelegate implements ResourceManagerInternal.InflateDelegate {
      VdcInflateDelegate() {
      }

      @Override
      public Drawable createFromXmlInner(Context var1, XmlPullParser var2, AttributeSet var3, Theme var4) {
         try {
            return VectorDrawableCompat.createFromXmlInner(var1.getResources(), var2, var3, var4);
         } catch (Exception var5) {
            Log.e("VdcInflateDelegate", "Exception while inflating <vector>", var5);
            return null;
         }
      }
   }
}
