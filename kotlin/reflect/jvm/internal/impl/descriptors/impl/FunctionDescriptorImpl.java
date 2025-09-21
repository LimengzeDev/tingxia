package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.VariableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationsKt;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ExtensionReceiver;
import kotlin.reflect.jvm.internal.impl.types.DescriptorSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitution;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.utils.SmartList;

public abstract class FunctionDescriptorImpl extends DeclarationDescriptorNonRootImpl implements FunctionDescriptor {
   private ReceiverParameterDescriptor dispatchReceiverParameter;
   private ReceiverParameterDescriptor extensionReceiverParameter;
   private boolean hasStableParameterNames;
   private boolean hasSynthesizedParameterNames;
   private FunctionDescriptor initialSignatureDescriptor;
   private boolean isActual;
   private boolean isExpect;
   private boolean isExternal;
   private boolean isHiddenForResolutionEverywhereBesideSupercalls;
   private boolean isHiddenToOvercomeSignatureClash;
   private boolean isInfix;
   private boolean isInline;
   private boolean isOperator;
   private boolean isSuspend;
   private boolean isTailrec;
   private final CallableMemberDescriptor.Kind kind;
   private volatile Function0<Collection<FunctionDescriptor>> lazyOverriddenFunctionsTask;
   private Modality modality;
   private final FunctionDescriptor original;
   private Collection<? extends FunctionDescriptor> overriddenFunctions;
   private List<TypeParameterDescriptor> typeParameters;
   private KotlinType unsubstitutedReturnType;
   private List<ValueParameterDescriptor> unsubstitutedValueParameters;
   protected Map<CallableDescriptor.UserDataKey<?>, Object> userDataMap;
   private DescriptorVisibility visibility;

   protected FunctionDescriptorImpl(
      DeclarationDescriptor var1, FunctionDescriptor var2, Annotations var3, Name var4, CallableMemberDescriptor.Kind var5, SourceElement var6
   ) {
      if (var1 == null) {
         $$$reportNull$$$0(0);
      }

      if (var3 == null) {
         $$$reportNull$$$0(1);
      }

      if (var4 == null) {
         $$$reportNull$$$0(2);
      }

      if (var5 == null) {
         $$$reportNull$$$0(3);
      }

      if (var6 == null) {
         $$$reportNull$$$0(4);
      }

      super(var1, var3, var4, var6);
      this.visibility = DescriptorVisibilities.UNKNOWN;
      this.isOperator = false;
      this.isInfix = false;
      this.isExternal = false;
      this.isInline = false;
      this.isTailrec = false;
      this.isExpect = false;
      this.isActual = false;
      this.isHiddenToOvercomeSignatureClash = false;
      this.isHiddenForResolutionEverywhereBesideSupercalls = false;
      this.isSuspend = false;
      this.hasStableParameterNames = true;
      this.hasSynthesizedParameterNames = false;
      this.overriddenFunctions = null;
      this.lazyOverriddenFunctionsTask = null;
      this.initialSignatureDescriptor = null;
      this.userDataMap = null;
      Object var7 = var2;
      if (var2 == null) {
         var7 = this;
      }

      this.original = (FunctionDescriptor)var7;
      this.kind = var5;
   }

   private SourceElement getSourceToUseForCopy(boolean var1, FunctionDescriptor var2) {
      SourceElement var3;
      if (var1) {
         if (var2 == null) {
            var2 = this.getOriginal();
         }

         var3 = var2.getSource();
      } else {
         var3 = SourceElement.NO_SOURCE;
      }

      if (var3 == null) {
         $$$reportNull$$$0(25);
      }

      return var3;
   }

   public static List<ValueParameterDescriptor> getSubstitutedValueParameters(
      FunctionDescriptor var0, List<ValueParameterDescriptor> var1, TypeSubstitutor var2
   ) {
      if (var1 == null) {
         $$$reportNull$$$0(26);
      }

      if (var2 == null) {
         $$$reportNull$$$0(27);
      }

      return getSubstitutedValueParameters(var0, var1, var2, false, false, null);
   }

