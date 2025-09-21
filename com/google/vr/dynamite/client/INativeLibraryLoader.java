package com.google.vr.dynamite.client;

import android.os.IInterface;
import android.os.RemoteException;

public interface INativeLibraryLoader extends IInterface {
   int checkVersion(String var1) throws RemoteException;

   long initializeAndLoadNativeLibrary(String var1) throws RemoteException;
}
