package top.zibin.luban.io;

interface ArrayAdapterInterface<T> {
   int getArrayLength(T var1);

   int getElementSizeInBytes();

   String getTag();

   T newArray(int var1);
}
