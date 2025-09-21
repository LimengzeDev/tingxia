package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.ServiceLoader;
import java.util.Set;
import kotlin.collections.SetsKt;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.TypeAliasConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ReceiverValue;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.SuperCallReceiverValue;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ThisClassReceiver;
import kotlin.reflect.jvm.internal.impl.types.DynamicTypesKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.util.ModuleVisibilityHelper;
import kotlin.reflect.jvm.internal.impl.utils.CollectionsKt;

public class DescriptorVisibilities {
   public static final ReceiverValue ALWAYS_SUITABLE_RECEIVER = new ReceiverValue() {
      @Override
      public KotlinType getType() {
         throw new IllegalStateException("This method should not be called");
      }
   };
   public static final DescriptorVisibility DEFAULT_VISIBILITY;
   @Deprecated
   public static final ReceiverValue FALSE_IF_PROTECTED = new ReceiverValue() {
      @Override
      public KotlinType getType() {
         throw new IllegalStateException("This method should not be called");
      }
   };
   public static final DescriptorVisibility INHERITED;
   public static final DescriptorVisibility INTERNAL;
   public static final DescriptorVisibility INVISIBLE_FAKE;
   public static final Set<DescriptorVisibility> INVISIBLE_FROM_OTHER_MODULES;
   private static final ReceiverValue IRRELEVANT_RECEIVER = new ReceiverValue() {
      @Override
      public KotlinType getType() {
         throw new IllegalStateException("This method should not be called");
      }
   };
   public static final DescriptorVisibility LOCAL;
   private static final ModuleVisibilityHelper MODULE_VISIBILITY_HELPER;
   private static final Map<DescriptorVisibility, Integer> ORDERED_VISIBILITIES;
   public static final DescriptorVisibility PRIVATE;
   public static final DescriptorVisibility PRIVATE_TO_THIS;
   public static final DescriptorVisibility PROTECTED;
   public static final DescriptorVisibility PUBLIC;
   public static final DescriptorVisibility UNKNOWN;
   private static final Map<Visibility, DescriptorVisibility> visibilitiesMapping;

