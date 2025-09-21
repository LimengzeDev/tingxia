package com.google.android.gms.common.util;

import com.google.android.gms.internal.common.zzo;
import com.google.android.gms.internal.common.zzx;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.net.URLDecoder;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

public class HttpUtils {
   private static final Pattern zza = Pattern.compile("^(25[0-5]|2[0-4]\\d|[0-1]?\\d?\\d)(\\.(25[0-5]|2[0-4]\\d|[0-1]?\\d?\\d)){3}$");
   private static final Pattern zzb = Pattern.compile("^(?:[0-9a-fA-F]{1,4}:){7}[0-9a-fA-F]{1,4}$");
   private static final Pattern zzc = Pattern.compile("^((?:[0-9A-Fa-f]{1,4}(?::[0-9A-Fa-f]{1,4})*)?)::((?:[0-9A-Fa-f]{1,4}(?::[0-9A-Fa-f]{1,4})*)?)$");

   private HttpUtils() {
   }

   public static Map<String, String> parse(URI var0, String var1) {
      Map var2 = Collections.emptyMap();
      String var4 = var0.getRawQuery();
      Object var6 = var2;
      if (var4 != null) {
         var6 = var2;
         if (var4.length() > 0) {
            HashMap var9 = new HashMap();
            zzx var3 = zzx.zzc(zzo.zzb('='));
            Iterator var10 = zzx.zzc(zzo.zzb('&')).zzb().zzd(var4).iterator();

            while (true) {
               var6 = var9;
               if (!var10.hasNext()) {
                  break;
               }

               List var7 = var3.zzf((String)var10.next());
               if (var7.isEmpty() || var7.size() > 2) {
                  throw new IllegalArgumentException("bad parameter");
               }

               String var5 = zza((String)var7.get(0), var1);
               String var8;
               if (var7.size() == 2) {
                  var8 = zza((String)var7.get(1), var1);
               } else {
                  var8 = null;
               }

               var9.put(var5, var8);
            }
         }
      }

      return (Map<String, String>)var6;
   }

   private static String zza(String var0, String var1) {
      String var2 = var1;
      if (var1 == null) {
         var2 = "ISO-8859-1";
      }

      try {
         return URLDecoder.decode(var0, var2);
      } catch (UnsupportedEncodingException var3) {
         throw new IllegalArgumentException(var3);
      }
   }
}
