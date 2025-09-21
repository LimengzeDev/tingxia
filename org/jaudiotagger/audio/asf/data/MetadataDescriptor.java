package org.jaudiotagger.audio.asf.data;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.logging.Logger;
import org.jaudiotagger.audio.asf.util.Utils;
import org.jaudiotagger.logging.ErrorMessage;
import org.jaudiotagger.tag.TagOptionSingleton;

public class MetadataDescriptor implements Comparable<MetadataDescriptor>, Cloneable {
   static final boolean $assertionsDisabled = false;
   public static final long DWORD_MAXVALUE = new BigInteger("FFFFFFFF", 16).longValue();
   private static final Logger LOGGER = Logger.getLogger("org.jaudiotagger.audio.asf.data");
   public static final int MAX_LANG_INDEX = 127;
   public static final int MAX_STREAM_NUMBER = 127;
   public static final BigInteger QWORD_MAXVALUE = new BigInteger("FFFFFFFFFFFFFFFF", 16);
   public static final int TYPE_BINARY = 1;
   public static final int TYPE_BOOLEAN = 2;
   public static final int TYPE_DWORD = 3;
   public static final int TYPE_GUID = 6;
   public static final int TYPE_QWORD = 4;
   public static final int TYPE_STRING = 0;
   public static final int TYPE_WORD = 5;
   public static final int WORD_MAXVALUE = 65535;
   private final ContainerType containerType;
   private byte[] content = new byte[0];
   private int descriptorType;
   private int languageIndex = 0;
   private final String name;
   private int streamNumber = 0;

   public MetadataDescriptor(String var1) {
      this(var1, 0);
   }

   public MetadataDescriptor(String var1, int var2) {
      this(ContainerType.METADATA_LIBRARY_OBJECT, var1, var2, 0, 0);
   }

   public MetadataDescriptor(ContainerType var1, String var2, int var3) {
      this(var1, var2, var3, 0, 0);
   }

   public MetadataDescriptor(ContainerType var1, String var2, int var3, int var4, int var5) {
      var1.assertConstraints(var2, new byte[0], var3, var4, var5);
      this.containerType = var1;
      this.name = var2;
      this.descriptorType = var3;
      this.streamNumber = var4;
      this.languageIndex = var5;
   }

   public BigInteger asNumber() {
      BigInteger var5;
      switch (this.descriptorType) {
         case 0:
            var5 = new BigInteger(this.getString(), 10);
            break;
         case 1:
         case 2:
         case 3:
         case 4:
         case 5:
            if (this.content.length > 8) {
               throw new NumberFormatException("Binary data would exceed QWORD");
            }

            var5 = null;
            break;
         case 6:
            throw new NumberFormatException("GUID cannot be converted to a number.");
         default:
            throw new IllegalStateException();
      }

      BigInteger var6 = var5;
      if (var5 == null) {
         int var3 = this.content.length;
         byte[] var8 = new byte[var3];
         int var1 = 0;

         while (var1 < var3) {
            byte[] var7 = this.content;
            int var4 = var7.length;
            int var2 = var1 + 1;
            var8[var1] = var7[var4 - var2];
            var1 = var2;
         }

         var6 = new BigInteger(1, var8);
      }

      return var6;
   }

   @Override
   public Object clone() throws CloneNotSupportedException {
      return super.clone();
   }

   public int compareTo(MetadataDescriptor var1) {
      return this.getName().compareTo(var1.getName());
   }

   public MetadataDescriptor createCopy() {
      MetadataDescriptor var1 = new MetadataDescriptor(this.containerType, this.name, this.descriptorType, this.streamNumber, this.languageIndex);
      var1.content = this.getRawData();
      return var1;
   }

   @Override
   public boolean equals(Object var1) {
      boolean var3 = var1 instanceof MetadataDescriptor;
      boolean var2 = true;
      if (var3) {
         if (var1 == this) {
            return var2;
         }

         var1 = var1;
         if (var1.getName().equals(this.getName())
            && var1.descriptorType == this.descriptorType
            && var1.languageIndex == this.languageIndex
            && var1.streamNumber == this.streamNumber
            && Arrays.equals(this.content, var1.content)) {
            return var2;
         }
      }

      return false;
   }

   public boolean getBoolean() {
      byte[] var4 = this.content;
      int var1 = var4.length;
      boolean var3 = false;
      boolean var2 = var3;
      if (var1 > 0) {
         var2 = var3;
         if (var4[0] != 0) {
            var2 = true;
         }
      }

      return var2;
   }