   static {
      DelegatedDescriptorVisibility var9 = new DelegatedDescriptorVisibility(Visibilities.Private.INSTANCE) {
         private boolean hasContainingSourceFile(DeclarationDescriptor var1) {
            boolean var2 = false;
            if (var1 == null) {
               $$$reportNull$$$0(0);
            }

            if (DescriptorUtils.getContainingSourceFile(var1) != SourceFile.NO_SOURCE_FILE) {
               var2 = true;
            }

            return var2;
         }

         @Override
         public boolean isVisible(ReceiverValue var1, DeclarationDescriptorWithVisibility var2, DeclarationDescriptor var3) {
            boolean var4 = true;
            if (var2 == null) {
               $$$reportNull$$$0(1);
            }

            if (var3 == null) {
               $$$reportNull$$$0(2);
            }

            if (DescriptorUtils.isTopLevelDeclaration(var2) && this.hasContainingSourceFile(var3)) {
               return DescriptorVisibilities.inSameFile(var2, var3);
            } else {
               Object var6 = var2;
               if (var2 instanceof ConstructorDescriptor) {
                  ClassifierDescriptorWithTypeParameters var5 = ((ConstructorDescriptor)var2).getContainingDeclaration();
                  var6 = var2;
                  if (DescriptorUtils.isSealedClass(var5)) {
                     var6 = var2;
                     if (DescriptorUtils.isTopLevelDeclaration(var5)) {
                        var6 = var2;
                        if (var3 instanceof ConstructorDescriptor) {
                           var6 = var2;
                           if (DescriptorUtils.isTopLevelDeclaration(var3.getContainingDeclaration())) {
                              var6 = var2;
                              if (DescriptorVisibilities.inSameFile(var2, var3)) {
                                 return true;
                              }
                           }
                        }
                     }
                  }
               }

               while (true) {
                  var7 = var6;
                  if (var6 == null) {
                     break;
                  }

                  DeclarationDescriptor var8 = ((DeclarationDescriptor)var6).getContainingDeclaration();
                  if (var8 instanceof ClassDescriptor) {
                     var7 = var8;
                     if (!DescriptorUtils.isCompanionObject(var8)) {
                        break;
                     }
                  }

                  var6 = var8;
                  if (var8 instanceof PackageFragmentDescriptor) {
                     var7 = var8;
                     break;
                  }
               }

               if (var7 == null) {
                  return false;
               } else {
                  while (var3 != null) {
                     if (var7 == var3) {
                        return true;
                     }

                     if (var3 instanceof PackageFragmentDescriptor) {
                        if (!(var7 instanceof PackageFragmentDescriptor)
                           || !((PackageFragmentDescriptor)var7).getFqName().equals(((PackageFragmentDescriptor)var3).getFqName())
                           || !DescriptorUtils.areInSameModule(var3, (DeclarationDescriptor)var7)) {
                           var4 = false;
                        }

                        return var4;
                     }

                     var3 = var3.getContainingDeclaration();
                  }

                  return false;
               }
            }
         }
      };
      PRIVATE = var9;
      DelegatedDescriptorVisibility var4 = new DelegatedDescriptorVisibility(Visibilities.PrivateToThis.INSTANCE) {
         @Override
         public boolean isVisible(ReceiverValue var1, DeclarationDescriptorWithVisibility var2, DeclarationDescriptor var3) {
            if (var2 == null) {
               $$$reportNull$$$0(0);
            }

            if (var3 == null) {
               $$$reportNull$$$0(1);
            }

            if (DescriptorVisibilities.PRIVATE.isVisible(var1, var2, var3)) {
               if (var1 == DescriptorVisibilities.ALWAYS_SUITABLE_RECEIVER) {
                  return true;
               }

               if (var1 == DescriptorVisibilities.IRRELEVANT_RECEIVER) {
                  return false;
               }

               DeclarationDescriptor var4 = DescriptorUtils.getParentOfType(var2, ClassDescriptor.class);
               if (var4 != null && var1 instanceof ThisClassReceiver) {
                  return ((ThisClassReceiver)var1).getClassDescriptor().getOriginal().equals(var4.getOriginal());
               }
            }

            return false;
         }
      };
      PRIVATE_TO_THIS = var4;
      DelegatedDescriptorVisibility var2 = new DelegatedDescriptorVisibility(Visibilities.Protected.INSTANCE) {
         private boolean doesReceiverFitForProtectedVisibility(ReceiverValue var1, DeclarationDescriptorWithVisibility var2, ClassDescriptor var3) {
            if (var2 == null) {
               $$$reportNull$$$0(2);
            }

            if (var3 == null) {
               $$$reportNull$$$0(3);
            }

            ReceiverValue var6 = DescriptorVisibilities.FALSE_IF_PROTECTED;
            boolean var5 = false;
            if (var1 == var6) {
               return false;
            } else if (!(var2 instanceof CallableMemberDescriptor)) {
               return true;
            } else if (var2 instanceof ConstructorDescriptor) {
               return true;
            } else if (var1 == DescriptorVisibilities.ALWAYS_SUITABLE_RECEIVER) {
               return true;
            } else {
               boolean var4 = var5;
               if (var1 != DescriptorVisibilities.IRRELEVANT_RECEIVER) {
                  if (var1 == null) {
                     var4 = var5;
                  } else {
                     KotlinType var7;
                     if (var1 instanceof SuperCallReceiverValue) {
                        var7 = ((SuperCallReceiverValue)var1).getThisType();
                     } else {
                        var7 = var1.getType();
                     }

                     if (!DescriptorUtils.isSubtypeOfClass(var7, var3) && !DynamicTypesKt.isDynamic(var7)) {
                        return var5;
                     }

                     var4 = true;
                  }
               }

               return var4;
            }
         }

         @Override
         public boolean isVisible(ReceiverValue var1, DeclarationDescriptorWithVisibility var2, DeclarationDescriptor var3) {
            if (var2 == null) {
               $$$reportNull$$$0(0);
            }

            if (var3 == null) {
               $$$reportNull$$$0(1);
            }

            ClassDescriptor var4 = DescriptorUtils.getParentOfType(var2, ClassDescriptor.class);
            ClassDescriptor var6 = DescriptorUtils.getParentOfType(var3, ClassDescriptor.class, false);
            if (var6 == null) {
               return false;
            } else {
               if (var4 != null && DescriptorUtils.isCompanionObject(var4)) {
                  var4 = DescriptorUtils.getParentOfType(var4, ClassDescriptor.class);
                  if (var4 != null && DescriptorUtils.isSubclass(var6, var4)) {
                     return true;
                  }
               }

               DeclarationDescriptorWithVisibility var8 = DescriptorUtils.unwrapFakeOverrideToAnyDeclaration(var2);
               ClassDescriptor var5 = DescriptorUtils.getParentOfType(var8, ClassDescriptor.class);
               if (var5 == null) {
                  return false;
               } else {
                  return DescriptorUtils.isSubclass(var6, var5) && this.doesReceiverFitForProtectedVisibility(var1, var8, var6)
                     ? true
                     : this.isVisible(var1, var2, var6.getContainingDeclaration());
               }
            }
         }
      };
      PROTECTED = var2;
      DelegatedDescriptorVisibility var8 = new DelegatedDescriptorVisibility(Visibilities.Internal.INSTANCE) {
         @Override
         public boolean isVisible(ReceiverValue var1, DeclarationDescriptorWithVisibility var2, DeclarationDescriptor var3) {
            if (var2 == null) {
               $$$reportNull$$$0(0);
            }

            if (var3 == null) {
               $$$reportNull$$$0(1);
            }

            ModuleDescriptor var4 = DescriptorUtils.getContainingModule(var2);
            return !DescriptorUtils.getContainingModule(var3).shouldSeeInternalsOf(var4)
               ? false
               : DescriptorVisibilities.MODULE_VISIBILITY_HELPER.isInFriendModule(var2, var3);
         }
      };
      INTERNAL = var8;
      DelegatedDescriptorVisibility var1 = new DelegatedDescriptorVisibility(Visibilities.Public.INSTANCE) {
         @Override
         public boolean isVisible(ReceiverValue var1, DeclarationDescriptorWithVisibility var2, DeclarationDescriptor var3) {
            if (var2 == null) {
               $$$reportNull$$$0(0);
            }

            if (var3 == null) {
               $$$reportNull$$$0(1);
            }

            return true;
         }
      };
      PUBLIC = var1;
      DelegatedDescriptorVisibility var7 = new DelegatedDescriptorVisibility(Visibilities.Local.INSTANCE) {
         @Override
         public boolean isVisible(ReceiverValue var1, DeclarationDescriptorWithVisibility var2, DeclarationDescriptor var3) {
            if (var2 == null) {
               $$$reportNull$$$0(0);
            }

            if (var3 == null) {
               $$$reportNull$$$0(1);
            }

            throw new IllegalStateException("This method shouldn't be invoked for LOCAL visibility");
         }
      };
      LOCAL = var7;
      DelegatedDescriptorVisibility var6 = new DelegatedDescriptorVisibility(Visibilities.Inherited.INSTANCE) {
         @Override
         public boolean isVisible(ReceiverValue var1, DeclarationDescriptorWithVisibility var2, DeclarationDescriptor var3) {
            if (var2 == null) {
               $$$reportNull$$$0(0);
            }

            if (var3 == null) {
               $$$reportNull$$$0(1);
            }

            throw new IllegalStateException("Visibility is unknown yet");
         }
      };
      INHERITED = var6;
      DelegatedDescriptorVisibility var3 = new DelegatedDescriptorVisibility(Visibilities.InvisibleFake.INSTANCE) {
         @Override
         public boolean isVisible(ReceiverValue var1, DeclarationDescriptorWithVisibility var2, DeclarationDescriptor var3) {
            if (var2 == null) {
               $$$reportNull$$$0(0);
            }

            if (var3 == null) {
               $$$reportNull$$$0(1);
            }

            return false;
         }
      };
      INVISIBLE_FAKE = var3;
      DelegatedDescriptorVisibility var5 = new DelegatedDescriptorVisibility(Visibilities.Unknown.INSTANCE) {
         @Override
         public boolean isVisible(ReceiverValue var1, DeclarationDescriptorWithVisibility var2, DeclarationDescriptor var3) {
            if (var2 == null) {
               $$$reportNull$$$0(0);
            }

            if (var3 == null) {
               $$$reportNull$$$0(1);
            }

            return false;
         }
      };
      UNKNOWN = var5;
      Integer var11 = 0;
      Integer var0 = 1;
      INVISIBLE_FROM_OTHER_MODULES = Collections.unmodifiableSet(SetsKt.setOf(new DescriptorVisibility[]{var9, var4, var8, var7}));
      HashMap var10 = CollectionsKt.newHashMapWithExpectedSize(4);
      var10.put(var4, var11);
      var10.put(var9, var11);
      var10.put(var8, var0);
      var10.put(var2, var0);
      var10.put(var1, 2);
      ORDERED_VISIBILITIES = Collections.unmodifiableMap(var10);
      DEFAULT_VISIBILITY = var1;
      Iterator var12 = ServiceLoader.load(ModuleVisibilityHelper.class, ModuleVisibilityHelper.class.getClassLoader()).iterator();
      if (var12.hasNext()) {
         var0 = (ModuleVisibilityHelper)var12.next();
      } else {
         var0 = ModuleVisibilityHelper.EMPTY.INSTANCE;
      }

      MODULE_VISIBILITY_HELPER = var0;
      visibilitiesMapping = new HashMap<>();
      recordVisibilityMapping(var9);
      recordVisibilityMapping(var4);
      recordVisibilityMapping(var2);
      recordVisibilityMapping(var8);
      recordVisibilityMapping(var1);
      recordVisibilityMapping(var7);
      recordVisibilityMapping(var6);
      recordVisibilityMapping(var3);
      recordVisibilityMapping(var5);
   }

