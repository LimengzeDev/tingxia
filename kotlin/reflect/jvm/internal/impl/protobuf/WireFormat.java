package kotlin.reflect.jvm.internal.impl.protobuf;

public final class WireFormat {
   static final int MESSAGE_SET_ITEM_END_TAG = makeTag(1, 4);
   static final int MESSAGE_SET_ITEM_TAG = makeTag(1, 3);
   static final int MESSAGE_SET_MESSAGE_TAG = makeTag(3, 2);
   static final int MESSAGE_SET_TYPE_ID_TAG = makeTag(2, 0);

   public static int getTagFieldNumber(int var0) {
      return var0 >>> 3;
   }

   static int getTagWireType(int var0) {
      return var0 & 7;
   }

   static int makeTag(int var0, int var1) {
      return var0 << 3 | var1;
   }

   public static enum FieldType {
      BOOL,
      BYTES,
      DOUBLE,
      ENUM,
      FIXED32,
      FIXED64,
      FLOAT,
      GROUP,
      INT32,
      INT64,
      MESSAGE,
      SFIXED32,
      SFIXED64,
      SINT32,
      SINT64,
      STRING,
      UINT32,
      UINT64;

      private static final WireFormat.FieldType[] $VALUES;
      private final WireFormat.JavaType javaType;
      private final int wireType;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         WireFormat.FieldType var15 = new WireFormat.FieldType(WireFormat.JavaType.DOUBLE, 1);
         DOUBLE = var15;
         WireFormat.FieldType var1 = new WireFormat.FieldType(WireFormat.JavaType.FLOAT, 5);
         FLOAT = var1;
         WireFormat.FieldType var12 = new WireFormat.FieldType(WireFormat.JavaType.LONG, 0);
         INT64 = var12;
         WireFormat.FieldType var14 = new WireFormat.FieldType(WireFormat.JavaType.LONG, 0);
         UINT64 = var14;
         WireFormat.FieldType var11 = new WireFormat.FieldType(WireFormat.JavaType.INT, 0);
         INT32 = var11;
         WireFormat.FieldType var2 = new WireFormat.FieldType(WireFormat.JavaType.LONG, 1);
         FIXED64 = var2;
         WireFormat.FieldType var7 = new WireFormat.FieldType(WireFormat.JavaType.INT, 5);
         FIXED32 = var7;
         WireFormat.FieldType var0 = new WireFormat.FieldType(WireFormat.JavaType.BOOLEAN, 0);
         BOOL = var0;
         WireFormat.FieldType var3 = new WireFormat.FieldType(WireFormat.JavaType.STRING, 2) {
            @Override
            public boolean isPackable() {
               return false;
            }
         };
         STRING = var3;
         WireFormat.FieldType var8 = new WireFormat.FieldType(WireFormat.JavaType.MESSAGE, 3) {
            @Override
            public boolean isPackable() {
               return false;
            }
         };
         GROUP = var8;
         WireFormat.FieldType var6 = new WireFormat.FieldType(WireFormat.JavaType.MESSAGE, 2) {
            @Override
            public boolean isPackable() {
               return false;
            }
         };
         MESSAGE = var6;
         WireFormat.FieldType var10 = new WireFormat.FieldType(WireFormat.JavaType.BYTE_STRING, 2) {
            @Override
            public boolean isPackable() {
               return false;
            }
         };
         BYTES = var10;
         WireFormat.FieldType var9 = new WireFormat.FieldType(WireFormat.JavaType.INT, 0);
         UINT32 = var9;
         WireFormat.FieldType var4 = new WireFormat.FieldType(WireFormat.JavaType.ENUM, 0);
         ENUM = var4;
         WireFormat.FieldType var17 = new WireFormat.FieldType(WireFormat.JavaType.INT, 5);
         SFIXED32 = var17;
         WireFormat.FieldType var5 = new WireFormat.FieldType(WireFormat.JavaType.LONG, 1);
         SFIXED64 = var5;
         WireFormat.FieldType var16 = new WireFormat.FieldType(WireFormat.JavaType.INT, 0);
         SINT32 = var16;
         WireFormat.FieldType var13 = new WireFormat.FieldType(WireFormat.JavaType.LONG, 0);
         SINT64 = var13;
         $VALUES = new WireFormat.FieldType[]{
            var15, var1, var12, var14, var11, var2, var7, var0, var3, var8, var6, var10, var9, var4, var17, var5, var16, var13
         };
      }

      private FieldType(WireFormat.JavaType var3, int var4) {
         this.javaType = var3;
         this.wireType = var4;
      }

      public WireFormat.JavaType getJavaType() {
         return this.javaType;
      }

      public int getWireType() {
         return this.wireType;
      }

      public boolean isPackable() {
         return true;
      }
   }

   public static enum JavaType {
      BOOLEAN,
      BYTE_STRING,
      DOUBLE,
      ENUM,
      FLOAT,
      INT,
      LONG,
      MESSAGE,
      STRING;

      private static final WireFormat.JavaType[] $VALUES;
      private final Object defaultDefault;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         WireFormat.JavaType var4 = new WireFormat.JavaType(0);
         INT = var4;
         WireFormat.JavaType var2 = new WireFormat.JavaType(0L);
         LONG = var2;
         WireFormat.JavaType var6 = new WireFormat.JavaType(0.0F);
         FLOAT = var6;
         WireFormat.JavaType var7 = new WireFormat.JavaType(0.0);
         DOUBLE = var7;
         WireFormat.JavaType var3 = new WireFormat.JavaType(false);
         BOOLEAN = var3;
         WireFormat.JavaType var1 = new WireFormat.JavaType("");
         STRING = var1;
         WireFormat.JavaType var8 = new WireFormat.JavaType(ByteString.EMPTY);
         BYTE_STRING = var8;
         WireFormat.JavaType var0 = new WireFormat.JavaType(null);
         ENUM = var0;
         WireFormat.JavaType var5 = new WireFormat.JavaType(null);
         MESSAGE = var5;
         $VALUES = new WireFormat.JavaType[]{var4, var2, var6, var7, var3, var1, var8, var0, var5};
      }

      private JavaType(Object var3) {
         this.defaultDefault = var3;
      }
   }
}