   @Deprecated
   public byte[] getBytes() {
      ByteArrayOutputStream var1 = new ByteArrayOutputStream();

      try {
         this.writeInto(var1, this.containerType);
      } catch (IOException var3) {
         LOGGER.warning(var3.getMessage());
      }

      return var1.toByteArray();
   }

   public ContainerType getContainerType() {
      return this.containerType;
   }

   public int getCurrentAsfSize(ContainerType var1) {
      byte var2;
      if (var1 != ContainerType.EXTENDED_CONTENT) {
         var2 = 14;
      } else {
         var2 = 8;
      }

      var2 += this.getName().length() * 2;
      int var3;
      if (this.getType() == 2) {
         var3 = var2 + 2;
         if (var1 != ContainerType.EXTENDED_CONTENT) {
            return var3;
         }
      } else {
         var3 = var2 + this.content.length;
         if (this.getType() != 0) {
            return var3;
         }
      }

      return var3 + 2;
   }

   public GUID getGuid() {
      GUID var1;
      if (this.getType() == 6 && this.content.length == 16) {
         var1 = new GUID(this.content);
      } else {
         var1 = null;
      }

      return var1;
   }

   public int getLanguageIndex() {
      return this.languageIndex;
   }

   public String getName() {
      return this.name;
   }

   public long getNumber() {
      int var2 = this.getType();
      byte var1 = 4;
      if (var2 != 2) {
         if (var2 != 3) {
            if (var2 != 4) {
               if (var2 != 5) {
                  StringBuilder var5 = new StringBuilder();
                  var5.append("The current type doesn't allow an interpretation as a number. (");
                  var5.append(this.getType());
                  var5.append(")");
                  throw new UnsupportedOperationException(var5.toString());
               }

               var1 = 2;
            } else {
               var1 = 8;
            }
         }
      } else {
         var1 = 1;
      }

      if (var1 > this.content.length) {
         throw new IllegalStateException("The stored data cannot represent the type of current object.");
      } else {
         long var3 = 0L;

         for (int var6 = 0; var6 < var1; var6++) {
            var3 |= ((long)this.content[var6] & 255L) << var6 * 8;
         }

         return var3;
      }
   }

   public byte[] getRawData() {
      byte[] var2 = this.content;
      byte[] var1 = new byte[var2.length];
      System.arraycopy(var2, 0, var1, 0, var2.length);
      return var1;
   }

   public int getRawDataSize() {
      return this.content.length;
   }

   public int getStreamNumber() {
      return this.streamNumber;
   }

   public String getString() {
      String var1;
      switch (this.getType()) {
         case 0:
            try {
               var1 = new String(this.content, "UTF-16LE");
            } catch (UnsupportedEncodingException var2) {
               LOGGER.warning(var2.getMessage());
               var1 = null;
            }
            break;
         case 1:
            var1 = "binary data";
            break;
         case 2:
            var1 = String.valueOf(this.getBoolean());
            break;
         case 3:
         case 4:
         case 5:
            var1 = String.valueOf(this.getNumber());
            break;
         case 6:
            if (this.getGuid() == null) {
               var1 = "Invalid GUID";
            } else {
               var1 = this.getGuid().toString();
            }
            break;
         default:
            throw new IllegalStateException("Current type is not known.");
      }

      return var1;
   }

   public int getType() {
      return this.descriptorType;
   }

   @Override
   public int hashCode() {
      return this.name.hashCode();
   }

