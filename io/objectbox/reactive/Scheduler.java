package io.objectbox.reactive;

public interface Scheduler {
   <T> void run(RunWithParam<T> var1, T var2);
}
