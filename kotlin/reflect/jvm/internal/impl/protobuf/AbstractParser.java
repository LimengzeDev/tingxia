package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.IOException;
import java.io.InputStream;

public abstract class AbstractParser<MessageType extends MessageLite> implements Parser<MessageType> {
   private static final ExtensionRegistryLite EMPTY_REGISTRY = ExtensionRegistryLite.getEmptyRegistry();

   private MessageType checkMessageInitialized(MessageType var1) throws InvalidProtocolBufferException {
      if (var1 != null && !var1.isInitialized()) {
         throw this.newUninitializedMessageException((MessageType)var1).asInvalidProtocolBufferException().setUnfinishedMessage(var1);
      } else {
         return (MessageType)var1;
      }
   }

   private UninitializedMessageException newUninitializedMessageException(MessageType var1) {
      return var1 instanceof AbstractMessageLite ? ((AbstractMessageLite)var1).newUninitializedMessageException() : new UninitializedMessageException(var1);
   }

   public MessageType parseDelimitedFrom(InputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
      return this.checkMessageInitialized(this.parsePartialDelimitedFrom(var1, var2));
   }

   public MessageType parseFrom(InputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
      return this.checkMessageInitialized(this.parsePartialFrom(var1, var2));
   }

   public MessageType parseFrom(ByteString var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
      return this.checkMessageInitialized(this.parsePartialFrom(var1, var2));
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public MessageType parsePartialDelimitedFrom(InputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
      IOException var10000;
      label24: {
         int var3;
         try {
            var3 = var1.read();
         } catch (IOException var5) {
            var10000 = var5;
            boolean var10001 = false;
            break label24;
         }

         if (var3 == -1) {
            return null;
         }

         try {
            var3 = CodedInputStream.readRawVarint32(var3, var1);
         } catch (IOException var4) {
            var10000 = var4;
            boolean var8 = false;
            break label24;
         }

         return this.parsePartialFrom(new AbstractMessageLite.Builder.LimitedInputStream(var1, var3), var2);
      }

      IOException var6 = var10000;
      throw new InvalidProtocolBufferException(var6.getMessage());
   }

   public MessageType parsePartialFrom(InputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
      CodedInputStream var4 = CodedInputStream.newInstance(var1);
      MessageLite var5 = this.parsePartialFrom(var4, var2);

      try {
         var4.checkLastTagWas(0);
         return (MessageType)var5;
      } catch (InvalidProtocolBufferException var3) {
         throw var3.setUnfinishedMessage(var5);
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public MessageType parsePartialFrom(ByteString var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
      InvalidProtocolBufferException var10000;
      label23: {
         CodedInputStream var3;
         try {
            var3 = var1.newCodedInput();
            var7 = this.parsePartialFrom(var3, var2);
         } catch (InvalidProtocolBufferException var6) {
            var10000 = var6;
            boolean var10001 = false;
            break label23;
         }

         try {
            var3.checkLastTagWas(0);
            return (MessageType)var7;
         } catch (InvalidProtocolBufferException var5) {
            InvalidProtocolBufferException var9 = var5;

            try {
               throw var9.setUnfinishedMessage(var7);
            } catch (InvalidProtocolBufferException var4) {
               var10000 = var4;
               boolean var10 = false;
            }
         }
      }

      InvalidProtocolBufferException var8 = var10000;
      throw var8;
   }
}