   public static List<ValueParameterDescriptor> getSubstitutedValueParameters(
      FunctionDescriptor var0, List<ValueParameterDescriptor> var1, TypeSubstitutor var2, boolean var3, boolean var4, boolean[] var5
   ) {
      if (var1 == null) {
         $$$reportNull$$$0(28);
      }

      if (var2 == null) {
         $$$reportNull$$$0(29);
      }

      ArrayList var13 = new ArrayList(var1.size());

      for (ValueParameterDescriptor var12 : var1) {
         KotlinType var15 = var2.substitute(var12.getType(), Variance.IN_VARIANCE);
         KotlinType var10 = var12.getVarargElementType();
         KotlinType var18;
         if (var10 == null) {
            var18 = null;
         } else {
            var18 = var2.substitute(var10, Variance.IN_VARIANCE);
         }

         if (var15 == null) {
            return null;
         }

         if ((var15 != var12.getType() || var10 != var18) && var5 != null) {
            var5[0] = true;
         }

         Function0 var19;
         if (var12 instanceof ValueParameterDescriptorImpl.WithDestructuringDeclaration) {
            var19 = new Function0<List<VariableDescriptor>>(((ValueParameterDescriptorImpl.WithDestructuringDeclaration)var12).getDestructuringVariables()) {
               final List val$destructuringVariables;

               {
                  this.val$destructuringVariables = var1;
               }

               public List<VariableDescriptor> invoke() {
                  return this.val$destructuringVariables;
               }
            };
         } else {
            var19 = null;
         }

         ValueParameterDescriptor var11;
         if (var3) {
            var11 = null;
         } else {
            var11 = var12;
         }

         int var6 = var12.getIndex();
         Annotations var17 = var12.getAnnotations();
         Name var16 = var12.getName();
         boolean var8 = var12.declaresDefaultValue();
         boolean var7 = var12.isCrossinline();
         boolean var9 = var12.isNoinline();
         SourceElement var20;
         if (var4) {
            var20 = var12.getSource();
         } else {
            var20 = SourceElement.NO_SOURCE;
         }

         var13.add(
            ValueParameterDescriptorImpl.createWithDestructuringDeclarations(var0, var11, var6, var17, var16, var15, var8, var7, var9, var18, var20, var19)
         );
      }

      return var13;
   }

   private void performOverriddenLazyCalculationIfNeeded() {
      Function0 var1 = this.lazyOverriddenFunctionsTask;
      if (var1 != null) {
         this.overriddenFunctions = (Collection<? extends FunctionDescriptor>)var1.invoke();
         this.lazyOverriddenFunctionsTask = null;
      }
   }

   private void setHiddenForResolutionEverywhereBesideSupercalls(boolean var1) {
      this.isHiddenForResolutionEverywhereBesideSupercalls = var1;
   }

   private void setHiddenToOvercomeSignatureClash(boolean var1) {
      this.isHiddenToOvercomeSignatureClash = var1;
   }

   private void setInitialSignatureDescriptor(FunctionDescriptor var1) {
      this.initialSignatureDescriptor = var1;
   }

   @Override
   public <R, D> R accept(DeclarationDescriptorVisitor<R, D> var1, D var2) {
      return (R)var1.visitFunctionDescriptor(this, var2);
   }

   public FunctionDescriptor copy(DeclarationDescriptor var1, Modality var2, DescriptorVisibility var3, CallableMemberDescriptor.Kind var4, boolean var5) {
      FunctionDescriptor var6 = this.newCopyBuilder().setOwner(var1).setModality(var2).setVisibility(var3).setKind(var4).setCopyOverrides(var5).build();
      if (var6 == null) {
         $$$reportNull$$$0(24);
      }

      return var6;
   }

   protected abstract FunctionDescriptorImpl createSubstitutedCopy(
      DeclarationDescriptor var1, FunctionDescriptor var2, CallableMemberDescriptor.Kind var3, Name var4, Annotations var5, SourceElement var6
   );

