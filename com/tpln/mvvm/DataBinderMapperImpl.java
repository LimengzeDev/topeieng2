package com.tpln.mvvm;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tpln.mvvm.databinding.ActivityControllOldChineseBindingImpl;
import com.tpln.mvvm.databinding.ActivityIengControllBindingImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class DataBinderMapperImpl extends DataBinderMapper {
   private static final SparseIntArray INTERNAL_LAYOUT_ID_LOOKUP;
   private static final int LAYOUT_ACTIVITYCONTROLLOLDCHINESE = 1;
   private static final int LAYOUT_ACTIVITYIENGCONTROLL = 2;

   static {
      SparseIntArray var0 = new SparseIntArray(2);
      INTERNAL_LAYOUT_ID_LOOKUP = var0;
      var0.put(R.layout.activity_controll_old_chinese, 1);
      var0.put(R.layout.activity_ieng_controll, 2);
   }

   public List<DataBinderMapper> collectDependencies() {
      ArrayList var1 = new ArrayList(3);
      var1.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
      var1.add(new com.tpln.core.DataBinderMapperImpl());
      var1.add(new com.tpln.view.DataBinderMapperImpl());
      return var1;
   }

   public String convertBrIdToString(int var1) {
      return (String)DataBinderMapperImpl.InnerBrLookup.sKeys.get(var1);
   }

   public ViewDataBinding getDataBinder(DataBindingComponent var1, View var2, int var3) {
      var3 = INTERNAL_LAYOUT_ID_LOOKUP.get(var3);
      if (var3 > 0) {
         Object var4 = var2.getTag();
         if (var4 == null) {
            throw new RuntimeException("view must have a tag");
         }

         if (var3 == 1) {
            if ("layout/activity_controll_old_chinese_0".equals(var4)) {
               return new ActivityControllOldChineseBindingImpl(var1, var2);
            }

            StringBuilder var6 = new StringBuilder();
            var6.append("The tag for activity_controll_old_chinese is invalid. Received: ");
            var6.append(var4);
            throw new IllegalArgumentException(var6.toString());
         }

         if (var3 == 2) {
            if ("layout/activity_ieng_controll_0".equals(var4)) {
               return new ActivityIengControllBindingImpl(var1, var2);
            }

            StringBuilder var5 = new StringBuilder();
            var5.append("The tag for activity_ieng_controll is invalid. Received: ");
            var5.append(var4);
            throw new IllegalArgumentException(var5.toString());
         }
      }

      return null;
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
      static final HashMap<String, Integer> sKeys;

      static {
         HashMap var0 = new HashMap(2);
         sKeys = var0;
         var0.put("layout/activity_controll_old_chinese_0", R.layout.activity_controll_old_chinese);
         var0.put("layout/activity_ieng_controll_0", R.layout.activity_ieng_controll);
      }
   }
}
