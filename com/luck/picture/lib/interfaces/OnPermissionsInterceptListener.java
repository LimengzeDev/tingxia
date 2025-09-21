package com.luck.picture.lib.interfaces;

import androidx.fragment.app.Fragment;

public interface OnPermissionsInterceptListener {
   boolean hasPermissions(Fragment var1, String[] var2);

   void requestPermission(Fragment var1, String[] var2, OnRequestPermissionListener var3);
}
