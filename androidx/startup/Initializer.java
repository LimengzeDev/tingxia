package androidx.startup;

import android.content.Context;
import java.util.List;

public interface Initializer<T> {
   T create(Context var1);

   List<Class<? extends Initializer<?>>> dependencies();
}
