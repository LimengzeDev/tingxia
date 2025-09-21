package org.repackage.com.vivo.identifier;

import android.database.ContentObserver;
import android.util.Log;

public class IdentifierIdObserver extends ContentObserver {
   private static final String a = "VMS_IDLG_SDK_Observer";
   private String b;
   private int c;
   private IdentifierIdClient d;

   public IdentifierIdObserver(IdentifierIdClient var1, int var2, String var3) {
      super(null);
      this.d = var1;
      this.c = var2;
      this.b = var3;
   }

   public void onChange(boolean var1) {
      IdentifierIdClient var2 = this.d;
      if (var2 != null) {
         var2.a(this.c, this.b);
      } else {
         Log.e("VMS_IDLG_SDK_Observer", "mIdentifierIdClient is null");
      }
   }
}
