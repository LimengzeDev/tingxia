package com.google.android.gms.common.server.response;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.util.SparseArray;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.util.ArrayUtils;
import com.google.android.gms.common.util.Base64Utils;
import com.google.android.gms.common.util.JsonUtils;
import com.google.android.gms.common.util.MapUtils;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;

public class SafeParcelResponse extends FastSafeParcelableJsonResponse {
   public static final Creator<SafeParcelResponse> CREATOR = new zaq();
   private final int zaa;
   private final Parcel zab;
   private final int zac;
   private final zan zad;
   private final String zae;
   private int zaf;
   private int zag;

   SafeParcelResponse(int var1, Parcel var2, zan var3) {
      this.zaa = var1;
      this.zab = Preconditions.checkNotNull(var2);
      this.zac = 2;
      this.zad = var3;
      String var4;
      if (var3 == null) {
         var4 = null;
      } else {
         var4 = var3.zaa();
      }

      this.zae = var4;
      this.zaf = 2;
   }

   private SafeParcelResponse(SafeParcelable var1, zan var2, String var3) {
      this.zaa = 1;
      Parcel var4 = Parcel.obtain();
      this.zab = var4;
      var1.writeToParcel(var4, 0);
      this.zac = 1;
      this.zad = Preconditions.checkNotNull(var2);
      this.zae = Preconditions.checkNotNull(var3);
      this.zaf = 2;
   }

   public SafeParcelResponse(zan var1, String var2) {
      this.zaa = 1;
      this.zab = Parcel.obtain();
      this.zac = 0;
      this.zad = Preconditions.checkNotNull(var1);
      this.zae = Preconditions.checkNotNull(var2);
      this.zaf = 0;
   }

   public static <T extends FastJsonResponse & SafeParcelable> SafeParcelResponse from(T var0) {
      String var2 = Preconditions.checkNotNull(var0.getClass().getCanonicalName());
      zan var1 = new zan((java.lang.Class<? extends FastJsonResponse>)var0.getClass());
      zaF(var1, var0);
      var1.zac();
      var1.zad();
      return new SafeParcelResponse((SafeParcelable)var0, var1, var2);
   }

   private static void zaF(zan var0, FastJsonResponse var1) {
      java.lang.Class var3 = var1.getClass();
      if (!var0.zaf(var3)) {
         Map var2 = var1.getFieldMappings();
         var0.zae(var3, var2);
         Iterator var12 = var2.keySet().iterator();

         while (var12.hasNext()) {
            FastJsonResponse.Field var11 = (FastJsonResponse.Field)var2.get((String)var12.next());
            java.lang.Class var4 = var11.zag;
            if (var4 != null) {
               try {
                  zaF(var0, (FastJsonResponse)var4.newInstance());
               } catch (InstantiationException var5) {
                  String var9 = String.valueOf(Preconditions.checkNotNull(var11.zag).getCanonicalName());
                  String var10;
                  if (var9.length() != 0) {
                     var10 = "Could not instantiate an object of type ".concat(var9);
                  } else {
                     var10 = new String("Could not instantiate an object of type ");
                  }

                  throw new IllegalStateException(var10, var5);
               } catch (IllegalAccessException var6) {
                  String var7 = String.valueOf(Preconditions.checkNotNull(var11.zag).getCanonicalName());
                  String var8;
                  if (var7.length() != 0) {
                     var8 = "Could not access object of type ".concat(var7);
                  } else {
                     var8 = new String("Could not access object of type ");
                  }

                  throw new IllegalStateException(var8, var6);
               }
            }
         }
      }
   }

   private final void zaG(FastJsonResponse.Field<?, ?> var1) {
      if (var1.zaf != -1) {
         Parcel var3 = this.zab;
         if (var3 != null) {
            int var2 = this.zaf;
            if (var2 != 0) {
               if (var2 != 1) {
                  throw new IllegalStateException("Attempted to parse JSON with a SafeParcelResponse object that is already filled with data.");
               }
            } else {
               this.zag = SafeParcelWriter.beginObjectHeader(var3);
               this.zaf = 1;
            }
         } else {
            throw new IllegalStateException("Internal Parcel object is null.");
         }
      } else {
         throw new IllegalStateException("Field does not have a valid safe parcelable field id.");
      }
   }

