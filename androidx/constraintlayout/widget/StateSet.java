package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.Log;
import android.util.SparseArray;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

public class StateSet {
   private static final boolean DEBUG = false;
   public static final String TAG = "ConstraintLayoutStates";
   private SparseArray<ConstraintSet> mConstraintSetMap;
   private ConstraintsChangedListener mConstraintsChangedListener;
   int mCurrentConstraintNumber;
   int mCurrentStateId;
   ConstraintSet mDefaultConstraintSet;
   int mDefaultState = -1;
   private SparseArray<StateSet.State> mStateList;

   public StateSet(Context var1, XmlPullParser var2) {
      this.mCurrentStateId = -1;
      this.mCurrentConstraintNumber = -1;
      this.mStateList = new SparseArray();
      this.mConstraintSetMap = new SparseArray();
      this.mConstraintsChangedListener = null;
      this.load(var1, var2);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private void load(Context var1, XmlPullParser var2) {
      TypedArray var6 = var1.obtainStyledAttributes(Xml.asAttributeSet(var2), R.styleable.StateSet);
      int var4 = var6.getIndexCount();

      for (int var3 = 0; var3 < var4; var3++) {
         int var5 = var6.getIndex(var3);
         if (var5 == R.styleable.StateSet_defaultState) {
            this.mDefaultState = var6.getResourceId(var5, this.mDefaultState);
         }
      }

      var6.recycle();
      StateSet.State var38 = null;

      XmlPullParserException var40;
      label178: {
         label160: {
            int var35;
            try {
               var35 = var2.getEventType();
            } catch (XmlPullParserException var31) {
               var40 = var31;
               boolean var41 = false;
               break label178;
            } catch (IOException var32) {
               var10000 = var32;
               boolean var10001 = false;
               break label160;
            }

            while (true) {
               byte var37 = 1;
               if (var35 == 1) {
                  return;
               }

               StateSet.State var7;
               if (var35 != 0) {
                  if (var35 != 2) {
                     if (var35 != 3) {
                        var7 = var38;
                     } else {
                        var7 = var38;

                        try {
                           if ("StateSet".equals(var2.getName())) {
                              return;
                           }
                        } catch (XmlPullParserException var11) {
                           var40 = var11;
                           boolean var43 = false;
                           break label178;
                        } catch (IOException var12) {
                           var10000 = var12;
                           boolean var42 = false;
                           break;
                        }
                     }
                  } else {
                     label151: {
                        label150: {
                           label149: {
                              label148: {
                                 label147: {
                                    label146: {
                                       label145: {
                                          label144: {
                                             label143: {
                                                try {
                                                   var39 = var2.getName();
                                                   switch (var39.hashCode()) {
                                                      case 80204913:
                                                         break;
                                                      case 1301459538:
                                                         break label143;
                                                      case 1382829617:
                                                         break label144;
                                                      case 1901439077:
                                                         break label145;
                                                      default:
                                                         break label146;
                                                   }
                                                } catch (XmlPullParserException var29) {
                                                   var40 = var29;
                                                   boolean var45 = false;
                                                   break label178;
                                                } catch (IOException var30) {
                                                   var10000 = var30;
                                                   boolean var44 = false;
                                                   break;
                                                }

                                                try {
                                                   if (var39.equals("State")) {
                                                      break label147;
                                                   }
                                                   break label146;
                                                } catch (XmlPullParserException var27) {
                                                   var40 = var27;
                                                   boolean var53 = false;
                                                   break label178;
                                                } catch (IOException var28) {
                                                   var10000 = var28;
                                                   boolean var52 = false;
                                                   break;
                                                }
                                             }

                                             try {
                                                if (var39.equals("LayoutDescription")) {
                                                   break label148;
                                                }
                                                break label146;
                                             } catch (XmlPullParserException var25) {
                                                var40 = var25;
                                                boolean var51 = false;
                                                break label178;
                                             } catch (IOException var26) {
                                                var10000 = var26;
                                                boolean var50 = false;
                                                break;
                                             }
                                          }

                                          try {
                                             if (var39.equals("StateSet")) {
                                                break label149;
                                             }
                                             break label146;
                                          } catch (XmlPullParserException var23) {
                                             var40 = var23;
                                             boolean var49 = false;
                                             break label178;
                                          } catch (IOException var24) {
                                             var10000 = var24;
                                             boolean var48 = false;
                                             break;
                                          }
                                       }

                                       try {
                                          if (var39.equals("Variant")) {
                                             break label150;
                                          }
                                       } catch (XmlPullParserException var21) {
                                          var40 = var21;
                                          boolean var47 = false;
                                          break label178;
                                       } catch (IOException var22) {
                                          var10000 = var22;
                                          boolean var46 = false;
                                          break;
                                       }
                                    }

                                    var36 = -1;
                                    break label151;
                                 }

                                 var36 = 2;
                                 break label151;
                              }

                              var36 = 0;
                              break label151;
                           }

                           var36 = var37;
                           break label151;
                        }

                        var36 = 3;
                     }

                     if (var36 != 2) {
                        if (var36 != 3) {
                           var7 = var38;
                        } else {
                           StateSet.Variant var8;
                           try {
                              var8 = new StateSet.Variant(var1, var2);
                           } catch (XmlPullParserException var19) {
                              var40 = var19;
                              boolean var55 = false;
                              break label178;
                           } catch (IOException var20) {
                              var10000 = var20;
                              boolean var54 = false;
                              break;
                           }

                           var7 = var38;
                           if (var38 != null) {
                              try {
                                 var38.add(var8);
                              } catch (XmlPullParserException var17) {
                                 var40 = var17;
                                 boolean var57 = false;
                                 break label178;
                              } catch (IOException var18) {
                                 var10000 = var18;
                                 boolean var56 = false;
                                 break;
                              }

                              var7 = var38;
                           }
                        }
                     } else {
                        try {
                           var7 = new StateSet.State(var1, var2);
                           this.mStateList.put(var7.mId, var7);
                        } catch (XmlPullParserException var15) {
                           var40 = var15;
                           boolean var59 = false;
                           break label178;
                        } catch (IOException var16) {
                           var10000 = var16;
                           boolean var58 = false;
                           break;
                        }
                     }
                  }
               } else {
                  try {
                     var2.getName();
                  } catch (XmlPullParserException var13) {
                     var40 = var13;
                     boolean var61 = false;
                     break label178;
                  } catch (IOException var14) {
                     var10000 = var14;
                     boolean var60 = false;
                     break;
                  }

                  var7 = var38;
               }

               try {
                  var35 = var2.next();
               } catch (XmlPullParserException var9) {
                  var40 = var9;
                  boolean var63 = false;
                  break label178;
               } catch (IOException var10) {
                  var10000 = var10;
                  boolean var62 = false;
                  break;
               }

               var38 = var7;
            }
         }

         IOException var33 = var10000;
         var33.printStackTrace();
         return;
      }

      XmlPullParserException var34 = var40;
      var34.printStackTrace();
   }

   public int convertToConstraintSet(int var1, int var2, float var3, float var4) {
      StateSet.State var7 = (StateSet.State)this.mStateList.get(var2);
      if (var7 == null) {
         return var2;
      } else if (var3 != -1.0F && var4 != -1.0F) {
         StateSet.Variant var9 = null;

         for (StateSet.Variant var6 : var7.mVariants) {
            if (var6.match(var3, var4)) {
               if (var1 == var6.mConstraintID) {
                  return var1;
               }

               var9 = var6;
            }
         }

         return var9 != null ? var9.mConstraintID : var7.mConstraintID;
      } else if (var7.mConstraintID == var1) {
         return var1;
      } else {
         Iterator var5 = var7.mVariants.iterator();

         while (var5.hasNext()) {
            if (var1 == ((StateSet.Variant)var5.next()).mConstraintID) {
               return var1;
            }
         }

         return var7.mConstraintID;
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

         var5 = (StateSet.State)var5;
         return this.mCurrentConstraintNumber != -1 && ((StateSet.State)var5).mVariants.get(this.mCurrentConstraintNumber).match(var2, var3)
            ? false
            : this.mCurrentConstraintNumber != ((StateSet.State)var5).findMatch(var2, var3);
      }
   }

   public void setOnConstraintsChanged(ConstraintsChangedListener var1) {
      this.mConstraintsChangedListener = var1;
   }

   public int stateGetConstraintID(int var1, int var2, int var3) {
      return this.updateConstraints(-1, var1, (float)var2, (float)var3);
   }

   public int updateConstraints(int var1, int var2, float var3, float var4) {
      if (var1 == var2) {
         StateSet.State var10;
         if (var2 == -1) {
            var10 = (StateSet.State)this.mStateList.valueAt(0);
         } else {
            var10 = (StateSet.State)this.mStateList.get(this.mCurrentStateId);
         }

         if (var10 == null) {
            return -1;
         } else if (this.mCurrentConstraintNumber != -1 && var10.mVariants.get(var1).match(var3, var4)) {
            return var1;
         } else {
            var2 = var10.findMatch(var3, var4);
            if (var1 == var2) {
               return var1;
            } else {
               if (var2 == -1) {
                  var1 = var10.mConstraintID;
               } else {
                  var1 = var10.mVariants.get(var2).mConstraintID;
               }

               return var1;
            }
         }
      } else {
         StateSet.State var5 = (StateSet.State)this.mStateList.get(var2);
         if (var5 == null) {
            return -1;
         } else {
            var1 = var5.findMatch(var3, var4);
            if (var1 == -1) {
               var1 = var5.mConstraintID;
            } else {
               var1 = var5.mVariants.get(var1).mConstraintID;
            }

            return var1;
         }
      }
   }

   static class State {
      int mConstraintID;
      int mId;
      boolean mIsLayout;
      ArrayList<StateSet.Variant> mVariants = new ArrayList<>();

      public State(Context var1, XmlPullParser var2) {
         this.mConstraintID = -1;
         int var3 = 0;
         this.mIsLayout = false;
         TypedArray var6 = var1.obtainStyledAttributes(Xml.asAttributeSet(var2), R.styleable.State);

         for (int var4 = var6.getIndexCount(); var3 < var4; var3++) {
            int var5 = var6.getIndex(var3);
            if (var5 == R.styleable.State_android_id) {
               this.mId = var6.getResourceId(var5, this.mId);
            } else if (var5 == R.styleable.State_constraints) {
               this.mConstraintID = var6.getResourceId(var5, this.mConstraintID);
               String var7 = var1.getResources().getResourceTypeName(this.mConstraintID);
               var1.getResources().getResourceName(this.mConstraintID);
               if ("layout".equals(var7)) {
                  this.mIsLayout = true;
               }
            }
         }

         var6.recycle();
      }

      void add(StateSet.Variant var1) {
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
      int mId;
      boolean mIsLayout;
      float mMaxHeight;
      float mMaxWidth;
      float mMinHeight;
      float mMinWidth = Float.NaN;

      public Variant(Context var1, XmlPullParser var2) {
         this.mMinHeight = Float.NaN;
         this.mMaxWidth = Float.NaN;
         this.mMaxHeight = Float.NaN;
         this.mConstraintID = -1;
         int var3 = 0;
         this.mIsLayout = false;
         TypedArray var7 = var1.obtainStyledAttributes(Xml.asAttributeSet(var2), R.styleable.Variant);

         for (int var4 = var7.getIndexCount(); var3 < var4; var3++) {
            int var5 = var7.getIndex(var3);
            if (var5 == R.styleable.Variant_constraints) {
               this.mConstraintID = var7.getResourceId(var5, this.mConstraintID);
               String var6 = var1.getResources().getResourceTypeName(this.mConstraintID);
               var1.getResources().getResourceName(this.mConstraintID);
               if ("layout".equals(var6)) {
                  this.mIsLayout = true;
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
