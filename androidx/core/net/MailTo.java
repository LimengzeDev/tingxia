package androidx.core.net;

import android.net.Uri;
import androidx.core.util.Preconditions;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;

public final class MailTo {
   private static final String BCC = "bcc";
   private static final String BODY = "body";
   private static final String CC = "cc";
   private static final String MAILTO = "mailto";
   public static final String MAILTO_SCHEME = "mailto:";
   private static final String SUBJECT = "subject";
   private static final String TO = "to";
   private HashMap<String, String> mHeaders = new HashMap<>();

   private MailTo() {
   }

   public static boolean isMailTo(Uri var0) {
      boolean var1;
      if (var0 != null && "mailto".equals(var0.getScheme())) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static boolean isMailTo(String var0) {
      boolean var1;
      if (var0 != null && var0.startsWith("mailto:")) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static MailTo parse(Uri var0) throws ParseException {
      return parse(var0.toString());
   }

   public static MailTo parse(String var0) throws ParseException {
      Preconditions.checkNotNull(var0);
      if (!isMailTo(var0)) {
         throw new ParseException("Not a mailto scheme");
      } else {
         int var1 = var0.indexOf(35);
         String var3 = var0;
         if (var1 != -1) {
            var3 = var0.substring(0, var1);
         }

         var1 = var3.indexOf(63);
         if (var1 == -1) {
            var0 = Uri.decode(var3.substring(7));
            var3 = null;
         } else {
            var0 = Uri.decode(var3.substring(7, var1));
            var3 = var3.substring(var1 + 1);
         }

         MailTo var4 = new MailTo();
         if (var3 != null) {
            String[] var6 = var3.split("&");
            int var2 = var6.length;

            for (int var9 = 0; var9 < var2; var9++) {
               String[] var11 = var6[var9].split("=", 2);
               if (var11.length != 0) {
                  String var5 = Uri.decode(var11[0]).toLowerCase(Locale.ROOT);
                  if (var11.length > 1) {
                     var3 = Uri.decode(var11[1]);
                  } else {
                     var3 = null;
                  }

                  var4.mHeaders.put(var5, var3);
               }
            }
         }

         String var15 = var4.getTo();
         var3 = var0;
         if (var15 != null) {
            StringBuilder var14 = new StringBuilder();
            var14.append(var0);
            var14.append(", ");
            var14.append(var15);
            var3 = var14.toString();
         }

         var4.mHeaders.put("to", var3);
         return var4;
      }
   }

   public String getBcc() {
      return this.mHeaders.get("bcc");
   }

   public String getBody() {
      return this.mHeaders.get("body");
   }

   public String getCc() {
      return this.mHeaders.get("cc");
   }

   public Map<String, String> getHeaders() {
      return this.mHeaders;
   }

   public String getSubject() {
      return this.mHeaders.get("subject");
   }

   public String getTo() {
      return this.mHeaders.get("to");
   }

   @Override
   public String toString() {
      StringBuilder var2 = new StringBuilder("mailto:");
      var2.append('?');

      for (Entry var3 : this.mHeaders.entrySet()) {
         var2.append(Uri.encode((String)var3.getKey()));
         var2.append('=');
         var2.append(Uri.encode((String)var3.getValue()));
         var2.append('&');
      }

      return var2.toString();
   }
}
