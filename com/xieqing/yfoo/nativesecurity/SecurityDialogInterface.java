package com.xieqing.yfoo.nativesecurity;

import android.content.DialogInterface;
import android.content.DialogInterface.OnClickListener;
import com.nmmedit.protect.NativeUtil;

public class SecurityDialogInterface implements OnClickListener {
   private long ptr;

   static {
      NativeUtil.classes2Init0(228);
   }

   public SecurityDialogInterface(long var1) {
      this.ptr = var1;
   }

   public native void onClick(DialogInterface var1, int var2);
}
