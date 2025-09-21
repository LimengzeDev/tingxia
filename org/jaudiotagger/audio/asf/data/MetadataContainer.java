package org.jaudiotagger.audio.asf.data;

import java.io.IOException;
import java.io.OutputStream;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.jaudiotagger.audio.asf.io.WriteableChunk;
import org.jaudiotagger.audio.asf.util.Utils;

public class MetadataContainer extends Chunk implements WriteableChunk {
   static final boolean $assertionsDisabled = false;
   private final ContainerType containerType;
   private final Map<MetadataContainer.DescriptorPointer, List<MetadataDescriptor>> descriptors = new Hashtable<>();
   private final MetadataContainer.DescriptorPointer perfPoint = new MetadataContainer.DescriptorPointer(new MetadataDescriptor(""));

   public MetadataContainer(ContainerType var1) {
      this(var1, 0L, BigInteger.ZERO);
   }

   public MetadataContainer(ContainerType var1, long var2, BigInteger var4) {
      super(var1.getContainerGUID(), var2, var4);
      this.containerType = var1;
   }

   public MetadataContainer(GUID var1, long var2, BigInteger var4) {
      this(determineType(var1), var2, var4);
   }

   private static ContainerType determineType(GUID var0) throws IllegalArgumentException {
      Object var4 = null;
      ContainerType[] var5 = ContainerType.values();
      int var2 = var5.length;
      int var1 = 0;

      ContainerType var3;
      while (true) {
         var3 = (ContainerType)var4;
         if (var1 >= var2) {
            break;
         }

         var3 = var5[var1];
         if (var3.getContainerGUID().equals(var0)) {
            break;
         }

         var1++;
      }

      if (var3 != null) {
         return var3;
      } else {
         StringBuilder var6 = new StringBuilder();
         var6.append("Unknown metadata container specified by GUID (");
         var6.append(var0.toString());
         var6.append(")");
         throw new IllegalArgumentException(var6.toString());
      }
   }

