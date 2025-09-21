package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.util.Base64Utils;
import com.google.android.gms.common.util.JsonUtils;
import com.google.android.gms.common.util.MapUtils;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public abstract class FastJsonResponse {
   protected static final <O, I> I zaD(FastJsonResponse.Field<I, O> var0, Object var1) {
      return (I)(var0.zak != null ? var0.zaf(var1) : var1);
   }

   private final <I, O> void zaE(FastJsonResponse.Field<I, O> var1, I var2) {
      String var4 = var1.zae;
      var2 = var1.zae(var2);
      int var3 = var1.zac;
      switch (var3) {
         case 0:
            if (var2 != null) {
               this.setIntegerInternal(var1, var4, (Integer)var2);
               return;
            }

            zaG(var4);
            return;
         case 1:
            this.zaf(var1, var4, (BigInteger)var2);
            return;
         case 2:
            if (var2 != null) {
               this.setLongInternal(var1, var4, (Long)var2);
               return;
            }

            zaG(var4);
            return;
         case 3:
         default:
            StringBuilder var5 = new StringBuilder(44);
            var5.append("Unsupported type for conversion: ");
            var5.append(var3);
            throw new IllegalStateException(var5.toString());
         case 4:
            if (var2 != null) {
               this.zan(var1, var4, (Double)var2);
               return;
            }

            zaG(var4);
            return;
         case 5:
            this.zab(var1, var4, (BigDecimal)var2);
            return;
         case 6:
            if (var2 != null) {
               this.setBooleanInternal(var1, var4, (Boolean)var2);
               return;
            }

            zaG(var4);
            return;
         case 7:
            this.setStringInternal(var1, var4, (String)var2);
            return;
         case 8:
         case 9:
            if (var2 != null) {
               this.setDecodedBytesInternal(var1, var4, (byte[])var2);
            } else {
               zaG(var4);
            }
      }
   }

   private static final void zaF(StringBuilder var0, FastJsonResponse.Field var1, Object var2) {
      int var3 = var1.zaa;
      if (var3 != 11) {
         if (var3 == 7) {
            var0.append("\"");
            var0.append(JsonUtils.escapeString((String)var2));
            var0.append("\"");
         } else {
            var0.append(var2);
         }
      } else {
         Class var4 = var1.zag;
         Preconditions.checkNotNull(var4);
         var0.append(((FastJsonResponse)var4.cast(var2)).toString());
      }
   }

   private static final <O> void zaG(String var0) {
      if (Log.isLoggable("FastJsonResponse", 6)) {
         StringBuilder var1 = new StringBuilder(String.valueOf(var0).length() + 58);
         var1.append("Output field (");
         var1.append(var0);
         var1.append(") has a null value, but expected a primitive");
         Log.e("FastJsonResponse", var1.toString());
      }
   }

   public <T extends FastJsonResponse> void addConcreteTypeArrayInternal(FastJsonResponse.Field var1, String var2, ArrayList<T> var3) {
      throw new UnsupportedOperationException("Concrete type array not supported");
   }

   public <T extends FastJsonResponse> void addConcreteTypeInternal(FastJsonResponse.Field var1, String var2, T var3) {
      throw new UnsupportedOperationException("Concrete type not supported");
   }

   public abstract Map<String, FastJsonResponse.Field<?, ?>> getFieldMappings();

   protected Object getFieldValue(FastJsonResponse.Field var1) {
      String var5 = var1.zae;
      if (var1.zag != null) {
         boolean var4;
         if (this.getValueObject(var5) == null) {
            var4 = true;
         } else {
            var4 = false;
         }

         Preconditions.checkState(var4, "Concrete field shouldn't be value object: %s", var1.zae);
         var4 = var1.zad;

         try {
            char var2 = Character.toUpperCase(var5.charAt(0));
            String var7 = var5.substring(1);
            int var3 = String.valueOf(var7).length();
            StringBuilder var9 = new StringBuilder(var3 + 4);
            var9.append("get");
            var9.append(var2);
            var9.append(var7);
            return this.getClass().getMethod(var9.toString()).invoke(this);
         } catch (Exception var6) {
            throw new RuntimeException(var6);
         }
      } else {
         return this.getValueObject(var5);
      }
   }

   protected abstract Object getValueObject(String var1);

   protected boolean isFieldSet(FastJsonResponse.Field var1) {
      if (var1.zac == 11) {
         boolean var2 = var1.zad;
         String var3 = var1.zae;
         UnsupportedOperationException var4 = new UnsupportedOperationException;
         if (var2) {
            var4./* $VF: Unable to resugar constructor */<init>("Concrete type arrays not supported");
            throw var4;
         } else {
            var4./* $VF: Unable to resugar constructor */<init>("Concrete types not supported");
            throw var4;
         }
      } else {
         return this.isPrimitiveFieldSet(var1.zae);
      }
   }

   protected abstract boolean isPrimitiveFieldSet(String var1);

   protected void setBooleanInternal(FastJsonResponse.Field<?, ?> var1, String var2, boolean var3) {
      throw new UnsupportedOperationException("Boolean not supported");
   }

   protected void setDecodedBytesInternal(FastJsonResponse.Field<?, ?> var1, String var2, byte[] var3) {
      throw new UnsupportedOperationException("byte[] not supported");
   }

   protected void setIntegerInternal(FastJsonResponse.Field<?, ?> var1, String var2, int var3) {
      throw new UnsupportedOperationException("Integer not supported");
   }

   protected void setLongInternal(FastJsonResponse.Field<?, ?> var1, String var2, long var3) {
      throw new UnsupportedOperationException("Long not supported");
   }

   protected void setStringInternal(FastJsonResponse.Field<?, ?> var1, String var2, String var3) {
      throw new UnsupportedOperationException("String not supported");
   }

   protected void setStringMapInternal(FastJsonResponse.Field<?, ?> var1, String var2, Map<String, String> var3) {
      throw new UnsupportedOperationException("String map not supported");
   }

   protected void setStringsInternal(FastJsonResponse.Field<?, ?> var1, String var2, ArrayList<String> var3) {
      throw new UnsupportedOperationException("String list not supported");
   }

   @Override
   public String toString() {
      Map var4 = this.getFieldMappings();
      StringBuilder var3 = new StringBuilder(100);

      for (String var8 : var4.keySet()) {
         FastJsonResponse.Field var5 = (FastJsonResponse.Field)var4.get(var8);
         if (this.isFieldSet(var5)) {
            ArrayList var7 = zaD(var5, this.getFieldValue(var5));
            if (var3.length() == 0) {
               var3.append("{");
            } else {
               var3.append(",");
            }

            var3.append("\"");
            var3.append(var8);
            var3.append("\":");
            if (var7 == null) {
               var3.append("null");
            } else {
               int var1;
               int var2;
               switch (var5.zac) {
                  case 8:
                     var3.append("\"");
                     var3.append(Base64Utils.encode((byte[])var7));
                     var3.append("\"");
                     continue;
                  case 9:
                     var3.append("\"");
                     var3.append(Base64Utils.encodeUrlSafe((byte[])var7));
                     var3.append("\"");
                     continue;
                  case 10:
                     MapUtils.writeStringMapToJson(var3, (HashMap<String, String>)var7);
                     continue;
                  default:
                     if (!var5.zab) {
                        zaF(var3, var5, var7);
                        continue;
                     }

                     var7 = var7;
                     var3.append("[");
                     var2 = var7.size();
                     var1 = 0;
               }

               for (; var1 < var2; var1++) {
                  if (var1 > 0) {
                     var3.append(",");
                  }

                  var8 = (String)var7.get(var1);
                  if (var8 != null) {
                     zaF(var3, var5, var8);
                  }
               }

               var3.append("]");
            }
         }
      }

      if (var3.length() > 0) {
         var3.append("}");
      } else {
         var3.append("{}");
      }

      return var3.toString();
   }

   public final <O> void zaA(FastJsonResponse.Field<String, O> var1, String var2) {
      if (var1.zak != null) {
         this.zaE(var1, var2);
      } else {
         this.setStringInternal(var1, var1.zae, var2);
      }
   }

   public final <O> void zaB(FastJsonResponse.Field<Map<String, String>, O> var1, Map<String, String> var2) {
      if (var1.zak != null) {
         this.zaE(var1, var2);
      } else {
         this.setStringMapInternal(var1, var1.zae, var2);
      }
   }

   public final <O> void zaC(FastJsonResponse.Field<ArrayList<String>, O> var1, ArrayList<String> var2) {
      if (var1.zak != null) {
         this.zaE(var1, var2);
      } else {
         this.setStringsInternal(var1, var1.zae, var2);
      }
   }

   public final <O> void zaa(FastJsonResponse.Field<BigDecimal, O> var1, BigDecimal var2) {
      if (var1.zak != null) {
         this.zaE(var1, var2);
      } else {
         this.zab(var1, var1.zae, var2);
      }
   }

   protected void zab(FastJsonResponse.Field<?, ?> var1, String var2, BigDecimal var3) {
      throw new UnsupportedOperationException("BigDecimal not supported");
   }

   public final <O> void zac(FastJsonResponse.Field<ArrayList<BigDecimal>, O> var1, ArrayList<BigDecimal> var2) {
      if (var1.zak != null) {
         this.zaE(var1, var2);
      } else {
         this.zad(var1, var1.zae, var2);
      }
   }

   protected void zad(FastJsonResponse.Field<?, ?> var1, String var2, ArrayList<BigDecimal> var3) {
      throw new UnsupportedOperationException("BigDecimal list not supported");
   }

   public final <O> void zae(FastJsonResponse.Field<BigInteger, O> var1, BigInteger var2) {
      if (var1.zak != null) {
         this.zaE(var1, var2);
      } else {
         this.zaf(var1, var1.zae, var2);
      }
   }

   protected void zaf(FastJsonResponse.Field<?, ?> var1, String var2, BigInteger var3) {
      throw new UnsupportedOperationException("BigInteger not supported");
   }

   public final <O> void zag(FastJsonResponse.Field<ArrayList<BigInteger>, O> var1, ArrayList<BigInteger> var2) {
      if (var1.zak != null) {
         this.zaE(var1, var2);
      } else {
         this.zah(var1, var1.zae, var2);
      }
   }

   protected void zah(FastJsonResponse.Field<?, ?> var1, String var2, ArrayList<BigInteger> var3) {
      throw new UnsupportedOperationException("BigInteger list not supported");
   }

   public final <O> void zai(FastJsonResponse.Field<Boolean, O> var1, boolean var2) {
      if (var1.zak != null) {
         this.zaE(var1, var2);
      } else {
         this.setBooleanInternal(var1, var1.zae, var2);
      }
   }

   public final <O> void zaj(FastJsonResponse.Field<ArrayList<Boolean>, O> var1, ArrayList<Boolean> var2) {
      if (var1.zak != null) {
         this.zaE(var1, var2);
      } else {
         this.zak(var1, var1.zae, var2);
      }
   }

   protected void zak(FastJsonResponse.Field<?, ?> var1, String var2, ArrayList<Boolean> var3) {
      throw new UnsupportedOperationException("Boolean list not supported");
   }

   public final <O> void zal(FastJsonResponse.Field<byte[], O> var1, byte[] var2) {
      if (var1.zak != null) {
         this.zaE(var1, var2);
      } else {
         this.setDecodedBytesInternal(var1, var1.zae, var2);
      }
   }

   public final <O> void zam(FastJsonResponse.Field<Double, O> var1, double var2) {
      if (var1.zak != null) {
         this.zaE(var1, var2);
      } else {
         this.zan(var1, var1.zae, var2);
      }
   }

   protected void zan(FastJsonResponse.Field<?, ?> var1, String var2, double var3) {
      throw new UnsupportedOperationException("Double not supported");
   }

   public final <O> void zao(FastJsonResponse.Field<ArrayList<Double>, O> var1, ArrayList<Double> var2) {
      if (var1.zak != null) {
         this.zaE(var1, var2);
      } else {
         this.zap(var1, var1.zae, var2);
      }
   }

   protected void zap(FastJsonResponse.Field<?, ?> var1, String var2, ArrayList<Double> var3) {
      throw new UnsupportedOperationException("Double list not supported");
   }

   public final <O> void zaq(FastJsonResponse.Field<Float, O> var1, float var2) {
      if (var1.zak != null) {
         this.zaE(var1, var2);
      } else {
         this.zar(var1, var1.zae, var2);
      }
   }

   protected void zar(FastJsonResponse.Field<?, ?> var1, String var2, float var3) {
      throw new UnsupportedOperationException("Float not supported");
   }

   public final <O> void zas(FastJsonResponse.Field<ArrayList<Float>, O> var1, ArrayList<Float> var2) {
      if (var1.zak != null) {
         this.zaE(var1, var2);
      } else {
         this.zat(var1, var1.zae, var2);
      }
   }

   protected void zat(FastJsonResponse.Field<?, ?> var1, String var2, ArrayList<Float> var3) {
      throw new UnsupportedOperationException("Float list not supported");
   }

   public final <O> void zau(FastJsonResponse.Field<Integer, O> var1, int var2) {
      if (var1.zak != null) {
         this.zaE(var1, var2);
      } else {
         this.setIntegerInternal(var1, var1.zae, var2);
      }
   }

   public final <O> void zav(FastJsonResponse.Field<ArrayList<Integer>, O> var1, ArrayList<Integer> var2) {
      if (var1.zak != null) {
         this.zaE(var1, var2);
      } else {
         this.zaw(var1, var1.zae, var2);
      }
   }

   protected void zaw(FastJsonResponse.Field<?, ?> var1, String var2, ArrayList<Integer> var3) {
      throw new UnsupportedOperationException("Integer list not supported");
   }

   public final <O> void zax(FastJsonResponse.Field<Long, O> var1, long var2) {
      if (var1.zak != null) {
         this.zaE(var1, var2);
      } else {
         this.setLongInternal(var1, var1.zae, var2);
      }
   }

   public final <O> void zay(FastJsonResponse.Field<ArrayList<Long>, O> var1, ArrayList<Long> var2) {
      if (var1.zak != null) {
         this.zaE(var1, var2);
      } else {
         this.zaz(var1, var1.zae, var2);
      }
   }

   protected void zaz(FastJsonResponse.Field<?, ?> var1, String var2, ArrayList<Long> var3) {
      throw new UnsupportedOperationException("Long list not supported");
   }

   public static class Field<I, O> extends AbstractSafeParcelable {
      public static final zaj CREATOR = new zaj();
      protected final int zaa;
      protected final boolean zab;
      protected final int zac;
      protected final boolean zad;
      protected final String zae;
      protected final int zaf;
      protected final java.lang.Class<? extends FastJsonResponse> zag;
      protected final String zah;
      private final int zai;
      private zan zaj;
      private FastJsonResponse.FieldConverter<I, O> zak;

      Field(
         int var1, int var2, boolean var3, int var4, boolean var5, String var6, int var7, String var8, com.google.android.gms.common.server.converter.zaa var9
      ) {
         this.zai = var1;
         this.zaa = var2;
         this.zab = var3;
         this.zac = var4;
         this.zad = var5;
         this.zae = var6;
         this.zaf = var7;
         if (var8 == null) {
            this.zag = null;
            this.zah = null;
         } else {
            this.zag = SafeParcelResponse.class;
            this.zah = var8;
         }

         if (var9 == null) {
            this.zak = null;
         } else {
            this.zak = (FastJsonResponse.FieldConverter<I, O>)var9.zab();
         }
      }

      protected Field(
         int var1,
         boolean var2,
         int var3,
         boolean var4,
         String var5,
         int var6,
         java.lang.Class<? extends FastJsonResponse> var7,
         FastJsonResponse.FieldConverter<I, O> var8
      ) {
         this.zai = 1;
         this.zaa = var1;
         this.zab = var2;
         this.zac = var3;
         this.zad = var4;
         this.zae = var5;
         this.zaf = var6;
         this.zag = var7;
         if (var7 == null) {
            this.zah = null;
         } else {
            this.zah = var7.getCanonicalName();
         }

         this.zak = var8;
      }

      public static FastJsonResponse.Field<byte[], byte[]> forBase64(String var0, int var1) {
         return new FastJsonResponse.Field<>(8, false, 8, false, var0, var1, null, null);
      }

      public static FastJsonResponse.Field<Boolean, Boolean> forBoolean(String var0, int var1) {
         return new FastJsonResponse.Field<>(6, false, 6, false, var0, var1, null, null);
      }

      public static <T extends FastJsonResponse> FastJsonResponse.Field<T, T> forConcreteType(String var0, int var1, java.lang.Class<T> var2) {
         return new FastJsonResponse.Field(11, false, 11, false, var0, var1, var2, null);
      }

      public static <T extends FastJsonResponse> FastJsonResponse.Field<ArrayList<T>, ArrayList<T>> forConcreteTypeArray(
         String var0, int var1, java.lang.Class<T> var2
      ) {
         return new FastJsonResponse.Field<>(11, true, 11, true, var0, var1, var2, null);
      }

      public static FastJsonResponse.Field<Double, Double> forDouble(String var0, int var1) {
         return new FastJsonResponse.Field<>(4, false, 4, false, var0, var1, null, null);
      }

      public static FastJsonResponse.Field<Float, Float> forFloat(String var0, int var1) {
         return new FastJsonResponse.Field<>(3, false, 3, false, var0, var1, null, null);
      }

      public static FastJsonResponse.Field<Integer, Integer> forInteger(String var0, int var1) {
         return new FastJsonResponse.Field<>(0, false, 0, false, var0, var1, null, null);
      }

      public static FastJsonResponse.Field<Long, Long> forLong(String var0, int var1) {
         return new FastJsonResponse.Field<>(2, false, 2, false, var0, var1, null, null);
      }

      public static FastJsonResponse.Field<String, String> forString(String var0, int var1) {
         return new FastJsonResponse.Field<>(7, false, 7, false, var0, var1, null, null);
      }

      public static FastJsonResponse.Field<HashMap<String, String>, HashMap<String, String>> forStringMap(String var0, int var1) {
         return new FastJsonResponse.Field<>(10, false, 10, false, var0, var1, null, null);
      }

      public static FastJsonResponse.Field<ArrayList<String>, ArrayList<String>> forStrings(String var0, int var1) {
         return new FastJsonResponse.Field<>(7, true, 7, true, var0, var1, null, null);
      }

      public static FastJsonResponse.Field withConverter(String var0, int var1, FastJsonResponse.FieldConverter<?, ?> var2, boolean var3) {
         var2.zaa();
         var2.zab();
         return new FastJsonResponse.Field(7, var3, 0, false, var0, var1, null, var2);
      }

      public int getSafeParcelableFieldId() {
         return this.zaf;
      }

      @Override
      public final String toString() {
         Objects.ToStringHelper var1 = Objects.toStringHelper(this)
            .add("versionCode", this.zai)
            .add("typeIn", this.zaa)
            .add("typeInArray", this.zab)
            .add("typeOut", this.zac)
            .add("typeOutArray", this.zad)
            .add("outputFieldName", this.zae)
            .add("safeParcelFieldId", this.zaf)
            .add("concreteTypeName", this.zag());
         java.lang.Class var2 = this.zag;
         if (var2 != null) {
            var1.add("concreteType.class", var2.getCanonicalName());
         }

         FastJsonResponse.FieldConverter var3 = this.zak;
         if (var3 != null) {
            var1.add("converterName", var3.getClass().getCanonicalName());
         }

         return var1.toString();
      }

      public final void writeToParcel(Parcel var1, int var2) {
         int var3 = SafeParcelWriter.beginObjectHeader(var1);
         SafeParcelWriter.writeInt(var1, 1, this.zai);
         SafeParcelWriter.writeInt(var1, 2, this.zaa);
         SafeParcelWriter.writeBoolean(var1, 3, this.zab);
         SafeParcelWriter.writeInt(var1, 4, this.zac);
         SafeParcelWriter.writeBoolean(var1, 5, this.zad);
         SafeParcelWriter.writeString(var1, 6, this.zae, false);
         SafeParcelWriter.writeInt(var1, 7, this.getSafeParcelableFieldId());
         SafeParcelWriter.writeString(var1, 8, this.zag(), false);
         SafeParcelWriter.writeParcelable(var1, 9, this.zaa(), var2, false);
         SafeParcelWriter.finishObjectHeader(var1, var3);
      }

      final com.google.android.gms.common.server.converter.zaa zaa() {
         FastJsonResponse.FieldConverter var1 = this.zak;
         return var1 == null ? null : com.google.android.gms.common.server.converter.zaa.zaa(var1);
      }

      public final FastJsonResponse.Field<I, O> zab() {
         return new FastJsonResponse.Field<>(this.zai, this.zaa, this.zab, this.zac, this.zad, this.zae, this.zaf, this.zah, this.zaa());
      }

      public final FastJsonResponse zad() throws InstantiationException, IllegalAccessException {
         Preconditions.checkNotNull(this.zag);
         java.lang.Class var1 = this.zag;
         if (var1 == SafeParcelResponse.class) {
            Preconditions.checkNotNull(this.zah);
            Preconditions.checkNotNull(this.zaj, "The field mapping dictionary must be set if the concrete type is a SafeParcelResponse object.");
            return new SafeParcelResponse(this.zaj, this.zah);
         } else {
            return (FastJsonResponse)var1.newInstance();
         }
      }

      public final O zae(I var1) {
         Preconditions.checkNotNull(this.zak);
         return Preconditions.checkNotNull(this.zak.zac((I)var1));
      }

      public final I zaf(O var1) {
         Preconditions.checkNotNull(this.zak);
         return this.zak.zad((O)var1);
      }

      final String zag() {
         String var2 = this.zah;
         String var1 = var2;
         if (var2 == null) {
            var1 = null;
         }

         return var1;
      }

      public final Map<String, FastJsonResponse.Field<?, ?>> zah() {
         Preconditions.checkNotNull(this.zah);
         Preconditions.checkNotNull(this.zaj);
         return Preconditions.checkNotNull(this.zaj.zab(this.zah));
      }

      public final void zai(zan var1) {
         this.zaj = var1;
      }

      public final boolean zaj() {
         return this.zak != null;
      }
   }

   public interface FieldConverter<I, O> {
      int zaa();

      int zab();

      O zac(I var1);

      I zad(O var1);
   }
}