   protected FunctionDescriptor doSubstitute(FunctionDescriptorImpl.CopyConfiguration var1) {
      if (var1 == null) {
         $$$reportNull$$$0(23);
      }

      boolean[] var8 = new boolean[1];
      Annotations var4;
      if (var1.additionalAnnotations != null) {
         var4 = AnnotationsKt.composeAnnotations(this.getAnnotations(), var1.additionalAnnotations);
      } else {
         var4 = this.getAnnotations();
      }

      FunctionDescriptorImpl var6 = this.createSubstitutedCopy(
         var1.newOwner, var1.original, var1.kind, var1.name, var4, this.getSourceToUseForCopy(var1.preserveSourceElement, var1.original)
      );
      List var18;
      if (var1.newTypeParameters == null) {
         var18 = this.getTypeParameters();
      } else {
         var18 = var1.newTypeParameters;
      }

      var8[0] |= var18.isEmpty() ^ true;
      ArrayList var9 = new ArrayList(var18.size());
      TypeSubstitutor var7 = DescriptorSubstitutor.substituteTypeParameters(var18, var1.substitution, var6, var9, var8);
      if (var7 == null) {
         return null;
      } else {
         ReceiverParameterDescriptorImpl var19;
         if (var1.newExtensionReceiverParameter != null) {
            KotlinType var5 = var7.substitute(var1.newExtensionReceiverParameter.getType(), Variance.IN_VARIANCE);
            if (var5 == null) {
               return null;
            }

            var19 = new ReceiverParameterDescriptorImpl(
               var6, new ExtensionReceiver(var6, var5, var1.newExtensionReceiverParameter.getValue()), var1.newExtensionReceiverParameter.getAnnotations()
            );
            boolean var3 = var8[0];
            boolean var2;
            if (var5 != var1.newExtensionReceiverParameter.getType()) {
               var2 = true;
            } else {
               var2 = false;
            }

            var8[0] = var2 | var3;
         } else {
            var19 = null;
         }

         ReceiverParameterDescriptor var22;
         if (var1.dispatchReceiverParameter != null) {
            var22 = var1.dispatchReceiverParameter.substitute(var7);
            if (var22 == null) {
               return null;
            }

            boolean var15 = var8[0];
            boolean var13;
            if (var22 != var1.dispatchReceiverParameter) {
               var13 = true;
            } else {
               var13 = false;
            }

            var8[0] = var15 | var13;
         } else {
            var22 = null;
         }

         List var10 = getSubstitutedValueParameters(
            var6, var1.newValueParameterDescriptors, var7, var1.dropOriginalInContainingParts, var1.preserveSourceElement, var8
         );
         if (var10 == null) {
            return null;
         } else {
            KotlinType var11 = var7.substitute(var1.newReturnType, Variance.OUT_VARIANCE);
            if (var11 == null) {
               return null;
            } else {
               boolean var16 = var8[0];
               boolean var14;
               if (var11 != var1.newReturnType) {
                  var14 = true;
               } else {
                  var14 = false;
               }

               var8[0] = var16 | var14;
               if (!var8[0] && var1.justForTypeSubstitution) {
                  return this;
               } else {
                  var6.initialize(var19, var22, var9, var10, var11, var1.newModality, var1.newVisibility);
                  var6.setOperator(this.isOperator);
                  var6.setInfix(this.isInfix);
                  var6.setExternal(this.isExternal);
                  var6.setInline(this.isInline);
                  var6.setTailrec(this.isTailrec);
                  var6.setSuspend(this.isSuspend);
                  var6.setExpect(this.isExpect);
                  var6.setActual(this.isActual);
                  var6.setHasStableParameterNames(this.hasStableParameterNames);
                  var6.setHiddenToOvercomeSignatureClash(var1.isHiddenToOvercomeSignatureClash);
                  var6.setHiddenForResolutionEverywhereBesideSupercalls(var1.isHiddenForResolutionEverywhereBesideSupercalls);
                  if (var1.newHasSynthesizedParameterNames != null) {
                     var16 = var1.newHasSynthesizedParameterNames;
                  } else {
                     var16 = this.hasSynthesizedParameterNames;
                  }

                  var6.setHasSynthesizedParameterNames(var16);
                  if (!var1.userDataMap.isEmpty() || this.userDataMap != null) {
                     Map var20 = var1.userDataMap;
                     Map var23 = this.userDataMap;
                     if (var23 != null) {
                        for (Entry var24 : var23.entrySet()) {
                           if (!var20.containsKey(var24.getKey())) {
                              var20.put(var24.getKey(), var24.getValue());
                           }
                        }
                     }

                     if (var20.size() == 1) {
                        var6.userDataMap = Collections.singletonMap(
                           (CallableDescriptor.UserDataKey<?>)var20.keySet().iterator().next(), var20.values().iterator().next()
                        );
                     } else {
                        var6.userDataMap = var20;
                     }
                  }

                  if (var1.signatureChange || this.getInitialSignatureDescriptor() != null) {
                     if (this.getInitialSignatureDescriptor() != null) {
                        var4 = this.getInitialSignatureDescriptor();
                     } else {
                        var4 = this;
                     }

                     var6.setInitialSignatureDescriptor(var4.substitute(var7));
                  }

                  if (var1.copyOverrides && !this.getOriginal().getOverriddenDescriptors().isEmpty()) {
                     if (var1.substitution.isEmpty()) {
                        Function0 var12 = this.lazyOverriddenFunctionsTask;
                        if (var12 != null) {
                           var6.lazyOverriddenFunctionsTask = var12;
                        } else {
                           var6.setOverriddenDescriptors(this.getOverriddenDescriptors());
                        }
                     } else {
                        var6.lazyOverriddenFunctionsTask = new Function0<Collection<FunctionDescriptor>>(this, var7) {
                           final FunctionDescriptorImpl this$0;
                           final TypeSubstitutor val$substitutor;

                           {
                              this.this$0 = var1;
                              this.val$substitutor = var2;
                           }

                           public Collection<FunctionDescriptor> invoke() {
                              SmartList var2 = new SmartList();
                              Iterator var1 = this.this$0.getOverriddenDescriptors().iterator();

                              while (var1.hasNext()) {
                                 var2.add(((FunctionDescriptor)var1.next()).substitute(this.val$substitutor));
                              }

                              return var2;
                           }
                        };
                     }
                  }

                  return var6;
               }
            }
         }
      }
   }

