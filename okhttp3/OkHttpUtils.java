package okhttp3;

import java.lang.reflect.Field;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import okhttp3.internal.cache.DiskLruCache;

public class OkHttpUtils {
   @JvmStatic
   public static Headers.Builder addLenient(Headers.Builder var0, String var1) {
      return var0.addLenient$okhttp(var1);
   }

   @JvmStatic
   public static DiskLruCache diskLruCache(Cache var0) {
      return var0.getCache$okhttp();
   }

   @JvmStatic
   public static Headers.Builder headers(Request.Builder var0) {
      return var0.getHeaders$okhttp();
   }

   @JvmStatic
   public static Map<Class<?>, Object> tags(Request.Builder var0) {
      return var0.getTags$okhttp();
   }

   @JvmStatic
   public static Map<Class<?>, Object> tags(Request var0) throws NoSuchFieldException, IllegalAccessException {
      Map var1 = var0.getTags$okhttp();
      if (var1.isEmpty()) {
         Field var4 = var0.getClass().getDeclaredField("tags");
         var4.setAccessible(true);
         LinkedHashMap var2 = new LinkedHashMap();
         var4.set(var0, var2);
         return var2;
      } else {
         Field var3 = var1.getClass().getDeclaredField("m");
         var3.setAccessible(true);
         return (Map<Class<?>, Object>)var3.get(var1);
      }
   }
}
