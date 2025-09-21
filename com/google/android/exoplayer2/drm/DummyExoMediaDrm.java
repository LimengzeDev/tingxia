package com.google.android.exoplayer2.drm;

import android.media.MediaDrmException;
import android.os.PersistableBundle;
import com.google.android.exoplayer2.decoder.CryptoConfig;
import com.google.android.exoplayer2.util.Util;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DummyExoMediaDrm implements ExoMediaDrm {
   public static DummyExoMediaDrm getInstance() {
      return new DummyExoMediaDrm();
   }

   @Override
   public void acquire() {
   }

   @Override
   public void closeSession(byte[] var1) {
   }

   @Override
   public CryptoConfig createCryptoConfig(byte[] var1) {
      throw new IllegalStateException();
   }

   @Override
   public int getCryptoType() {
      return 1;
   }

   @Override
   public ExoMediaDrm.KeyRequest getKeyRequest(byte[] var1, List<DrmInitData.SchemeData> var2, int var3, HashMap<String, String> var4) {
      throw new IllegalStateException();
   }

   @Override
   public PersistableBundle getMetrics() {
      return null;
   }

   @Override
   public byte[] getPropertyByteArray(String var1) {
      return Util.EMPTY_BYTE_ARRAY;
   }

   @Override
   public String getPropertyString(String var1) {
      return "";
   }

   @Override
   public ExoMediaDrm.ProvisionRequest getProvisionRequest() {
      throw new IllegalStateException();
   }

   @Override
   public byte[] openSession() throws MediaDrmException {
      throw new MediaDrmException("Attempting to open a session using a dummy ExoMediaDrm.");
   }

   @Override
   public byte[] provideKeyResponse(byte[] var1, byte[] var2) {
      throw new IllegalStateException();
   }

   @Override
   public void provideProvisionResponse(byte[] var1) {
      throw new IllegalStateException();
   }

   @Override
   public Map<String, String> queryKeyStatus(byte[] var1) {
      throw new IllegalStateException();
   }

   @Override
   public void release() {
   }

   @Override
   public boolean requiresSecureDecoder(byte[] var1, String var2) {
      throw new IllegalStateException();
   }

   @Override
   public void restoreKeys(byte[] var1, byte[] var2) {
      throw new IllegalStateException();
   }

   @Override
   public void setOnEventListener(ExoMediaDrm.OnEventListener var1) {
   }

   @Override
   public void setOnExpirationUpdateListener(ExoMediaDrm.OnExpirationUpdateListener var1) {
   }

   @Override
   public void setOnKeyStatusChangeListener(ExoMediaDrm.OnKeyStatusChangeListener var1) {
   }

   @Override
   public void setPropertyByteArray(String var1, byte[] var2) {
   }

   @Override
   public void setPropertyString(String var1, String var2) {
   }
}