   @Override
   public ReceiverParameterDescriptor getDispatchReceiverParameter() {
      return this.dispatchReceiverParameter;
   }

   @Override
   public ReceiverParameterDescriptor getExtensionReceiverParameter() {
      return this.extensionReceiverParameter;
   }

   @Override
   public FunctionDescriptor getInitialSignatureDescriptor() {
      return this.initialSignatureDescriptor;
   }

   @Override
   public CallableMemberDescriptor.Kind getKind() {
      CallableMemberDescriptor.Kind var1 = this.kind;
      if (var1 == null) {
         $$$reportNull$$$0(19);
      }

      return var1;
   }

   @Override
   public Modality getModality() {
      Modality var1 = this.modality;
      if (var1 == null) {
         $$$reportNull$$$0(13);
      }

      return var1;
   }

   @Override
   public FunctionDescriptor getOriginal() {
      FunctionDescriptor var1 = this.original;
      if (var1 == this) {
         var1 = this;
      } else {
         var1 = var1.getOriginal();
      }

      if (var1 == null) {
         $$$reportNull$$$0(18);
      }

      return var1;
   }

   @Override
   public Collection<? extends FunctionDescriptor> getOverriddenDescriptors() {
      this.performOverriddenLazyCalculationIfNeeded();
      Object var1 = this.overriddenFunctions;
      if (var1 == null) {
         var1 = Collections.emptyList();
      }

      if (var1 == null) {
         $$$reportNull$$$0(12);
      }

      return (Collection<? extends FunctionDescriptor>)var1;
   }

