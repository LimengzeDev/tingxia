package com.umeng.commonsdk.statistics.noise;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.statistics.common.MLog;
import com.umeng.commonsdk.statistics.idtracking.Envelope;
import com.umeng.commonsdk.statistics.idtracking.ImprintHandler;
import com.umeng.commonsdk.statistics.internal.d;

public class ABTest implements d {
   private static ABTest instance;
   private Context context;
   private boolean isInTest = false;
   private int mGroup;
   private int mInterval;
   private String mPoli;
   private int mPolicy = -1;
   private float mProb07;
   private float mProb13;

   private ABTest(Context var1, String var2, int var3) {
      this.mInterval = -1;
      this.mGroup = -1;
      this.mProb13 = 0.0F;
      this.mProb07 = 0.0F;
      this.mPoli = null;
      this.context = null;
      this.context = var1;
      this.onExperimentChanged(var2, var3);
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static ABTest getService(Context var0) {
      Class<ABTest> var2 = ABTest.class;
      synchronized (var2){} // $VF: monitorenter 

      try {
         if (instance == null) {
            String var3 = UMEnvelopeBuild.imprintProperty(var0, "client_test", null);
            int var1 = Integer.valueOf(UMEnvelopeBuild.imprintProperty(var0, "test_report_interval", "0"));
            ABTest var4 = new ABTest(var0, var3, var1);
            instance = var4;
         }

         var7 = instance;
      } finally {
         // $VF: monitorexit
      }

      return var7;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private void parseFIXED(String var1) {
      if (var1 != null) {
         String[] var7 = var1.split("\\|");
         float var2 = 0.0F;
         if (var7[2].equals("SIG13")) {
            var2 = Float.valueOf(var7[3]);
         }

         if (this.mProb13 > var2) {
            this.isInTest = false;
         } else {
            int var3;
            if (var7[0].equals("FIXED")) {
               var3 = Integer.valueOf(var7[1]);
            } else {
               var3 = -1;
            }

            int[] var12 = null;
            Object var6 = null;
            if (var7[4].equals("RPT")) {
               this.mPoli = "RPT";
               var6 = var7[5].split(",");
               int[] var5 = new int[((Object[])var6).length];
               int var4 = 0;

               while (true) {
                  var12 = var5;
                  if (var4 >= ((Object[])var6).length) {
                     break;
                  }

                  var5[var4] = Integer.valueOf((String)((Object[])var6)[var4]);
                  var4++;
               }
            } else {
               label68:
               if (var7[4].equals("DOM")) {
                  this.mPoli = "DOM";
                  this.isInTest = true;
                  int[] var14 = (int[])var6;

                  label84: {
                     try {
                        var7 = var7[5].split(",");
                     } catch (Exception var11) {
                        boolean var10001 = false;
                        break label84;
                     }

                     var14 = (int[])var6;

                     try {
                        var6 = new int[var7.length];
                     } catch (Exception var10) {
                        boolean var18 = false;
                        break label84;
                     }

                     int var13 = 0;

                     while (true) {
                        var14 = (int[])var6;
                        var12 = (int[])var6;

                        try {
                           if (var13 >= var7.length) {
                              break label68;
                           }
                        } catch (Exception var9) {
                           boolean var19 = false;
                           break;
                        }

                        var14 = (int[])var6;

                        try {
                           ((Object[])var6)[var13] = Integer.valueOf(var7[var13]);
                        } catch (Exception var8) {
                           boolean var20 = false;
                           break;
                        }

                        var13++;
                     }
                  }

                  var12 = var14;
               }
            }

            if (var3 != -1) {
               this.isInTest = true;
               this.mGroup = var3;
               if (var12 != null) {
                  this.mPolicy = var12[var3 - 1];
               }
            } else {
               this.isInTest = false;
            }
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private void parseSig7(String var1) {
      if (var1 != null) {
         String[] var9 = var1.split("\\|");
         boolean var5 = var9[2].equals("SIG13");
         float var3 = 0.0F;
         float var2;
         if (var5) {
            var2 = Float.valueOf(var9[3]);
         } else {
            var2 = 0.0F;
         }

         if (this.mProb13 > var2) {
            this.isInTest = false;
         } else {
            var5 = var9[0].equals("SIG7");
            Object var8 = null;
            int[] var15 = null;
            float[] var7;
            if (var5) {
               String[] var10 = var9[1].split(",");
               float[] var6 = new float[var10.length];
               int var4 = 0;

               while (true) {
                  var7 = var6;
                  if (var4 >= var10.length) {
                     break;
                  }

                  var6[var4] = Float.valueOf(var10[var4]);
                  var4++;
               }
            } else {
               var7 = null;
            }

            if (var9[4].equals("RPT")) {
               this.mPoli = "RPT";
               var8 = var9[5].split(",");
               int[] var21 = new int[((Object[])var8).length];
               int var17 = 0;

               while (true) {
                  var15 = var21;
                  if (var17 >= ((Object[])var8).length) {
                     break;
                  }

                  var21[var17] = Integer.valueOf((String)((Object[])var8)[var17]);
                  var17++;
               }
            } else {
               label86:
               if (var9[4].equals("DOM")) {
                  this.isInTest = true;
                  this.mPoli = "DOM";
                  int[] var22 = (int[])var8;

                  label106: {
                     try {
                        var9 = var9[5].split(",");
                     } catch (Exception var14) {
                        boolean var10001 = false;
                        break label106;
                     }

                     var22 = (int[])var8;

                     try {
                        var8 = new int[var9.length];
                     } catch (Exception var13) {
                        boolean var26 = false;
                        break label106;
                     }

                     int var18 = 0;

                     while (true) {
                        var15 = (int[])var8;
                        var22 = (int[])var8;

                        try {
                           if (var18 >= var9.length) {
                              break label86;
                           }
                        } catch (Exception var12) {
                           boolean var27 = false;
                           break;
                        }

                        var22 = (int[])var8;

                        try {
                           ((Object[])var8)[var18] = Integer.valueOf(var9[var18]);
                        } catch (Exception var11) {
                           boolean var28 = false;
                           break;
                        }

                        var18++;
                     }
                  }

                  var15 = var22;
               }
            }

            int var19 = 0;
            var2 = var3;

            while (true) {
               if (var19 >= var7.length) {
                  var19 = -1;
                  break;
               }

               var2 += var7[var19];
               if (this.mProb07 < var2) {
                  break;
               }

               var19++;
            }

            if (var19 != -1) {
               this.isInTest = true;
               this.mGroup = var19 + 1;
               if (var15 != null) {
                  this.mPolicy = var15[var19];
               }
            } else {
               this.isInTest = false;
            }
         }
      }
   }

   private float prob(String var1, int var2) {
      var2 *= 2;
      return var1 == null ? 0.0F : (float)Integer.valueOf(var1.substring(var2, var2 + 5), 16).intValue() / 1048576.0F;
   }

   public static boolean validate(String var0) {
      if (TextUtils.isEmpty(var0)) {
         return false;
      } else {
         String[] var3 = var0.split("\\|");
         if (var3.length != 6) {
            return false;
         } else if (var3[0].startsWith("SIG7") && var3[1].split(",").length == var3[5].split(",").length) {
            return true;
         } else {
            if (var3[0].startsWith("FIXED")) {
               int var2 = var3[5].split(",").length;
               int var1 = Integer.parseInt(var3[1]);
               if (var2 >= var1 && var1 >= 1) {
                  return true;
               }
            }

            return false;
         }
      }
   }

   public int getGroup() {
      return this.mGroup;
   }

   public String getGroupInfo() {
      return !this.isInTest ? "error" : String.valueOf(this.mGroup);
   }

   public int getTestInterval() {
      return this.mInterval;
   }

   public String getTestName() {
      return this.mPoli;
   }

   public int getTestPolicy() {
      return this.mPolicy;
   }

   public boolean isInTest() {
      return this.isInTest;
   }

   public void onExperimentChanged(String var1, int var2) {
      this.mInterval = var2;
      String var3 = Envelope.getSignature(this.context);
      if (!TextUtils.isEmpty(var3) && !TextUtils.isEmpty(var1)) {
         try {
            this.mProb13 = this.prob(var3, 12);
            this.mProb07 = this.prob(var3, 6);
            if (var1.startsWith("SIG7")) {
               this.parseSig7(var1);
            } else if (var1.startsWith("FIXED")) {
               this.parseFIXED(var1);
            }
         } catch (Exception var5) {
            this.isInTest = false;
            StringBuilder var6 = new StringBuilder();
            var6.append("v:");
            var6.append(var1);
            MLog.e(var6.toString(), var5);
         }
      } else {
         this.isInTest = false;
      }
   }

   @Override
   public void onImprintChanged(ImprintHandler.a var1) {
      this.onExperimentChanged(var1.a("client_test", null), Integer.valueOf(var1.a("test_report_interval", "0")));
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(" p13:");
      var1.append(this.mProb13);
      var1.append(" p07:");
      var1.append(this.mProb07);
      var1.append(" policy:");
      var1.append(this.mPolicy);
      var1.append(" interval:");
      var1.append(this.mInterval);
      return var1.toString();
   }
}
