package in.xiandan.countdowntimer;

public interface OnCountDownTimerListener {
   void onCancel();

   void onFinish();

   void onTick(long var1);
}