   @Override
   public KotlinType getReturnType() {
      return this.unsubstitutedReturnType;
   }

   @Override
   public List<TypeParameterDescriptor> getTypeParameters() {
      List var1 = this.typeParameters;
      if (var1 != null) {
         if (var1 == null) {
            $$$reportNull$$$0(16);
         }

         return var1;
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("typeParameters == null for ");
         var2.append(this);
         throw new IllegalStateException(var2.toString());
      }
   }

   @Override
   public <V> V getUserData(CallableDescriptor.UserDataKey<V> var1) {
      Map var2 = this.userDataMap;
      return (V)(var2 == null ? null : var2.get(var1));
   }

   @Override
   public List<ValueParameterDescriptor> getValueParameters() {
      List var1 = this.unsubstitutedValueParameters;
      if (var1 == null) {
         $$$reportNull$$$0(17);
      }

      return var1;
   }

   @Override
   public DescriptorVisibility getVisibility() {
      DescriptorVisibility var1 = this.visibility;
      if (var1 == null) {
         $$$reportNull$$$0(14);
      }

      return var1;
   }

   public boolean hasStableParameterNames() {
      return this.hasStableParameterNames;
   }

   @Override
   public boolean hasSynthesizedParameterNames() {
      return this.hasSynthesizedParameterNames;
   }

   public FunctionDescriptorImpl initialize(
      ReceiverParameterDescriptor var1,
      ReceiverParameterDescriptor var2,
      List<? extends TypeParameterDescriptor> var3,
      List<ValueParameterDescriptor> var4,
      KotlinType var5,
      Modality var6,
      DescriptorVisibility var7
   ) {
      if (var3 == null) {
         $$$reportNull$$$0(5);
      }

      if (var4 == null) {
         $$$reportNull$$$0(6);
      }

      if (var7 == null) {
         $$$reportNull$$$0(7);
      }

      this.typeParameters = CollectionsKt.toList(var3);
      this.unsubstitutedValueParameters = CollectionsKt.toList(var4);
      this.unsubstitutedReturnType = var5;
      this.modality = var6;
      this.visibility = var7;
      this.extensionReceiverParameter = var1;
      this.dispatchReceiverParameter = var2;
      byte var10 = 0;
      int var9 = 0;

      while (true) {
         int var8 = var10;
         if (var9 >= var3.size()) {
            while (var8 < var4.size()) {
               ValueParameterDescriptor var12 = (ValueParameterDescriptor)var4.get(var8);
               if (var12.getIndex() != var8 + 0) {
                  StringBuilder var14 = new StringBuilder();
                  var14.append(var12);
                  var14.append("index is ");
                  var14.append(var12.getIndex());
                  var14.append(" but position is ");
                  var14.append(var8);
                  throw new IllegalStateException(var14.toString());
               }

               var8++;
            }

            return this;
         }

         TypeParameterDescriptor var11 = (TypeParameterDescriptor)var3.get(var9);
         if (var11.getIndex() != var9) {
            StringBuilder var13 = new StringBuilder();
            var13.append(var11);
            var13.append(" index is ");
            var13.append(var11.getIndex());
            var13.append(" but position is ");
            var13.append(var9);
            throw new IllegalStateException(var13.toString());
         }

         var9++;
      }
   }

   @Override
   public boolean isActual() {
      return this.isActual;
   }

   @Override
   public boolean isExpect() {
      return this.isExpect;
   }

   @Override
   public boolean isExternal() {
      return this.isExternal;
   }

   @Override
   public boolean isHiddenForResolutionEverywhereBesideSupercalls() {
      return this.isHiddenForResolutionEverywhereBesideSupercalls;
   }

   @Override
   public boolean isHiddenToOvercomeSignatureClash() {
      return this.isHiddenToOvercomeSignatureClash;
   }

