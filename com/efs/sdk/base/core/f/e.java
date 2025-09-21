package com.efs.sdk.base.core.f;

import android.text.TextUtils;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.http.HttpResponse;
import java.util.HashMap;

public final class e implements com.efs.sdk.base.core.c.c {
   private static void a(HttpResponse var0) {
      if (var0 != null) {
         if (!TextUtils.isEmpty(var0.data)) {
            String[] var4 = var0.data.split("`");
            int var2 = var4.length;

            for (int var1 = 0; var1 < var2; var1++) {
               String[] var3 = var4[var1].split("=");
               if (var3.length >= 2) {
                  if (var3[0].equalsIgnoreCase("retcode")) {
                     var0.setBizCode(var3[1]);
                  } else {
                     var0.extra.put(var3[0], var3[1]);
                  }
               }
            }
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public final HttpResponse a(com.efs.sdk.base.core.d.b var1, boolean var2) {
      StringBuilder var6 = null;
      HttpResponse var4 = var6;

      Throwable var10000;
      label12475: {
         c var7;
         try {
            var7 = f.a.a().a;
         } catch (Throwable var2872) {
            var10000 = var2872;
            boolean var10001 = false;
            break label12475;
         }

         var4 = var6;

         String var5;
         try {
            var5 = String.valueOf(System.currentTimeMillis());
         } catch (Throwable var2871) {
            var10000 = var2871;
            boolean var2886 = false;
            break label12475;
         }

         var4 = var6;

         StringBuilder var8;
         try {
            var8 = new StringBuilder;
         } catch (Throwable var2870) {
            var10000 = var2870;
            boolean var2887 = false;
            break label12475;
         }

         var4 = var6;

         try {
            var8./* $VF: Unable to resugar constructor */<init>();
         } catch (Throwable var2869) {
            var10000 = var2869;
            boolean var2888 = false;
            break label12475;
         }

         var4 = var6;

         try {
            var8.append(var7.b);
         } catch (Throwable var2868) {
            var10000 = var2868;
            boolean var2889 = false;
            break label12475;
         }

         var4 = var6;

         try {
            var8.append(var7.c);
         } catch (Throwable var2867) {
            var10000 = var2867;
            boolean var2890 = false;
            break label12475;
         }

         var4 = var6;

         try {
            var8.append(var5);
         } catch (Throwable var2866) {
            var10000 = var2866;
            boolean var2891 = false;
            break label12475;
         }

         var4 = var6;

         try {
            var8.append("AppChk#2014");
         } catch (Throwable var2865) {
            var10000 = var2865;
            boolean var2892 = false;
            break label12475;
         }

         var4 = var6;

         try {
            var2883 = com.efs.sdk.base.core.util.c.b.a(var8.toString());
         } catch (Throwable var2864) {
            var10000 = var2864;
            boolean var2893 = false;
            break label12475;
         }

         var4 = var6;

         StringBuilder var10;
         try {
            var10 = new StringBuilder;
         } catch (Throwable var2863) {
            var10000 = var2863;
            boolean var2894 = false;
            break label12475;
         }

         var4 = var6;

         try {
            var10./* $VF: Unable to resugar constructor */<init>();
         } catch (Throwable var2862) {
            var10000 = var2862;
            boolean var2895 = false;
            break label12475;
         }

         var4 = var6;

         String var9;
         try {
            var9 = var7.a;
         } catch (Throwable var2861) {
            var10000 = var2861;
            boolean var2896 = false;
            break label12475;
         }

         var4 = var6;

         try {
            var2 = var9.startsWith("http");
         } catch (Throwable var2860) {
            var10000 = var2860;
            boolean var2897 = false;
            break label12475;
         }

         if (var2) {
            var4 = var6;

            try {
               var10.append(var9);
            } catch (Throwable var2859) {
               var10000 = var2859;
               boolean var2898 = false;
               break label12475;
            }

            var4 = var6;

            try {
               var10.append("?chk=");
            } catch (Throwable var2858) {
               var10000 = var2858;
               boolean var2899 = false;
               break label12475;
            }
         } else {
            var4 = var6;

            try {
               var10.append(var9);
            } catch (Throwable var2857) {
               var10000 = var2857;
               boolean var2900 = false;
               break label12475;
            }

            var4 = var6;

            try {
               var10.append("?chk=");
            } catch (Throwable var2856) {
               var10000 = var2856;
               boolean var2901 = false;
               break label12475;
            }
         }

         var4 = var6;

         try {
            var10.append(var2883.substring(var2883.length() - 8));
         } catch (Throwable var2855) {
            var10000 = var2855;
            boolean var2902 = false;
            break label12475;
         }

         var4 = var6;

         try {
            var10.append("&vno=");
         } catch (Throwable var2854) {
            var10000 = var2854;
            boolean var2903 = false;
            break label12475;
         }

         var4 = var6;

         try {
            var10.append(var5);
         } catch (Throwable var2853) {
            var10000 = var2853;
            boolean var2904 = false;
            break label12475;
         }

         var4 = var6;

         try {
            var10.append("&uuid=");
         } catch (Throwable var2852) {
            var10000 = var2852;
            boolean var2905 = false;
            break label12475;
         }

         var4 = var6;

         try {
            var10.append(var7.c);
         } catch (Throwable var2851) {
            var10000 = var2851;
            boolean var2906 = false;
            break label12475;
         }

         var4 = var6;

         try {
            var10.append("&app=");
         } catch (Throwable var2850) {
            var10000 = var2850;
            boolean var2907 = false;
            break label12475;
         }

         var4 = var6;

         try {
            var10.append(var7.b);
         } catch (Throwable var2849) {
            var10000 = var2849;
            boolean var2908 = false;
            break label12475;
         }

         var4 = var6;

         try {
            var10.append("&zip=gzip");
         } catch (Throwable var2848) {
            var10000 = var2848;
            boolean var2909 = false;
            break label12475;
         }

         var4 = var6;

         try {
            var2881 = var10.toString();
         } catch (Throwable var2847) {
            var10000 = var2847;
            boolean var2910 = false;
            break label12475;
         }

         int var3 = 0;
         var4 = var6;

         try {
            var2877 = new byte[0];
         } catch (Throwable var2846) {
            var10000 = var2846;
            boolean var2911 = false;
            break label12475;
         }

         var4 = var6;

         label12478: {
            label12479: {
               try {
                  if (var1.a.c == 0) {
                     break label12479;
                  }
               } catch (Throwable var2845) {
                  var10000 = var2845;
                  boolean var2912 = false;
                  break label12475;
               }

               var4 = var6;

               try {
                  if (1 != var1.a.c) {
                     break label12478;
                  }
               } catch (Throwable var2844) {
                  var10000 = var2844;
                  boolean var2913 = false;
                  break label12475;
               }

               var4 = var6;

               try {
                  var2877 = com.efs.sdk.base.core.util.b.a(var1.d.getPath());
               } catch (Throwable var2841) {
                  var10000 = var2841;
                  boolean var2914 = false;
                  break label12475;
               }

               var4 = var6;

               try {
                  var3 = var2877.length;
                  break label12478;
               } catch (Throwable var2840) {
                  var10000 = var2840;
                  boolean var2915 = false;
                  break label12475;
               }
            }

            var4 = var6;

            try {
               var2877 = var1.c;
            } catch (Throwable var2843) {
               var10000 = var2843;
               boolean var2916 = false;
               break label12475;
            }

            var4 = var6;

            try {
               var3 = var2877.length;
            } catch (Throwable var2842) {
               var10000 = var2842;
               boolean var2917 = false;
               break label12475;
            }
         }

         var4 = var6;

         try {
            var2884 = new HashMap;
         } catch (Throwable var2839) {
            var10000 = var2839;
            boolean var2918 = false;
            break label12475;
         }

         var4 = var6;

         try {
            var2884./* $VF: Unable to resugar constructor */<init>();
         } catch (Throwable var2838) {
            var10000 = var2838;
            boolean var2919 = false;
            break label12475;
         }

         var4 = var6;

         try {
            var2884.put("Content-Type", "application/x-www-form-urlencoded");
         } catch (Throwable var2837) {
            var10000 = var2837;
            boolean var2920 = false;
            break label12475;
         }

         var4 = var6;

         try {
            var2884.put("Content-Length", String.valueOf(var3));
         } catch (Throwable var2836) {
            var10000 = var2836;
            boolean var2921 = false;
            break label12475;
         }

         var4 = var6;

         try {
            var2885 = new com.efs.sdk.base.core.util.b.d;
         } catch (Throwable var2835) {
            var10000 = var2835;
            boolean var2922 = false;
            break label12475;
         }

         var4 = var6;

         try {
            var2885./* $VF: Unable to resugar constructor */<init>(var2881);
         } catch (Throwable var2834) {
            var10000 = var2834;
            boolean var2923 = false;
            break label12475;
         }

         var4 = var6;

         try {
            var2882 = var2885.a(var2884);
         } catch (Throwable var2833) {
            var10000 = var2833;
            boolean var2924 = false;
            break label12475;
         }

         var4 = var6;

         try {
            var2882.a.c = var2877;
         } catch (Throwable var2832) {
            var10000 = var2832;
            boolean var2925 = false;
            break label12475;
         }

         var4 = var6;

         try {
            var2878 = var2882.a().b();
         } catch (Throwable var2831) {
            var10000 = var2831;
            boolean var2926 = false;
            break label12475;
         }

         var4 = var2878;

         try {
            a(var2878);
         } catch (Throwable var2830) {
            var10000 = var2830;
            boolean var2927 = false;
            break label12475;
         }

         var4 = var2878;

         try {
            var2 = var2878.succ;
         } catch (Throwable var2829) {
            var10000 = var2829;
            boolean var2928 = false;
            break label12475;
         }

         label12297:
         if (var2) {
            var4 = var2878;

            try {
               var6 = new StringBuilder;
            } catch (Throwable var2828) {
               var10000 = var2828;
               boolean var2929 = false;
               break label12297;
            }

            var4 = var2878;

            try {
               var6./* $VF: Unable to resugar constructor */<init>("wa upload succ, ");
            } catch (Throwable var2827) {
               var10000 = var2827;
               boolean var2930 = false;
               break label12297;
            }

            var4 = var2878;

            try {
               var6.append(var2878.toString());
            } catch (Throwable var2826) {
               var10000 = var2826;
               boolean var2931 = false;
               break label12297;
            }

            var4 = var2878;

            try {
               Log.i("efs.base", var6.toString());
            } catch (Throwable var2825) {
               var10000 = var2825;
               boolean var2932 = false;
               break label12297;
            }

            var4 = var2878;

            try {
               com.efs.sdk.base.core.util.b.b(var1.d);
            } catch (Throwable var2824) {
               var10000 = var2824;
               boolean var2933 = false;
               break label12297;
            }

            return var2878;
         } else {
            label12481: {
               var4 = var2878;

               try {
                  var2874 = new StringBuilder;
               } catch (Throwable var2823) {
                  var10000 = var2823;
                  boolean var2934 = false;
                  break label12481;
               }

               var4 = var2878;

               try {
                  var2874./* $VF: Unable to resugar constructor */<init>("wa upload fail, resp is ");
               } catch (Throwable var2822) {
                  var10000 = var2822;
                  boolean var2935 = false;
                  break label12481;
               }

               var4 = var2878;

               try {
                  var2874.append(var2878.toString());
               } catch (Throwable var2821) {
                  var10000 = var2821;
                  boolean var2936 = false;
                  break label12481;
               }

               var4 = var2878;

               label12262:
               try {
                  Log.i("efs.base", var2874.toString());
                  return var2878;
               } catch (Throwable var2820) {
                  var10000 = var2820;
                  boolean var2937 = false;
                  break label12262;
               }
            }
         }
      }

      Throwable var2879 = var10000;
      HttpResponse var2873 = var4;
      if (var4 == null) {
         var2873 = new HttpResponse();
      }

      Log.e("efs.wa.send", "get file size error", var2879);
      return var2873;
   }
}
