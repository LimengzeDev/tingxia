package com.tencent.bugly.proguard;

import android.content.Context;
import android.os.Process;
import android.util.Pair;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;

public final class aj implements Runnable {
   protected int a;
   protected long b;
   protected long c;
   private int d = 2;
   private int e = 30000;
   private final Context f;
   private final int g;
   private final byte[] h;
   private final aa i;
   private final ac j;
   private final af k;
   private final ai l;
   private final int m;
   private final ah n;
   private final ah o;
   private String p = null;
   private final String q;
   private final Map<String, String> r;
   private boolean s;

   public aj(Context var1, int var2, int var3, byte[] var4, String var5, String var6, ah var7, int var8, int var9, boolean var10) {
      this.a = 0;
      this.b = 0L;
      this.c = 0L;
      this.s = false;
      this.f = var1;
      this.i = aa.a(var1);
      this.h = var4;
      this.j = ac.a();
      if (af.a == null) {
         af.a = new af(var1);
      }

      this.k = af.a;
      ai var11 = ai.a();
      this.l = var11;
      this.m = var2;
      this.p = var5;
      this.q = var6;
      this.n = var7;
      this.o = var11.a;
      this.g = var3;
      if (var8 > 0) {
         this.d = var8;
      }

      if (var9 > 0) {
         this.e = var9;
      }

      this.s = var10;
      this.r = null;
   }

