package kotlin.reflect.jvm.internal.impl.protobuf;

public class LazyFieldLite {
   private ByteString bytes;
   private ExtensionRegistryLite extensionRegistry;
   private volatile boolean isDirty;
   protected volatile MessageLite value;

   protected void ensureInitialized(MessageLite param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield kotlin/reflect/jvm/internal/impl/protobuf/LazyFieldLite.value Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;
      // 04: ifnull 08
      // 07: return
      // 08: aload 0
      // 09: monitorenter
      // 0a: aload 0
      // 0b: getfield kotlin/reflect/jvm/internal/impl/protobuf/LazyFieldLite.value Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;
      // 0e: ifnull 14
      // 11: aload 0
      // 12: monitorexit
      // 13: return
      // 14: aload 0
      // 15: getfield kotlin/reflect/jvm/internal/impl/protobuf/LazyFieldLite.bytes Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
      // 18: ifnull 38
      // 1b: aload 0
      // 1c: aload 1
      // 1d: invokeinterface kotlin/reflect/jvm/internal/impl/protobuf/MessageLite.getParserForType ()Lkotlin/reflect/jvm/internal/impl/protobuf/Parser; 1
      // 22: aload 0
      // 23: getfield kotlin/reflect/jvm/internal/impl/protobuf/LazyFieldLite.bytes Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;
      // 26: aload 0
      // 27: getfield kotlin/reflect/jvm/internal/impl/protobuf/LazyFieldLite.extensionRegistry Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;
      // 2a: invokeinterface kotlin/reflect/jvm/internal/impl/protobuf/Parser.parseFrom (Lkotlin/reflect/jvm/internal/impl/protobuf/ByteString;Lkotlin/reflect/jvm/internal/impl/protobuf/ExtensionRegistryLite;)Ljava/lang/Object; 3
      // 2f: checkcast kotlin/reflect/jvm/internal/impl/protobuf/MessageLite
      // 32: putfield kotlin/reflect/jvm/internal/impl/protobuf/LazyFieldLite.value Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;
      // 35: goto 3d
      // 38: aload 0
      // 39: aload 1
      // 3a: putfield kotlin/reflect/jvm/internal/impl/protobuf/LazyFieldLite.value Lkotlin/reflect/jvm/internal/impl/protobuf/MessageLite;
      // 3d: aload 0
      // 3e: monitorexit
      // 3f: return
      // 40: astore 1
      // 41: aload 0
      // 42: monitorexit
      // 43: aload 1
      // 44: athrow
      // 45: astore 1
      // 46: goto 3d
   }

   public int getSerializedSize() {
      return this.isDirty ? this.value.getSerializedSize() : this.bytes.size();
   }

   public MessageLite getValue(MessageLite var1) {
      this.ensureInitialized(var1);
      return this.value;
   }

   public MessageLite setValue(MessageLite var1) {
      MessageLite var2 = this.value;
      this.value = var1;
      this.bytes = null;
      this.isDirty = true;
      return var2;
   }
}
