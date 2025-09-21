package in.xiandan.countdowntimer;

public enum TimerState {
   FINISH,
   PAUSE,
   START;
   private static final TimerState[] $VALUES;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      TimerState var0 = new TimerState();
      START = var0;
      TimerState var2 = new TimerState();
      PAUSE = var2;
      TimerState var1 = new TimerState();
      FINISH = var1;
      $VALUES = new TimerState[]{var0, var2, var1};
   }
}