   private final void zaH(StringBuilder var1, Map<String, FastJsonResponse.Field<?, ?>> var2, Parcel var3) {
      SparseArray var7 = new SparseArray();

      for (Entry var8 : var2.entrySet()) {
         var7.put(((FastJsonResponse.Field)var8.getValue()).getSafeParcelableFieldId(), var8);
      }

      var1.append('{');
      int var5 = SafeParcelReader.validateObjectHeader(var3);
      int var4 = 0;

      while (var3.dataPosition() < var5) {
         int var6 = SafeParcelReader.readHeader(var3);
         Entry var15 = (Entry)var7.get(SafeParcelReader.getFieldId(var6));
         if (var15 != null) {
            if (var4) {
               var1.append(",");
            }

            String var25 = (String)var15.getKey();
            FastJsonResponse.Field var16 = (FastJsonResponse.Field)var15.getValue();
            var1.append("\"");
            var1.append(var25);
            var1.append("\":");
            if (var16.zaj()) {
               var4 = var16.zac;
               switch (var4) {
                  case 0:
                     zaJ(var1, var16, zaD(var16, Integer.valueOf(SafeParcelReader.readInt(var3, var6))));
                     break;
                  case 1:
                     zaJ(var1, var16, zaD(var16, SafeParcelReader.createBigInteger(var3, var6)));
                     break;
                  case 2:
                     zaJ(var1, var16, zaD(var16, Long.valueOf(SafeParcelReader.readLong(var3, var6))));
                     break;
                  case 3:
                     zaJ(var1, var16, zaD(var16, Float.valueOf(SafeParcelReader.readFloat(var3, var6))));
                     break;
                  case 4:
                     zaJ(var1, var16, zaD(var16, Double.valueOf(SafeParcelReader.readDouble(var3, var6))));
                     break;
                  case 5:
                     zaJ(var1, var16, zaD(var16, SafeParcelReader.createBigDecimal(var3, var6)));
                     break;
                  case 6:
                     zaJ(var1, var16, zaD(var16, Boolean.valueOf(SafeParcelReader.readBoolean(var3, var6))));
                     break;
                  case 7:
                     zaJ(var1, var16, zaD(var16, SafeParcelReader.createString(var3, var6)));
                     break;
                  case 8:
                  case 9:
                     zaJ(var1, var16, zaD(var16, SafeParcelReader.createByteArray(var3, var6)));
                     break;
                  case 10:
                     Bundle var11 = SafeParcelReader.createBundle(var3, var6);
                     HashMap var30 = new HashMap();

                     for (String var10 : var11.keySet()) {
                        var30.put(var10, Preconditions.checkNotNull(var11.getString(var10)));
                     }

                     zaJ(var1, var16, zaD(var16, var30));
                     break;
                  case 11:
                     throw new IllegalArgumentException("Method does not accept concrete type.");
                  default:
                     var1 = new StringBuilder(36);
                     var1.append("Unknown field out type = ");
                     var1.append(var4);
                     throw new IllegalArgumentException(var1.toString());
               }
            } else if (!var16.zad) {
               switch (var16.zac) {
                  case 0:
                     var1.append(SafeParcelReader.readInt(var3, var6));
                     break;
                  case 1:
                     var1.append(SafeParcelReader.createBigInteger(var3, var6));
                     break;
                  case 2:
                     var1.append(SafeParcelReader.readLong(var3, var6));
                     break;
                  case 3:
                     var1.append(SafeParcelReader.readFloat(var3, var6));
                     break;
                  case 4:
                     var1.append(SafeParcelReader.readDouble(var3, var6));
                     break;
                  case 5:
                     var1.append(SafeParcelReader.createBigDecimal(var3, var6));
                     break;
                  case 6:
                     var1.append(SafeParcelReader.readBoolean(var3, var6));
                     break;
                  case 7:
                     String var20 = SafeParcelReader.createString(var3, var6);
                     var1.append("\"");
                     var1.append(JsonUtils.escapeString(var20));
                     var1.append("\"");
                     break;
                  case 8:
                     byte[] var19 = SafeParcelReader.createByteArray(var3, var6);
                     var1.append("\"");
                     var1.append(Base64Utils.encode(var19));
                     var1.append("\"");
                     break;
                  case 9:
                     byte[] var18 = SafeParcelReader.createByteArray(var3, var6);
                     var1.append("\"");
                     var1.append(Base64Utils.encodeUrlSafe(var18));
                     var1.append("\"");
                     break;
                  case 10:
                     Bundle var17 = SafeParcelReader.createBundle(var3, var6);
                     Set var28 = var17.keySet();
                     var1.append("{");
                     Iterator var29 = var28.iterator();

                     for (boolean var22 = true; var29.hasNext(); var22 = false) {
                        String var9 = (String)var29.next();
                        if (!var22) {
                           var1.append(",");
                        }

                        var1.append("\"");
                        var1.append(var9);
                        var1.append("\":\"");
                        var1.append(JsonUtils.escapeString(var17.getString(var9)));
                        var1.append("\"");
                     }

                     var1.append("}");
                     break;
                  case 11:
                     Parcel var27 = SafeParcelReader.createParcel(var3, var6);
                     var27.setDataPosition(0);
                     this.zaH(var1, var16.zah(), var27);
                     break;
                  default:
                     throw new IllegalStateException("Unknown field type out");
               }
            } else {
               var1.append("[");
               switch (var16.zac) {
                  case 0:
                     ArrayUtils.writeArray(var1, SafeParcelReader.createIntArray(var3, var6));
                     break;
                  case 1:
                     ArrayUtils.writeArray(var1, (BigInteger[])SafeParcelReader.createBigIntegerArray(var3, var6));
                     break;
                  case 2:
                     ArrayUtils.writeArray(var1, SafeParcelReader.createLongArray(var3, var6));
                     break;
                  case 3:
                     ArrayUtils.writeArray(var1, SafeParcelReader.createFloatArray(var3, var6));
                     break;
                  case 4:
                     ArrayUtils.writeArray(var1, SafeParcelReader.createDoubleArray(var3, var6));
                     break;
                  case 5:
                     ArrayUtils.writeArray(var1, (BigDecimal[])SafeParcelReader.createBigDecimalArray(var3, var6));
                     break;
                  case 6:
                     ArrayUtils.writeArray(var1, SafeParcelReader.createBooleanArray(var3, var6));
                     break;
                  case 7:
                     ArrayUtils.writeStringArray(var1, SafeParcelReader.createStringArray(var3, var6));
                     break;
                  case 8:
                  case 9:
                  case 10:
                     throw new UnsupportedOperationException("List of type BASE64, BASE64_URL_SAFE, or STRING_MAP is not supported");
                  case 11:
                     Parcel[] var26 = SafeParcelReader.createParcelArray(var3, var6);
                     var6 = var26.length;

                     for (int var21 = 0; var21 < var6; var21++) {
                        if (var21 > 0) {
                           var1.append(",");
                        }

                        var26[var21].setDataPosition(0);
                        this.zaH(var1, var16.zah(), var26[var21]);
                     }
                     break;
                  default:
                     throw new IllegalStateException("Unknown field type out.");
               }

               var1.append("]");
            }

            var4 = 1;
         }
      }

      if (var3.dataPosition() == var5) {
         var1.append('}');
      } else {
         var1 = new StringBuilder(37);
         var1.append("Overread allowed size end=");
         var1.append(var5);
         throw new SafeParcelReader.ParseException(var1.toString(), var3);
      }
   }