   public static Integer compare(DescriptorVisibility var0, DescriptorVisibility var1) {
      if (var0 == null) {
         $$$reportNull$$$0(12);
      }

      if (var1 == null) {
         $$$reportNull$$$0(13);
      }

      Integer var2 = var0.compareTo(var1);
      if (var2 != null) {
         return var2;
      } else {
         Integer var3 = var1.compareTo(var0);
         return var3 != null ? -var3 : null;
      }
   }

   public static DeclarationDescriptorWithVisibility findInvisibleMember(
      ReceiverValue var0, DeclarationDescriptorWithVisibility var1, DeclarationDescriptor var2
   ) {
      if (var1 == null) {
         $$$reportNull$$$0(8);
      }

      if (var2 == null) {
         $$$reportNull$$$0(9);
      }

      for (DeclarationDescriptorWithVisibility var3 = (DeclarationDescriptorWithVisibility)var1.getOriginal();
         var3 != null && var3.getVisibility() != LOCAL;
         var3 = DescriptorUtils.getParentOfType(var3, DeclarationDescriptorWithVisibility.class)
      ) {
         if (!var3.getVisibility().isVisible(var0, var3, var2)) {
            return var3;
         }
      }

      if (var1 instanceof TypeAliasConstructorDescriptor) {
         DeclarationDescriptorWithVisibility var4 = findInvisibleMember(var0, ((TypeAliasConstructorDescriptor)var1).getUnderlyingConstructorDescriptor(), var2);
         if (var4 != null) {
            return var4;
         }
      }

      return null;
   }

