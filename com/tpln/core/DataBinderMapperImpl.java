package com.tpln.core;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tpln.core.databinding.ActivityFullStateLayoutBindingImpl;
import com.tpln.core.databinding.ActivityRootLayoutBindingImpl;
import com.tpln.core.databinding.ActivityRootStateLayoutBindingImpl;
import com.tpln.core.databinding.RootLayoutBindingImpl;
import com.tpln.core.databinding.ViewNavigationBarBindingImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class DataBinderMapperImpl extends DataBinderMapper {
   private static final SparseIntArray INTERNAL_LAYOUT_ID_LOOKUP;
   private static final int LAYOUT_ACTIVITYFULLSTATELAYOUT = 1;
   private static final int LAYOUT_ACTIVITYROOTLAYOUT = 2;
   private static final int LAYOUT_ACTIVITYROOTSTATELAYOUT = 3;
   private static final int LAYOUT_ROOTLAYOUT = 4;
   private static final int LAYOUT_VIEWNAVIGATIONBAR = 5;

   static {
      SparseIntArray var0 = new SparseIntArray(5);
      INTERNAL_LAYOUT_ID_LOOKUP = var0;
      var0.put(R.layout.activity_full_state_layout, 1);
      var0.put(R.layout.activity_root_layout, 2);
      var0.put(R.layout.activity_root_state_layout, 3);
      var0.put(R.layout.root_layout, 4);
      var0.put(R.layout.view_navigation_bar, 5);
   }

   public List<DataBinderMapper> collectDependencies() {
      ArrayList var1 = new ArrayList(1);
      var1.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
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
            if ("layout/activity_full_state_layout_0".equals(var4)) {
               return new ActivityFullStateLayoutBindingImpl(var1, var2);
            }

            StringBuilder var9 = new StringBuilder();
            var9.append("The tag for activity_full_state_layout is invalid. Received: ");
            var9.append(var4);
            throw new IllegalArgumentException(var9.toString());
         }

         if (var3 == 2) {
            if ("layout/activity_root_layout_0".equals(var4)) {
               return new ActivityRootLayoutBindingImpl(var1, var2);
            }

            StringBuilder var8 = new StringBuilder();
            var8.append("The tag for activity_root_layout is invalid. Received: ");
            var8.append(var4);
            throw new IllegalArgumentException(var8.toString());
         }

         if (var3 == 3) {
            if ("layout/activity_root_state_layout_0".equals(var4)) {
               return new ActivityRootStateLayoutBindingImpl(var1, var2);
            }

            StringBuilder var7 = new StringBuilder();
            var7.append("The tag for activity_root_state_layout is invalid. Received: ");
            var7.append(var4);
            throw new IllegalArgumentException(var7.toString());
         }

         if (var3 == 4) {
            if ("layout/root_layout_0".equals(var4)) {
               return new RootLayoutBindingImpl(var1, var2);
            }

            StringBuilder var6 = new StringBuilder();
            var6.append("The tag for root_layout is invalid. Received: ");
            var6.append(var4);
            throw new IllegalArgumentException(var6.toString());
         }

         if (var3 == 5) {
            if ("layout/view_navigation_bar_0".equals(var4)) {
               return new ViewNavigationBarBindingImpl(var1, var2);
            }

            StringBuilder var5 = new StringBuilder();
            var5.append("The tag for view_navigation_bar is invalid. Received: ");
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
         SparseArray var0 = new SparseArray(1);
         sKeys = var0;
         var0.put(0, "_all");
      }
   }

   private static class InnerLayoutIdLookup {
      static final HashMap<String, Integer> sKeys;

      static {
         HashMap var0 = new HashMap(5);
         sKeys = var0;
         var0.put("layout/activity_full_state_layout_0", R.layout.activity_full_state_layout);
         var0.put("layout/activity_root_layout_0", R.layout.activity_root_layout);
         var0.put("layout/activity_root_state_layout_0", R.layout.activity_root_state_layout);
         var0.put("layout/root_layout_0", R.layout.root_layout);
         var0.put("layout/view_navigation_bar_0", R.layout.view_navigation_bar);
      }
   }
}