   @Override
   public boolean isInfix() {
      if (this.isInfix) {
         return true;
      } else {
         Iterator var1 = this.getOriginal().getOverriddenDescriptors().iterator();

         while (var1.hasNext()) {
            if (((FunctionDescriptor)var1.next()).isInfix()) {
               return true;
            }
         }

         return false;
      }
   }

   @Override
   public boolean isInline() {
      return this.isInline;
   }

   @Override
   public boolean isOperator() {
      if (this.isOperator) {
         return true;
      } else {
         Iterator var1 = this.getOriginal().getOverriddenDescriptors().iterator();

         while (var1.hasNext()) {
            if (((FunctionDescriptor)var1.next()).isOperator()) {
               return true;
            }
         }

         return false;
      }
   }

   @Override
   public boolean isSuspend() {
      return this.isSuspend;
   }

   @Override
   public boolean isTailrec() {
      return this.isTailrec;
   }

   @Override
   public FunctionDescriptor.CopyBuilder<? extends FunctionDescriptor> newCopyBuilder() {
      FunctionDescriptorImpl.CopyConfiguration var1 = this.newCopyBuilder(TypeSubstitutor.EMPTY);
      if (var1 == null) {
         $$$reportNull$$$0(21);
      }

      return var1;
   }

   protected FunctionDescriptorImpl.CopyConfiguration newCopyBuilder(TypeSubstitutor var1) {
      if (var1 == null) {
         $$$reportNull$$$0(22);
      }

      return new FunctionDescriptorImpl.CopyConfiguration(
         this,
         var1.getSubstitution(),
         this.getContainingDeclaration(),
         this.getModality(),
         this.getVisibility(),
         this.getKind(),
         this.getValueParameters(),
         this.getExtensionReceiverParameter(),
         this.getReturnType(),
         null
      );
   }

   public <V> void putInUserDataMap(CallableDescriptor.UserDataKey<V> var1, Object var2) {
      if (this.userDataMap == null) {
         this.userDataMap = new LinkedHashMap<>();
      }

      this.userDataMap.put(var1, var2);
   }

   public void setActual(boolean var1) {
      this.isActual = var1;
   }

   public void setExpect(boolean var1) {
      this.isExpect = var1;
   }

   public void setExternal(boolean var1) {
      this.isExternal = var1;
   }

   public void setHasStableParameterNames(boolean var1) {
      this.hasStableParameterNames = var1;
   }

   public void setHasSynthesizedParameterNames(boolean var1) {
      this.hasSynthesizedParameterNames = var1;
   }

   public void setInfix(boolean var1) {
      this.isInfix = var1;
   }

   public void setInline(boolean var1) {
      this.isInline = var1;
   }

   public void setOperator(boolean var1) {
      this.isOperator = var1;
   }

   @Override
   public void setOverriddenDescriptors(Collection<? extends CallableMemberDescriptor> var1) {
      if (var1 == null) {
         $$$reportNull$$$0(15);
      }

      this.overriddenFunctions = var1;
      Iterator var2 = var1.iterator();

      while (var2.hasNext()) {
         if (((FunctionDescriptor)var2.next()).isHiddenForResolutionEverywhereBesideSupercalls()) {
            this.isHiddenForResolutionEverywhereBesideSupercalls = true;
            break;
         }
      }
   }

   public void setReturnType(KotlinType var1) {
      if (var1 == null) {
         $$$reportNull$$$0(10);
      }

      this.unsubstitutedReturnType = var1;
   }

   public void setSuspend(boolean var1) {
      this.isSuspend = var1;
   }

   public void setTailrec(boolean var1) {
      this.isTailrec = var1;
   }

   public void setVisibility(DescriptorVisibility var1) {
      if (var1 == null) {
         $$$reportNull$$$0(9);
      }

      this.visibility = var1;
   }

