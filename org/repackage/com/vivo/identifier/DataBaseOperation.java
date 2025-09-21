package org.repackage.com.vivo.identifier;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.util.Log;

public class DataBaseOperation {
   private static final String a = "VMS_IDLG_SDK_DB";
   private static final String b = "content://com.vivo.vms.IdProvider/IdentifierId";
   private static final String c = "value";
   private static final String d = "OAID";
   private static final String e = "AAID";
   private static final String f = "VAID";
   private static final String g = "OAIDSTATUS";
   private static final int h = 0;
   private static final int i = 1;
   private static final int j = 2;
   private static final int k = 4;
   private Context l;

   public DataBaseOperation(Context var1) {
      this.l = var1;
   }

   public String a(int var1, String var2) {
      Object var3 = null;
      Object var4 = null;
      Uri var6;
      if (var1 != 0) {
         if (var1 != 1) {
            if (var1 != 2) {
               if (var1 != 4) {
                  var6 = null;
               } else {
                  var6 = Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/OAIDSTATUS");
               }
            } else {
               StringBuilder var5 = new StringBuilder();
               var5.append("content://com.vivo.vms.IdProvider/IdentifierId/AAID_");
               var5.append(var2);
               var6 = Uri.parse(var5.toString());
            }
         } else {
            StringBuilder var8 = new StringBuilder();
            var8.append("content://com.vivo.vms.IdProvider/IdentifierId/VAID_");
            var8.append(var2);
            var6 = Uri.parse(var8.toString());
         }
      } else {
         var6 = Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/OAID");
      }

      Cursor var9 = this.l.getContentResolver().query(var6, null, null, null, null);
      if (var9 != null) {
         var2 = (String)var4;
         if (var9.moveToNext()) {
            var2 = var9.getString(var9.getColumnIndex("value"));
         }

         var9.close();
      } else {
         Log.d("VMS_IDLG_SDK_DB", "return cursor is null,return");
         var2 = (String)var3;
      }

      return var2;
   }
}
