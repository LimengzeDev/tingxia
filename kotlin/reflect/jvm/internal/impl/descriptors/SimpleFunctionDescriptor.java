package kotlin.reflect.jvm.internal.impl.descriptors;

public interface SimpleFunctionDescriptor extends FunctionDescriptor {
   @Override
   FunctionDescriptor.CopyBuilder<? extends SimpleFunctionDescriptor> newCopyBuilder();
}
