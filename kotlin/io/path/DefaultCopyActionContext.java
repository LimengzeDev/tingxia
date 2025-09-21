package kotlin.io.path

import java.nio.file.CopyOption
import java.nio.file.Files
import java.nio.file.LinkOption
import java.nio.file.Path
import java.util.Arrays

private object DefaultCopyActionContext private constructor() : CopyActionContext {
   @JvmStatic
   public DefaultCopyActionContext INSTANCE = new DefaultCopyActionContext();


   public override fun Path.copyToIgnoringExistingDirectory(target: Path, followLinks: Boolean): CopyActionResult {
      var var5: Array<LinkOption> = LinkFollowing.INSTANCE.toLinkOptions(var3);
      var var4: Array<LinkOption> = Arrays.copyOf(var5, var5.length);
      if (!Files.isDirectory(var1, Arrays.copyOf(var4, var4.length)) || !Files.isDirectory(var2, Arrays.copyOf(new LinkOption[]{LinkOption.NOFOLLOW_LINKS}, 1))
         )
       {
         var var6: Array<CopyOption> = Arrays.copyOf(var5, var5.length);
      }

      return CopyActionResult.CONTINUE;
   }
}
