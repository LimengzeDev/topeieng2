package com.tpln.orx;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tpln.orx.databinding.ItemOperatingActivitiesListBindingImpl;
import com.tpln.orx.databinding.OrxActivityOperatingActivitiesBindingImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class DataBinderMapperImpl extends DataBinderMapper {
   private static final SparseIntArray INTERNAL_LAYOUT_ID_LOOKUP;
   private static final int LAYOUT_ITEMOPERATINGACTIVITIESLIST = 1;
   private static final int LAYOUT_ORXACTIVITYOPERATINGACTIVITIES = 2;

   static {
      SparseIntArray var0 = new SparseIntArray(2);
      INTERNAL_LAYOUT_ID_LOOKUP = var0;
      var0.put(R.layout.item_operating_activities_list, 1);
      var0.put(R.layout.orx_activity_operating_activities, 2);
   }

   public List<DataBinderMapper> collectDependencies() {
      ArrayList var1 = new ArrayList(5);
      var1.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
      var1.add(new com.tpln.core.DataBinderMapperImpl());
      var1.add(new com.tpln.mvvm.DataBinderMapperImpl());
      var1.add(new com.tpln.view.DataBinderMapperImpl());
      var1.add(new com.tpln.webview.DataBinderMapperImpl());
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
            if ("layout/item_operating_activities_list_0".equals(var4)) {
               return new ItemOperatingActivitiesListBindingImpl(var1, var2);
            }

            StringBuilder var6 = new StringBuilder();
            var6.append("The tag for item_operating_activities_list is invalid. Received: ");
            var6.append(var4);
            throw new IllegalArgumentException(var6.toString());
         }

         if (var3 == 2) {
            if ("layout/orx_activity_operating_activities_0".equals(var4)) {
               return new OrxActivityOperatingActivitiesBindingImpl(var1, var2);
            }

            StringBuilder var5 = new StringBuilder();
            var5.append("The tag for orx_activity_operating_activities is invalid. Received: ");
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
         SparseArray var0 = new SparseArray(6);
         sKeys = var0;
         var0.put(0, "_all");
         var0.put(1, "activitiesItem");
         var0.put(2, "itemDoubleScrollListLeft");
         var0.put(3, "listener");
         var0.put(4, "operatingManager");
         var0.put(5, "vm");
      }
   }

   private static class InnerLayoutIdLookup {
      static final HashMap<String, Integer> sKeys;

      static {
         HashMap var0 = new HashMap(2);
         sKeys = var0;
         var0.put("layout/item_operating_activities_list_0", R.layout.item_operating_activities_list);
         var0.put("layout/orx_activity_operating_activities_0", R.layout.orx_activity_operating_activities);
      }
   }
}
