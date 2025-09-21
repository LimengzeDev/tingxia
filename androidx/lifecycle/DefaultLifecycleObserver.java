package androidx.lifecycle;

public interface DefaultLifecycleObserver extends FullLifecycleObserver {
   @Override
   void onCreate(LifecycleOwner var1);

   @Override
   void onDestroy(LifecycleOwner var1);

   @Override
   void onPause(LifecycleOwner var1);

   @Override
   void onResume(LifecycleOwner var1);

   @Override
   void onStart(LifecycleOwner var1);

   @Override
   void onStop(LifecycleOwner var1);
}