   private static final void zaI(StringBuilder var0, int var1, Object var2) {
      switch (var1) {
         case 0:
         case 1:
         case 2:
         case 3:
         case 4:
         case 5:
         case 6:
            var0.append(var2);
            return;
         case 7:
            var0.append("\"");
            var0.append(JsonUtils.escapeString(Preconditions.checkNotNull(var2).toString()));
            var0.append("\"");
            return;
         case 8:
            var0.append("\"");
            var0.append(Base64Utils.encode((byte[])var2));
            var0.append("\"");
            return;
         case 9:
            var0.append("\"");
            var0.append(Base64Utils.encodeUrlSafe((byte[])var2));
            var0.append("\"");
            return;
         case 10:
            MapUtils.writeStringMapToJson(var0, Preconditions.checkNotNull((HashMap<String, String>)var2));
            return;
         case 11:
            throw new IllegalArgumentException("Method does not accept concrete type.");
         default:
            var0 = new StringBuilder(26);
            var0.append("Unknown type = ");
            var0.append(var1);
            throw new IllegalArgumentException(var0.toString());
      }
   }

   private static final void zaJ(StringBuilder var0, FastJsonResponse.Field<?, ?> var1, Object var2) {
      if (var1.zab) {
         var2 = var2;
         var0.append("[");
         int var4 = var2.size();

         for (int var3 = 0; var3 < var4; var3++) {
            if (var3 != 0) {
               var0.append(",");
            }

            zaI(var0, var1.zaa, var2.get(var3));
         }

         var0.append("]");
      } else {
         zaI(var0, var1.zaa, var2);
      }
   }

