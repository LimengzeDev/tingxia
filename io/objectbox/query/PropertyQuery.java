package io.objectbox.query;

import io.objectbox.Property;

public class PropertyQuery {
   boolean distinct;
   boolean enableNull;
   boolean noCaseIfDistinct = true;
   double nullValueDouble;
   float nullValueFloat;
   long nullValueLong;
   String nullValueString;
   final Property<?> property;
   final int propertyId;
   final Query<?> query;
   final long queryHandle;
   boolean unique;

   PropertyQuery(Query<?> var1, Property<?> var2) {
      this.query = var1;
      this.queryHandle = var1.handle;
      this.property = var2;
      this.propertyId = var2.id;
   }

   private Object findNumber() {
      return this.query.callInReadTx(new PropertyQuery$$ExternalSyntheticLambda18(this));
   }

   public double avg() {
      return this.query.callInReadTx(new PropertyQuery$$ExternalSyntheticLambda0(this));
   }

   public long avgLong() {
      return this.query.callInReadTx(new PropertyQuery$$ExternalSyntheticLambda10(this));
   }

   public long count() {
      return this.query.callInReadTx(new PropertyQuery$$ExternalSyntheticLambda11(this));
   }

   public PropertyQuery distinct() {
      this.distinct = true;
      return this;
   }

   public PropertyQuery distinct(QueryBuilder.StringOrder var1) {
      if (this.property.type == String.class) {
         boolean var2 = true;
         this.distinct = true;
         if (var1 != QueryBuilder.StringOrder.CASE_INSENSITIVE) {
            var2 = false;
         }

         this.noCaseIfDistinct = var2;
         return this;
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("Reserved for string properties, but got ");
         var3.append(this.property);
         throw new RuntimeException(var3.toString());
      }
   }

   public Boolean findBoolean() {
      return (Boolean)this.findNumber();
   }

   public Byte findByte() {
      return (Byte)this.findNumber();
   }

   public byte[] findBytes() {
      return this.query.callInReadTx(new PropertyQuery$$ExternalSyntheticLambda12(this));
   }

   public Character findChar() {
      return (Character)this.findNumber();
   }

   public char[] findChars() {
      return this.query.callInReadTx(new PropertyQuery$$ExternalSyntheticLambda13(this));
   }

   public Double findDouble() {
      return (Double)this.findNumber();
   }

   public double[] findDoubles() {
      return this.query.callInReadTx(new PropertyQuery$$ExternalSyntheticLambda14(this));
   }

   public Float findFloat() {
      return (Float)this.findNumber();
   }

   public float[] findFloats() {
      return this.query.callInReadTx(new PropertyQuery$$ExternalSyntheticLambda15(this));
   }

   public Integer findInt() {
      return (Integer)this.findNumber();
   }

   public int[] findInts() {
      return this.query.callInReadTx(new PropertyQuery$$ExternalSyntheticLambda16(this));
   }

   public Long findLong() {
      return (Long)this.findNumber();
   }

   public long[] findLongs() {
      return this.query.callInReadTx(new PropertyQuery$$ExternalSyntheticLambda17(this));
   }

   public Short findShort() {
      return (Short)this.findNumber();
   }

   public short[] findShorts() {
      return this.query.callInReadTx(new PropertyQuery$$ExternalSyntheticLambda1(this));
   }

   public String findString() {
      return this.query.callInReadTx(new PropertyQuery$$ExternalSyntheticLambda2(this));
   }

   public String[] findStrings() {
      return this.query.callInReadTx(new PropertyQuery$$ExternalSyntheticLambda3(this));
   }

   public long max() {
      return this.query.callInReadTx(new PropertyQuery$$ExternalSyntheticLambda4(this));
   }

   public double maxDouble() {
      return this.query.callInReadTx(new PropertyQuery$$ExternalSyntheticLambda5(this));
   }

