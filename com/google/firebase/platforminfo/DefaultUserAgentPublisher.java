package com.google.firebase.platforminfo;

import com.google.firebase.components.Component;
import com.google.firebase.components.Dependency;
import java.util.Iterator;
import java.util.Set;

public class DefaultUserAgentPublisher implements UserAgentPublisher {
   private final GlobalLibraryVersionRegistrar gamesSDKRegistrar;
   private final String javaSDKVersionUserAgent;

   DefaultUserAgentPublisher(Set<LibraryVersion> var1, GlobalLibraryVersionRegistrar var2) {
      this.javaSDKVersionUserAgent = toUserAgent(var1);
      this.gamesSDKRegistrar = var2;
   }

   public static Component<UserAgentPublisher> component() {
      return Component.builder(UserAgentPublisher.class)
         .add(Dependency.setOf(LibraryVersion.class))
         .factory(DefaultUserAgentPublisher$$ExternalSyntheticLambda0.INSTANCE)
         .build();
   }

   private static String toUserAgent(Set<LibraryVersion> var0) {
      StringBuilder var1 = new StringBuilder();
      Iterator var3 = var0.iterator();

      while (var3.hasNext()) {
         LibraryVersion var2 = (LibraryVersion)var3.next();
         var1.append(var2.getLibraryName());
         var1.append('/');
         var1.append(var2.getVersion());
         if (var3.hasNext()) {
            var1.append(' ');
         }
      }

      return var1.toString();
   }

   @Override
   public String getUserAgent() {
      if (this.gamesSDKRegistrar.getRegisteredVersions().isEmpty()) {
         return this.javaSDKVersionUserAgent;
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append(this.javaSDKVersionUserAgent);
         var1.append(' ');
         var1.append(toUserAgent(this.gamesSDKRegistrar.getRegisteredVersions()));
         return var1.toString();
      }
   }
}
