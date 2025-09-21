package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import com.google.android.exoplayer2.util.Assertions;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.SocketTimeoutException;

public final class UdpDataSource extends BaseDataSource {
   public static final int DEFAULT_MAX_PACKET_SIZE = 2000;
   public static final int DEFAULT_SOCKET_TIMEOUT_MILLIS = 8000;
   public static final int UDP_PORT_UNSET = -1;
   private InetAddress address;
   private MulticastSocket multicastSocket;
   private boolean opened;
   private final DatagramPacket packet;
   private final byte[] packetBuffer;
   private int packetRemaining;
   private DatagramSocket socket;
   private final int socketTimeoutMillis;
   private Uri uri;

   public UdpDataSource() {
      this(2000);
   }

   public UdpDataSource(int var1) {
      this(var1, 8000);
   }

   public UdpDataSource(int var1, int var2) {
      super(true);
      this.socketTimeoutMillis = var2;
      byte[] var3 = new byte[var1];
      this.packetBuffer = var3;
      this.packet = new DatagramPacket(var3, 0, var1);
   }

   public void close() {
      this.uri = null;
      MulticastSocket var1 = this.multicastSocket;
      if (var1 != null) {
         try {
            var1.leaveGroup(Assertions.checkNotNull(this.address));
         } catch (IOException var2) {
         }

         this.multicastSocket = null;
      }

      DatagramSocket var3 = this.socket;
      if (var3 != null) {
         var3.close();
         this.socket = null;
      }

      this.address = null;
      this.packetRemaining = 0;
      if (this.opened) {
         this.opened = false;
         this.transferEnded();
      }
   }

   public int getLocalPort() {
      DatagramSocket var1 = this.socket;
      return var1 == null ? -1 : var1.getLocalPort();
   }

   public Uri getUri() {
      return this.uri;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public long open(DataSpec var1) throws UdpDataSource.UdpDataSourceException {
      Uri var3 = var1.uri;
      this.uri = var3;
      String var13 = Assertions.checkNotNull(var3.getHost());
      int var2 = this.uri.getPort();
      this.transferInitializing(var1);

      label42: {
         SecurityException var16;
         label41: {
            label46: {
               label38: {
                  try {
                     this.address = InetAddress.getByName(var13);
                     var14 = new InetSocketAddress(this.address, var2);
                     if (this.address.isMulticastAddress()) {
                        MulticastSocket var15 = new MulticastSocket(var14);
                        this.multicastSocket = var15;
                        var15.joinGroup(this.address);
                        this.socket = this.multicastSocket;
                        break label38;
                     }
                  } catch (SecurityException var9) {
                     var16 = var9;
                     boolean var17 = false;
                     break label41;
                  } catch (IOException var10) {
                     var10000 = var10;
                     boolean var10001 = false;
                     break label46;
                  }

                  try {
                     DatagramSocket var4 = new DatagramSocket(var14);
                     this.socket = var4;
                  } catch (SecurityException var7) {
                     var16 = var7;
                     boolean var19 = false;
                     break label41;
                  } catch (IOException var8) {
                     var10000 = var8;
                     boolean var18 = false;
                     break label46;
                  }
               }

               try {
                  this.socket.setSoTimeout(this.socketTimeoutMillis);
                  break label42;
               } catch (SecurityException var5) {
                  var16 = var5;
                  boolean var21 = false;
                  break label41;
               } catch (IOException var6) {
                  var10000 = var6;
                  boolean var20 = false;
               }
            }

            IOException var11 = var10000;
            throw new UdpDataSource.UdpDataSourceException(var11, 2001);
         }

         SecurityException var12 = var16;
         throw new UdpDataSource.UdpDataSourceException(var12, 2006);
      }

      this.opened = true;
      this.transferStarted(var1);
      return -1L;
   }

   public int read(byte[] var1, int var2, int var3) throws UdpDataSource.UdpDataSourceException {
      if (var3 == 0) {
         return 0;
      } else {
         if (this.packetRemaining == 0) {
            try {
               Assertions.checkNotNull(this.socket).receive(this.packet);
            } catch (SocketTimeoutException var6) {
               throw new UdpDataSource.UdpDataSourceException(var6, 2002);
            } catch (IOException var7) {
               throw new UdpDataSource.UdpDataSourceException(var7, 2001);
            }

            int var4 = this.packet.getLength();
            this.packetRemaining = var4;
            this.bytesTransferred(var4);
         }

         int var5 = this.packet.getLength();
         int var9 = this.packetRemaining;
         var3 = Math.min(var9, var3);
         System.arraycopy(this.packetBuffer, var5 - var9, var1, var2, var3);
         this.packetRemaining -= var3;
         return var3;
      }
   }

   public static final class UdpDataSourceException extends DataSourceException {
      public UdpDataSourceException(Throwable var1, int var2) {
         super(var1, var2);
      }
   }
}
