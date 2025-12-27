package com.tpln.preload;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class DataBinderMapperImpl extends DataBinderMapper {
   private static final SparseIntArray INTERNAL_LAYOUT_ID_LOOKUP = new SparseIntArray(0);

   public List<DataBinderMapper> collectDependencies() {
      ArrayList var1 = new ArrayList(4);
      var1.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
      var1.add(new com.tpln.core.DataBinderMapperImpl());
      var1.add(new com.tpln.mvvm.DataBinderMapperImpl());
      var1.add(new com.tpln.view.DataBinderMapperImpl());
      return var1;
   }

   public String convertBrIdToString(int var1) {
      return (String)DataBinderMapperImpl.InnerBrLookup.sKeys.get(var1);
   }

   public ViewDataBinding getDataBinder(DataBindingComponent var1, View var2, int var3) {
      if (INTERNAL_LAYOUT_ID_LOOKUP.get(var3) > 0 && var2.getTag() == null) {
         throw new RuntimeException("view must have a tag");
      } else {
         return null;
      }
   }

   public ViewDataBinding getDataBinder(DataBindingComponent var1, View[] var2, int var3) {
      if (var2 != null && var2.length != 0 && INTERNAL_LAYOUT_ID_LOOKUP.get(var3) > 0 && var2[0].getTag() == null) {
         throw new RuntimeException("view must have a tag");
      } else {
         return null;
      }
   }

   public int getLayoutId(String var1) {
      int var2 = 0;
      if (var1 == null) {
         return 0;
      } else {
         Integer var3 = DataBinderMapperImpl.InnerLayoutIdLookup.sKeys.get(var1);
         if (var3 != null) {
            var2 = var3;
         }

         return var2;
      }
   }

   private static class InnerBrLookup {
      static final SparseArray<String> sKeys;

      static {
         SparseArray var0 = new SparseArray(3);
         sKeys = var0;
         var0.put(0, "_all");
         var0.put(1, "itemDoubleScrollListLeft");
         var0.put(2, "listener");
      }
   }

   private static class InnerLayoutIdLookup {
      static final HashMap<String, Integer> sKeys = new HashMap<>(0);
   }
}
