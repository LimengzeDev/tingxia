package com.danikula.videocache;

public interface Cache {
   void append(byte[] var1, int var2) throws ProxyCacheException;

   long available() throws ProxyCacheException;

   void close() throws ProxyCacheException;

   void complete() throws ProxyCacheException;

   boolean isCompleted();

   int read(byte[] var1, long var2, int var4) throws ProxyCacheException;
}
