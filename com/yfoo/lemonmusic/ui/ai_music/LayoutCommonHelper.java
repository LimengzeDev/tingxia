package com.yfoo.lemonmusic.ui.ai_music

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.listendown.music.plus.databinding.LayoutCommonEmptyBinding
import kotlin.jvm.functions.Function1

object LayoutCommonHelper private constructor() {
   @JvmStatic
   public LayoutCommonHelper INSTANCE = new LayoutCommonHelper();


   @JvmStatic
   fun `getEmptyView$lambda-1`(var0: Function1, var1: View) {
      var0.invoke(var1);
   }

   public fun getEmptyView(rv: RecyclerView, _text: String, textSize: Float, onClick: (View) -> Unit): View {
      var var6: View = LayoutInflater.from(var1.getContext()).inflate(2131558564, var1 as ViewGroup, false);
      var var5: LayoutCommonEmptyBinding = LayoutCommonEmptyBinding.bind(var6);
      var5.text.setText(var2);
      var5.text.setTextSize(var3);
      var6.setOnClickListener(new LayoutCommonHelper$$ExternalSyntheticLambda0(var4));
      return var6;
   }

   public fun getLoadingView(rv: RecyclerView, _text: String, textSize: Float): View {
      var var4: View = LayoutInflater.from(var1.getContext()).inflate(2131558566, var1 as ViewGroup, false);
      var var5: LayoutCommonEmptyBinding = LayoutCommonEmptyBinding.bind(var4);
      var5.text.setText(var2);
      var5.text.setTextSize(var3);
      return var4;
   }
}