   @Override
   public FunctionDescriptor substitute(TypeSubstitutor var1) {
      if (var1 == null) {
         $$$reportNull$$$0(20);
      }

      return (FunctionDescriptor)(var1.isEmpty()
         ? this
         : this.newCopyBuilder(var1).setOriginal(this.getOriginal()).setPreserveSourceElement().setJustForTypeSubstitution(true).build());
   }

   public class CopyConfiguration implements FunctionDescriptor.CopyBuilder<FunctionDescriptor> {
      private Annotations additionalAnnotations;
      protected boolean copyOverrides;
      protected ReceiverParameterDescriptor dispatchReceiverParameter;
      protected boolean dropOriginalInContainingParts;
      private boolean isHiddenForResolutionEverywhereBesideSupercalls;
      private boolean isHiddenToOvercomeSignatureClash;
      protected boolean justForTypeSubstitution;
      protected CallableMemberDescriptor.Kind kind;
      protected Name name;
      protected ReceiverParameterDescriptor newExtensionReceiverParameter;
      private Boolean newHasSynthesizedParameterNames;
      protected Modality newModality;
      protected DeclarationDescriptor newOwner;
      protected KotlinType newReturnType;
      private List<TypeParameterDescriptor> newTypeParameters;
      protected List<ValueParameterDescriptor> newValueParameterDescriptors;
      protected DescriptorVisibility newVisibility;
      protected FunctionDescriptor original;
      protected boolean preserveSourceElement;
      protected boolean signatureChange;
      protected TypeSubstitution substitution;
      final FunctionDescriptorImpl this$0;
      private Map<CallableDescriptor.UserDataKey<?>, Object> userDataMap;

      public CopyConfiguration(
         TypeSubstitution var1,
         DeclarationDescriptor var2,
         Modality var3,
         DescriptorVisibility var4,
         CallableMemberDescriptor.Kind var5,
         List<ValueParameterDescriptor> var6,
         ReceiverParameterDescriptor var7,
         KotlinType var8,
         Name var9,
         Name var10
      ) {
         if (var2 == null) {
            $$$reportNull$$$0(0);
         }

         if (var3 == null) {
            $$$reportNull$$$0(1);
         }

         if (var4 == null) {
            $$$reportNull$$$0(2);
         }

         if (var5 == null) {
            $$$reportNull$$$0(3);
         }

         if (var6 == null) {
            $$$reportNull$$$0(4);
         }

         if (var7 == null) {
            $$$reportNull$$$0(5);
         }

         if (var9 == null) {
            $$$reportNull$$$0(6);
         }

         this.this$0 = var1;
         super();
         this.original = null;
         this.dispatchReceiverParameter = var1.dispatchReceiverParameter;
         this.copyOverrides = true;
         this.signatureChange = false;
         this.preserveSourceElement = false;
         this.dropOriginalInContainingParts = false;
         this.isHiddenToOvercomeSignatureClash = var1.isHiddenToOvercomeSignatureClash();
         this.newTypeParameters = null;
         this.additionalAnnotations = null;
         this.isHiddenForResolutionEverywhereBesideSupercalls = var1.isHiddenForResolutionEverywhereBesideSupercalls();
         this.userDataMap = new LinkedHashMap<>();
         this.newHasSynthesizedParameterNames = null;
         this.justForTypeSubstitution = false;
         this.substitution = var2;
         this.newOwner = var3;
         this.newModality = var4;
         this.newVisibility = var5;
         this.kind = var6;
         this.newValueParameterDescriptors = var7;
         this.newExtensionReceiverParameter = var8;
         this.newReturnType = var9;
         this.name = var10;
      }

      @Override
      public FunctionDescriptor build() {
         return this.this$0.doSubstitute(this);
      }

      public FunctionDescriptorImpl.CopyConfiguration setAdditionalAnnotations(Annotations var1) {
         if (var1 == null) {
            $$$reportNull$$$0(32);
         }

         this.additionalAnnotations = var1;
         return this;
      }

      public FunctionDescriptorImpl.CopyConfiguration setCopyOverrides(boolean var1) {
         this.copyOverrides = var1;
         return this;
      }