   public boolean isEmpty() {
      boolean var1;
      if (this.content.length == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public void setBinaryValue(byte[] var1) throws IllegalArgumentException {
      this.containerType.assertConstraints(this.name, var1, this.descriptorType, this.streamNumber, this.languageIndex);
      this.content = (byte[])var1.clone();
      this.descriptorType = 1;
   }

   public void setBooleanValue(boolean var1) {
      this.content = new byte[]{var1};
      this.descriptorType = 2;
   }

   public void setDWordValue(long var1) {
      if (var1 >= 0L && var1 <= DWORD_MAXVALUE) {
         this.content = Utils.getBytes(var1, 4);
         this.descriptorType = 3;
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("value out of range (0-");
         var3.append(DWORD_MAXVALUE);
         var3.append(")");
         throw new IllegalArgumentException(var3.toString());
      }
   }

   public void setGUIDValue(GUID var1) {
      this.containerType.assertConstraints(this.name, var1.getBytes(), 6, this.streamNumber, this.languageIndex);
      this.content = var1.getBytes();
      this.descriptorType = 6;
   }

   public void setLanguageIndex(int var1) {
      this.containerType.assertConstraints(this.name, this.content, this.descriptorType, this.streamNumber, var1);
      this.languageIndex = var1;
   }

   public void setQWordValue(long var1) {
      if (var1 >= 0L) {
         this.content = Utils.getBytes(var1, 8);
         this.descriptorType = 4;
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("value out of range (0-");
         var3.append(QWORD_MAXVALUE.toString());
         var3.append(")");
         throw new IllegalArgumentException(var3.toString());
      }
   }

   public void setQWordValue(BigInteger var1) throws IllegalArgumentException {
      if (var1 == null) {
         throw new NumberFormatException("null");
      } else if (BigInteger.ZERO.compareTo(var1) <= 0) {
         if (QWORD_MAXVALUE.compareTo(var1) < 0) {
            throw new IllegalArgumentException("Value exceeds QWORD (64 bit unsigned)");
         } else {
            this.content = new byte[8];
            byte[] var3 = var1.toByteArray();
            if (var3.length <= 8) {
               for (int var2 = var3.length - 1; var2 >= 0; var2--) {
                  this.content[var3.length - (var2 + 1)] = var3[var2];
               }
            } else {
               Arrays.fill(this.content, (byte)-1);
            }

            this.descriptorType = 4;
         }
      } else {
         throw new IllegalArgumentException("Only unsigned values allowed (no negative)");
      }
   }

   public void setStreamNumber(int var1) {
      this.containerType.assertConstraints(this.name, this.content, this.descriptorType, var1, this.languageIndex);
      this.streamNumber = var1;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public void setString(String var1) throws IllegalArgumentException {
      NumberFormatException var10000;
      label88: {
         label87: {
            label90: {
               label85: {
                  label84: {
                     label83: {
                        label82: {
                           label81: {
                              label80: {
                                 try {
                                    switch (this.getType()) {
                                       case 0:
                                          break label84;
                                       case 1:
                                          break label87;
                                       case 2:
                                          break label83;
                                       case 3:
                                          break label82;
                                       case 4:
                                          break label81;
                                       case 5:
                                          break label80;
                                       case 6:
                                          break;
                                       default:
                                          break label85;
                                    }
                                 } catch (NumberFormatException var14) {
                                    var10000 = var14;
                                    boolean var10001 = false;
                                    break label88;
                                 }

                                 try {
                                    this.setGUIDValue(GUID.parseGUID(var1));
                                    break label90;
                                 } catch (NumberFormatException var13) {
                                    var10000 = var13;
                                    boolean var20 = false;
                                    break label88;
                                 }
                              }

                              try {
                                 this.setWordValue(Integer.parseInt(var1));
                                 break label90;
                              } catch (NumberFormatException var12) {
                                 var10000 = var12;
                                 boolean var21 = false;
                                 break label88;
                              }
                           }

                           try {
                              BigInteger var15 = new BigInteger(var1, 10);
                              this.setQWordValue(var15);
                              break label90;
                           } catch (NumberFormatException var11) {
                              var10000 = var11;
                              boolean var22 = false;
                              break label88;
                           }
                        }

                        try {
                           this.setDWordValue(Long.parseLong(var1));
                           break label90;
                        } catch (NumberFormatException var10) {
                           var10000 = var10;
                           boolean var23 = false;
                           break label88;
                        }
                     }

                     try {
                        this.setBooleanValue(Boolean.parseBoolean(var1));
                        break label90;
                     } catch (NumberFormatException var9) {
                        var10000 = var9;
                        boolean var24 = false;
                        break label88;
                     }
                  }

                  try {
                     this.setStringValue(var1);
                     break label90;
                  } catch (NumberFormatException var8) {
                     var10000 = var8;
                     boolean var26 = false;
                     break label88;
                  }
               }

               IllegalStateException var2;
               try {
                  var2 = new IllegalStateException;
               } catch (NumberFormatException var7) {
                  var10000 = var7;
                  boolean var18 = false;
                  break label88;
               }

               try {
                  var2./* $VF: Unable to resugar constructor */<init>();
                  throw var2;
               } catch (NumberFormatException var6) {
                  var10000 = var6;
                  boolean var19 = false;
                  break label88;
               }
            }

            try {
               return;
            } catch (NumberFormatException var5) {
               var10000 = var5;
               boolean var27 = false;
               break label88;
            }
         }

         try {
            IllegalArgumentException var16 = new IllegalArgumentException("Cannot interpret binary as string.");
            throw var16;
         } catch (NumberFormatException var4) {
            var10000 = var4;
            boolean var25 = false;
         }
      }

      NumberFormatException var3 = var10000;
      StringBuilder var17 = new StringBuilder();
      var17.append("Value cannot be parsed as Number or is out of range (\"");
      var17.append(var1);
      var17.append("\")");
      throw new IllegalArgumentException(var17.toString(), var3);
   }

   public void setStringValue(String var1) throws IllegalArgumentException {
      if (var1 == null) {
         this.content = new byte[0];
      } else {
         byte[] var4 = Utils.getBytes(var1, AsfHeader.ASF_CHARSET);
         if (this.getContainerType().isWithinValueRange((long)var4.length)) {
            this.content = var4;
         } else {
            if (!TagOptionSingleton.getInstance().isTruncateTextWithoutErrors()) {
               throw new IllegalArgumentException(
                  ErrorMessage.WMA_LENGTH_OF_DATA_IS_TOO_LARGE
                     .getMsg(var4.length, this.getContainerType().getMaximumDataLength(), this.getContainerType().getContainerGUID().getDescription())
               );
            }

            int var2 = (int)this.getContainerType().getMaximumDataLength().longValue();
            if (var2 % 2 != 0) {
               var2--;
            }

            byte[] var3 = new byte[var2];
            this.content = var3;
            System.arraycopy(var4, 0, var3, 0, var3.length);
         }
      }

      this.descriptorType = 0;
   }

   public void setWordValue(int var1) throws IllegalArgumentException {
      if (var1 >= 0 && var1 <= 65535) {
         this.content = Utils.getBytes((long)var1, 2);
         this.descriptorType = 5;
      } else {
         throw new IllegalArgumentException("value out of range (0-65535)");
      }
   }

   @Override
   public String toString() {
      StringBuilder var2 = new StringBuilder();
      var2.append(this.getName());
      var2.append(" : ");
      int var1 = this.descriptorType;
      var2.append(new String[]{"String: ", "Binary: ", "Boolean: ", "DWORD: ", "QWORD:", "WORD:", "GUID:"}[var1]);
      var2.append(this.getString());
      var2.append(" (language: ");
      var2.append(this.languageIndex);
      var2.append(" / stream: ");
      var2.append(this.streamNumber);
      var2.append(")");
      return var2.toString();
   }

   public int writeInto(OutputStream var1, ContainerType var2) throws IOException {
      int var5 = this.getCurrentAsfSize(var2);
      byte[] var7;
      if (this.descriptorType == 2) {
         byte var3;
         if (var2 == ContainerType.EXTENDED_CONTENT) {
            var3 = 4;
         } else {
            var3 = 2;
         }

         var7 = new byte[var3];
         var7[0] = (byte)this.getBoolean();
      } else {
         var7 = this.content;
      }

      if (var2 != ContainerType.EXTENDED_CONTENT) {
         Utils.writeUINT16(this.getLanguageIndex(), var1);
         Utils.writeUINT16(this.getStreamNumber(), var1);
      }

      Utils.writeUINT16(this.getName().length() * 2 + 2, var1);
      if (var2 == ContainerType.EXTENDED_CONTENT) {
         var1.write(Utils.getBytes(this.getName(), AsfHeader.ASF_CHARSET));
         var1.write(AsfHeader.ZERO_TERM);
      }

      int var6 = this.getType();
      Utils.writeUINT16(var6, var1);
      int var4 = var7.length;
      int var8 = var4;
      if (var6 == 0) {
         var8 = var4 + 2;
      }

      if (var2 == ContainerType.EXTENDED_CONTENT) {
         Utils.writeUINT16(var8, var1);
      } else {
         Utils.writeUINT32((long)var8, var1);
      }

      if (var2 != ContainerType.EXTENDED_CONTENT) {
         var1.write(Utils.getBytes(this.getName(), AsfHeader.ASF_CHARSET));
         var1.write(AsfHeader.ZERO_TERM);
      }

      var1.write(var7);
      if (var6 == 0) {
         var1.write(AsfHeader.ZERO_TERM);
      }

      return var5;
   }
}
