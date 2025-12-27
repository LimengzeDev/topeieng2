package com.tpln.mailbox;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tpln.mailbox.databinding.LetterActivityBoxBindingImpl;
import com.tpln.mailbox.databinding.LetterActivityDetailBindingImpl;
import com.tpln.mailbox.databinding.LetterActivityImagePreviewBindingImpl;
import com.tpln.mailbox.databinding.LetterActivityListBindingImpl;
import com.tpln.mailbox.databinding.LetterActivityWriteBindingImpl;
import com.tpln.mailbox.databinding.LetterBoxRulesLayoutBindingImpl;
import com.tpln.mailbox.databinding.LetterDetailImgBindingImpl;
import com.tpln.mailbox.databinding.LetterDialogGlodTaskBindingImpl;
import com.tpln.mailbox.databinding.LetterDialogSureToSetBindingImpl;
import com.tpln.mailbox.databinding.LetterFragmentDialogCalendarBindingImpl;
import com.tpln.mailbox.databinding.LetterFragmentEmptyBindingImpl;
import com.tpln.mailbox.databinding.LetterFragmentRecordingBindingImpl;
import com.tpln.mailbox.databinding.LetterFragmentSendContactsBindingImpl;
import com.tpln.mailbox.databinding.LetterItemBoxBindingImpl;
import com.tpln.mailbox.databinding.LetterItemDetailHeaderBindingImpl;
import com.tpln.mailbox.databinding.LetterItemListBindingImpl;
import com.tpln.mailbox.databinding.LetterItemSendContactsBindingImpl;
import com.tpln.mailbox.databinding.LetterItemWriteRecordBindingImpl;
import com.tpln.mailbox.databinding.LetterMailFootviewBindingImpl;
import com.tpln.mailbox.databinding.LetterShowEmptyBindingImpl;
import com.tpln.mailbox.databinding.LetterTitleBarBindingImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class DataBinderMapperImpl extends DataBinderMapper {
   private static final SparseIntArray INTERNAL_LAYOUT_ID_LOOKUP;
   private static final int LAYOUT_LETTERACTIVITYBOX = 1;
   private static final int LAYOUT_LETTERACTIVITYDETAIL = 2;
   private static final int LAYOUT_LETTERACTIVITYIMAGEPREVIEW = 3;
   private static final int LAYOUT_LETTERACTIVITYLIST = 4;
   private static final int LAYOUT_LETTERACTIVITYWRITE = 5;
   private static final int LAYOUT_LETTERBOXRULESLAYOUT = 6;
   private static final int LAYOUT_LETTERDETAILIMG = 7;
   private static final int LAYOUT_LETTERDIALOGGLODTASK = 8;
   private static final int LAYOUT_LETTERDIALOGSURETOSET = 9;
   private static final int LAYOUT_LETTERFRAGMENTDIALOGCALENDAR = 10;
   private static final int LAYOUT_LETTERFRAGMENTEMPTY = 11;
   private static final int LAYOUT_LETTERFRAGMENTRECORDING = 12;
   private static final int LAYOUT_LETTERFRAGMENTSENDCONTACTS = 13;
   private static final int LAYOUT_LETTERITEMBOX = 14;
   private static final int LAYOUT_LETTERITEMDETAILHEADER = 15;
   private static final int LAYOUT_LETTERITEMLIST = 16;
   private static final int LAYOUT_LETTERITEMSENDCONTACTS = 17;
   private static final int LAYOUT_LETTERITEMWRITERECORD = 18;
   private static final int LAYOUT_LETTERMAILFOOTVIEW = 19;
   private static final int LAYOUT_LETTERSHOWEMPTY = 20;
   private static final int LAYOUT_LETTERTITLEBAR = 21;

   static {
      SparseIntArray var0 = new SparseIntArray(21);
      INTERNAL_LAYOUT_ID_LOOKUP = var0;
      var0.put(R.layout.letter_activity_box, 1);
      var0.put(R.layout.letter_activity_detail, 2);
      var0.put(R.layout.letter_activity_image_preview, 3);
      var0.put(R.layout.letter_activity_list, 4);
      var0.put(R.layout.letter_activity_write, 5);
      var0.put(R.layout.letter_box_rules_layout, 6);
      var0.put(R.layout.letter_detail_img, 7);
      var0.put(R.layout.letter_dialog_glod_task, 8);
      var0.put(R.layout.letter_dialog_sure_to_set, 9);
      var0.put(R.layout.letter_fragment_dialog_calendar, 10);
      var0.put(R.layout.letter_fragment_empty, 11);
      var0.put(R.layout.letter_fragment_recording, 12);
      var0.put(R.layout.letter_fragment_send_contacts, 13);
      var0.put(R.layout.letter_item_box, 14);
      var0.put(R.layout.letter_item_detail_header, 15);
      var0.put(R.layout.letter_item_list, 16);
      var0.put(R.layout.letter_item_send_contacts, 17);
      var0.put(R.layout.letter_item_write_record, 18);
      var0.put(R.layout.letter_mail_footview, 19);
      var0.put(R.layout.letter_show_empty, 20);
      var0.put(R.layout.letter_title_bar, 21);
   }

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
      var3 = INTERNAL_LAYOUT_ID_LOOKUP.get(var3);
      if (var3 > 0) {
         Object var4 = var2.getTag();
         if (var4 == null) {
            throw new RuntimeException("view must have a tag");
         }

         switch (var3) {
            case 1:
               if ("layout/letter_activity_box_0".equals(var4)) {
                  return new LetterActivityBoxBindingImpl(var1, var2);
               }

               StringBuilder var25 = new StringBuilder();
               var25.append("The tag for letter_activity_box is invalid. Received: ");
               var25.append(var4);
               throw new IllegalArgumentException(var25.toString());
            case 2:
               if ("layout/letter_activity_detail_0".equals(var4)) {
                  return new LetterActivityDetailBindingImpl(var1, var2);
               }

               StringBuilder var24 = new StringBuilder();
               var24.append("The tag for letter_activity_detail is invalid. Received: ");
               var24.append(var4);
               throw new IllegalArgumentException(var24.toString());
            case 3:
               if ("layout/letter_activity_image_preview_0".equals(var4)) {
                  return new LetterActivityImagePreviewBindingImpl(var1, var2);
               }

               StringBuilder var23 = new StringBuilder();
               var23.append("The tag for letter_activity_image_preview is invalid. Received: ");
               var23.append(var4);
               throw new IllegalArgumentException(var23.toString());
            case 4:
               if ("layout/letter_activity_list_0".equals(var4)) {
                  return new LetterActivityListBindingImpl(var1, var2);
               }

               StringBuilder var22 = new StringBuilder();
               var22.append("The tag for letter_activity_list is invalid. Received: ");
               var22.append(var4);
               throw new IllegalArgumentException(var22.toString());
            case 5:
               if ("layout/letter_activity_write_0".equals(var4)) {
                  return new LetterActivityWriteBindingImpl(var1, var2);
               }

               StringBuilder var21 = new StringBuilder();
               var21.append("The tag for letter_activity_write is invalid. Received: ");
               var21.append(var4);
               throw new IllegalArgumentException(var21.toString());
            case 6:
               if ("layout/letter_box_rules_layout_0".equals(var4)) {
                  return new LetterBoxRulesLayoutBindingImpl(var1, var2);
               }

               StringBuilder var20 = new StringBuilder();
               var20.append("The tag for letter_box_rules_layout is invalid. Received: ");
               var20.append(var4);
               throw new IllegalArgumentException(var20.toString());
            case 7:
               if ("layout/letter_detail_img_0".equals(var4)) {
                  return new LetterDetailImgBindingImpl(var1, var2);
               }

               StringBuilder var19 = new StringBuilder();
               var19.append("The tag for letter_detail_img is invalid. Received: ");
               var19.append(var4);
               throw new IllegalArgumentException(var19.toString());
            case 8:
               if ("layout/letter_dialog_glod_task_0".equals(var4)) {
                  return new LetterDialogGlodTaskBindingImpl(var1, var2);
               }

               StringBuilder var18 = new StringBuilder();
               var18.append("The tag for letter_dialog_glod_task is invalid. Received: ");
               var18.append(var4);
               throw new IllegalArgumentException(var18.toString());
            case 9:
               if ("layout/letter_dialog_sure_to_set_0".equals(var4)) {
                  return new LetterDialogSureToSetBindingImpl(var1, var2);
               }

               StringBuilder var17 = new StringBuilder();
               var17.append("The tag for letter_dialog_sure_to_set is invalid. Received: ");
               var17.append(var4);
               throw new IllegalArgumentException(var17.toString());
            case 10:
               if ("layout/letter_fragment_dialog_calendar_0".equals(var4)) {
                  return new LetterFragmentDialogCalendarBindingImpl(var1, var2);
               }

               StringBuilder var16 = new StringBuilder();
               var16.append("The tag for letter_fragment_dialog_calendar is invalid. Received: ");
               var16.append(var4);
               throw new IllegalArgumentException(var16.toString());
            case 11:
               if ("layout/letter_fragment_empty_0".equals(var4)) {
                  return new LetterFragmentEmptyBindingImpl(var1, var2);
               }

               StringBuilder var15 = new StringBuilder();
               var15.append("The tag for letter_fragment_empty is invalid. Received: ");
               var15.append(var4);
               throw new IllegalArgumentException(var15.toString());
            case 12:
               if ("layout/letter_fragment_recording_0".equals(var4)) {
                  return new LetterFragmentRecordingBindingImpl(var1, var2);
               }

               StringBuilder var14 = new StringBuilder();
               var14.append("The tag for letter_fragment_recording is invalid. Received: ");
               var14.append(var4);
               throw new IllegalArgumentException(var14.toString());
            case 13:
               if ("layout/letter_fragment_send_contacts_0".equals(var4)) {
                  return new LetterFragmentSendContactsBindingImpl(var1, var2);
               }

               StringBuilder var13 = new StringBuilder();
               var13.append("The tag for letter_fragment_send_contacts is invalid. Received: ");
               var13.append(var4);
               throw new IllegalArgumentException(var13.toString());
            case 14:
               if ("layout/letter_item_box_0".equals(var4)) {
                  return new LetterItemBoxBindingImpl(var1, var2);
               }

               StringBuilder var12 = new StringBuilder();
               var12.append("The tag for letter_item_box is invalid. Received: ");
               var12.append(var4);
               throw new IllegalArgumentException(var12.toString());
            case 15:
               if ("layout/letter_item_detail_header_0".equals(var4)) {
                  return new LetterItemDetailHeaderBindingImpl(var1, var2);
               }

               StringBuilder var11 = new StringBuilder();
               var11.append("The tag for letter_item_detail_header is invalid. Received: ");
               var11.append(var4);
               throw new IllegalArgumentException(var11.toString());
            case 16:
               if ("layout/letter_item_list_0".equals(var4)) {
                  return new LetterItemListBindingImpl(var1, var2);
               }

               StringBuilder var10 = new StringBuilder();
               var10.append("The tag for letter_item_list is invalid. Received: ");
               var10.append(var4);
               throw new IllegalArgumentException(var10.toString());
            case 17:
               if ("layout/letter_item_send_contacts_0".equals(var4)) {
                  return new LetterItemSendContactsBindingImpl(var1, var2);
               }

               StringBuilder var9 = new StringBuilder();
               var9.append("The tag for letter_item_send_contacts is invalid. Received: ");
               var9.append(var4);
               throw new IllegalArgumentException(var9.toString());
            case 18:
               if ("layout/letter_item_write_record_0".equals(var4)) {
                  return new LetterItemWriteRecordBindingImpl(var1, var2);
               }

               StringBuilder var8 = new StringBuilder();
               var8.append("The tag for letter_item_write_record is invalid. Received: ");
               var8.append(var4);
               throw new IllegalArgumentException(var8.toString());
            case 19:
               if ("layout/letter_mail_footview_0".equals(var4)) {
                  return new LetterMailFootviewBindingImpl(var1, var2);
               }

               StringBuilder var7 = new StringBuilder();
               var7.append("The tag for letter_mail_footview is invalid. Received: ");
               var7.append(var4);
               throw new IllegalArgumentException(var7.toString());
            case 20:
               if ("layout/letter_show_empty_0".equals(var4)) {
                  return new LetterShowEmptyBindingImpl(var1, var2);
               }

               StringBuilder var6 = new StringBuilder();
               var6.append("The tag for letter_show_empty is invalid. Received: ");
               var6.append(var4);
               throw new IllegalArgumentException(var6.toString());
            case 21:
               if ("layout/letter_title_bar_0".equals(var4)) {
                  return new LetterTitleBarBindingImpl(var1, var2);
               }

               StringBuilder var5 = new StringBuilder();
               var5.append("The tag for letter_title_bar is invalid. Received: ");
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
         var0.put(3, "viewTitle");
      }
   }

   private static class InnerLayoutIdLookup {
      static final HashMap<String, Integer> sKeys;

      static {
         HashMap var0 = new HashMap(21);
         sKeys = var0;
         var0.put("layout/letter_activity_box_0", R.layout.letter_activity_box);
         var0.put("layout/letter_activity_detail_0", R.layout.letter_activity_detail);
         var0.put("layout/letter_activity_image_preview_0", R.layout.letter_activity_image_preview);
         var0.put("layout/letter_activity_list_0", R.layout.letter_activity_list);
         var0.put("layout/letter_activity_write_0", R.layout.letter_activity_write);
         var0.put("layout/letter_box_rules_layout_0", R.layout.letter_box_rules_layout);
         var0.put("layout/letter_detail_img_0", R.layout.letter_detail_img);
         var0.put("layout/letter_dialog_glod_task_0", R.layout.letter_dialog_glod_task);
         var0.put("layout/letter_dialog_sure_to_set_0", R.layout.letter_dialog_sure_to_set);
         var0.put("layout/letter_fragment_dialog_calendar_0", R.layout.letter_fragment_dialog_calendar);
         var0.put("layout/letter_fragment_empty_0", R.layout.letter_fragment_empty);
         var0.put("layout/letter_fragment_recording_0", R.layout.letter_fragment_recording);
         var0.put("layout/letter_fragment_send_contacts_0", R.layout.letter_fragment_send_contacts);
         var0.put("layout/letter_item_box_0", R.layout.letter_item_box);
         var0.put("layout/letter_item_detail_header_0", R.layout.letter_item_detail_header);
         var0.put("layout/letter_item_list_0", R.layout.letter_item_list);
         var0.put("layout/letter_item_send_contacts_0", R.layout.letter_item_send_contacts);
         var0.put("layout/letter_item_write_record_0", R.layout.letter_item_write_record);
         var0.put("layout/letter_mail_footview_0", R.layout.letter_mail_footview);
         var0.put("layout/letter_show_empty_0", R.layout.letter_show_empty);
         var0.put("layout/letter_title_bar_0", R.layout.letter_title_bar);
      }
   }
}
