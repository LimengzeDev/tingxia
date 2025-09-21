package com.bumptech.glide;

import com.bumptech.glide.request.transition.TransitionFactory;
import com.bumptech.glide.request.transition.ViewPropertyTransition;

public final class GenericTransitionOptions<TranscodeType> extends TransitionOptions<GenericTransitionOptions<TranscodeType>, TranscodeType> {
   public static <TranscodeType> GenericTransitionOptions<TranscodeType> with(int var0) {
      return new GenericTransitionOptions().transition(var0);
   }

   public static <TranscodeType> GenericTransitionOptions<TranscodeType> with(TransitionFactory<? super TranscodeType> var0) {
      return new GenericTransitionOptions().transition(var0);
   }

   public static <TranscodeType> GenericTransitionOptions<TranscodeType> with(ViewPropertyTransition.Animator var0) {
      return new GenericTransitionOptions().transition(var0);
   }

   public static <TranscodeType> GenericTransitionOptions<TranscodeType> withNoTransition() {
      return new GenericTransitionOptions().dontTransition();
   }
}
