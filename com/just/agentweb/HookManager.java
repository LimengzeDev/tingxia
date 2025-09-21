package com.just.agentweb;

public class HookManager {
   public static AgentWeb hookAgentWeb(AgentWeb var0, AgentWeb.AgentBuilder var1) {
      return var0;
   }

   public static boolean permissionHook(String var0, String[] var1) {
      return true;
   }
}
