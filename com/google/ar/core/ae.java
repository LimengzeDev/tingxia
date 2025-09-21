package com.google.ar.core;

import com.google.ar.core.exceptions.AnchorNotSupportedForHostingException;
import com.google.ar.core.exceptions.CameraNotAvailableException;
import com.google.ar.core.exceptions.CloudAnchorsNotConfiguredException;
import com.google.ar.core.exceptions.DataInvalidFormatException;
import com.google.ar.core.exceptions.DataUnsupportedVersionException;
import com.google.ar.core.exceptions.DeadlineExceededException;
import com.google.ar.core.exceptions.FatalException;
import com.google.ar.core.exceptions.ImageInsufficientQualityException;
import com.google.ar.core.exceptions.MetadataNotFoundException;
import com.google.ar.core.exceptions.MissingGlContextException;
import com.google.ar.core.exceptions.NotTrackingException;
import com.google.ar.core.exceptions.NotYetAvailableException;
import com.google.ar.core.exceptions.PlaybackFailedException;
import com.google.ar.core.exceptions.RecordingFailedException;
import com.google.ar.core.exceptions.ResourceExhaustedException;
import com.google.ar.core.exceptions.SessionNotPausedException;
import com.google.ar.core.exceptions.SessionPausedException;
import com.google.ar.core.exceptions.SessionUnsupportedException;
import com.google.ar.core.exceptions.TextureNotSetException;
import com.google.ar.core.exceptions.UnavailableApkTooOldException;
import com.google.ar.core.exceptions.UnavailableArcoreNotInstalledException;
import com.google.ar.core.exceptions.UnavailableDeviceNotCompatibleException;
import com.google.ar.core.exceptions.UnavailableSdkTooOldException;
import com.google.ar.core.exceptions.UnavailableUserDeclinedInstallationException;
import com.google.ar.core.exceptions.UnsupportedConfigurationException;

enum ae {
   A,
   B,
   C,
   D,
   a,
   b,
   c,
   d,
   e,
   f,
   g,
   h,
   i,
   j,
   k,
   l,
   m,
   n,
   o,
   p,
   q,
   r,
   s,
   t,
   u,
   v,
   w,
   x,
   y,
   z;

   private static final ae[] H;
   final int E;
   final Class F;
   final String G;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      ae var29 = new ae(0, null);
      a = var29;
      ae var26 = new ae(-1, IllegalArgumentException.class);
      b = var26;
      ae var28 = new ae(-2, FatalException.class);
      c = var28;
      ae var0 = new ae(-3, SessionPausedException.class);
      d = var0;
      ae var14 = new ae(-4, SessionNotPausedException.class);
      e = var14;
      ae var12 = new ae(-5, NotTrackingException.class);
      f = var12;
      ae var4 = new ae(-6, TextureNotSetException.class);
      g = var4;
      ae var22 = new ae(-7, MissingGlContextException.class);
      h = var22;
      ae var16 = new ae(-8, UnsupportedConfigurationException.class);
      i = var16;
      ae var27 = new ae(-9, SecurityException.class, "Camera permission is not granted");
      j = var27;
      ae var7 = new ae(-10, DeadlineExceededException.class);
      k = var7;
      ae var11 = new ae(-11, ResourceExhaustedException.class);
      l = var11;
      ae var6 = new ae(-12, NotYetAvailableException.class);
      m = var6;
      ae var1 = new ae(-13, CameraNotAvailableException.class);
      n = var1;
      ae var13 = new ae(-16, AnchorNotSupportedForHostingException.class);
      o = var13;
      ae var3 = new ae(-17, ImageInsufficientQualityException.class);
      p = var3;
      ae var8 = new ae(-18, DataInvalidFormatException.class);
      q = var8;
      ae var25 = new ae(-19, DataUnsupportedVersionException.class);
      r = var25;
      ae var15 = new ae(-20, IllegalStateException.class);
      s = var15;
      ae var10 = new ae(-23, RecordingFailedException.class);
      t = var10;
      ae var23 = new ae(-24, PlaybackFailedException.class);
      u = var23;
      ae var19 = new ae(-25, SessionUnsupportedException.class);
      v = var19;
      ae var9 = new ae(-26, MetadataNotFoundException.class);
      w = var9;
      ae var18 = new ae(-14, CloudAnchorsNotConfiguredException.class);
      x = var18;
      ae var21 = new ae(-15, SecurityException.class, "Internet permission is not granted");
      y = var21;
      ae var2 = new ae(-100, UnavailableArcoreNotInstalledException.class);
      z = var2;
      ae var5 = new ae(-101, UnavailableDeviceNotCompatibleException.class);
      A = var5;
      ae var17 = new ae(-103, UnavailableApkTooOldException.class);
      B = var17;
      ae var24 = new ae(-104, UnavailableSdkTooOldException.class);
      C = var24;
      ae var20 = new ae(-105, UnavailableUserDeclinedInstallationException.class);
      D = var20;
      H = new ae[]{
         var29,
         var26,
         var28,
         var0,
         var14,
         var12,
         var4,
         var22,
         var16,
         var27,
         var7,
         var11,
         var6,
         var1,
         var13,
         var3,
         var8,
         var25,
         var15,
         var10,
         var23,
         var19,
         var9,
         var18,
         var21,
         var2,
         var5,
         var17,
         var24,
         var20
      };
   }

   private ae(int var3, Class var4) {
      this(var3, var4, null);
   }

   private ae(int var3, Class var4, String var5) {
      this.E = var3;
      this.F = var4;
      this.G = var5;
   }
}
