package androidx.constraintlayout.widget;

import android.util.SparseIntArray;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

public class SharedValues {
   public static final int UNSET = -1;
   private SparseIntArray mValues = new SparseIntArray();
   private HashMap<Integer, HashSet<WeakReference<SharedValues.SharedValuesListener>>> mValuesListeners = new HashMap<>();

   public void addListener(int var1, SharedValues.SharedValuesListener var2) {
      HashSet var4 = this.mValuesListeners.get(var1);
      HashSet var3 = var4;
      if (var4 == null) {
         var3 = new HashSet();
         this.mValuesListeners.put(var1, var3);
      }

      var3.add(new WeakReference<>(var2));
   }

   public void clearListeners() {
      this.mValuesListeners.clear();
   }

   public void fireNewValue(int var1, int var2) {
      int var4 = this.mValues.get(var1, -1);
      if (var4 != var2) {
         this.mValues.put(var1, var2);
         HashSet var5 = this.mValuesListeners.get(var1);
         if (var5 != null) {
            Iterator var7 = var5.iterator();
            boolean var3 = false;

            while (var7.hasNext()) {
               SharedValues.SharedValuesListener var6 = (SharedValues.SharedValuesListener)((WeakReference)var7.next()).get();
               if (var6 != null) {
                  var6.onNewValue(var1, var2, var4);
               } else {
                  var3 = true;
               }
            }

            if (var3) {
               ArrayList var9 = new ArrayList();

               for (WeakReference var8 : var5) {
                  if ((SharedValues.SharedValuesListener)var8.get() == null) {
                     var9.add(var8);
                  }
               }

               var5.removeAll(var9);
            }
         }
      }
   }

   public int getValue(int var1) {
      return this.mValues.get(var1, -1);
   }

   public void removeListener(int var1, SharedValues.SharedValuesListener var2) {
      HashSet var6 = this.mValuesListeners.get(var1);
      if (var6 != null) {
         ArrayList var7 = new ArrayList();

         for (WeakReference var5 : var6) {
            SharedValues.SharedValuesListener var3 = (SharedValues.SharedValuesListener)var5.get();
            if (var3 == null || var3 == var2) {
               var7.add(var5);
            }
         }

         var6.removeAll(var7);
      }
   }

   public void removeListener(SharedValues.SharedValuesListener var1) {
      Iterator var2 = this.mValuesListeners.keySet().iterator();

      while (var2.hasNext()) {
         this.removeListener((Integer)var2.next(), var1);
      }
   }

   public interface SharedValuesListener {
      void onNewValue(int var1, int var2, int var3);
   }
}
