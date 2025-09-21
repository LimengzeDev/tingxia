package top.zibin.luban;

import java.io.IOException;
import java.io.InputStream;
import top.zibin.luban.io.ArrayPoolProvide;

public abstract class InputStreamAdapter implements InputStreamProvider {
   @Override
   public void close() {
      ArrayPoolProvide.getInstance().clearMemory();
   }

   @Override
   public InputStream open() throws IOException {
      return this.openInternal();
   }

   public abstract InputStream openInternal() throws IOException;
}
