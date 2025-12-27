package com.tpln.dub;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tpln.dub.databinding.DubActivityBookPreviewBindingImpl;
import com.tpln.dub.databinding.DubActivityEbookDetailBindingImpl;
import com.tpln.dub.databinding.DubActivityEbookFollowListBindingImpl;
import com.tpln.dub.databinding.DubActivityEbookMainBindingImpl;
import com.tpln.dub.databinding.DubActivityEbookOtherMainBindingImpl;
import com.tpln.dub.databinding.DubActivityMakeBookBindingImpl;
import com.tpln.dub.databinding.DubActivityMatchEntranceBindingImpl;
import com.tpln.dub.databinding.DubActivityVideoMainBindingImpl;
import com.tpln.dub.databinding.DubActivityVideoPreviewBindingImpl;
import com.tpln.dub.databinding.DubActivityVideoRankBindingImpl;
import com.tpln.dub.databinding.DubActivityVideoVideoListBindingImpl;
import com.tpln.dub.databinding.DubActivityVoiceResultBindingImpl;
import com.tpln.dub.databinding.DubDialogBookSkipBindingImpl;
import com.tpln.dub.databinding.DubDialogExitBindingImpl;
import com.tpln.dub.databinding.DubDialogFeatsBindingImpl;
import com.tpln.dub.databinding.DubDialogGetGoldBindingImpl;
import com.tpln.dub.databinding.DubDialogNoPassBindingImpl;
import com.tpln.dub.databinding.DubDialogSaveGetGoldBindingImpl;
import com.tpln.dub.databinding.DubDialogSegGuankaBindingImpl;
import com.tpln.dub.databinding.DubDialogSegJiesuanBindingImpl;
import com.tpln.dub.databinding.DubDialogSegNoRoleSkipBindingImpl;
import com.tpln.dub.databinding.DubDialogSegSkipBindingImpl;
import com.tpln.dub.databinding.DubDialogTalentShowSignBindingImpl;
import com.tpln.dub.databinding.DubDialogTipsRootBindingImpl;
import com.tpln.dub.databinding.DubFragmentEbookGuanzhuListBindingImpl;
import com.tpln.dub.databinding.DubFragmentEbookListBindingImpl;
import com.tpln.dub.databinding.DubFragmentEbookListDetailBindingImpl;
import com.tpln.dub.databinding.DubFragmentEbookListFavouriteDetailBindingImpl;
import com.tpln.dub.databinding.DubFragmentEbookListOtherBindingImpl;
import com.tpln.dub.databinding.DubFragmentEbookTabBindingImpl;
import com.tpln.dub.databinding.DubItemAchievementBindingImpl;
import com.tpln.dub.databinding.DubItemEbookGuanzhuBindingImpl;
import com.tpln.dub.databinding.DubItemTitleBindingImpl;
import com.tpln.dub.databinding.DubLayoutEbookBgBindingImpl;
import com.tpln.dub.databinding.DubLayoutEbookOtherBgBindingImpl;
import com.tpln.dub.databinding.DubLayoutTitleBindingImpl;
import com.tpln.dub.databinding.DubPopAchievementBindingImpl;
import com.tpln.dub.databinding.DubViewAchievementBindingImpl;
import com.tpln.dub.databinding.ItemModeportDubBindingImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class DataBinderMapperImpl extends DataBinderMapper {
   private static final SparseIntArray INTERNAL_LAYOUT_ID_LOOKUP;
   private static final int LAYOUT_DUBACTIVITYBOOKPREVIEW = 1;
   private static final int LAYOUT_DUBACTIVITYEBOOKDETAIL = 2;
   private static final int LAYOUT_DUBACTIVITYEBOOKFOLLOWLIST = 3;
   private static final int LAYOUT_DUBACTIVITYEBOOKMAIN = 4;
   private static final int LAYOUT_DUBACTIVITYEBOOKOTHERMAIN = 5;
   private static final int LAYOUT_DUBACTIVITYMAKEBOOK = 6;
   private static final int LAYOUT_DUBACTIVITYMATCHENTRANCE = 7;
   private static final int LAYOUT_DUBACTIVITYVIDEOMAIN = 8;
   private static final int LAYOUT_DUBACTIVITYVIDEOPREVIEW = 9;
   private static final int LAYOUT_DUBACTIVITYVIDEORANK = 10;
   private static final int LAYOUT_DUBACTIVITYVIDEOVIDEOLIST = 11;
   private static final int LAYOUT_DUBACTIVITYVOICERESULT = 12;
   private static final int LAYOUT_DUBDIALOGBOOKSKIP = 13;
   private static final int LAYOUT_DUBDIALOGEXIT = 14;
   private static final int LAYOUT_DUBDIALOGFEATS = 15;
   private static final int LAYOUT_DUBDIALOGGETGOLD = 16;
   private static final int LAYOUT_DUBDIALOGNOPASS = 17;
   private static final int LAYOUT_DUBDIALOGSAVEGETGOLD = 18;
   private static final int LAYOUT_DUBDIALOGSEGGUANKA = 19;
   private static final int LAYOUT_DUBDIALOGSEGJIESUAN = 20;
   private static final int LAYOUT_DUBDIALOGSEGNOROLESKIP = 21;
   private static final int LAYOUT_DUBDIALOGSEGSKIP = 22;
   private static final int LAYOUT_DUBDIALOGTALENTSHOWSIGN = 23;
   private static final int LAYOUT_DUBDIALOGTIPSROOT = 24;
   private static final int LAYOUT_DUBFRAGMENTEBOOKGUANZHULIST = 25;
   private static final int LAYOUT_DUBFRAGMENTEBOOKLIST = 26;
   private static final int LAYOUT_DUBFRAGMENTEBOOKLISTDETAIL = 27;
   private static final int LAYOUT_DUBFRAGMENTEBOOKLISTFAVOURITEDETAIL = 28;
   private static final int LAYOUT_DUBFRAGMENTEBOOKLISTOTHER = 29;
   private static final int LAYOUT_DUBFRAGMENTEBOOKTAB = 30;
   private static final int LAYOUT_DUBITEMACHIEVEMENT = 31;
   private static final int LAYOUT_DUBITEMEBOOKGUANZHU = 32;
   private static final int LAYOUT_DUBITEMTITLE = 33;
   private static final int LAYOUT_DUBLAYOUTEBOOKBG = 34;
   private static final int LAYOUT_DUBLAYOUTEBOOKOTHERBG = 35;
   private static final int LAYOUT_DUBLAYOUTTITLE = 36;
   private static final int LAYOUT_DUBPOPACHIEVEMENT = 37;
   private static final int LAYOUT_DUBVIEWACHIEVEMENT = 38;
   private static final int LAYOUT_ITEMMODEPORTDUB = 39;

   static {
      SparseIntArray var0 = new SparseIntArray(39);
      INTERNAL_LAYOUT_ID_LOOKUP = var0;
      var0.put(R.layout.dub_activity_book_preview, 1);
      var0.put(R.layout.dub_activity_ebook_detail, 2);
      var0.put(R.layout.dub_activity_ebook_follow_list, 3);
      var0.put(R.layout.dub_activity_ebook_main, 4);
      var0.put(R.layout.dub_activity_ebook_other_main, 5);
      var0.put(R.layout.dub_activity_make_book, 6);
      var0.put(R.layout.dub_activity_match_entrance, 7);
      var0.put(R.layout.dub_activity_video_main, 8);
      var0.put(R.layout.dub_activity_video_preview, 9);
      var0.put(R.layout.dub_activity_video_rank, 10);
      var0.put(R.layout.dub_activity_video_video_list, 11);
      var0.put(R.layout.dub_activity_voice_result, 12);
      var0.put(R.layout.dub_dialog_book_skip, 13);
      var0.put(R.layout.dub_dialog_exit, 14);
      var0.put(R.layout.dub_dialog_feats, 15);
      var0.put(R.layout.dub_dialog_get_gold, 16);
      var0.put(R.layout.dub_dialog_no_pass, 17);
      var0.put(R.layout.dub_dialog_save_get_gold, 18);
      var0.put(R.layout.dub_dialog_seg_guanka, 19);
      var0.put(R.layout.dub_dialog_seg_jiesuan, 20);
      var0.put(R.layout.dub_dialog_seg_no_role_skip, 21);
      var0.put(R.layout.dub_dialog_seg_skip, 22);
      var0.put(R.layout.dub_dialog_talent_show_sign, 23);
      var0.put(R.layout.dub_dialog_tips_root, 24);
      var0.put(R.layout.dub_fragment_ebook_guanzhu_list, 25);
      var0.put(R.layout.dub_fragment_ebook_list, 26);
      var0.put(R.layout.dub_fragment_ebook_list_detail, 27);
      var0.put(R.layout.dub_fragment_ebook_list_favourite_detail, 28);
      var0.put(R.layout.dub_fragment_ebook_list_other, 29);
      var0.put(R.layout.dub_fragment_ebook_tab, 30);
      var0.put(R.layout.dub_item_achievement, 31);
      var0.put(R.layout.dub_item_ebook_guanzhu, 32);
      var0.put(R.layout.dub_item_title, 33);
      var0.put(R.layout.dub_layout_ebook_bg, 34);
      var0.put(R.layout.dub_layout_ebook_other_bg, 35);
      var0.put(R.layout.dub_layout_title, 36);
      var0.put(R.layout.dub_pop_achievement, 37);
      var0.put(R.layout.dub_view_achievement, 38);
      var0.put(R.layout.item_modeport_dub, 39);
   }

   public List<DataBinderMapper> collectDependencies() {
      ArrayList var1 = new ArrayList(7);
      var1.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
      var1.add(new com.tpln.bookassist.DataBinderMapperImpl());
      var1.add(new com.tpln.core.DataBinderMapperImpl());
      var1.add(new com.tpln.mvvm.DataBinderMapperImpl());
      var1.add(new com.tpln.view.DataBinderMapperImpl());
      var1.add(new com.tpln.webview.DataBinderMapperImpl());
      var1.add(new com.tpln.xsengine.DataBinderMapperImpl());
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
               if ("layout/dub_activity_book_preview_0".equals(var4)) {
                  return new DubActivityBookPreviewBindingImpl(var1, var2);
               }

               StringBuilder var43 = new StringBuilder();
               var43.append("The tag for dub_activity_book_preview is invalid. Received: ");
               var43.append(var4);
               throw new IllegalArgumentException(var43.toString());
            case 2:
               if ("layout/dub_activity_ebook_detail_0".equals(var4)) {
                  return new DubActivityEbookDetailBindingImpl(var1, var2);
               }

               StringBuilder var42 = new StringBuilder();
               var42.append("The tag for dub_activity_ebook_detail is invalid. Received: ");
               var42.append(var4);
               throw new IllegalArgumentException(var42.toString());
            case 3:
               if ("layout/dub_activity_ebook_follow_list_0".equals(var4)) {
                  return new DubActivityEbookFollowListBindingImpl(var1, var2);
               }

               StringBuilder var41 = new StringBuilder();
               var41.append("The tag for dub_activity_ebook_follow_list is invalid. Received: ");
               var41.append(var4);
               throw new IllegalArgumentException(var41.toString());
            case 4:
               if ("layout/dub_activity_ebook_main_0".equals(var4)) {
                  return new DubActivityEbookMainBindingImpl(var1, var2);
               }

               StringBuilder var40 = new StringBuilder();
               var40.append("The tag for dub_activity_ebook_main is invalid. Received: ");
               var40.append(var4);
               throw new IllegalArgumentException(var40.toString());
            case 5:
               if ("layout/dub_activity_ebook_other_main_0".equals(var4)) {
                  return new DubActivityEbookOtherMainBindingImpl(var1, var2);
               }

               StringBuilder var39 = new StringBuilder();
               var39.append("The tag for dub_activity_ebook_other_main is invalid. Received: ");
               var39.append(var4);
               throw new IllegalArgumentException(var39.toString());
            case 6:
               if ("layout/dub_activity_make_book_0".equals(var4)) {
                  return new DubActivityMakeBookBindingImpl(var1, var2);
               }

               StringBuilder var38 = new StringBuilder();
               var38.append("The tag for dub_activity_make_book is invalid. Received: ");
               var38.append(var4);
               throw new IllegalArgumentException(var38.toString());
            case 7:
               if ("layout/dub_activity_match_entrance_0".equals(var4)) {
                  return new DubActivityMatchEntranceBindingImpl(var1, var2);
               }

               StringBuilder var37 = new StringBuilder();
               var37.append("The tag for dub_activity_match_entrance is invalid. Received: ");
               var37.append(var4);
               throw new IllegalArgumentException(var37.toString());
            case 8:
               if ("layout/dub_activity_video_main_0".equals(var4)) {
                  return new DubActivityVideoMainBindingImpl(var1, var2);
               }

               StringBuilder var36 = new StringBuilder();
               var36.append("The tag for dub_activity_video_main is invalid. Received: ");
               var36.append(var4);
               throw new IllegalArgumentException(var36.toString());
            case 9:
               if ("layout/dub_activity_video_preview_0".equals(var4)) {
                  return new DubActivityVideoPreviewBindingImpl(var1, var2);
               }

               StringBuilder var35 = new StringBuilder();
               var35.append("The tag for dub_activity_video_preview is invalid. Received: ");
               var35.append(var4);
               throw new IllegalArgumentException(var35.toString());
            case 10:
               if ("layout/dub_activity_video_rank_0".equals(var4)) {
                  return new DubActivityVideoRankBindingImpl(var1, var2);
               }

               StringBuilder var34 = new StringBuilder();
               var34.append("The tag for dub_activity_video_rank is invalid. Received: ");
               var34.append(var4);
               throw new IllegalArgumentException(var34.toString());
            case 11:
               if ("layout/dub_activity_video_video_list_0".equals(var4)) {
                  return new DubActivityVideoVideoListBindingImpl(var1, var2);
               }

               StringBuilder var33 = new StringBuilder();
               var33.append("The tag for dub_activity_video_video_list is invalid. Received: ");
               var33.append(var4);
               throw new IllegalArgumentException(var33.toString());
            case 12:
               if ("layout/dub_activity_voice_result_0".equals(var4)) {
                  return new DubActivityVoiceResultBindingImpl(var1, var2);
               }

               StringBuilder var32 = new StringBuilder();
               var32.append("The tag for dub_activity_voice_result is invalid. Received: ");
               var32.append(var4);
               throw new IllegalArgumentException(var32.toString());
            case 13:
               if ("layout/dub_dialog_book_skip_0".equals(var4)) {
                  return new DubDialogBookSkipBindingImpl(var1, var2);
               }

               StringBuilder var31 = new StringBuilder();
               var31.append("The tag for dub_dialog_book_skip is invalid. Received: ");
               var31.append(var4);
               throw new IllegalArgumentException(var31.toString());
            case 14:
               if ("layout/dub_dialog_exit_0".equals(var4)) {
                  return new DubDialogExitBindingImpl(var1, var2);
               }

               StringBuilder var30 = new StringBuilder();
               var30.append("The tag for dub_dialog_exit is invalid. Received: ");
               var30.append(var4);
               throw new IllegalArgumentException(var30.toString());
            case 15:
               if ("layout/dub_dialog_feats_0".equals(var4)) {
                  return new DubDialogFeatsBindingImpl(var1, var2);
               }

               StringBuilder var29 = new StringBuilder();
               var29.append("The tag for dub_dialog_feats is invalid. Received: ");
               var29.append(var4);
               throw new IllegalArgumentException(var29.toString());
            case 16:
               if ("layout/dub_dialog_get_gold_0".equals(var4)) {
                  return new DubDialogGetGoldBindingImpl(var1, var2);
               }

               StringBuilder var28 = new StringBuilder();
               var28.append("The tag for dub_dialog_get_gold is invalid. Received: ");
               var28.append(var4);
               throw new IllegalArgumentException(var28.toString());
            case 17:
               if ("layout/dub_dialog_no_pass_0".equals(var4)) {
                  return new DubDialogNoPassBindingImpl(var1, var2);
               }

               StringBuilder var27 = new StringBuilder();
               var27.append("The tag for dub_dialog_no_pass is invalid. Received: ");
               var27.append(var4);
               throw new IllegalArgumentException(var27.toString());
            case 18:
               if ("layout/dub_dialog_save_get_gold_0".equals(var4)) {
                  return new DubDialogSaveGetGoldBindingImpl(var1, var2);
               }

               StringBuilder var26 = new StringBuilder();
               var26.append("The tag for dub_dialog_save_get_gold is invalid. Received: ");
               var26.append(var4);
               throw new IllegalArgumentException(var26.toString());
            case 19:
               if ("layout/dub_dialog_seg_guanka_0".equals(var4)) {
                  return new DubDialogSegGuankaBindingImpl(var1, var2);
               }

               StringBuilder var25 = new StringBuilder();
               var25.append("The tag for dub_dialog_seg_guanka is invalid. Received: ");
               var25.append(var4);
               throw new IllegalArgumentException(var25.toString());
            case 20:
               if ("layout/dub_dialog_seg_jiesuan_0".equals(var4)) {
                  return new DubDialogSegJiesuanBindingImpl(var1, var2);
               }

               StringBuilder var24 = new StringBuilder();
               var24.append("The tag for dub_dialog_seg_jiesuan is invalid. Received: ");
               var24.append(var4);
               throw new IllegalArgumentException(var24.toString());
            case 21:
               if ("layout/dub_dialog_seg_no_role_skip_0".equals(var4)) {
                  return new DubDialogSegNoRoleSkipBindingImpl(var1, var2);
               }

               StringBuilder var23 = new StringBuilder();
               var23.append("The tag for dub_dialog_seg_no_role_skip is invalid. Received: ");
               var23.append(var4);
               throw new IllegalArgumentException(var23.toString());
            case 22:
               if ("layout/dub_dialog_seg_skip_0".equals(var4)) {
                  return new DubDialogSegSkipBindingImpl(var1, var2);
               }

               StringBuilder var22 = new StringBuilder();
               var22.append("The tag for dub_dialog_seg_skip is invalid. Received: ");
               var22.append(var4);
               throw new IllegalArgumentException(var22.toString());
            case 23:
               if ("layout/dub_dialog_talent_show_sign_0".equals(var4)) {
                  return new DubDialogTalentShowSignBindingImpl(var1, var2);
               }

               StringBuilder var21 = new StringBuilder();
               var21.append("The tag for dub_dialog_talent_show_sign is invalid. Received: ");
               var21.append(var4);
               throw new IllegalArgumentException(var21.toString());
            case 24:
               if ("layout/dub_dialog_tips_root_0".equals(var4)) {
                  return new DubDialogTipsRootBindingImpl(var1, var2);
               }

               StringBuilder var20 = new StringBuilder();
               var20.append("The tag for dub_dialog_tips_root is invalid. Received: ");
               var20.append(var4);
               throw new IllegalArgumentException(var20.toString());
            case 25:
               if ("layout/dub_fragment_ebook_guanzhu_list_0".equals(var4)) {
                  return new DubFragmentEbookGuanzhuListBindingImpl(var1, var2);
               }

               StringBuilder var19 = new StringBuilder();
               var19.append("The tag for dub_fragment_ebook_guanzhu_list is invalid. Received: ");
               var19.append(var4);
               throw new IllegalArgumentException(var19.toString());
            case 26:
               if ("layout/dub_fragment_ebook_list_0".equals(var4)) {
                  return new DubFragmentEbookListBindingImpl(var1, var2);
               }

               StringBuilder var18 = new StringBuilder();
               var18.append("The tag for dub_fragment_ebook_list is invalid. Received: ");
               var18.append(var4);
               throw new IllegalArgumentException(var18.toString());
            case 27:
               if ("layout/dub_fragment_ebook_list_detail_0".equals(var4)) {
                  return new DubFragmentEbookListDetailBindingImpl(var1, var2);
               }

               StringBuilder var17 = new StringBuilder();
               var17.append("The tag for dub_fragment_ebook_list_detail is invalid. Received: ");
               var17.append(var4);
               throw new IllegalArgumentException(var17.toString());
            case 28:
               if ("layout/dub_fragment_ebook_list_favourite_detail_0".equals(var4)) {
                  return new DubFragmentEbookListFavouriteDetailBindingImpl(var1, var2);
               }

               StringBuilder var16 = new StringBuilder();
               var16.append("The tag for dub_fragment_ebook_list_favourite_detail is invalid. Received: ");
               var16.append(var4);
               throw new IllegalArgumentException(var16.toString());
            case 29:
               if ("layout/dub_fragment_ebook_list_other_0".equals(var4)) {
                  return new DubFragmentEbookListOtherBindingImpl(var1, var2);
               }

               StringBuilder var15 = new StringBuilder();
               var15.append("The tag for dub_fragment_ebook_list_other is invalid. Received: ");
               var15.append(var4);
               throw new IllegalArgumentException(var15.toString());
            case 30:
               if ("layout/dub_fragment_ebook_tab_0".equals(var4)) {
                  return new DubFragmentEbookTabBindingImpl(var1, var2);
               }

               StringBuilder var14 = new StringBuilder();
               var14.append("The tag for dub_fragment_ebook_tab is invalid. Received: ");
               var14.append(var4);
               throw new IllegalArgumentException(var14.toString());
            case 31:
               if ("layout/dub_item_achievement_0".equals(var4)) {
                  return new DubItemAchievementBindingImpl(var1, var2);
               }

               StringBuilder var13 = new StringBuilder();
               var13.append("The tag for dub_item_achievement is invalid. Received: ");
               var13.append(var4);
               throw new IllegalArgumentException(var13.toString());
            case 32:
               if ("layout/dub_item_ebook_guanzhu_0".equals(var4)) {
                  return new DubItemEbookGuanzhuBindingImpl(var1, var2);
               }

               StringBuilder var12 = new StringBuilder();
               var12.append("The tag for dub_item_ebook_guanzhu is invalid. Received: ");
               var12.append(var4);
               throw new IllegalArgumentException(var12.toString());
            case 33:
               if ("layout/dub_item_title_0".equals(var4)) {
                  return new DubItemTitleBindingImpl(var1, var2);
               }

               StringBuilder var11 = new StringBuilder();
               var11.append("The tag for dub_item_title is invalid. Received: ");
               var11.append(var4);
               throw new IllegalArgumentException(var11.toString());
            case 34:
               if ("layout/dub_layout_ebook_bg_0".equals(var4)) {
                  return new DubLayoutEbookBgBindingImpl(var1, var2);
               }

               StringBuilder var10 = new StringBuilder();
               var10.append("The tag for dub_layout_ebook_bg is invalid. Received: ");
               var10.append(var4);
               throw new IllegalArgumentException(var10.toString());
            case 35:
               if ("layout/dub_layout_ebook_other_bg_0".equals(var4)) {
                  return new DubLayoutEbookOtherBgBindingImpl(var1, var2);
               }

               StringBuilder var9 = new StringBuilder();
               var9.append("The tag for dub_layout_ebook_other_bg is invalid. Received: ");
               var9.append(var4);
               throw new IllegalArgumentException(var9.toString());
            case 36:
               if ("layout/dub_layout_title_0".equals(var4)) {
                  return new DubLayoutTitleBindingImpl(var1, var2);
               }

               StringBuilder var8 = new StringBuilder();
               var8.append("The tag for dub_layout_title is invalid. Received: ");
               var8.append(var4);
               throw new IllegalArgumentException(var8.toString());
            case 37:
               if ("layout/dub_pop_achievement_0".equals(var4)) {
                  return new DubPopAchievementBindingImpl(var1, var2);
               }

               StringBuilder var7 = new StringBuilder();
               var7.append("The tag for dub_pop_achievement is invalid. Received: ");
               var7.append(var4);
               throw new IllegalArgumentException(var7.toString());
            case 38:
               if ("layout/dub_view_achievement_0".equals(var4)) {
                  return new DubViewAchievementBindingImpl(var1, var2);
               }

               StringBuilder var6 = new StringBuilder();
               var6.append("The tag for dub_view_achievement is invalid. Received: ");
               var6.append(var4);
               throw new IllegalArgumentException(var6.toString());
            case 39:
               if ("layout/item_modeport_dub_0".equals(var4)) {
                  return new ItemModeportDubBindingImpl(var1, var2);
               }

               StringBuilder var5 = new StringBuilder();
               var5.append("The tag for item_modeport_dub is invalid. Received: ");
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
         SparseArray var0 = new SparseArray(5);
         sKeys = var0;
         var0.put(0, "_all");
         var0.put(1, "itemAchievment");
         var0.put(2, "itemDoubleScrollListLeft");
         var0.put(3, "listener");
         var0.put(4, "vm");
      }
   }

   private static class InnerLayoutIdLookup {
      static final HashMap<String, Integer> sKeys;

      static {
         HashMap var0 = new HashMap(39);
         sKeys = var0;
         var0.put("layout/dub_activity_book_preview_0", R.layout.dub_activity_book_preview);
         var0.put("layout/dub_activity_ebook_detail_0", R.layout.dub_activity_ebook_detail);
         var0.put("layout/dub_activity_ebook_follow_list_0", R.layout.dub_activity_ebook_follow_list);
         var0.put("layout/dub_activity_ebook_main_0", R.layout.dub_activity_ebook_main);
         var0.put("layout/dub_activity_ebook_other_main_0", R.layout.dub_activity_ebook_other_main);
         var0.put("layout/dub_activity_make_book_0", R.layout.dub_activity_make_book);
         var0.put("layout/dub_activity_match_entrance_0", R.layout.dub_activity_match_entrance);
         var0.put("layout/dub_activity_video_main_0", R.layout.dub_activity_video_main);
         var0.put("layout/dub_activity_video_preview_0", R.layout.dub_activity_video_preview);
         var0.put("layout/dub_activity_video_rank_0", R.layout.dub_activity_video_rank);
         var0.put("layout/dub_activity_video_video_list_0", R.layout.dub_activity_video_video_list);
         var0.put("layout/dub_activity_voice_result_0", R.layout.dub_activity_voice_result);
         var0.put("layout/dub_dialog_book_skip_0", R.layout.dub_dialog_book_skip);
         var0.put("layout/dub_dialog_exit_0", R.layout.dub_dialog_exit);
         var0.put("layout/dub_dialog_feats_0", R.layout.dub_dialog_feats);
         var0.put("layout/dub_dialog_get_gold_0", R.layout.dub_dialog_get_gold);
         var0.put("layout/dub_dialog_no_pass_0", R.layout.dub_dialog_no_pass);
         var0.put("layout/dub_dialog_save_get_gold_0", R.layout.dub_dialog_save_get_gold);
         var0.put("layout/dub_dialog_seg_guanka_0", R.layout.dub_dialog_seg_guanka);
         var0.put("layout/dub_dialog_seg_jiesuan_0", R.layout.dub_dialog_seg_jiesuan);
         var0.put("layout/dub_dialog_seg_no_role_skip_0", R.layout.dub_dialog_seg_no_role_skip);
         var0.put("layout/dub_dialog_seg_skip_0", R.layout.dub_dialog_seg_skip);
         var0.put("layout/dub_dialog_talent_show_sign_0", R.layout.dub_dialog_talent_show_sign);
         var0.put("layout/dub_dialog_tips_root_0", R.layout.dub_dialog_tips_root);
         var0.put("layout/dub_fragment_ebook_guanzhu_list_0", R.layout.dub_fragment_ebook_guanzhu_list);
         var0.put("layout/dub_fragment_ebook_list_0", R.layout.dub_fragment_ebook_list);
         var0.put("layout/dub_fragment_ebook_list_detail_0", R.layout.dub_fragment_ebook_list_detail);
         var0.put("layout/dub_fragment_ebook_list_favourite_detail_0", R.layout.dub_fragment_ebook_list_favourite_detail);
         var0.put("layout/dub_fragment_ebook_list_other_0", R.layout.dub_fragment_ebook_list_other);
         var0.put("layout/dub_fragment_ebook_tab_0", R.layout.dub_fragment_ebook_tab);
         var0.put("layout/dub_item_achievement_0", R.layout.dub_item_achievement);
         var0.put("layout/dub_item_ebook_guanzhu_0", R.layout.dub_item_ebook_guanzhu);
         var0.put("layout/dub_item_title_0", R.layout.dub_item_title);
         var0.put("layout/dub_layout_ebook_bg_0", R.layout.dub_layout_ebook_bg);
         var0.put("layout/dub_layout_ebook_other_bg_0", R.layout.dub_layout_ebook_other_bg);
         var0.put("layout/dub_layout_title_0", R.layout.dub_layout_title);
         var0.put("layout/dub_pop_achievement_0", R.layout.dub_pop_achievement);
         var0.put("layout/dub_view_achievement_0", R.layout.dub_view_achievement);
         var0.put("layout/item_modeport_dub_0", R.layout.item_modeport_dub);
      }
   }
}
