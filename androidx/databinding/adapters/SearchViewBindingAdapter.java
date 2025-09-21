package androidx.databinding.adapters;

import android.os.Build.VERSION;
import android.widget.SearchView;
import android.widget.SearchView.OnQueryTextListener;
import android.widget.SearchView.OnSuggestionListener;

public class SearchViewBindingAdapter {
   public static void setOnQueryTextListener(SearchView var0, SearchViewBindingAdapter.OnQueryTextSubmit var1, SearchViewBindingAdapter.OnQueryTextChange var2) {
      if (VERSION.SDK_INT >= 11) {
         if (var1 == null && var2 == null) {
            var0.setOnQueryTextListener(null);
         } else {
            var0.setOnQueryTextListener(new OnQueryTextListener(var1, var2) {
               final SearchViewBindingAdapter.OnQueryTextChange val$change;
               final SearchViewBindingAdapter.OnQueryTextSubmit val$submit;

               {
                  this.val$submit = var1;
                  this.val$change = var2;
               }

               public boolean onQueryTextChange(String var1) {
                  SearchViewBindingAdapter.OnQueryTextChange var2 = this.val$change;
                  return var2 != null ? var2.onQueryTextChange(var1) : false;
               }

               public boolean onQueryTextSubmit(String var1) {
                  SearchViewBindingAdapter.OnQueryTextSubmit var2 = this.val$submit;
                  return var2 != null ? var2.onQueryTextSubmit(var1) : false;
               }
            });
         }
      }
   }

   public static void setOnSuggestListener(SearchView var0, SearchViewBindingAdapter.OnSuggestionSelect var1, SearchViewBindingAdapter.OnSuggestionClick var2) {
      if (VERSION.SDK_INT >= 11) {
         if (var1 == null && var2 == null) {
            var0.setOnSuggestionListener(null);
         } else {
            var0.setOnSuggestionListener(new OnSuggestionListener(var1, var2) {
               final SearchViewBindingAdapter.OnSuggestionClick val$change;
               final SearchViewBindingAdapter.OnSuggestionSelect val$submit;

               {
                  this.val$submit = var1;
                  this.val$change = var2;
               }

               public boolean onSuggestionClick(int var1) {
                  SearchViewBindingAdapter.OnSuggestionClick var2 = this.val$change;
                  return var2 != null ? var2.onSuggestionClick(var1) : false;
               }

               public boolean onSuggestionSelect(int var1) {
                  SearchViewBindingAdapter.OnSuggestionSelect var2 = this.val$submit;
                  return var2 != null ? var2.onSuggestionSelect(var1) : false;
               }
            });
         }
      }
   }

   public interface OnQueryTextChange {
      boolean onQueryTextChange(String var1);
   }

   public interface OnQueryTextSubmit {
      boolean onQueryTextSubmit(String var1);
   }

   public interface OnSuggestionClick {
      boolean onSuggestionClick(int var1);
   }

   public interface OnSuggestionSelect {
      boolean onSuggestionSelect(int var1);
   }
}
