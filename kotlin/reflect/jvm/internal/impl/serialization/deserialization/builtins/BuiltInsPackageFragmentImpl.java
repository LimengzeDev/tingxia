package kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins;

import java.io.Closeable;
import java.io.InputStream;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.BuiltInsPackageFragment;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.builtins.BuiltInsBinaryVersion;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializedPackageFragmentImpl;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;

public final class BuiltInsPackageFragmentImpl extends DeserializedPackageFragmentImpl implements BuiltInsPackageFragment {
   public static final BuiltInsPackageFragmentImpl.Companion Companion = new BuiltInsPackageFragmentImpl.Companion(null);
   private final boolean isFallback;

   private BuiltInsPackageFragmentImpl(
      FqName var1, StorageManager var2, ModuleDescriptor var3, ProtoBuf.PackageFragment var4, BuiltInsBinaryVersion var5, boolean var6
   ) {
      super(var1, var2, var3, var4, var5, null);
      this.isFallback = var6;
   }

   public static final class Companion {
      private Companion() {
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      public final BuiltInsPackageFragmentImpl create(FqName var1, StorageManager var2, ModuleDescriptor var3, InputStream var4, boolean var5) {
         Intrinsics.checkNotNullParameter(var1, "fqName");
         Intrinsics.checkNotNullParameter(var2, "storageManager");
         Intrinsics.checkNotNullParameter(var3, "module");
         Intrinsics.checkNotNullParameter(var4, "inputStream");
         Closeable var42 = var4;
         Throwable var7 = (Throwable)null;

         BuiltInsBinaryVersion var6;
         ProtoBuf.PackageFragment var43;
         label188: {
            Throwable var10000;
            label189: {
               try {
                  var8 = (InputStream)var42;
                  var6 = BuiltInsBinaryVersion.Companion.readFrom(var8);
               } catch (Throwable var37) {
                  var10000 = var37;
                  boolean var10001 = false;
                  break label189;
               }

               if (var6 == null) {
                  label171:
                  try {
                     Intrinsics.throwUninitializedPropertyAccessException("version");
                     throw null;
                  } catch (Throwable var36) {
                     var10000 = var36;
                     boolean var46 = false;
                     break label171;
                  }
               } else {
                  label190: {
                     try {
                        if (var6.isCompatible()) {
                           var43 = ProtoBuf.PackageFragment.parseFrom(var8, BuiltInSerializerProtocol.INSTANCE.getExtensionRegistry());
                           break label188;
                        }
                     } catch (Throwable var38) {
                        var10000 = var38;
                        boolean var44 = false;
                        break label190;
                     }

                     label169:
                     try {
                        StringBuilder var40 = new StringBuilder();
                        var40.append("Kotlin built-in definition format version is not supported: expected ");
                        var40.append(BuiltInsBinaryVersion.INSTANCE);
                        var40.append(", actual ");
                        var40.append(var6);
                        var40.append(". Please update Kotlin");
                        UnsupportedOperationException var39 = new UnsupportedOperationException(var40.toString());
                        throw var39;
                     } catch (Throwable var35) {
                        var10000 = var35;
                        boolean var45 = false;
                        break label169;
                     }
                  }
               }
            }

            Throwable var41 = var10000;

            try {
               throw var41;
            } finally {
               CloseableKt.closeFinally(var42, var41);
            }
         }

         CloseableKt.closeFinally(var42, var7);
         Intrinsics.checkNotNullExpressionValue(var43, "proto");
         return new BuiltInsPackageFragmentImpl(var1, var2, var3, var43, var6, var5, null);
      }
   }
}
