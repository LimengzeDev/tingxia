package top.zibin.luban.io;

public interface ArrayPool {
   void clearMemory();

   <T> T get(int var1, Class<T> var2);

   <T> void put(T var1);

   @Deprecated
   <T> void put(T var1, Class<T> var2);
}