   public final void addDescriptor(MetadataDescriptor param1) throws IllegalArgumentException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield org/jaudiotagger/audio/asf/data/MetadataContainer.containerType Lorg/jaudiotagger/audio/asf/data/ContainerType;
      // 04: aload 1
      // 05: invokevirtual org/jaudiotagger/audio/asf/data/MetadataDescriptor.getName ()Ljava/lang/String;
      // 08: aload 1
      // 09: invokevirtual org/jaudiotagger/audio/asf/data/MetadataDescriptor.getRawData ()[B
      // 0c: aload 1
      // 0d: invokevirtual org/jaudiotagger/audio/asf/data/MetadataDescriptor.getType ()I
      // 10: aload 1
      // 11: invokevirtual org/jaudiotagger/audio/asf/data/MetadataDescriptor.getStreamNumber ()I
      // 14: aload 1
      // 15: invokevirtual org/jaudiotagger/audio/asf/data/MetadataDescriptor.getLanguageIndex ()I
      // 18: invokevirtual org/jaudiotagger/audio/asf/data/ContainerType.assertConstraints (Ljava/lang/String;[BIII)V
      // 1b: aload 0
      // 1c: aload 1
      // 1d: invokevirtual org/jaudiotagger/audio/asf/data/MetadataContainer.isAddSupported (Lorg/jaudiotagger/audio/asf/data/MetadataDescriptor;)Z
      // 20: ifeq 95
      // 23: aload 0
      // 24: getfield org/jaudiotagger/audio/asf/data/MetadataContainer.perfPoint Lorg/jaudiotagger/audio/asf/data/MetadataContainer$DescriptorPointer;
      // 27: astore 2
      // 28: aload 2
      // 29: monitorenter
      // 2a: aload 0
      // 2b: getfield org/jaudiotagger/audio/asf/data/MetadataContainer.descriptors Ljava/util/Map;
      // 2e: aload 0
      // 2f: getfield org/jaudiotagger/audio/asf/data/MetadataContainer.perfPoint Lorg/jaudiotagger/audio/asf/data/MetadataContainer$DescriptorPointer;
      // 32: aload 1
      // 33: invokevirtual org/jaudiotagger/audio/asf/data/MetadataContainer$DescriptorPointer.setDescriptor (Lorg/jaudiotagger/audio/asf/data/MetadataDescriptor;)Lorg/jaudiotagger/audio/asf/data/MetadataContainer$DescriptorPointer;
      // 36: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 3b: checkcast java/util/List
      // 3e: astore 3
      // 3f: aload 2
      // 40: monitorexit
      // 41: aload 3
      // 42: ifnonnull 63
      // 45: new java/util/ArrayList
      // 48: dup
      // 49: invokespecial java/util/ArrayList.<init> ()V
      // 4c: astore 2
      // 4d: aload 0
      // 4e: getfield org/jaudiotagger/audio/asf/data/MetadataContainer.descriptors Ljava/util/Map;
      // 51: new org/jaudiotagger/audio/asf/data/MetadataContainer$DescriptorPointer
      // 54: dup
      // 55: aload 1
      // 56: invokespecial org/jaudiotagger/audio/asf/data/MetadataContainer$DescriptorPointer.<init> (Lorg/jaudiotagger/audio/asf/data/MetadataDescriptor;)V
      // 59: aload 2
      // 5a: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 5f: pop
      // 60: goto 87
      // 63: aload 3
      // 64: astore 2
      // 65: aload 3
      // 66: invokeinterface java/util/List.isEmpty ()Z 1
      // 6b: ifne 87
      // 6e: aload 0
      // 6f: getfield org/jaudiotagger/audio/asf/data/MetadataContainer.containerType Lorg/jaudiotagger/audio/asf/data/ContainerType;
      // 72: invokevirtual org/jaudiotagger/audio/asf/data/ContainerType.isMultiValued ()Z
      // 75: ifeq 7d
      // 78: aload 3
      // 79: astore 2
      // 7a: goto 87
      // 7d: new java/lang/IllegalArgumentException
      // 80: dup
      // 81: ldc "Container does not allow multiple values of descriptors with same name, language index and stream number"
      // 83: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 86: athrow
      // 87: aload 2
      // 88: aload 1
      // 89: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 8e: pop
      // 8f: return
      // 90: astore 1
      // 91: aload 2
      // 92: monitorexit
      // 93: aload 1
      // 94: athrow
      // 95: new java/lang/IllegalArgumentException
      // 98: dup
      // 99: ldc "Descriptor cannot be added, see isAddSupported(...)"
      // 9b: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 9e: athrow
   }

   protected final MetadataDescriptor assertDescriptor(String var1) {
      return this.assertDescriptor(var1, 0);
   }

   protected final MetadataDescriptor assertDescriptor(String var1, int var2) {
      List var3 = this.getDescriptorsByName(var1);
      MetadataDescriptor var4;
      if (var3 != null && !var3.isEmpty()) {
         var4 = (MetadataDescriptor)var3.get(0);
      } else {
         var4 = new MetadataDescriptor(this.getContainerType(), var1, var2);
         this.addDescriptor(var4);
      }

      return var4;
   }

   public final boolean containsDescriptor(MetadataDescriptor var1) {
      return this.descriptors.containsKey(this.perfPoint.setDescriptor(var1));
   }

   public final ContainerType getContainerType() {
      return this.containerType;
   }

   @Override
   public long getCurrentAsfChunkSize() {
      Iterator var3 = this.getDescriptors().iterator();
      long var1 = 26L;

      while (var3.hasNext()) {
         var1 += (long)((MetadataDescriptor)var3.next()).getCurrentAsfSize(this.containerType);
      }

      return var1;
   }

   public final int getDescriptorCount() {
      return this.getDescriptors().size();
   }

   public final List<MetadataDescriptor> getDescriptors() {
      ArrayList var2 = new ArrayList();
      Iterator var1 = this.descriptors.values().iterator();

      while (var1.hasNext()) {
         var2.addAll((List)var1.next());
      }

      return var2;
   }

   public final List<MetadataDescriptor> getDescriptorsByName(String var1) {
      ArrayList var3 = new ArrayList();

      for (List var2 : this.descriptors.values()) {
         if (!var2.isEmpty() && ((MetadataDescriptor)var2.get(0)).getName().equals(var1)) {
            var3.addAll(var2);
         }
      }

      return var3;
   }

   protected final String getValueFor(String var1) {
      List var2 = this.getDescriptorsByName(var1);
      if (var2 != null && !var2.isEmpty()) {
         var1 = ((MetadataDescriptor)var2.get(0)).getString();
      } else {
         var1 = "";
      }

      return var1;
   }

   public final boolean hasDescriptor(String var1) {
      return this.getDescriptorsByName(var1).isEmpty() ^ true;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public boolean isAddSupported(MetadataDescriptor var1) {
      boolean var2;
      if (this.getContainerType().checkConstraints(var1.getName(), var1.getRawData(), var1.getType(), var1.getStreamNumber(), var1.getLanguageIndex()) == null) {
         var2 = true;
      } else {
         var2 = false;
      }

      boolean var3 = var2;
      if (var2) {
         var3 = var2;
         if (!this.getContainerType().isMultiValued()) {
            MetadataContainer.DescriptorPointer var4 = this.perfPoint;
            synchronized (var4){} // $VF: monitorenter 

            label188: {
               Throwable var10000;
               label189: {
                  try {
                     var25 = this.descriptors.get(this.perfPoint.setDescriptor(var1));
                  } catch (Throwable var24) {
                     var10000 = var24;
                     boolean var10001 = false;
                     break label189;
                  }

                  if (var25 != null) {
                     try {
                        var2 = var25.isEmpty();
                     } catch (Throwable var23) {
                        var10000 = var23;
                        boolean var27 = false;
                        break label189;
                     }
                  }

                  label172:
                  try {
                     // $VF: monitorexit
                     break label188;
                  } catch (Throwable var22) {
                     var10000 = var22;
                     boolean var28 = false;
                     break label172;
                  }
               }

               while (true) {
                  Throwable var26 = var10000;

                  try {
                     // $VF: monitorexit
                     throw var26;
                  } catch (Throwable var21) {
                     var10000 = var21;
                     boolean var29 = false;
                     continue;
                  }
               }
            }

            var3 = var2;
         }
      }

      return var3;
   }

   @Override
   public final boolean isEmpty() {
      int var1 = this.getDescriptorCount();
      boolean var3 = true;
      boolean var2 = true;
      if (var1 != 0) {
         Iterator var4 = this.getDescriptors().iterator();

         while (true) {
            var3 = var2;
            if (!var2) {
               break;
            }

            var3 = var2;
            if (!var4.hasNext()) {
               break;
            }

            var2 &= ((MetadataDescriptor)var4.next()).isEmpty();
         }
      }

      return var3;
   }

   @Override
   public String prettyPrint(String var1) {
      StringBuilder var2 = new StringBuilder(super.prettyPrint(var1));

      for (MetadataDescriptor var4 : this.getDescriptors()) {
         var2.append(var1);
         var2.append("  |-> ");
         var2.append(var4);
         var2.append(Utils.LINE_SEPARATOR);
      }

      return var2.toString();
   }

   public final void removeDescriptorsByName(String var1) {
      Iterator var2 = this.descriptors.values().iterator();

      while (var2.hasNext()) {
         List var3 = (List)var2.next();
         if (!var3.isEmpty() && ((MetadataDescriptor)var3.get(0)).getName().equals(var1)) {
            var2.remove();
         }
      }
   }

   protected final void setStringValue(String var1, String var2) {
      this.assertDescriptor(var1).setStringValue(var2);
   }

   @Override
   public long writeInto(OutputStream var1) throws IOException {
      long var2 = this.getCurrentAsfChunkSize();
      List var4 = this.getDescriptors();
      var1.write(this.getGuid().getBytes());
      Utils.writeUINT64(var2, var1);
      Utils.writeUINT16(var4.size(), var1);
      Iterator var5 = var4.iterator();

      while (var5.hasNext()) {
         ((MetadataDescriptor)var5.next()).writeInto(var1, this.containerType);
      }

      return var2;
   }

   private static final class DescriptorPointer {
      static final boolean $assertionsDisabled = false;
      private MetadataDescriptor desc;

      public DescriptorPointer(MetadataDescriptor var1) {
         this.setDescriptor(var1);
      }

      @Override
      public boolean equals(Object var1) {
         boolean var3 = true;
         boolean var4;
         if (var1 == this) {
            var4 = true;
         } else {
            var4 = false;
         }

         boolean var5 = var4;
         if (var1 instanceof MetadataContainer.DescriptorPointer) {
            var5 = var4;
            if (!var4) {
               var1 = ((MetadataContainer.DescriptorPointer)var1).desc;
               var4 = this.desc.getName().equals(var1.getName());
               boolean var2;
               if (this.desc.getLanguageIndex() == var1.getLanguageIndex()) {
                  var2 = true;
               } else {
                  var2 = false;
               }

               if (this.desc.getStreamNumber() != var1.getStreamNumber()) {
                  var3 = false;
               }

               var5 = var4 & var2 & var3;
            }
         }

         return var5;
      }

      @Override
      public int hashCode() {
         return (this.desc.getName().hashCode() * 31 + this.desc.getLanguageIndex()) * 31 + this.desc.getStreamNumber();
      }

      protected MetadataContainer.DescriptorPointer setDescriptor(MetadataDescriptor var1) {
         this.desc = var1;
         return this;
      }
   }
}