   public long min() {
      return this.query.callInReadTx(new PropertyQuery$$ExternalSyntheticLambda6(this));
   }

   public double minDouble() {
      return this.query.callInReadTx(new PropertyQuery$$ExternalSyntheticLambda7(this));
   }

   native double nativeAvg(long var1, long var3, int var5);

   native long nativeAvgLong(long var1, long var3, int var5);

   native long nativeCount(long var1, long var3, int var5, boolean var6);

   native byte[] nativeFindBytes(long var1, long var3, int var5, boolean var6, boolean var7, byte var8);

   native char[] nativeFindChars(long var1, long var3, int var5, boolean var6, boolean var7, char var8);

   native double[] nativeFindDoubles(long var1, long var3, int var5, boolean var6, boolean var7, double var8);

   native float[] nativeFindFloats(long var1, long var3, int var5, boolean var6, boolean var7, float var8);

   native int[] nativeFindInts(long var1, long var3, int var5, boolean var6, boolean var7, int var8);

   native long[] nativeFindLongs(long var1, long var3, int var5, boolean var6, boolean var7, long var8);

   native Object nativeFindNumber(long var1, long var3, int var5, boolean var6, boolean var7, boolean var8, long var9, float var11, double var12);

   native short[] nativeFindShorts(long var1, long var3, int var5, boolean var6, boolean var7, short var8);

   native String nativeFindString(long var1, long var3, int var5, boolean var6, boolean var7, boolean var8, boolean var9, String var10);

   native String[] nativeFindStrings(long var1, long var3, int var5, boolean var6, boolean var7, boolean var8, String var9);

   native long nativeMax(long var1, long var3, int var5);

   native double nativeMaxDouble(long var1, long var3, int var5);

   native long nativeMin(long var1, long var3, int var5);

   native double nativeMinDouble(long var1, long var3, int var5);

   native long nativeSum(long var1, long var3, int var5);

   native double nativeSumDouble(long var1, long var3, int var5);

   public PropertyQuery nullValue(Object var1) {
      if (var1 == null) {
         throw new IllegalArgumentException("Null values are not allowed");
      } else {
         boolean var6 = var1 instanceof String;
         boolean var5 = var1 instanceof Number;
         if (!var6 && !var5) {
            StringBuilder var12 = new StringBuilder();
            var12.append("Unsupported value class: ");
            var12.append(var1.getClass());
            throw new IllegalArgumentException(var12.toString());
         } else {
            this.enableNull = true;
            String var10;
            if (var6) {
               var10 = (String)var1;
            } else {
               var10 = null;
            }

            this.nullValueString = var10;
            var6 = var1 instanceof Float;
            float var4;
            if (var6) {
               var4 = (Float)var1;
            } else {
               var4 = 0.0F;
            }

            this.nullValueFloat = var4;
            boolean var7 = var1 instanceof Double;
            double var2;
            if (var7) {
               var2 = (Double)var1;
            } else {
               var2 = 0.0;
            }

            this.nullValueDouble = var2;
            long var8;
            if (var5 && !var6 && !var7) {
               var8 = ((Number)var1).longValue();
            } else {
               var8 = 0L;
            }

            this.nullValueLong = var8;
            return this;
         }
      }
   }

   public PropertyQuery reset() {
      this.distinct = false;
      this.noCaseIfDistinct = true;
      this.unique = false;
      this.enableNull = false;
      this.nullValueDouble = 0.0;
      this.nullValueFloat = 0.0F;
      this.nullValueString = null;
      this.nullValueLong = 0L;
      return this;
   }

   public long sum() {
      return this.query.callInReadTx(new PropertyQuery$$ExternalSyntheticLambda8(this));
   }

   public double sumDouble() {
      return this.query.callInReadTx(new PropertyQuery$$ExternalSyntheticLambda9(this));
   }

   public PropertyQuery unique() {
      this.unique = true;
      return this;
   }
}