   @Override
   public final <T extends FastJsonResponse> void addConcreteTypeArrayInternal(FastJsonResponse.Field var1, String var2, ArrayList<T> var3) {
      this.zaG(var1);
      ArrayList var6 = new ArrayList();
      Preconditions.checkNotNull(var3).size();
      int var5 = var3.size();

      for (int var4 = 0; var4 < var5; var4++) {
         var6.add(((SafeParcelResponse)((FastJsonResponse)var3.get(var4))).zaE());
      }

      SafeParcelWriter.writeParcelList(this.zab, var1.getSafeParcelableFieldId(), var6, true);
   }

   @Override
   public final <T extends FastJsonResponse> void addConcreteTypeInternal(FastJsonResponse.Field var1, String var2, T var3) {
      this.zaG(var1);
      Parcel var4 = ((SafeParcelResponse)var3).zaE();
      SafeParcelWriter.writeParcel(this.zab, var1.getSafeParcelableFieldId(), var4, true);
   }

   @Override
   public final Map<String, FastJsonResponse.Field<?, ?>> getFieldMappings() {
      zan var1 = this.zad;
      return var1 == null ? null : var1.zab(Preconditions.checkNotNull(this.zae));
   }

   @Override
   public final Object getValueObject(String var1) {
      throw new UnsupportedOperationException("Converting to JSON does not require this method.");
   }

   @Override
   public final boolean isPrimitiveFieldSet(String var1) {
      throw new UnsupportedOperationException("Converting to JSON does not require this method.");
   }

   @Override
   protected final void setBooleanInternal(FastJsonResponse.Field<?, ?> var1, String var2, boolean var3) {
      this.zaG(var1);
      SafeParcelWriter.writeBoolean(this.zab, var1.getSafeParcelableFieldId(), var3);
   }

   @Override
   protected final void setDecodedBytesInternal(FastJsonResponse.Field<?, ?> var1, String var2, byte[] var3) {
      this.zaG(var1);
      SafeParcelWriter.writeByteArray(this.zab, var1.getSafeParcelableFieldId(), var3, true);
   }

   @Override
   protected final void setIntegerInternal(FastJsonResponse.Field<?, ?> var1, String var2, int var3) {
      this.zaG(var1);
      SafeParcelWriter.writeInt(this.zab, var1.getSafeParcelableFieldId(), var3);
   }

