package com.listendown.music.utils.JsonUtil;

import com.nmmedit.protect.NativeUtil;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;

public abstract class Variant {
   static Map<String, Variant.TypeOfChecker> TYPEOF_CHECKER_MAP;
   protected static final byte VARIANT_ARRAY = 10;
   protected static final byte VARIANT_BOOLEAN = 1;
   protected static final byte VARIANT_BYTE = 2;
   protected static final byte VARIANT_DATE = 11;
   protected static final byte VARIANT_DOUBLE = 7;
   protected static final byte VARIANT_INTEGER = 4;
   protected static final byte VARIANT_LONG = 5;
   protected static final byte VARIANT_OBJECT = 9;
   protected static final byte VARIANT_SHORT = 3;
   protected static final byte VARIANT_SINGLE = 6;
   protected static final byte VARIANT_STRING = 8;
   protected static final byte VARIANT_UNINITIALIZED = 0;
   private final byte kind;

   static {
      NativeUtil.classes2Init0(439);
      HashMap var0 = new HashMap();
      TYPEOF_CHECKER_MAP = var0;
      var0.put("java/lang/String", new Variant.TypeOfChecker() {
         static {
            NativeUtil.classes2Init0(605);
         }

         @Override
         public native boolean check(Variant var1);
      });
      TYPEOF_CHECKER_MAP.put("java/util/Calendar", new Variant.TypeOfChecker() {
         static {
            NativeUtil.classes2Init0(610);
         }

         @Override
         public native boolean check(Variant var1);
      });
      TYPEOF_CHECKER_MAP.put("Z", new Variant.TypeOfChecker() {
         static {
            NativeUtil.classes2Init0(607);
         }

         @Override
         public native boolean check(Variant var1);
      });
      TYPEOF_CHECKER_MAP.put("B", new Variant.TypeOfChecker() {
         static {
            NativeUtil.classes2Init0(588);
         }

         @Override
         public native boolean check(Variant var1);
      });
      TYPEOF_CHECKER_MAP.put("S", new Variant.TypeOfChecker() {
         static {
            NativeUtil.classes2Init0(586);
         }

         @Override
         public native boolean check(Variant var1);
      });
      TYPEOF_CHECKER_MAP.put("I", new Variant.TypeOfChecker() {
         static {
            NativeUtil.classes2Init0(592);
         }

         @Override
         public native boolean check(Variant var1);
      });
      TYPEOF_CHECKER_MAP.put("J", new Variant.TypeOfChecker() {
         static {
            NativeUtil.classes2Init0(590);
         }

         @Override
         public native boolean check(Variant var1);
      });
      TYPEOF_CHECKER_MAP.put("F", new Variant.TypeOfChecker() {
         static {
            NativeUtil.classes2Init0(596);
         }

         @Override
         public native boolean check(Variant var1);
      });
      TYPEOF_CHECKER_MAP.put("D", new Variant.TypeOfChecker() {
         static {
            NativeUtil.classes2Init0(594);
         }

         @Override
         public native boolean check(Variant var1);
      });
   }

   protected Variant(byte var1) {
      this.kind = var1;
   }

   public native Variant add(Variant var1);

   public native Variant and(Variant var1);

   public native Variant array(Variant[] var1);

   public native void array(Variant[] var1, Variant var2);

   public native int cmp(Variant var1);

   public native Variant dataMember(String var1);

   public native void dataMember(String var1, Variant var2);

   public native Variant div(Variant var1);

   public native Variant function(String var1, Variant[] var2);

   public native Object getArray();

   public native boolean getBoolean();

   public native byte getByte();

   public native Calendar getDate();

   public native double getDouble();

   public native int getInteger();

   protected final native byte getKind();

   public native long getLong();

   public native Object getObject();

   public native short getShort();

   public native float getSingle();

   public native String getString();

   public native int getType();

   public native boolean identical(Variant var1);

   public native Variant idiv(Variant var1);

   public native boolean like(Variant var1);

   public native Variant mod(Variant var1);

   public native Variant mul(Variant var1);

   public native Variant neg();

   public native Variant not();

   public native Variant or(Variant var1);

   public native Variant pow(Variant var1);

   public native Variant shl(Variant var1);

   public native Variant shr(Variant var1);

   public native Variant sub(Variant var1);

   public native boolean typeof(String var1);

   public native Variant xor(Variant var1);

   public final class ConversionError extends Error {
      final Variant this$0;

      public ConversionError(Variant var1) {
         this.this$0 = var1;
      }
   }

   private interface TypeOfChecker {
      boolean check(Variant var1);
   }
}
