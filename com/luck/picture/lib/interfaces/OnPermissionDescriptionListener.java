package com.luck.picture.lib.interfaces;

import androidx.fragment.app.Fragment;

public interface OnPermissionDescriptionListener {
   void onDismiss(Fragment var1);

   void onPermissionDescription(Fragment var1, String[] var2);
}
