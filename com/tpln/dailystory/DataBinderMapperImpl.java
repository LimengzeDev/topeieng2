package com.tpln.dailystory;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tpln.dailystory.databinding.ActivityStoryAllListBindingImpl;
import com.tpln.dailystory.databinding.ActivityStoryFavoriteListBindingImpl;
import com.tpln.dailystory.databinding.ActivityStoryListenWebBindingImpl;
import com.tpln.dailystory.databinding.ItemStoryAllBindingImpl;
import com.tpln.dailystory.databinding.ItemStoryFavoriteBindingImpl;
import com.tpln.dailystory.databinding.TitleBarTopBindingImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class DataBinderMapperImpl extends DataBinderMapper {
   private static final SparseIntArray INTERNAL_LAYOUT_ID_LOOKUP;
   private static final int LAYOUT_ACTIVITYSTORYALLLIST = 1;
   private static final int LAYOUT_ACTIVITYSTORYFAVORITELIST = 2;
   private static final int LAYOUT_ACTIVITYSTORYLISTENWEB = 3;
   private static final int LAYOUT_ITEMSTORYALL = 4;
   private static final int LAYOUT_ITEMSTORYFAVORITE = 5;
   private static final int LAYOUT_TITLEBARTOP = 6;

   static {
      SparseIntArray var0 = new SparseIntArray(6);
      INTERNAL_LAYOUT_ID_LOOKUP = var0;
      var0.put(R.layout.activity_story_all_list, 1);
      var0.put(R.layout.activity_story_favorite_list, 2);
      var0.put(R.layout.activity_story_listen_web, 3);
      var0.put(R.layout.item_story_all, 4);
      var0.put(R.layout.item_story_favorite, 5);
      var0.put(R.layout.title_bar_top, 6);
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

         switch (var3) {
            case 1:
               if ("layout/activity_story_all_list_0".equals(var4)) {
                  return new ActivityStoryAllListBindingImpl(var1, var2);
               }

               StringBuilder var10 = new StringBuilder();
               var10.append("The tag for activity_story_all_list is invalid. Received: ");
               var10.append(var4);
               throw new IllegalArgumentException(var10.toString());
            case 2:
               if ("layout/activity_story_favorite_list_0".equals(var4)) {
                  return new ActivityStoryFavoriteListBindingImpl(var1, var2);
               }

               StringBuilder var9 = new StringBuilder();
               var9.append("The tag for activity_story_favorite_list is invalid. Received: ");
               var9.append(var4);
               throw new IllegalArgumentException(var9.toString());
            case 3:
               if ("layout/activity_story_listen_web_0".equals(var4)) {
                  return new ActivityStoryListenWebBindingImpl(var1, var2);
               }

               StringBuilder var8 = new StringBuilder();
               var8.append("The tag for activity_story_listen_web is invalid. Received: ");
               var8.append(var4);
               throw new IllegalArgumentException(var8.toString());
            case 4:
               if ("layout/item_story_all_0".equals(var4)) {
                  return new ItemStoryAllBindingImpl(var1, var2);
               }

               StringBuilder var7 = new StringBuilder();
               var7.append("The tag for item_story_all is invalid. Received: ");
               var7.append(var4);
               throw new IllegalArgumentException(var7.toString());
            case 5:
               if ("layout/item_story_favorite_0".equals(var4)) {
                  return new ItemStoryFavoriteBindingImpl(var1, var2);
               }

               StringBuilder var6 = new StringBuilder();
               var6.append("The tag for item_story_favorite is invalid. Received: ");
               var6.append(var4);
               throw new IllegalArgumentException(var6.toString());
            case 6:
               if ("layout/title_bar_top_0".equals(var4)) {
                  return new TitleBarTopBindingImpl(var1, var2);
               }

               StringBuilder var5 = new StringBuilder();
               var5.append("The tag for title_bar_top is invalid. Received: ");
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
         SparseArray var0 = new SparseArray(4);
         sKeys = var0;
         var0.put(0, "_all");
         var0.put(1, "itemDoubleScrollListLeft");
         var0.put(2, "listener");
         var0.put(3, "vm");
      }
   }

   private static class InnerLayoutIdLookup {
      static final HashMap<String, Integer> sKeys;

      static {
         HashMap var0 = new HashMap(6);
         sKeys = var0;
         var0.put("layout/activity_story_all_list_0", R.layout.activity_story_all_list);
         var0.put("layout/activity_story_favorite_list_0", R.layout.activity_story_favorite_list);
         var0.put("layout/activity_story_listen_web_0", R.layout.activity_story_listen_web);
         var0.put("layout/item_story_all_0", R.layout.item_story_all);
         var0.put("layout/item_story_favorite_0", R.layout.item_story_favorite);
         var0.put("layout/title_bar_top_0", R.layout.title_bar_top);
      }
   }
}