   @Override
   protected final void setLongInternal(FastJsonResponse.Field<?, ?> var1, String var2, long var3) {
      this.zaG(var1);
      SafeParcelWriter.writeLong(this.zab, var1.getSafeParcelableFieldId(), var3);
   }

   @Override
   protected final void setStringInternal(FastJsonResponse.Field<?, ?> var1, String var2, String var3) {
      this.zaG(var1);
      SafeParcelWriter.writeString(this.zab, var1.getSafeParcelableFieldId(), var3, true);
   }

   @Override
   protected final void setStringMapInternal(FastJsonResponse.Field<?, ?> var1, String var2, Map<String, String> var3) {
      this.zaG(var1);
      Bundle var4 = new Bundle();

      for (String var6 : Preconditions.checkNotNull(var3).keySet()) {
         var4.putString(var6, (String)var3.get(var6));
      }

      SafeParcelWriter.writeBundle(this.zab, var1.getSafeParcelableFieldId(), var4, true);
   }

   @Override
   protected final void setStringsInternal(FastJsonResponse.Field<?, ?> var1, String var2, ArrayList<String> var3) {
      this.zaG(var1);
      int var5 = Preconditions.checkNotNull(var3).size();
      String[] var6 = new String[var5];

      for (int var4 = 0; var4 < var5; var4++) {
         var6[var4] = (String)var3.get(var4);
      }

      SafeParcelWriter.writeStringArray(this.zab, var1.getSafeParcelableFieldId(), var6, true);
   }

   @Override
   public final String toString() {
      Preconditions.checkNotNull(this.zad, "Cannot convert to JSON on client side.");
      Parcel var1 = this.zaE();
      var1.setDataPosition(0);
      StringBuilder var2 = new StringBuilder(100);
      this.zaH(var2, Preconditions.checkNotNull(this.zad.zab(Preconditions.checkNotNull(this.zae))), var1);
      return var2.toString();
   }

   public final void writeToParcel(Parcel var1, int var2) {
      int var3 = SafeParcelWriter.beginObjectHeader(var1);
      SafeParcelWriter.writeInt(var1, 1, this.zaa);
      SafeParcelWriter.writeParcel(var1, 2, this.zaE(), false);
      int var4 = this.zac;
      zan var5;
      if (var4 != 0) {
         if (var4 != 1) {
            var5 = this.zad;
         } else {
            var5 = this.zad;
         }
      } else {
         var5 = null;
      }

      SafeParcelWriter.writeParcelable(var1, 3, var5, var2, false);
      SafeParcelWriter.finishObjectHeader(var1, var3);
   }

   public final Parcel zaE() {
      int var1 = this.zaf;
      if (var1 != 0) {
         if (var1 == 1) {
            SafeParcelWriter.finishObjectHeader(this.zab, this.zag);
            this.zaf = 2;
         }
      } else {
         var1 = SafeParcelWriter.beginObjectHeader(this.zab);
         this.zag = var1;
         SafeParcelWriter.finishObjectHeader(this.zab, var1);
         this.zaf = 2;
      }

      return this.zab;
   }

   @Override
   protected final void zab(FastJsonResponse.Field<?, ?> var1, String var2, BigDecimal var3) {
      this.zaG(var1);
      SafeParcelWriter.writeBigDecimal(this.zab, var1.getSafeParcelableFieldId(), var3, true);
   }

   @Override
   protected final void zad(FastJsonResponse.Field<?, ?> var1, String var2, ArrayList<BigDecimal> var3) {
      this.zaG(var1);
      int var5 = Preconditions.checkNotNull(var3).size();
      BigDecimal[] var6 = new BigDecimal[var5];

      for (int var4 = 0; var4 < var5; var4++) {
         var6[var4] = (BigDecimal)var3.get(var4);
      }

      SafeParcelWriter.writeBigDecimalArray(this.zab, var1.getSafeParcelableFieldId(), var6, true);
   }

