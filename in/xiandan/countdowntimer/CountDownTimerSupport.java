package in.xiandan.countdowntimer;

import android.os.Handler;
import java.util.Timer;
import java.util.TimerTask;

public class CountDownTimerSupport implements ITimerSupport {
   private long mCountDownInterval;
   private Handler mHandler;
   private long mMillisInFuture;
   private long mMillisUntilFinished;
   private OnCountDownTimerListener mOnCountDownTimerListener;
   private Timer mTimer;
   private TimerState mTimerState = TimerState.FINISH;

   @Deprecated
   public CountDownTimerSupport() {
      this.mHandler = new Handler();
   }

   public CountDownTimerSupport(long var1, long var3) {
      this.setMillisInFuture(var1);
      this.setCountDownInterval(var3);
      this.mHandler = new Handler();
   }

   private void cancelTimer() {
      this.mTimer.cancel();
      this.mTimer.purge();
      this.mTimer = null;
   }

   private void stopTimer(boolean var1) {
      if (this.mTimer != null) {
         this.cancelTimer();
         this.mMillisUntilFinished = this.mMillisInFuture;
         this.mTimerState = TimerState.FINISH;
         this.mHandler.post(new Runnable(this, var1) {
            final CountDownTimerSupport this$0;
            final boolean val$cancel;

            {
               this.this$0 = var1;
               this.val$cancel = var2;
            }

            @Override
            public void run() {
               if (this.this$0.mOnCountDownTimerListener != null) {
                  if (this.val$cancel) {
                     this.this$0.mOnCountDownTimerListener.onCancel();
                  } else {
                     this.this$0.mOnCountDownTimerListener.onFinish();
                  }
               }
            }
         });
      }
   }

   protected TimerTask createTimerTask() {
      return new TimerTask(this) {
         private long startTime;
         final CountDownTimerSupport this$0;

         {
            this.this$0 = var1;
            this.startTime = -1L;
         }

         @Override
         public void run() {
            if (this.startTime < 0L) {
               this.startTime = this.scheduledExecutionTime() - (this.this$0.mMillisInFuture - this.this$0.mMillisUntilFinished);
               this.this$0.mHandler.post(new Runnable(this) {
                  final <unrepresentable> this$1;

                  {
                     this.this$1 = var1;
                  }

                  @Override
                  public void run() {
                     if (this.this$1.this$0.mOnCountDownTimerListener != null) {
                        this.this$1.this$0.mOnCountDownTimerListener.onTick(this.this$1.this$0.mMillisUntilFinished);
                     }
                  }
               });
            } else {
               CountDownTimerSupport var1 = this.this$0;
               var1.mMillisUntilFinished = var1.mMillisInFuture - (this.scheduledExecutionTime() - this.startTime);
               this.this$0.mHandler.post(new Runnable(this) {
                  final <unrepresentable> this$1;

                  {
                     this.this$1 = var1;
                  }

                  @Override
                  public void run() {
                     if (this.this$1.this$0.mOnCountDownTimerListener != null) {
                        this.this$1.this$0.mOnCountDownTimerListener.onTick(this.this$1.this$0.mMillisUntilFinished);
                     }
                  }
               });
               if (this.this$0.mMillisUntilFinished <= 0L) {
                  this.this$0.stopTimer(false);
               }
            }
         }
      };
   }

   public long getMillisUntilFinished() {
      return this.mMillisUntilFinished;
   }

   public TimerState getTimerState() {
      return this.mTimerState;
   }

   public boolean isFinish() {
      boolean var1;
      if (this.mTimerState == TimerState.FINISH) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isStart() {
      boolean var1;
      if (this.mTimerState == TimerState.START) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @Override
   public void pause() {
      if (this.mTimer != null && this.mTimerState == TimerState.START) {
         this.cancelTimer();
         this.mTimerState = TimerState.PAUSE;
      }
   }

   @Override
   public void reset() {
      if (this.mTimer != null) {
         this.cancelTimer();
      }

      this.mMillisUntilFinished = this.mMillisInFuture;
      this.mTimerState = TimerState.FINISH;
   }

   @Override
   public void resume() {
      if (this.mTimerState == TimerState.PAUSE) {
         this.start();
      }
   }

   @Deprecated
   public void setCountDownInterval(long var1) {
      this.mCountDownInterval = var1;
   }

   @Deprecated
   public void setMillisInFuture(long var1) {
      this.mMillisInFuture = var1;
      this.mMillisUntilFinished = var1;
   }

   public void setOnCountDownTimerListener(OnCountDownTimerListener var1) {
      this.mOnCountDownTimerListener = var1;
   }

   @Override
   public void start() {
      if (this.mTimer == null && this.mTimerState != TimerState.START) {
         Timer var1 = new Timer();
         this.mTimer = var1;
         var1.scheduleAtFixedRate(this.createTimerTask(), 0L, this.mCountDownInterval);
         this.mTimerState = TimerState.START;
      }
   }

   @Override
   public void stop() {
      this.stopTimer(true);
   }
}