   public static boolean inSameFile(DeclarationDescriptor var0, DeclarationDescriptor var1) {
      if (var0 == null) {
         $$$reportNull$$$0(6);
      }

      if (var1 == null) {
         $$$reportNull$$$0(7);
      }

      SourceFile var2 = DescriptorUtils.getContainingSourceFile(var1);
      return var2 != SourceFile.NO_SOURCE_FILE ? var2.equals(DescriptorUtils.getContainingSourceFile(var0)) : false;
   }

   public static boolean isPrivate(DescriptorVisibility var0) {
      if (var0 == null) {
         $$$reportNull$$$0(14);
      }

      boolean var1;
      if (var0 != PRIVATE && var0 != PRIVATE_TO_THIS) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public static boolean isVisibleIgnoringReceiver(DeclarationDescriptorWithVisibility var0, DeclarationDescriptor var1) {
      if (var0 == null) {
         $$$reportNull$$$0(2);
      }

      if (var1 == null) {
         $$$reportNull$$$0(3);
      }

      boolean var2;
      if (findInvisibleMember(ALWAYS_SUITABLE_RECEIVER, var0, var1) == null) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   private static void recordVisibilityMapping(DescriptorVisibility var0) {
      visibilitiesMapping.put(var0.getDelegate(), var0);
   }

   public static DescriptorVisibility toDescriptorVisibility(Visibility var0) {
      if (var0 == null) {
         $$$reportNull$$$0(15);
      }

      DescriptorVisibility var1 = visibilitiesMapping.get(var0);
      if (var1 != null) {
         if (var1 == null) {
            $$$reportNull$$$0(16);
         }

         return var1;
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("Inapplicable visibility: ");
         var2.append(var0);
         throw new IllegalArgumentException(var2.toString());
      }
   }
}
