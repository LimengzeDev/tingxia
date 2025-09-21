package com.danikula.videocache;

public interface Source {
   void close() throws ProxyCacheException;

   long length() throws ProxyCacheException;

   void open(long var1) throws ProxyCacheException;

   int read(byte[] var1) throws ProxyCacheException;
}
