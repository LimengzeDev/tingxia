package com.bumptech.glide.request.transition;

import com.bumptech.glide.load.DataSource;

public class NoTransition<R> implements Transition<R> {
   static final NoTransition<?> NO_ANIMATION = new NoTransition();
   private static final TransitionFactory<?> NO_ANIMATION_FACTORY = new NoTransition.NoAnimationFactory();

   public static <R> Transition<R> get() {
      return (Transition<R>)NO_ANIMATION;
   }

   public static <R> TransitionFactory<R> getFactory() {
      return (TransitionFactory<R>)NO_ANIMATION_FACTORY;
   }

   @Override
   public boolean transition(Object var1, Transition.ViewAdapter var2) {
      return false;
   }

   public static class NoAnimationFactory<R> implements TransitionFactory<R> {
      @Override
      public Transition<R> build(DataSource var1, boolean var2) {
         return (Transition<R>)NoTransition.NO_ANIMATION;
      }
   }
}
