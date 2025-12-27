package com.tpln.passbook;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tpln.passbook.databinding.ActivityPersonalPassbookBindingImpl;
import com.tpln.passbook.databinding.FragmentPassbookBindingImpl;
import com.tpln.passbook.databinding.FragmentPersonalBottom2BindingImpl;
import com.tpln.passbook.databinding.ItemStudentTotalListBindingImpl;
import com.tpln.passbook.databinding.ItemStudentTotalListPassbookBindingImpl;
import com.tpln.passbook.databinding.PassbookFootviewBindingImpl;
import com.tpln.passbook.databinding.PassbookItemInfoTypeLayoutBindingImpl;
import com.tpln.passbook.databinding.PassbookItemPersonalDetailDateBindingImpl;
import com.tpln.passbook.databinding.PassbookItemRealexamDateBindingImpl;
import com.tpln.passbook.databinding.PassbookTopTitleLayoutBindingImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class DataBinderMapperImpl extends DataBinderMapper {
   private static final SparseIntArray INTERNAL_LAYOUT_ID_LOOKUP;
   private static final int LAYOUT_ACTIVITYPERSONALPASSBOOK = 1;
   private static final int LAYOUT_FRAGMENTPASSBOOK = 2;
   private static final int LAYOUT_FRAGMENTPERSONALBOTTOM2 = 3;
   private static final int LAYOUT_ITEMSTUDENTTOTALLIST = 4;
   private static final int LAYOUT_ITEMSTUDENTTOTALLISTPASSBOOK = 5;
   private static final int LAYOUT_PASSBOOKFOOTVIEW = 6;
   private static final int LAYOUT_PASSBOOKITEMINFOTYPELAYOUT = 7;
   private static final int LAYOUT_PASSBOOKITEMPERSONALDETAILDATE = 8;
   private static final int LAYOUT_PASSBOOKITEMREALEXAMDATE = 9;
   private static final int LAYOUT_PASSBOOKTOPTITLELAYOUT = 10;

   static {
      SparseIntArray var0 = new SparseIntArray(10);
      INTERNAL_LAYOUT_ID_LOOKUP = var0;
      var0.put(R.layout.activity_personal_passbook, 1);
      var0.put(R.layout.fragment_passbook, 2);
      var0.put(R.layout.fragment_personal_bottom2, 3);
      var0.put(R.layout.item_student_total_list, 4);
      var0.put(R.layout.item_student_total_list_passbook, 5);
      var0.put(R.layout.passbook_footview, 6);
      var0.put(R.layout.passbook_item_info_type_layout, 7);
      var0.put(R.layout.passbook_item_personal_detail_date, 8);
      var0.put(R.layout.passbook_item_realexam_date, 9);
      var0.put(R.layout.passbook_top_title_layout, 10);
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
               if ("layout/activity_personal_passbook_0".equals(var4)) {
                  return new ActivityPersonalPassbookBindingImpl(var1, var2);
               }

               StringBuilder var14 = new StringBuilder();
               var14.append("The tag for activity_personal_passbook is invalid. Received: ");
               var14.append(var4);
               throw new IllegalArgumentException(var14.toString());
            case 2:
               if ("layout/fragment_passbook_0".equals(var4)) {
                  return new FragmentPassbookBindingImpl(var1, var2);
               }

               StringBuilder var13 = new StringBuilder();
               var13.append("The tag for fragment_passbook is invalid. Received: ");
               var13.append(var4);
               throw new IllegalArgumentException(var13.toString());
            case 3:
               if ("layout/fragment_personal_bottom2_0".equals(var4)) {
                  return new FragmentPersonalBottom2BindingImpl(var1, var2);
               }

               StringBuilder var12 = new StringBuilder();
               var12.append("The tag for fragment_personal_bottom2 is invalid. Received: ");
               var12.append(var4);
               throw new IllegalArgumentException(var12.toString());
            case 4:
               if ("layout/item_student_total_list_0".equals(var4)) {
                  return new ItemStudentTotalListBindingImpl(var1, var2);
               }

               StringBuilder var11 = new StringBuilder();
               var11.append("The tag for item_student_total_list is invalid. Received: ");
               var11.append(var4);
               throw new IllegalArgumentException(var11.toString());
            case 5:
               if ("layout/item_student_total_list_passbook_0".equals(var4)) {
                  return new ItemStudentTotalListPassbookBindingImpl(var1, var2);
               }

               StringBuilder var10 = new StringBuilder();
               var10.append("The tag for item_student_total_list_passbook is invalid. Received: ");
               var10.append(var4);
               throw new IllegalArgumentException(var10.toString());
            case 6:
               if ("layout/passbook_footview_0".equals(var4)) {
                  return new PassbookFootviewBindingImpl(var1, var2);
               }

               StringBuilder var9 = new StringBuilder();
               var9.append("The tag for passbook_footview is invalid. Received: ");
               var9.append(var4);
               throw new IllegalArgumentException(var9.toString());
            case 7:
               if ("layout/passbook_item_info_type_layout_0".equals(var4)) {
                  return new PassbookItemInfoTypeLayoutBindingImpl(var1, var2);
               }

               StringBuilder var8 = new StringBuilder();
               var8.append("The tag for passbook_item_info_type_layout is invalid. Received: ");
               var8.append(var4);
               throw new IllegalArgumentException(var8.toString());
            case 8:
               if ("layout/passbook_item_personal_detail_date_0".equals(var4)) {
                  return new PassbookItemPersonalDetailDateBindingImpl(var1, var2);
               }

               StringBuilder var7 = new StringBuilder();
               var7.append("The tag for passbook_item_personal_detail_date is invalid. Received: ");
               var7.append(var4);
               throw new IllegalArgumentException(var7.toString());
            case 9:
               if ("layout/passbook_item_realexam_date_0".equals(var4)) {
                  return new PassbookItemRealexamDateBindingImpl(var1, var2);
               }

               StringBuilder var6 = new StringBuilder();
               var6.append("The tag for passbook_item_realexam_date is invalid. Received: ");
               var6.append(var4);
               throw new IllegalArgumentException(var6.toString());
            case 10:
               if ("layout/passbook_top_title_layout_0".equals(var4)) {
                  return new PassbookTopTitleLayoutBindingImpl(var1, var2);
               }

               StringBuilder var5 = new StringBuilder();
               var5.append("The tag for passbook_top_title_layout is invalid. Received: ");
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
         HashMap var0 = new HashMap(10);
         sKeys = var0;
         var0.put("layout/activity_personal_passbook_0", R.layout.activity_personal_passbook);
         var0.put("layout/fragment_passbook_0", R.layout.fragment_passbook);
         var0.put("layout/fragment_personal_bottom2_0", R.layout.fragment_personal_bottom2);
         var0.put("layout/item_student_total_list_0", R.layout.item_student_total_list);
         var0.put("layout/item_student_total_list_passbook_0", R.layout.item_student_total_list_passbook);
         var0.put("layout/passbook_footview_0", R.layout.passbook_footview);
         var0.put("layout/passbook_item_info_type_layout_0", R.layout.passbook_item_info_type_layout);
         var0.put("layout/passbook_item_personal_detail_date_0", R.layout.passbook_item_personal_detail_date);
         var0.put("layout/passbook_item_realexam_date_0", R.layout.passbook_item_realexam_date);
         var0.put("layout/passbook_top_title_layout_0", R.layout.passbook_top_title_layout);
      }
   }
}