      public FunctionDescriptorImpl.CopyConfiguration setDispatchReceiverParameter(ReceiverParameterDescriptor var1) {
         this.dispatchReceiverParameter = var1;
         return this;
      }

      public FunctionDescriptorImpl.CopyConfiguration setDropOriginalInContainingParts() {
         this.dropOriginalInContainingParts = true;
         return this;
      }

      public FunctionDescriptorImpl.CopyConfiguration setExtensionReceiverParameter(ReceiverParameterDescriptor var1) {
         this.newExtensionReceiverParameter = var1;
         return this;
      }

      public FunctionDescriptorImpl.CopyConfiguration setHasSynthesizedParameterNames(boolean var1) {
         this.newHasSynthesizedParameterNames = var1;
         return this;
      }

      public FunctionDescriptorImpl.CopyConfiguration setHiddenForResolutionEverywhereBesideSupercalls() {
         this.isHiddenForResolutionEverywhereBesideSupercalls = true;
         return this;
      }

      public FunctionDescriptorImpl.CopyConfiguration setHiddenToOvercomeSignatureClash() {
         this.isHiddenToOvercomeSignatureClash = true;
         return this;
      }

      public FunctionDescriptorImpl.CopyConfiguration setJustForTypeSubstitution(boolean var1) {
         this.justForTypeSubstitution = var1;
         return this;
      }

      public FunctionDescriptorImpl.CopyConfiguration setKind(CallableMemberDescriptor.Kind var1) {
         if (var1 == null) {
            $$$reportNull$$$0(13);
         }

         this.kind = var1;
         return this;
      }

      public FunctionDescriptorImpl.CopyConfiguration setModality(Modality var1) {
         if (var1 == null) {
            $$$reportNull$$$0(9);
         }

         this.newModality = var1;
         return this;
      }

      public FunctionDescriptorImpl.CopyConfiguration setName(Name var1) {
         if (var1 == null) {
            $$$reportNull$$$0(16);
         }

         this.name = var1;
         return this;
      }

      public FunctionDescriptorImpl.CopyConfiguration setOriginal(CallableMemberDescriptor var1) {
         this.original = (FunctionDescriptor)var1;
         return this;
      }

      public FunctionDescriptorImpl.CopyConfiguration setOwner(DeclarationDescriptor var1) {
         if (var1 == null) {
            $$$reportNull$$$0(7);
         }

         this.newOwner = var1;
         return this;
      }

      public FunctionDescriptorImpl.CopyConfiguration setPreserveSourceElement() {
         this.preserveSourceElement = true;
         return this;
      }

      public FunctionDescriptorImpl.CopyConfiguration setReturnType(KotlinType var1) {
         if (var1 == null) {
            $$$reportNull$$$0(22);
         }

         this.newReturnType = var1;
         return this;
      }

      public FunctionDescriptorImpl.CopyConfiguration setSignatureChange() {
         this.signatureChange = true;
         return this;
      }

      public FunctionDescriptorImpl.CopyConfiguration setSubstitution(TypeSubstitution var1) {
         if (var1 == null) {
            $$$reportNull$$$0(34);
         }

         this.substitution = var1;
         return this;
      }

      public FunctionDescriptorImpl.CopyConfiguration setTypeParameters(List<TypeParameterDescriptor> var1) {
         if (var1 == null) {
            $$$reportNull$$$0(20);
         }

         this.newTypeParameters = var1;
         return this;
      }

      public FunctionDescriptorImpl.CopyConfiguration setValueParameters(List<ValueParameterDescriptor> var1) {
         if (var1 == null) {
            $$$reportNull$$$0(18);
         }

         this.newValueParameterDescriptors = var1;
         return this;
      }

      public FunctionDescriptorImpl.CopyConfiguration setVisibility(DescriptorVisibility var1) {
         if (var1 == null) {
            $$$reportNull$$$0(11);
         }

         this.newVisibility = var1;
         return this;
      }
   }
}