   @Override
   protected final void zaf(FastJsonResponse.Field<?, ?> var1, String var2, BigInteger var3) {
      this.zaG(var1);
      SafeParcelWriter.writeBigInteger(this.zab, var1.getSafeParcelableFieldId(), var3, true);
   }

   @Override
   protected final void zah(FastJsonResponse.Field<?, ?> var1, String var2, ArrayList<BigInteger> var3) {
      this.zaG(var1);
      int var5 = Preconditions.checkNotNull(var3).size();
      BigInteger[] var6 = new BigInteger[var5];

      for (int var4 = 0; var4 < var5; var4++) {
         var6[var4] = (BigInteger)var3.get(var4);
      }

      SafeParcelWriter.writeBigIntegerArray(this.zab, var1.getSafeParcelableFieldId(), var6, true);
   }

   @Override
   protected final void zak(FastJsonResponse.Field<?, ?> var1, String var2, ArrayList<Boolean> var3) {
      this.zaG(var1);
      int var5 = Preconditions.checkNotNull(var3).size();
      boolean[] var6 = new boolean[var5];

      for (int var4 = 0; var4 < var5; var4++) {
         var6[var4] = (Boolean)var3.get(var4);
      }

      SafeParcelWriter.writeBooleanArray(this.zab, var1.getSafeParcelableFieldId(), var6, true);
   }

   @Override
   protected final void zan(FastJsonResponse.Field<?, ?> var1, String var2, double var3) {
      this.zaG(var1);
      SafeParcelWriter.writeDouble(this.zab, var1.getSafeParcelableFieldId(), var3);
   }

   @Override
   protected final void zap(FastJsonResponse.Field<?, ?> var1, String var2, ArrayList<Double> var3) {
      this.zaG(var1);
      int var5 = Preconditions.checkNotNull(var3).size();
      double[] var6 = new double[var5];

      for (int var4 = 0; var4 < var5; var4++) {
         var6[var4] = (Double)var3.get(var4);
      }

      SafeParcelWriter.writeDoubleArray(this.zab, var1.getSafeParcelableFieldId(), var6, true);
   }

   @Override
   protected final void zar(FastJsonResponse.Field<?, ?> var1, String var2, float var3) {
      this.zaG(var1);
      SafeParcelWriter.writeFloat(this.zab, var1.getSafeParcelableFieldId(), var3);
   }

   @Override
   protected final void zat(FastJsonResponse.Field<?, ?> var1, String var2, ArrayList<Float> var3) {
      this.zaG(var1);
      int var5 = Preconditions.checkNotNull(var3).size();
      float[] var6 = new float[var5];

      for (int var4 = 0; var4 < var5; var4++) {
         var6[var4] = (Float)var3.get(var4);
      }

      SafeParcelWriter.writeFloatArray(this.zab, var1.getSafeParcelableFieldId(), var6, true);
   }

   @Override
   protected final void zaw(FastJsonResponse.Field<?, ?> var1, String var2, ArrayList<Integer> var3) {
      this.zaG(var1);
      int var5 = Preconditions.checkNotNull(var3).size();
      int[] var6 = new int[var5];

      for (int var4 = 0; var4 < var5; var4++) {
         var6[var4] = (Integer)var3.get(var4);
      }

      SafeParcelWriter.writeIntArray(this.zab, var1.getSafeParcelableFieldId(), var6, true);
   }

   @Override
   protected final void zaz(FastJsonResponse.Field<?, ?> var1, String var2, ArrayList<Long> var3) {
      this.zaG(var1);
      int var5 = Preconditions.checkNotNull(var3).size();
      long[] var6 = new long[var5];

      for (int var4 = 0; var4 < var5; var4++) {
         var6[var4] = (Long)var3.get(var4);
      }

      SafeParcelWriter.writeLongArray(this.zab, var1.getSafeParcelableFieldId(), var6, true);
   }
}
