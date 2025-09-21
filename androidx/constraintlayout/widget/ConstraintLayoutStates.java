package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.SparseArray;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

public class ConstraintLayoutStates {
   private static final boolean DEBUG = false;
   public static final String TAG = "ConstraintLayoutStates";
   private final ConstraintLayout mConstraintLayout;
   private SparseArray<ConstraintSet> mConstraintSetMap;
   private ConstraintsChangedListener mConstraintsChangedListener;
   int mCurrentConstraintNumber;
   int mCurrentStateId = -1;
   ConstraintSet mDefaultConstraintSet;
   private SparseArray<ConstraintLayoutStates.State> mStateList;

   ConstraintLayoutStates(Context var1, ConstraintLayout var2, int var3) {
      this.mCurrentConstraintNumber = -1;
      this.mStateList = new SparseArray();
      this.mConstraintSetMap = new SparseArray();
      this.mConstraintsChangedListener = null;
      this.mConstraintLayout = var2;
      this.load(var1, var3);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private void load(Context var1, int var2) {
      XmlResourceParser var6 = var1.getResources().getXml(var2);
      ConstraintLayoutStates.State var4 = null;

      XmlPullParserException var39;
      label175: {
         label164: {
            try {
               var2 = var6.getEventType();
            } catch (XmlPullParserException var32) {
               var39 = var32;
               boolean var40 = false;
               break label175;
            } catch (IOException var33) {
               var10000 = var33;
               boolean var10001 = false;
               break label164;
            }

            while (true) {
               byte var3 = 1;
               if (var2 == 1) {
                  return;
               }

               ConstraintLayoutStates.State var5;
               if (var2 != 0) {
                  if (var2 != 2) {
                     var5 = var4;
                  } else {
                     label155: {
                        label154: {
                           label153: {
                              label152: {
                                 label151: {
                                    label150: {
                                       label149: {
                                          label148: {
                                             label147: {
                                                label146: {
                                                   label145: {
                                                      try {
                                                         var38 = var6.getName();
                                                         switch (var38.hashCode()) {
                                                            case -1349929691:
                                                               break;
                                                            case 80204913:
                                                               break label145;
                                                            case 1382829617:
                                                               break label146;
                                                            case 1657696882:
                                                               break label147;
                                                            case 1901439077:
                                                               break label148;
                                                            default:
                                                               break label149;
                                                         }
                                                      } catch (XmlPullParserException var30) {
                                                         var39 = var30;
                                                         boolean var42 = false;
                                                         break label175;
                                                      } catch (IOException var31) {
                                                         var10000 = var31;
                                                         boolean var41 = false;
                                                         break;
                                                      }

                                                      try {
                                                         if (var38.equals("ConstraintSet")) {
                                                            break label150;
                                                         }
                                                         break label149;
                                                      } catch (XmlPullParserException var28) {
                                                         var39 = var28;
                                                         boolean var52 = false;
                                                         break label175;
                                                      } catch (IOException var29) {
                                                         var10000 = var29;
                                                         boolean var51 = false;
                                                         break;
                                                      }
                                                   }

                                                   try {
                                                      if (var38.equals("State")) {
                                                         break label151;
                                                      }
                                                      break label149;
                                                   } catch (XmlPullParserException var26) {
                                                      var39 = var26;
                                                      boolean var50 = false;
                                                      break label175;
                                                   } catch (IOException var27) {
                                                      var10000 = var27;
                                                      boolean var49 = false;
                                                      break;
                                                   }
                                                }

                                                try {
                                                   if (var38.equals("StateSet")) {
                                                      break label152;
                                                   }
                                                   break label149;
                                                } catch (XmlPullParserException var24) {
                                                   var39 = var24;
                                                   boolean var48 = false;
                                                   break label175;
                                                } catch (IOException var25) {
                                                   var10000 = var25;
                                                   boolean var47 = false;
                                                   break;
                                                }
                                             }

                                             try {
                                                if (var38.equals("layoutDescription")) {
                                                   break label153;
                                                }
                                                break label149;
                                             } catch (XmlPullParserException var22) {
                                                var39 = var22;
                                                boolean var46 = false;
                                                break label175;
                                             } catch (IOException var23) {
                                                var10000 = var23;
                                                boolean var45 = false;
                                                break;
                                             }
                                          }

                                          try {
                                             if (var38.equals("Variant")) {
                                                break label154;
                                             }
                                          } catch (XmlPullParserException var20) {
                                             var39 = var20;
                                             boolean var44 = false;
                                             break label175;
                                          } catch (IOException var21) {
                                             var10000 = var21;
                                             boolean var43 = false;
                                             break;
                                          }
                                       }

                                       var37 = -1;
                                       break label155;
                                    }

                                    var37 = 4;
                                    break label155;
                                 }

                                 var37 = 2;
                                 break label155;
                              }

                              var37 = var3;
                              break label155;
                           }

                           var37 = 0;
                           break label155;
                        }

                        var37 = 3;
                     }

                     if (var37 != 2) {
                        if (var37 != 3) {
                           if (var37 != 4) {
                              var5 = var4;
                           } else {
                              try {
                                 this.parseConstraintSet(var1, var6);
                              } catch (XmlPullParserException var18) {
                                 var39 = var18;
                                 boolean var54 = false;
                                 break label175;
                              } catch (IOException var19) {
                                 var10000 = var19;
                                 boolean var53 = false;
                                 break;
                              }

                              var5 = var4;
                           }
                        } else {
                           ConstraintLayoutStates.Variant var7;
                           try {
                              var7 = new ConstraintLayoutStates.Variant(var1, var6);
                           } catch (XmlPullParserException var16) {
                              var39 = var16;
                              boolean var56 = false;
                              break label175;
                           } catch (IOException var17) {
                              var10000 = var17;
                              boolean var55 = false;
                              break;
                           }

                           var5 = var4;
                           if (var4 != null) {
                              try {
                                 var4.add(var7);
                              } catch (XmlPullParserException var14) {
                                 var39 = var14;
                                 boolean var58 = false;
                                 break label175;
                              } catch (IOException var15) {
                                 var10000 = var15;
                                 boolean var57 = false;
                                 break;
                              }

                              var5 = var4;
                           }
                        }
                     } else {
                        try {
                           var5 = new ConstraintLayoutStates.State(var1, var6);
                           this.mStateList.put(var5.mId, var5);
                        } catch (XmlPullParserException var12) {
                           var39 = var12;
                           boolean var60 = false;
                           break label175;
                        } catch (IOException var13) {
                           var10000 = var13;
                           boolean var59 = false;
                           break;
                        }
                     }
                  }
               } else {
                  try {
                     var6.getName();
                  } catch (XmlPullParserException var10) {
                     var39 = var10;
                     boolean var62 = false;
                     break label175;
                  } catch (IOException var11) {
                     var10000 = var11;
                     boolean var61 = false;
                     break;
                  }

                  var5 = var4;
               }

               try {
                  var2 = var6.next();
               } catch (XmlPullParserException var8) {
                  var39 = var8;
                  boolean var64 = false;
                  break label175;
               } catch (IOException var9) {
                  var10000 = var9;
                  boolean var63 = false;
                  break;
               }

               var4 = var5;
            }
         }

         IOException var34 = var10000;
         var34.printStackTrace();
         return;
      }

      XmlPullParserException var35 = var39;
      var35.printStackTrace();
   }

   private void parseConstraintSet(Context var1, XmlPullParser var2) {
      ConstraintSet var5 = new ConstraintSet();
      int var4 = var2.getAttributeCount();

      for (int var3 = 0; var3 < var4; var3++) {
         String var7 = var2.getAttributeName(var3);
         String var6 = var2.getAttributeValue(var3);
         if (var7 != null && var6 != null && "id".equals(var7)) {
            if (var6.contains("/")) {
               var7 = var6.substring(var6.indexOf(47) + 1);
               var3 = var1.getResources().getIdentifier(var7, "id", var1.getPackageName());
            } else {
               var3 = -1;
            }

            var4 = var3;
            if (var3 == -1) {
               if (var6.length() > 1) {
                  var4 = Integer.parseInt(var6.substring(1));
               } else {
                  Log.e("ConstraintLayoutStates", "error in parsing id");
                  var4 = var3;
               }
            }

            var5.load(var1, var2);
            this.mConstraintSetMap.put(var4, var5);
            break;
         }
      }
   }

   public boolean needsToChange(int var1, float var2, float var3) {
      int var4 = this.mCurrentStateId;
      if (var4 != var1) {
         return true;
      } else {
         Object var5;
         if (var1 == -1) {
            var5 = this.mStateList.valueAt(0);
         } else {
            var5 = this.mStateList.get(var4);
         }

         var5 = (ConstraintLayoutStates.State)var5;
         return this.mCurrentConstraintNumber != -1 && ((ConstraintLayoutStates.State)var5).mVariants.get(this.mCurrentConstraintNumber).match(var2, var3)
            ? false
            : this.mCurrentConstraintNumber != ((ConstraintLayoutStates.State)var5).findMatch(var2, var3);
      }
   }

   public void setOnConstraintsChanged(ConstraintsChangedListener var1) {
      this.mConstraintsChangedListener = var1;
   }

   public void updateConstraints(int var1, float var2, float var3) {
      int var4 = this.mCurrentStateId;
      if (var4 == var1) {
         ConstraintLayoutStates.State var6;
         if (var1 == -1) {
            var6 = (ConstraintLayoutStates.State)this.mStateList.valueAt(0);
         } else {
            var6 = (ConstraintLayoutStates.State)this.mStateList.get(var4);
         }

         if (this.mCurrentConstraintNumber != -1 && var6.mVariants.get(this.mCurrentConstraintNumber).match(var2, var3)) {
            return;
         }

         var4 = var6.findMatch(var2, var3);
         if (this.mCurrentConstraintNumber == var4) {
            return;
         }

         ConstraintSet var7;
         if (var4 == -1) {
            var7 = this.mDefaultConstraintSet;
         } else {
            var7 = var6.mVariants.get(var4).mConstraintSet;
         }

         if (var4 == -1) {
            var1 = var6.mConstraintID;
         } else {
            var1 = var6.mVariants.get(var4).mConstraintID;
         }

         if (var7 == null) {
            return;
         }

         this.mCurrentConstraintNumber = var4;
         ConstraintsChangedListener var11 = this.mConstraintsChangedListener;
         if (var11 != null) {
            var11.preLayoutChange(-1, var1);
         }

         var7.applyTo(this.mConstraintLayout);
         ConstraintsChangedListener var12 = this.mConstraintsChangedListener;
         if (var12 != null) {
            var12.postLayoutChange(-1, var1);
         }
      } else {
         this.mCurrentStateId = var1;
         ConstraintLayoutStates.State var16 = (ConstraintLayoutStates.State)this.mStateList.get(var1);
         int var5 = var16.findMatch(var2, var3);
         ConstraintSet var13;
         if (var5 == -1) {
            var13 = var16.mConstraintSet;
         } else {
            var13 = var16.mVariants.get(var5).mConstraintSet;
         }

         if (var5 == -1) {
            var4 = var16.mConstraintID;
         } else {
            var4 = var16.mVariants.get(var5).mConstraintID;
         }

         if (var13 == null) {
            StringBuilder var15 = new StringBuilder();
            var15.append("NO Constraint set found ! id=");
            var15.append(var1);
            var15.append(", dim =");
            var15.append(var2);
            var15.append(", ");
            var15.append(var3);
            Log.v("ConstraintLayoutStates", var15.toString());
            return;
         }

         this.mCurrentConstraintNumber = var5;
         ConstraintsChangedListener var17 = this.mConstraintsChangedListener;
         if (var17 != null) {
            var17.preLayoutChange(var1, var4);
         }

         var13.applyTo(this.mConstraintLayout);
         ConstraintsChangedListener var14 = this.mConstraintsChangedListener;
         if (var14 != null) {
            var14.postLayoutChange(var1, var4);
         }
      }
   }

   static class State {
      int mConstraintID;
      ConstraintSet mConstraintSet;
      int mId;
      ArrayList<ConstraintLayoutStates.Variant> mVariants = new ArrayList<>();

      public State(Context var1, XmlPullParser var2) {
         this.mConstraintID = -1;
         TypedArray var7 = var1.obtainStyledAttributes(Xml.asAttributeSet(var2), R.styleable.State);
         int var4 = var7.getIndexCount();

         for (int var3 = 0; var3 < var4; var3++) {
            int var5 = var7.getIndex(var3);
            if (var5 == R.styleable.State_android_id) {
               this.mId = var7.getResourceId(var5, this.mId);
            } else if (var5 == R.styleable.State_constraints) {
               this.mConstraintID = var7.getResourceId(var5, this.mConstraintID);
               String var6 = var1.getResources().getResourceTypeName(this.mConstraintID);
               var1.getResources().getResourceName(this.mConstraintID);
               if ("layout".equals(var6)) {
                  ConstraintSet var8 = new ConstraintSet();
                  this.mConstraintSet = var8;
                  var8.clone(var1, this.mConstraintID);
               }
            }
         }

         var7.recycle();
      }

      void add(ConstraintLayoutStates.Variant var1) {
         this.mVariants.add(var1);
      }

      public int findMatch(float var1, float var2) {
         for (int var3 = 0; var3 < this.mVariants.size(); var3++) {
            if (this.mVariants.get(var3).match(var1, var2)) {
               return var3;
            }
         }

         return -1;
      }
   }

   static class Variant {
      int mConstraintID;
      ConstraintSet mConstraintSet;
      int mId;
      float mMaxHeight;
      float mMaxWidth;
      float mMinHeight;
      float mMinWidth = Float.NaN;

      public Variant(Context var1, XmlPullParser var2) {
         this.mMinHeight = Float.NaN;
         this.mMaxWidth = Float.NaN;
         this.mMaxHeight = Float.NaN;
         this.mConstraintID = -1;
         TypedArray var7 = var1.obtainStyledAttributes(Xml.asAttributeSet(var2), R.styleable.Variant);
         int var4 = var7.getIndexCount();

         for (int var3 = 0; var3 < var4; var3++) {
            int var5 = var7.getIndex(var3);
            if (var5 == R.styleable.Variant_constraints) {
               this.mConstraintID = var7.getResourceId(var5, this.mConstraintID);
               String var6 = var1.getResources().getResourceTypeName(this.mConstraintID);
               var1.getResources().getResourceName(this.mConstraintID);
               if ("layout".equals(var6)) {
                  ConstraintSet var8 = new ConstraintSet();
                  this.mConstraintSet = var8;
                  var8.clone(var1, this.mConstraintID);
               }
            } else if (var5 == R.styleable.Variant_region_heightLessThan) {
               this.mMaxHeight = var7.getDimension(var5, this.mMaxHeight);
            } else if (var5 == R.styleable.Variant_region_heightMoreThan) {
               this.mMinHeight = var7.getDimension(var5, this.mMinHeight);
            } else if (var5 == R.styleable.Variant_region_widthLessThan) {
               this.mMaxWidth = var7.getDimension(var5, this.mMaxWidth);
            } else if (var5 == R.styleable.Variant_region_widthMoreThan) {
               this.mMinWidth = var7.getDimension(var5, this.mMinWidth);
            } else {
               Log.v("ConstraintLayoutStates", "Unknown tag");
            }
         }

         var7.recycle();
      }

      boolean match(float var1, float var2) {
         if (!Float.isNaN(this.mMinWidth) && var1 < this.mMinWidth) {
            return false;
         } else if (!Float.isNaN(this.mMinHeight) && var2 < this.mMinHeight) {
            return false;
         } else {
            return !Float.isNaN(this.mMaxWidth) && var1 > this.mMaxWidth ? false : Float.isNaN(this.mMaxHeight) || !(var2 > this.mMaxHeight);
         }
      }
   }
}