   public aj(Context var1, int var2, int var3, byte[] var4, String var5, String var6, ah var7, boolean var8) {
      this(var1, var2, var3, var4, var5, var6, var7, 2, 30000, var8);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private Pair<Boolean, Boolean> a(Map<String, String> var1) {
      boolean var2;
      label144: {
         if (var1 == null || var1.size() == 0) {
            al.d("[Upload] Headers is empty.");
         } else if (!var1.containsKey("status")) {
            al.d("[Upload] Headers does not contain %s", "status");
         } else if (!var1.containsKey("Bugly-Version")) {
            al.d("[Upload] Headers does not contain %s", "Bugly-Version");
         } else {
            String var4 = (String)var1.get("Bugly-Version");
            if (var4.contains("bugly")) {
               al.c("[Upload] Bugly version from headers is: %s", var4);
               var2 = 1;
               break label144;
            }

            al.d("[Upload] Bugly version is not valid: %s", var4);
         }

         var2 = 0;
      }

      if (!var2) {
         al.c("[Upload] Headers from server is not valid, just try again (pid=%d | tid=%d).", Process.myPid(), Process.myTid());
         a("[Upload] Failed to upload for no status header.");
         if (var1 != null) {
            for (Entry var16 : var1.entrySet()) {
               al.c(String.format("[key]: %s, [value]: %s", var16.getKey(), var16.getValue()));
            }
         }

         al.c("[Upload] Failed to upload for no status header.");
         return new Pair(Boolean.FALSE, Boolean.TRUE);
      } else {
         var2 = -1;

         int var3;
         label125: {
            label142: {
               try {
                  var3 = Integer.parseInt((String)var1.get("status"));
               } catch (Throwable var10) {
                  boolean var10001 = false;
                  break label142;
               }

               var2 = var3;

               label120:
               try {
                  al.c("[Upload] Status from server is %d (pid=%d | tid=%d).", var3, Process.myPid(), Process.myTid());
                  break label125;
               } catch (Throwable var9) {
                  boolean var17 = false;
                  break label120;
               }
            }

            StringBuilder var11 = new StringBuilder("[Upload] Failed to upload for format of status header is invalid: ");
            var11.append(Integer.toString(var2));
            a(var11.toString());
            return new Pair(Boolean.FALSE, Boolean.TRUE);
         }

         if (var3 != 0) {
            this.a(false, 1, "status of server is ".concat(String.valueOf(var3)));
            Boolean var13 = Boolean.FALSE;
            return new Pair(var13, var13);
         } else {
            Boolean var12 = Boolean.TRUE;
            return new Pair(var12, var12);
         }
      }
   }

   private Pair<Boolean, Boolean> a(byte[] var1, Map<String, String> var2) {
      if (var1 == null) {
         a("Failed to upload for no response!");
         return new Pair(Boolean.FALSE, Boolean.TRUE);
      } else {
         al.c("[Upload] Received %d bytes", var1.length);
         if (var1.length != 0) {
            Boolean var5 = Boolean.TRUE;
            return new Pair(var5, var5);
         } else {
            this.a(false, 1, "response data from server is empty");
            if (var2 != null) {
               for (Entry var6 : var2.entrySet()) {
                  al.c("[Upload] HTTP headers from server: key = %s, value = %s", var6.getKey(), var6.getValue());
               }
            }

            Boolean var4 = Boolean.FALSE;
            return new Pair(var4, var4);
         }
      }
   }

   private static void a(String var0) {
      al.e("[Upload] Failed to upload(%d): %s", 1, var0);
   }

   private void a(boolean var1, int var2, String var3) {
      String var11;
      label37: {
         label36: {
            int var4 = this.g;
            if (var4 != 630) {
               if (var4 == 640) {
                  break label36;
               }

               if (var4 != 830) {
                  if (var4 != 840) {
                     var11 = String.valueOf(var4);
                     break label37;
                  }
                  break label36;
               }
            }

            var11 = "crash";
            break label37;
         }

         var11 = "userinfo";
      }

      if (var1) {
         al.a("[Upload] Success: %s", var11);
      } else {
         al.e("[Upload] Failed to upload(%d) %s: %s", var2, var11, var3);
      }

      if (this.b + this.c > 0L) {
         long var9 = this.l.a(this.s);
         long var7 = this.b;
         long var5 = this.c;
         this.l.a(var9 + var7 + var5, this.s);
      }

      ah var12 = this.n;
      if (var12 != null) {
         var12.a(var1, var3);
      }

      ah var13 = this.o;
      if (var13 != null) {
         var13.a(var1, var3);
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static boolean a(br var0, aa var1, ac var2) {
      if (var0 == null) {
         al.d("resp == null!");
         return false;
      } else if (var0.a != 0) {
         al.e("resp result error %d", var0.a);
         return false;
      } else {
         label52:
         try {
            if (!ap.b(var0.g) && !aa.b().i().equals(var0.g)) {
               w.a().a(ac.a, "device", var0.g.getBytes("UTF-8"), true);
               var1.d(var0.g);
            }
         } catch (Throwable var5) {
            al.a(var5);
            break label52;
         }

         var1.m = var0.e;
         if (var0.b == 510) {
            if (var0.c == null) {
               al.e("[Upload] Strategy data is null. Response cmd: %d", var0.b);
               return false;
            }

            bt var6 = ae.a(var0.c, bt.class);
            if (var6 == null) {
               al.e("[Upload] Failed to decode strategy from server. Response cmd: %d", var0.b);
               return false;
            }

            var2.a(var6);
         }

         return true;
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static String b(String var0) {
      if (ap.b(var0)) {
         return var0;
      } else {
         try {
            return String.format("%s?aid=%s", var0, UUID.randomUUID().toString());
         } catch (Throwable var3) {
            al.a(var3);
            return var0;
         }
      }
   }

   public final void a(long var1) {
      this.a++;
      this.b += var1;
   }

   public final void b(long var1) {
      this.c += var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public final void run() {
      Throwable var10000;
      label3917: {
         String var716;
         label3916: {
            label3933: {
               try {
                  this.a = 0;
                  this.b = 0L;
                  this.c = 0L;
                  if (ab.c(this.f) == null) {
                     break label3933;
                  }
               } catch (Throwable var712) {
                  var10000 = var712;
                  boolean var10001 = false;
                  break label3917;
               }

               try {
                  var5 = this.h;
               } catch (Throwable var707) {
                  var10000 = var707;
                  boolean var729 = false;
                  break label3917;
               }

               label3908:
               if (var5 != null) {
                  try {
                     if (var5.length == 0) {
                        break label3908;
                     }
                  } catch (Throwable var711) {
                     var10000 = var711;
                     boolean var730 = false;
                     break label3917;
                  }

                  label3922: {
                     try {
                        if (this.f == null || this.i == null) {
                           break label3922;
                        }

                        var715 = this.j;
                     } catch (Throwable var710) {
                        var10000 = var710;
                        boolean var731 = false;
                        break label3917;
                     }

                     label3894:
                     if (var715 != null) {
                        try {
                           if (this.k == null) {
                              break label3894;
                           }
                        } catch (Throwable var709) {
                           var10000 = var709;
                           boolean var732 = false;
                           break label3917;
                        }

                        label3887: {
                           try {
                              if (var715.c() == null) {
                                 break label3887;
                              }
                           } catch (Throwable var708) {
                              var10000 = var708;
                              boolean var733 = false;
                              break label3917;
                           }

                           var716 = null;
                           break label3916;
                        }

                        var716 = "illegal local strategy";
                        break label3916;
                     }
                  }

                  var716 = "illegal access error";
                  break label3916;
               }

               var716 = "request package is empty!";
               break label3916;
            }

            var716 = "network is not available";
         }

         if (var716 != null) {
            label3797:
            try {
               this.a(false, 0, var716);
               return;
            } catch (Throwable var687) {
               var10000 = var687;
               boolean var734 = false;
               break label3797;
            }
         } else {
            label3878: {
               byte[] var8;
               try {
                  var8 = ap.a(this.h);
               } catch (Throwable var706) {
                  var10000 = var706;
                  boolean var735 = false;
                  break label3878;
               }

               if (var8 == null) {
                  label3799:
                  try {
                     this.a(false, 0, "failed to zip request body");
                     return;
                  } catch (Throwable var688) {
                     var10000 = var688;
                     boolean var736 = false;
                     break label3799;
                  }
               } else {
                  label3924: {
                     HashMap var9;
                     try {
                        var9 = new HashMap(10);
                        var9.put("tls", "1");
                        var9.put("prodId", this.i.e());
                        var9.put("bundleId", this.i.c);
                        var9.put("appVer", this.i.o);
                        var717 = this.r;
                     } catch (Throwable var705) {
                        var10000 = var705;
                        boolean var737 = false;
                        break label3924;
                     }

                     if (var717 != null) {
                        try {
                           var9.putAll(var717);
                        } catch (Throwable var704) {
                           var10000 = var704;
                           boolean var738 = false;
                           break label3924;
                        }
                     }

                     try {
                        var9.put("cmd", Integer.toString(this.g));
                        var9.put("platformId", Byte.toString((byte)1));
                        var9.put("sdkVer", this.i.h);
                        var9.put("strategylastUpdateTime", Long.toString(this.j.c().o));
                        this.l.a(this.m, System.currentTimeMillis());
                        var716 = this.p;
                        this.j.c();
                     } catch (Throwable var703) {
                        var10000 = var703;
                        boolean var739 = false;
                        break label3924;
                     }

                     int var2 = 0;
                     int var1 = 0;

                     while (true) {
                        int var3 = var2 + 1;

                        try {
                           if (var2 >= this.d) {
                              break;
                           }
                        } catch (Throwable var697) {
                           var10000 = var697;
                           boolean var740 = false;
                           break label3924;
                        }

                        String var6 = var716;
                        if (var3 > 1) {
                           try {
                              al.d("[Upload] Failed to upload last time, wait and try(%d) again.", var3);
                              ap.b((long)this.e);
                           } catch (Throwable var696) {
                              var10000 = var696;
                              boolean var741 = false;
                              break label3924;
                           }

                           var6 = var716;

                           try {
                              if (var3 == this.d) {
                                 al.d("[Upload] Use the back-up url at the last time: %s", this.q);
                                 var6 = this.q;
                              }
                           } catch (Throwable var695) {
                              var10000 = var695;
                              boolean var742 = false;
                              break label3924;
                           }
                        }

                        boolean var4;
                        label3934: {
                           Map var7;
                           try {
                              al.c("[Upload] Send %d bytes", var8.length);
                              var6 = b(var6);
                              al.c("[Upload] Upload to %s with cmd %d (pid=%d | tid=%d).", var6, this.g, Process.myPid(), Process.myTid());
                              var719 = this.k.a(var6, var8, this, var9);
                              var7 = this.k.c;
                              Pair var10 = this.a(var719, var7);
                              if (!(Boolean)var10.first) {
                                 var4 = (Boolean)var10.second;
                                 break label3934;
                              }
                           } catch (Throwable var702) {
                              var10000 = var702;
                              boolean var743 = false;
                              break label3924;
                           }

                           try {
                              Pair var726 = this.a(var7);
                              if (!(Boolean)var726.first) {
                                 var4 = (Boolean)var726.second;
                                 break label3934;
                              }
                           } catch (Throwable var701) {
                              var10000 = var701;
                              boolean var744 = false;
                              break label3924;
                           }

                           try {
                              var727 = ap.b(var719);
                           } catch (Throwable var694) {
                              var10000 = var694;
                              boolean var745 = false;
                              break label3924;
                           }

                           if (var727 != null) {
                              var719 = var727;
                           }

                           try {
                              var720 = ae.a(var719);
                           } catch (Throwable var693) {
                              var10000 = var693;
                              boolean var746 = false;
                              break label3924;
                           }

                           Pair var722;
                           if (var720 == null) {
                              try {
                                 this.a(false, 1, "failed to decode response package");
                                 Boolean var728 = Boolean.FALSE;
                                 var722 = new Pair(var728, var728);
                              } catch (Throwable var692) {
                                 var10000 = var692;
                                 boolean var751 = false;
                                 break label3924;
                              }
                           } else {
                              label3932: {
                                 label3840: {
                                    label3839: {
                                       try {
                                          var2 = var720.b;
                                          if (var720.c == null) {
                                             break label3839;
                                          }
                                       } catch (Throwable var700) {
                                          var10000 = var700;
                                          boolean var747 = false;
                                          break label3924;
                                       }

                                       try {
                                          var1 = var720.c.length;
                                          break label3840;
                                       } catch (Throwable var691) {
                                          var10000 = var691;
                                          boolean var748 = false;
                                          break label3924;
                                       }
                                    }

                                    var1 = 0;
                                 }

                                 try {
                                    al.c("[Upload] Response cmd is: %d, length of sBuffer is: %d", var2, var1);
                                    if (!a(var720, this.i, this.j)) {
                                       this.a(false, 2, "failed to process response package");
                                       Boolean var723 = Boolean.FALSE;
                                       var722 = new Pair(var723, var723);
                                       break label3932;
                                    }
                                 } catch (Throwable var699) {
                                    var10000 = var699;
                                    boolean var749 = false;
                                    break label3924;
                                 }

                                 try {
                                    this.a(true, 2, "successfully uploaded");
                                    Boolean var721 = Boolean.TRUE;
                                    var722 = new Pair(var721, var721);
                                 } catch (Throwable var690) {
                                    var10000 = var690;
                                    boolean var750 = false;
                                    break label3924;
                                 }
                              }
                           }

                           try {
                              if (!(Boolean)var722.first) {
                                 var4 = (Boolean)var722.second;
                                 break label3934;
                              }
                           } catch (Throwable var698) {
                              var10000 = var698;
                              boolean var752 = false;
                              break label3924;
                           }

                           var4 = false;
                        }

                        if (!var4) {
                           return;
                        }

                        var2 = var3;
                        var1 = 1;
                        var716 = var6;
                     }

                     label3801:
                     try {
                        this.a(false, var1, "failed after many attempts");
                        return;
                     } catch (Throwable var689) {
                        var10000 = var689;
                        boolean var753 = false;
                        break label3801;
                     }
                  }
               }
            }
         }
      }

      Throwable var724 = var10000;
      if (!al.a(var724)) {
         var724.printStackTrace();
      }
   }
}
