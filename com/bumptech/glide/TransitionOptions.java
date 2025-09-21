package com.bumptech.glide;

import com.bumptech.glide.request.transition.NoTransition;
import com.bumptech.glide.request.transition.TransitionFactory;
import com.bumptech.glide.request.transition.ViewAnimationFactory;
import com.bumptech.glide.request.transition.ViewPropertyAnimationFactory;
import com.bumptech.glide.request.transition.ViewPropertyTransition;
import com.bumptech.glide.util.Preconditions;

public abstract class TransitionOptions<CHILD extends TransitionOptions<CHILD, TranscodeType>, TranscodeType> implements Cloneable {
   private TransitionFactory<? super TranscodeType> transitionFactory = NoTransition.getFactory();

   private CHILD self() {
      return (CHILD)this;
   }

   public final CHILD clone() {
      try {
         return (CHILD)super.clone();
      } catch (CloneNotSupportedException var2) {
         throw new RuntimeException(var2);
      }
   }

   public final CHILD dontTransition() {
      return this.transition(NoTransition.getFactory());
   }

   final TransitionFactory<? super TranscodeType> getTransitionFactory() {
      return this.transitionFactory;
   }

   public final CHILD transition(int var1) {
      return this.transition(new ViewAnimationFactory<>(var1));
   }

   public final CHILD transition(TransitionFactory<? super TranscodeType> var1) {
      this.transitionFactory = Preconditions.checkNotNull(var1);
      return this.self();
   }

   public final CHILD transition(ViewPropertyTransition.Animator var1) {
      return this.transition(new ViewPropertyAnimationFactory<>(var1));
   }
}
