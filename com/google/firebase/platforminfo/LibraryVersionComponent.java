package com.google.firebase.platforminfo;

import android.content.Context;
import com.google.firebase.components.Component;
import com.google.firebase.components.Dependency;

public class LibraryVersionComponent {
   private LibraryVersionComponent() {
   }

   public static Component<?> create(String var0, String var1) {
      return Component.intoSet(LibraryVersion.create(var0, var1), LibraryVersion.class);
   }

   public static Component<?> fromContext(String var0, LibraryVersionComponent.VersionExtractor<Context> var1) {
      return Component.intoSetBuilder(LibraryVersion.class)
         .add(Dependency.required(Context.class))
         .factory(new LibraryVersionComponent$$ExternalSyntheticLambda0(var0, var1))
         .build();
   }

   public interface VersionExtractor<T> {
      String extract(T var1);
   }
}
