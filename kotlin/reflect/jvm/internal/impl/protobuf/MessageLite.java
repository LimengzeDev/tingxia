package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.IOException;

public interface MessageLite extends MessageLiteOrBuilder {
   Parser<? extends MessageLite> getParserForType();

   int getSerializedSize();

   MessageLite.Builder newBuilderForType();

   MessageLite.Builder toBuilder();

   void writeTo(CodedOutputStream var1) throws IOException;

   public interface Builder extends Cloneable, MessageLiteOrBuilder {
      MessageLite build();

      MessageLite.Builder mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException;
   }
}
