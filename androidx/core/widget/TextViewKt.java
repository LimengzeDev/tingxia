package androidx.core.widget

import android.text.Editable
import android.text.TextWatcher
import android.widget.TextView
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function4

public inline fun TextView.addTextChangedListener(
   crossinline beforeTextChanged: (CharSequence?, Int, Int, Int) -> Unit,
   crossinline onTextChanged: (CharSequence?, Int, Int, Int) -> Unit,
   crossinline afterTextChanged: (Editable?) -> Unit
): TextWatcher {
   var var4: TextWatcher = new TextWatcher(var3, var1, var2) {
      final Function1<Editable, Unit> $afterTextChanged;
      final Function4<java.lang.CharSequence, Integer, Integer, Integer, Unit> $beforeTextChanged;
      final Function4<java.lang.CharSequence, Integer, Integer, Integer, Unit> $onTextChanged;

      {
         this.$afterTextChanged = var1;
         this.$beforeTextChanged = var2;
         this.$onTextChanged = var3;
      }

      public void afterTextChanged(Editable var1) {
         this.$afterTextChanged.invoke(var1);
      }

      public void beforeTextChanged(java.lang.CharSequence var1, int var2, int var3, int var4) {
         this.$beforeTextChanged.invoke(var1, var2, var3, var4);
      }

      public void onTextChanged(java.lang.CharSequence var1, int var2, int var3, int var4) {
         this.$onTextChanged.invoke(var1, var2, var3, var4);
      }
   };
   var0.addTextChangedListener(var4);
   return var4;
}

@JvmSynthetic
fun `addTextChangedListener$default`(var0: TextView, var1: Function4, var2: Function4, var3: Function1, var4: Int, var5: Any): TextWatcher {
   if ((var4 and 1) != 0) {
      var1 = <unrepresentable>.INSTANCE;
   }

   if ((var4 and 2) != 0) {
      var2 = <unrepresentable>.INSTANCE;
   }

   if ((var4 and 4) != 0) {
      var3 = <unrepresentable>.INSTANCE;
   }

   var var6: TextWatcher = new TextWatcher(var3, var1, var2) {
      final Function1<Editable, Unit> $afterTextChanged;
      final Function4<java.lang.CharSequence, Integer, Integer, Integer, Unit> $beforeTextChanged;
      final Function4<java.lang.CharSequence, Integer, Integer, Integer, Unit> $onTextChanged;

      {
         this.$afterTextChanged = var1;
         this.$beforeTextChanged = var2;
         this.$onTextChanged = var3;
      }

      public void afterTextChanged(Editable var1) {
         this.$afterTextChanged.invoke(var1);
      }

      public void beforeTextChanged(java.lang.CharSequence var1, int var2, int var3, int var4) {
         this.$beforeTextChanged.invoke(var1, var2, var3, var4);
      }

      public void onTextChanged(java.lang.CharSequence var1, int var2, int var3, int var4) {
         this.$onTextChanged.invoke(var1, var2, var3, var4);
      }
   };
   var0.addTextChangedListener(var6);
   return var6;
}

public inline fun TextView.doAfterTextChanged(crossinline action: (Editable?) -> Unit): TextWatcher {
   var var2: TextWatcher = new TextWatcher(var1) {
      final Function1 $afterTextChanged;

      {
         this.$afterTextChanged = var1;
      }

      public void afterTextChanged(Editable var1) {
         this.$afterTextChanged.invoke(var1);
      }

      public void beforeTextChanged(java.lang.CharSequence var1, int var2, int var3, int var4) {
      }

      public void onTextChanged(java.lang.CharSequence var1, int var2, int var3, int var4) {
      }
   };
   var0.addTextChangedListener(var2);
   return var2;
}

public inline fun TextView.doBeforeTextChanged(crossinline action: (CharSequence?, Int, Int, Int) -> Unit): TextWatcher {
   var var2: TextWatcher = new TextWatcher(var1) {
      final Function4 $beforeTextChanged;

      {
         this.$beforeTextChanged = var1;
      }

      public void afterTextChanged(Editable var1) {
      }

      public void beforeTextChanged(java.lang.CharSequence var1, int var2, int var3, int var4) {
         this.$beforeTextChanged.invoke(var1, var2, var3, var4);
      }

      public void onTextChanged(java.lang.CharSequence var1, int var2, int var3, int var4) {
      }
   };
   var0.addTextChangedListener(var2);
   return var2;
}

public inline fun TextView.doOnTextChanged(crossinline action: (CharSequence?, Int, Int, Int) -> Unit): TextWatcher {
   var var2: TextWatcher = new TextWatcher(var1) {
      final Function4 $onTextChanged;

      {
         this.$onTextChanged = var1;
      }

      public void afterTextChanged(Editable var1) {
      }

      public void beforeTextChanged(java.lang.CharSequence var1, int var2, int var3, int var4) {
      }

      public void onTextChanged(java.lang.CharSequence var1, int var2, int var3, int var4) {
         this.$onTextChanged.invoke(var1, var2, var3, var4);
      }
   };
   var0.addTextChangedListener(var2);
   return var2;
}

