package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolverImpl;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedContainerSource;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedPackageMemberScope;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;

public abstract class DeserializedPackageFragmentImpl extends DeserializedPackageFragment {
   private MemberScope _memberScope;
   private ProtoBuf.PackageFragment _proto;
   private final ProtoBasedClassDataFinder classDataFinder;
   private final DeserializedContainerSource containerSource;
   private final BinaryVersion metadataVersion;
   private final NameResolverImpl nameResolver;

   public DeserializedPackageFragmentImpl(
      FqName var1, StorageManager var2, ModuleDescriptor var3, ProtoBuf.PackageFragment var4, BinaryVersion var5, DeserializedContainerSource var6
   ) {
      Intrinsics.checkNotNullParameter(var1, "fqName");
      Intrinsics.checkNotNullParameter(var2, "storageManager");
      Intrinsics.checkNotNullParameter(var3, "module");
      Intrinsics.checkNotNullParameter(var4, "proto");
      Intrinsics.checkNotNullParameter(var5, "metadataVersion");
      super(var1, var2, var3);
      this.metadataVersion = var5;
      this.containerSource = var6;
      ProtoBuf.StringTable var7 = var4.getStrings();
      Intrinsics.checkNotNullExpressionValue(var7, "proto.strings");
      ProtoBuf.QualifiedNameTable var9 = var4.getQualifiedNames();
      Intrinsics.checkNotNullExpressionValue(var9, "proto.qualifiedNames");
      NameResolverImpl var8 = new NameResolverImpl(var7, var9);
      this.nameResolver = var8;
      this.classDataFinder = new ProtoBasedClassDataFinder(
         var4, var8, var5, (Function1<? super ClassId, ? extends SourceElement>)(new Function1<ClassId, SourceElement>(this) {
            final DeserializedPackageFragmentImpl this$0;

            {
               this.this$0 = var1;
            }

            public final SourceElement invoke(ClassId var1) {
               Intrinsics.checkNotNullParameter(var1, "it");
               DeserializedContainerSource var2 = this.this$0.containerSource;
               SourceElement var3;
               if (var2 == null) {
                  var3 = SourceElement.NO_SOURCE;
                  Intrinsics.checkNotNullExpressionValue(var3, "NO_SOURCE");
               } else {
                  var3 = var2;
               }

               return var3;
            }
         })
      );
      this._proto = var4;
   }

   public ProtoBasedClassDataFinder getClassDataFinder() {
      return this.classDataFinder;
   }

   @Override
   public MemberScope getMemberScope() {
      MemberScope var1 = this._memberScope;
      if (var1 != null) {
         return var1;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("_memberScope");
         throw null;
      }
   }

   @Override
   public void initialize(DeserializationComponents var1) {
      Intrinsics.checkNotNullParameter(var1, "components");
      ProtoBuf.PackageFragment var3 = this._proto;
      if (var3 != null) {
         this._proto = null;
         PackageFragmentDescriptor var2 = this;
         ProtoBuf.Package var4 = var3.getPackage();
         Intrinsics.checkNotNullExpressionValue(var4, "proto.`package`");
         this._memberScope = new DeserializedPackageMemberScope(
            var2,
            var4,
            this.nameResolver,
            this.metadataVersion,
            this.containerSource,
            var1,
            (Function0<? extends Collection<Name>>)(new Function0<Collection<? extends Name>>(this) {
               final DeserializedPackageFragmentImpl this$0;

               {
                  this.this$0 = var1;
               }

               public final Collection<Name> invoke() {
                  Iterable var3 = this.this$0.getClassDataFinder().getAllClassIds();
                  Collection var2 = new ArrayList();

                  for (Object var5 : var3) {
                     ClassId var4 = (ClassId)var5;
                     boolean var1;
                     if (!var4.isNestedClass() && !ClassDeserializer.Companion.getBLACK_LIST().contains(var4)) {
                        var1 = true;
                     } else {
                        var1 = false;
                     }

                     if (var1) {
                        var2.add(var5);
                     }
                  }

                  var3 = (List)var2;
                  var2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var3, 10));
                  Iterator var9 = var3.iterator();

                  while (var9.hasNext()) {
                     var2.add(((ClassId)var9.next()).getShortClassName());
                  }

                  return var2;
               }
            })
         );
      } else {
         throw (Throwable)(new IllegalStateException("Repeated call to DeserializedPackageFragmentImpl::initialize".toString()));
      }
   }
}
