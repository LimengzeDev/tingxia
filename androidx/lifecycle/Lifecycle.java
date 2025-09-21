package androidx.lifecycle;

import java.util.concurrent.atomic.AtomicReference;

public abstract class Lifecycle {
   AtomicReference<Object> mInternalScopeRef = new AtomicReference<>();

   public abstract void addObserver(LifecycleObserver var1);

   public abstract Lifecycle.State getCurrentState();

   public abstract void removeObserver(LifecycleObserver var1);

   public static enum Event {
      ON_ANY,
      ON_CREATE,
      ON_DESTROY,
      ON_PAUSE,
      ON_RESUME,
      ON_START,
      ON_STOP;
      private static final Lifecycle.Event[] $VALUES;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         Lifecycle.Event var1 = new Lifecycle.Event();
         ON_CREATE = var1;
         Lifecycle.Event var4 = new Lifecycle.Event();
         ON_START = var4;
         Lifecycle.Event var5 = new Lifecycle.Event();
         ON_RESUME = var5;
         Lifecycle.Event var3 = new Lifecycle.Event();
         ON_PAUSE = var3;
         Lifecycle.Event var0 = new Lifecycle.Event();
         ON_STOP = var0;
         Lifecycle.Event var6 = new Lifecycle.Event();
         ON_DESTROY = var6;
         Lifecycle.Event var2 = new Lifecycle.Event();
         ON_ANY = var2;
         $VALUES = new Lifecycle.Event[]{var1, var4, var5, var3, var0, var6, var2};
      }

      public static Lifecycle.Event downFrom(Lifecycle.State var0) {
         int var1 = <unrepresentable>.$SwitchMap$androidx$lifecycle$Lifecycle$State[var0.ordinal()];
         if (var1 != 1) {
            if (var1 != 2) {
               return var1 != 3 ? null : ON_PAUSE;
            } else {
               return ON_STOP;
            }
         } else {
            return ON_DESTROY;
         }
      }

      public static Lifecycle.Event downTo(Lifecycle.State var0) {
         int var1 = <unrepresentable>.$SwitchMap$androidx$lifecycle$Lifecycle$State[var0.ordinal()];
         if (var1 != 1) {
            if (var1 != 2) {
               return var1 != 4 ? null : ON_DESTROY;
            } else {
               return ON_PAUSE;
            }
         } else {
            return ON_STOP;
         }
      }

      public static Lifecycle.Event upFrom(Lifecycle.State var0) {
         int var1 = <unrepresentable>.$SwitchMap$androidx$lifecycle$Lifecycle$State[var0.ordinal()];
         if (var1 != 1) {
            if (var1 != 2) {
               return var1 != 5 ? null : ON_CREATE;
            } else {
               return ON_RESUME;
            }
         } else {
            return ON_START;
         }
      }

      public static Lifecycle.Event upTo(Lifecycle.State var0) {
         int var1 = <unrepresentable>.$SwitchMap$androidx$lifecycle$Lifecycle$State[var0.ordinal()];
         if (var1 != 1) {
            if (var1 != 2) {
               return var1 != 3 ? null : ON_RESUME;
            } else {
               return ON_START;
            }
         } else {
            return ON_CREATE;
         }
      }

      public Lifecycle.State getTargetState() {
         switch (<unrepresentable>.$SwitchMap$androidx$lifecycle$Lifecycle$Event[this.ordinal()]) {
            case 1:
            case 2:
               return Lifecycle.State.CREATED;
            case 3:
            case 4:
               return Lifecycle.State.STARTED;
            case 5:
               return Lifecycle.State.RESUMED;
            case 6:
               return Lifecycle.State.DESTROYED;
            default:
               StringBuilder var1 = new StringBuilder();
               var1.append(this);
               var1.append(" has no target state");
               throw new IllegalArgumentException(var1.toString());
         }
      }
   }

   public static enum State {
      CREATED,
      DESTROYED,
      INITIALIZED,
      RESUMED,
      STARTED;
      private static final Lifecycle.State[] $VALUES;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         Lifecycle.State var0 = new Lifecycle.State();
         DESTROYED = var0;
         Lifecycle.State var4 = new Lifecycle.State();
         INITIALIZED = var4;
         Lifecycle.State var2 = new Lifecycle.State();
         CREATED = var2;
         Lifecycle.State var1 = new Lifecycle.State();
         STARTED = var1;
         Lifecycle.State var3 = new Lifecycle.State();
         RESUMED = var3;
         $VALUES = new Lifecycle.State[]{var0, var4, var2, var1, var3};
      }

      public boolean isAtLeast(Lifecycle.State var1) {
         boolean var2;
         if (this.compareTo(var1) >= 0) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }
   }
}
