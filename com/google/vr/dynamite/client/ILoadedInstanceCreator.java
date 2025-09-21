package com.google.vr.dynamite.client;

import android.os.IInterface;
import android.os.RemoteException;

public interface ILoadedInstanceCreator extends IInterface {
   INativeLibraryLoader newNativeLibraryLoader(IObjectWrapper var1, IObjectWrapper var2) throws RemoteException;
}
