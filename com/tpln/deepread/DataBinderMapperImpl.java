package com.tpln.deepread;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tpln.deepread.databinding.ChoiceItemImgBindingImpl;
import com.tpln.deepread.databinding.ChoiceItemTextBindingImpl;
import com.tpln.deepread.databinding.ChoiceResultItemImgBindingImpl;
import com.tpln.deepread.databinding.ChoiceResultItemTextBindingImpl;
import com.tpln.deepread.databinding.ChoiceResultViewBindingImpl;
import com.tpln.deepread.databinding.ChoiceViewBindingImpl;
import com.tpln.deepread.databinding.DialogLookupBindingImpl;
import com.tpln.deepread.databinding.DrActivityListBindingImpl;
import com.tpln.deepread.databinding.DrActivityMainBindingImpl;
import com.tpln.deepread.databinding.DrActivityMainLandBindingImpl;
import com.tpln.deepread.databinding.DrActivityOptionDesBindingImpl;
import com.tpln.deepread.databinding.DrActivityOptionEntranceBindingImpl;
import com.tpln.deepread.databinding.DrActivityOptionRegularDesBindingImpl;
import com.tpln.deepread.databinding.DrActivityQuizDetailBindingImpl;
import com.tpln.deepread.databinding.DrActivityStartsRegularDesBindingImpl;
import com.tpln.deepread.databinding.DrDialogLevelSelectBindingImpl;
import com.tpln.deepread.databinding.DrDialogSelectBindingImpl;
import com.tpln.deepread.databinding.DrDialogSelectBindingLandImpl;
import com.tpln.deepread.databinding.DrEmnlemItemBindingImpl;
import com.tpln.deepread.databinding.DrEmnlemTwoItemBindingImpl;
import com.tpln.deepread.databinding.DrFragmentAllEmblemBindingImpl;
import com.tpln.deepread.databinding.DrFragmentEntranceBindingImpl;
import com.tpln.deepread.databinding.DrFragmentMyEmnlemBindingImpl;
import com.tpln.deepread.databinding.DrFragmentOptionRankBindingImpl;
import com.tpln.deepread.databinding.DrFragmentQuizDetailBindingImpl;
import com.tpln.deepread.databinding.DrFragmentQuizResultBindingImpl;
import com.tpln.deepread.databinding.DrFragmentVideoBindingImpl;
import com.tpln.deepread.databinding.DrFragmentVideoBindingLandImpl;
import com.tpln.deepread.databinding.DrItemChoiceFillBindingImpl;
import com.tpln.deepread.databinding.DrItemContentOptionRegularDesBindingImpl;
import com.tpln.deepread.databinding.DrItemFerruleTextBindingImpl;
import com.tpln.deepread.databinding.DrItemLevelAreaBindingImpl;
import com.tpln.deepread.databinding.DrItemLevelBookBindingImpl;
import com.tpln.deepread.databinding.DrItemLevelUnitBindingImpl;
import com.tpln.deepread.databinding.DrItemQuizDetailBindingImpl;
import com.tpln.deepread.databinding.DrItemQuizResultBindingImpl;
import com.tpln.deepread.databinding.DrItemTitleOptionRegularDesBindingImpl;
import com.tpln.deepread.databinding.DrItemViewChoiceFillMutipleBindingImpl;
import com.tpln.deepread.databinding.DrListItemBindingImpl;
import com.tpln.deepread.databinding.DrOptionRankItemBindingImpl;
import com.tpln.deepread.databinding.DrStateQuestionFerruleBindingImpl;
import com.tpln.deepread.databinding.DrStateQuestionJudgeBindingImpl;
import com.tpln.deepread.databinding.DrViewChoiceFillBindingImpl;
import com.tpln.deepread.databinding.DrViewChoiceFillMutipleBindingImpl;
import com.tpln.deepread.databinding.DrViewQuizDescBindingImpl;
import com.tpln.deepread.databinding.FragmentDeepreadStudyBindingImpl;
import com.tpln.deepread.databinding.LayoutExamAlarmBindingImpl;
import com.tpln.deepread.databinding.LayoutOptionAlarmBindingImpl;
import com.tpln.deepread.databinding.PopupCollectBindingImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class DataBinderMapperImpl extends DataBinderMapper {
   private static final SparseIntArray INTERNAL_LAYOUT_ID_LOOKUP;
   private static final int LAYOUT_CHOICEITEMIMG = 1;
   private static final int LAYOUT_CHOICEITEMTEXT = 2;
   private static final int LAYOUT_CHOICERESULTITEMIMG = 3;
   private static final int LAYOUT_CHOICERESULTITEMTEXT = 4;
   private static final int LAYOUT_CHOICERESULTVIEW = 5;
   private static final int LAYOUT_CHOICEVIEW = 6;
   private static final int LAYOUT_DIALOGLOOKUP = 7;
   private static final int LAYOUT_DRACTIVITYLIST = 8;
   private static final int LAYOUT_DRACTIVITYMAIN = 9;
   private static final int LAYOUT_DRACTIVITYMAINLAND = 10;
   private static final int LAYOUT_DRACTIVITYOPTIONDES = 11;
   private static final int LAYOUT_DRACTIVITYOPTIONENTRANCE = 12;
   private static final int LAYOUT_DRACTIVITYOPTIONREGULARDES = 13;
   private static final int LAYOUT_DRACTIVITYQUIZDETAIL = 14;
   private static final int LAYOUT_DRACTIVITYSTARTSREGULARDES = 15;
   private static final int LAYOUT_DRDIALOGLEVELSELECT = 16;
   private static final int LAYOUT_DRDIALOGSELECT = 17;
   private static final int LAYOUT_DREMNLEMITEM = 18;
   private static final int LAYOUT_DREMNLEMTWOITEM = 19;
   private static final int LAYOUT_DRFRAGMENTALLEMBLEM = 20;
   private static final int LAYOUT_DRFRAGMENTENTRANCE = 21;
   private static final int LAYOUT_DRFRAGMENTMYEMNLEM = 22;
   private static final int LAYOUT_DRFRAGMENTOPTIONRANK = 23;
   private static final int LAYOUT_DRFRAGMENTQUIZDETAIL = 24;
   private static final int LAYOUT_DRFRAGMENTQUIZRESULT = 25;
   private static final int LAYOUT_DRFRAGMENTVIDEO = 26;
   private static final int LAYOUT_DRITEMCHOICEFILL = 27;
   private static final int LAYOUT_DRITEMCONTENTOPTIONREGULARDES = 28;
   private static final int LAYOUT_DRITEMFERRULETEXT = 29;
   private static final int LAYOUT_DRITEMLEVELAREA = 30;
   private static final int LAYOUT_DRITEMLEVELBOOK = 31;
   private static final int LAYOUT_DRITEMLEVELUNIT = 32;
   private static final int LAYOUT_DRITEMQUIZDETAIL = 33;
   private static final int LAYOUT_DRITEMQUIZRESULT = 34;
   private static final int LAYOUT_DRITEMTITLEOPTIONREGULARDES = 35;
   private static final int LAYOUT_DRITEMVIEWCHOICEFILLMUTIPLE = 36;
   private static final int LAYOUT_DRLISTITEM = 37;
   private static final int LAYOUT_DROPTIONRANKITEM = 38;
   private static final int LAYOUT_DRSTATEQUESTIONFERRULE = 39;
   private static final int LAYOUT_DRSTATEQUESTIONJUDGE = 40;
   private static final int LAYOUT_DRVIEWCHOICEFILL = 41;
   private static final int LAYOUT_DRVIEWCHOICEFILLMUTIPLE = 42;
   private static final int LAYOUT_DRVIEWQUIZDESC = 43;
   private static final int LAYOUT_FRAGMENTDEEPREADSTUDY = 44;
   private static final int LAYOUT_LAYOUTEXAMALARM = 45;
   private static final int LAYOUT_LAYOUTOPTIONALARM = 46;
   private static final int LAYOUT_POPUPCOLLECT = 47;

   static {
      SparseIntArray var0 = new SparseIntArray(47);
      INTERNAL_LAYOUT_ID_LOOKUP = var0;
      var0.put(R.layout.choice_item_img, 1);
      var0.put(R.layout.choice_item_text, 2);
      var0.put(R.layout.choice_result_item_img, 3);
      var0.put(R.layout.choice_result_item_text, 4);
      var0.put(R.layout.choice_result_view, 5);
      var0.put(R.layout.choice_view, 6);
      var0.put(R.layout.dialog_lookup, 7);
      var0.put(R.layout.dr_activity_list, 8);
      var0.put(R.layout.dr_activity_main, 9);
      var0.put(R.layout.dr_activity_main_land, 10);
      var0.put(R.layout.dr_activity_option_des, 11);
      var0.put(R.layout.dr_activity_option_entrance, 12);
      var0.put(R.layout.dr_activity_option_regular_des, 13);
      var0.put(R.layout.dr_activity_quiz_detail, 14);
      var0.put(R.layout.dr_activity_starts_regular_des, 15);
      var0.put(R.layout.dr_dialog_level_select, 16);
      var0.put(R.layout.dr_dialog_select, 17);
      var0.put(R.layout.dr_emnlem_item, 18);
      var0.put(R.layout.dr_emnlem_two_item, 19);
      var0.put(R.layout.dr_fragment_all_emblem, 20);
      var0.put(R.layout.dr_fragment_entrance, 21);
      var0.put(R.layout.dr_fragment_my_emnlem, 22);
      var0.put(R.layout.dr_fragment_option_rank, 23);
      var0.put(R.layout.dr_fragment_quiz_detail, 24);
      var0.put(R.layout.dr_fragment_quiz_result, 25);
      var0.put(R.layout.dr_fragment_video, 26);
      var0.put(R.layout.dr_item_choice_fill, 27);
      var0.put(R.layout.dr_item_content_option_regular_des, 28);
      var0.put(R.layout.dr_item_ferrule_text, 29);
      var0.put(R.layout.dr_item_level_area, 30);
      var0.put(R.layout.dr_item_level_book, 31);
      var0.put(R.layout.dr_item_level_unit, 32);
      var0.put(R.layout.dr_item_quiz_detail, 33);
      var0.put(R.layout.dr_item_quiz_result, 34);
      var0.put(R.layout.dr_item_title_option_regular_des, 35);
      var0.put(R.layout.dr_item_view_choice_fill_mutiple, 36);
      var0.put(R.layout.dr_list_item, 37);
      var0.put(R.layout.dr_option_rank_item, 38);
      var0.put(R.layout.dr_state_question_ferrule, 39);
      var0.put(R.layout.dr_state_question_judge, 40);
      var0.put(R.layout.dr_view_choice_fill, 41);
      var0.put(R.layout.dr_view_choice_fill_mutiple, 42);
      var0.put(R.layout.dr_view_quiz_desc, 43);
      var0.put(R.layout.fragment_deepread_study, 44);
      var0.put(R.layout.layout_exam_alarm, 45);
      var0.put(R.layout.layout_option_alarm, 46);
      var0.put(R.layout.popup_collect, 47);
   }

   public List<DataBinderMapper> collectDependencies() {
      ArrayList var1 = new ArrayList(8);
      var1.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
      var1.add(new com.tpln.bookassist.DataBinderMapperImpl());
      var1.add(new com.tpln.core.DataBinderMapperImpl());
      var1.add(new com.tpln.mvvm.DataBinderMapperImpl());
      var1.add(new com.tpln.player.DataBinderMapperImpl());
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
               if ("layout/choice_item_img_0".equals(var4)) {
                  return new ChoiceItemImgBindingImpl(var1, var2);
               }

               StringBuilder var51 = new StringBuilder();
               var51.append("The tag for choice_item_img is invalid. Received: ");
               var51.append(var4);
               throw new IllegalArgumentException(var51.toString());
            case 2:
               if ("layout/choice_item_text_0".equals(var4)) {
                  return new ChoiceItemTextBindingImpl(var1, var2);
               }

               StringBuilder var50 = new StringBuilder();
               var50.append("The tag for choice_item_text is invalid. Received: ");
               var50.append(var4);
               throw new IllegalArgumentException(var50.toString());
            case 3:
               if ("layout/choice_result_item_img_0".equals(var4)) {
                  return new ChoiceResultItemImgBindingImpl(var1, var2);
               }

               StringBuilder var49 = new StringBuilder();
               var49.append("The tag for choice_result_item_img is invalid. Received: ");
               var49.append(var4);
               throw new IllegalArgumentException(var49.toString());
            case 4:
               if ("layout/choice_result_item_text_0".equals(var4)) {
                  return new ChoiceResultItemTextBindingImpl(var1, var2);
               }

               StringBuilder var48 = new StringBuilder();
               var48.append("The tag for choice_result_item_text is invalid. Received: ");
               var48.append(var4);
               throw new IllegalArgumentException(var48.toString());
            case 5:
               if ("layout/choice_result_view_0".equals(var4)) {
                  return new ChoiceResultViewBindingImpl(var1, var2);
               }

               StringBuilder var47 = new StringBuilder();
               var47.append("The tag for choice_result_view is invalid. Received: ");
               var47.append(var4);
               throw new IllegalArgumentException(var47.toString());
            case 6:
               if ("layout/choice_view_0".equals(var4)) {
                  return new ChoiceViewBindingImpl(var1, var2);
               }

               StringBuilder var46 = new StringBuilder();
               var46.append("The tag for choice_view is invalid. Received: ");
               var46.append(var4);
               throw new IllegalArgumentException(var46.toString());
            case 7:
               if ("layout/dialog_lookup_0".equals(var4)) {
                  return new DialogLookupBindingImpl(var1, var2);
               }

               StringBuilder var45 = new StringBuilder();
               var45.append("The tag for dialog_lookup is invalid. Received: ");
               var45.append(var4);
               throw new IllegalArgumentException(var45.toString());
            case 8:
               if ("layout/dr_activity_list_0".equals(var4)) {
                  return new DrActivityListBindingImpl(var1, var2);
               }

               StringBuilder var44 = new StringBuilder();
               var44.append("The tag for dr_activity_list is invalid. Received: ");
               var44.append(var4);
               throw new IllegalArgumentException(var44.toString());
            case 9:
               if ("layout/dr_activity_main_0".equals(var4)) {
                  return new DrActivityMainBindingImpl(var1, var2);
               }

               StringBuilder var43 = new StringBuilder();
               var43.append("The tag for dr_activity_main is invalid. Received: ");
               var43.append(var4);
               throw new IllegalArgumentException(var43.toString());
            case 10:
               if ("layout/dr_activity_main_land_0".equals(var4)) {
                  return new DrActivityMainLandBindingImpl(var1, var2);
               }

               StringBuilder var42 = new StringBuilder();
               var42.append("The tag for dr_activity_main_land is invalid. Received: ");
               var42.append(var4);
               throw new IllegalArgumentException(var42.toString());
            case 11:
               if ("layout/dr_activity_option_des_0".equals(var4)) {
                  return new DrActivityOptionDesBindingImpl(var1, var2);
               }

               StringBuilder var41 = new StringBuilder();
               var41.append("The tag for dr_activity_option_des is invalid. Received: ");
               var41.append(var4);
               throw new IllegalArgumentException(var41.toString());
            case 12:
               if ("layout/dr_activity_option_entrance_0".equals(var4)) {
                  return new DrActivityOptionEntranceBindingImpl(var1, var2);
               }

               StringBuilder var40 = new StringBuilder();
               var40.append("The tag for dr_activity_option_entrance is invalid. Received: ");
               var40.append(var4);
               throw new IllegalArgumentException(var40.toString());
            case 13:
               if ("layout/dr_activity_option_regular_des_0".equals(var4)) {
                  return new DrActivityOptionRegularDesBindingImpl(var1, var2);
               }

               StringBuilder var39 = new StringBuilder();
               var39.append("The tag for dr_activity_option_regular_des is invalid. Received: ");
               var39.append(var4);
               throw new IllegalArgumentException(var39.toString());
            case 14:
               if ("layout/dr_activity_quiz_detail_0".equals(var4)) {
                  return new DrActivityQuizDetailBindingImpl(var1, var2);
               }

               StringBuilder var38 = new StringBuilder();
               var38.append("The tag for dr_activity_quiz_detail is invalid. Received: ");
               var38.append(var4);
               throw new IllegalArgumentException(var38.toString());
            case 15:
               if ("layout/dr_activity_starts_regular_des_0".equals(var4)) {
                  return new DrActivityStartsRegularDesBindingImpl(var1, var2);
               }

               StringBuilder var37 = new StringBuilder();
               var37.append("The tag for dr_activity_starts_regular_des is invalid. Received: ");
               var37.append(var4);
               throw new IllegalArgumentException(var37.toString());
            case 16:
               if ("layout/dr_dialog_level_select_0".equals(var4)) {
                  return new DrDialogLevelSelectBindingImpl(var1, var2);
               }

               StringBuilder var36 = new StringBuilder();
               var36.append("The tag for dr_dialog_level_select is invalid. Received: ");
               var36.append(var4);
               throw new IllegalArgumentException(var36.toString());
            case 17:
               if ("layout-land/dr_dialog_select_0".equals(var4)) {
                  return new DrDialogSelectBindingLandImpl(var1, var2);
               }

               if ("layout/dr_dialog_select_0".equals(var4)) {
                  return new DrDialogSelectBindingImpl(var1, var2);
               }

               StringBuilder var35 = new StringBuilder();
               var35.append("The tag for dr_dialog_select is invalid. Received: ");
               var35.append(var4);
               throw new IllegalArgumentException(var35.toString());
            case 18:
               if ("layout/dr_emnlem_item_0".equals(var4)) {
                  return new DrEmnlemItemBindingImpl(var1, var2);
               }

               StringBuilder var34 = new StringBuilder();
               var34.append("The tag for dr_emnlem_item is invalid. Received: ");
               var34.append(var4);
               throw new IllegalArgumentException(var34.toString());
            case 19:
               if ("layout/dr_emnlem_two_item_0".equals(var4)) {
                  return new DrEmnlemTwoItemBindingImpl(var1, var2);
               }

               StringBuilder var33 = new StringBuilder();
               var33.append("The tag for dr_emnlem_two_item is invalid. Received: ");
               var33.append(var4);
               throw new IllegalArgumentException(var33.toString());
            case 20:
               if ("layout/dr_fragment_all_emblem_0".equals(var4)) {
                  return new DrFragmentAllEmblemBindingImpl(var1, var2);
               }

               StringBuilder var32 = new StringBuilder();
               var32.append("The tag for dr_fragment_all_emblem is invalid. Received: ");
               var32.append(var4);
               throw new IllegalArgumentException(var32.toString());
            case 21:
               if ("layout/dr_fragment_entrance_0".equals(var4)) {
                  return new DrFragmentEntranceBindingImpl(var1, var2);
               }

               StringBuilder var31 = new StringBuilder();
               var31.append("The tag for dr_fragment_entrance is invalid. Received: ");
               var31.append(var4);
               throw new IllegalArgumentException(var31.toString());
            case 22:
               if ("layout/dr_fragment_my_emnlem_0".equals(var4)) {
                  return new DrFragmentMyEmnlemBindingImpl(var1, var2);
               }

               StringBuilder var30 = new StringBuilder();
               var30.append("The tag for dr_fragment_my_emnlem is invalid. Received: ");
               var30.append(var4);
               throw new IllegalArgumentException(var30.toString());
            case 23:
               if ("layout/dr_fragment_option_rank_0".equals(var4)) {
                  return new DrFragmentOptionRankBindingImpl(var1, var2);
               }

               StringBuilder var29 = new StringBuilder();
               var29.append("The tag for dr_fragment_option_rank is invalid. Received: ");
               var29.append(var4);
               throw new IllegalArgumentException(var29.toString());
            case 24:
               if ("layout/dr_fragment_quiz_detail_0".equals(var4)) {
                  return new DrFragmentQuizDetailBindingImpl(var1, var2);
               }

               StringBuilder var28 = new StringBuilder();
               var28.append("The tag for dr_fragment_quiz_detail is invalid. Received: ");
               var28.append(var4);
               throw new IllegalArgumentException(var28.toString());
            case 25:
               if ("layout/dr_fragment_quiz_result_0".equals(var4)) {
                  return new DrFragmentQuizResultBindingImpl(var1, var2);
               }

               StringBuilder var27 = new StringBuilder();
               var27.append("The tag for dr_fragment_quiz_result is invalid. Received: ");
               var27.append(var4);
               throw new IllegalArgumentException(var27.toString());
            case 26:
               if ("layout/dr_fragment_video_0".equals(var4)) {
                  return new DrFragmentVideoBindingImpl(var1, var2);
               }

               if ("layout-land/dr_fragment_video_0".equals(var4)) {
                  return new DrFragmentVideoBindingLandImpl(var1, var2);
               }

               StringBuilder var26 = new StringBuilder();
               var26.append("The tag for dr_fragment_video is invalid. Received: ");
               var26.append(var4);
               throw new IllegalArgumentException(var26.toString());
            case 27:
               if ("layout/dr_item_choice_fill_0".equals(var4)) {
                  return new DrItemChoiceFillBindingImpl(var1, var2);
               }

               StringBuilder var25 = new StringBuilder();
               var25.append("The tag for dr_item_choice_fill is invalid. Received: ");
               var25.append(var4);
               throw new IllegalArgumentException(var25.toString());
            case 28:
               if ("layout/dr_item_content_option_regular_des_0".equals(var4)) {
                  return new DrItemContentOptionRegularDesBindingImpl(var1, var2);
               }

               StringBuilder var24 = new StringBuilder();
               var24.append("The tag for dr_item_content_option_regular_des is invalid. Received: ");
               var24.append(var4);
               throw new IllegalArgumentException(var24.toString());
            case 29:
               if ("layout/dr_item_ferrule_text_0".equals(var4)) {
                  return new DrItemFerruleTextBindingImpl(var1, var2);
               }

               StringBuilder var23 = new StringBuilder();
               var23.append("The tag for dr_item_ferrule_text is invalid. Received: ");
               var23.append(var4);
               throw new IllegalArgumentException(var23.toString());
            case 30:
               if ("layout/dr_item_level_area_0".equals(var4)) {
                  return new DrItemLevelAreaBindingImpl(var1, var2);
               }

               StringBuilder var22 = new StringBuilder();
               var22.append("The tag for dr_item_level_area is invalid. Received: ");
               var22.append(var4);
               throw new IllegalArgumentException(var22.toString());
            case 31:
               if ("layout/dr_item_level_book_0".equals(var4)) {
                  return new DrItemLevelBookBindingImpl(var1, var2);
               }

               StringBuilder var21 = new StringBuilder();
               var21.append("The tag for dr_item_level_book is invalid. Received: ");
               var21.append(var4);
               throw new IllegalArgumentException(var21.toString());
            case 32:
               if ("layout/dr_item_level_unit_0".equals(var4)) {
                  return new DrItemLevelUnitBindingImpl(var1, var2);
               }

               StringBuilder var20 = new StringBuilder();
               var20.append("The tag for dr_item_level_unit is invalid. Received: ");
               var20.append(var4);
               throw new IllegalArgumentException(var20.toString());
            case 33:
               if ("layout/dr_item_quiz_detail_0".equals(var4)) {
                  return new DrItemQuizDetailBindingImpl(var1, var2);
               }

               StringBuilder var19 = new StringBuilder();
               var19.append("The tag for dr_item_quiz_detail is invalid. Received: ");
               var19.append(var4);
               throw new IllegalArgumentException(var19.toString());
            case 34:
               if ("layout/dr_item_quiz_result_0".equals(var4)) {
                  return new DrItemQuizResultBindingImpl(var1, var2);
               }

               StringBuilder var18 = new StringBuilder();
               var18.append("The tag for dr_item_quiz_result is invalid. Received: ");
               var18.append(var4);
               throw new IllegalArgumentException(var18.toString());
            case 35:
               if ("layout/dr_item_title_option_regular_des_0".equals(var4)) {
                  return new DrItemTitleOptionRegularDesBindingImpl(var1, var2);
               }

               StringBuilder var17 = new StringBuilder();
               var17.append("The tag for dr_item_title_option_regular_des is invalid. Received: ");
               var17.append(var4);
               throw new IllegalArgumentException(var17.toString());
            case 36:
               if ("layout/dr_item_view_choice_fill_mutiple_0".equals(var4)) {
                  return new DrItemViewChoiceFillMutipleBindingImpl(var1, var2);
               }

               StringBuilder var16 = new StringBuilder();
               var16.append("The tag for dr_item_view_choice_fill_mutiple is invalid. Received: ");
               var16.append(var4);
               throw new IllegalArgumentException(var16.toString());
            case 37:
               if ("layout/dr_list_item_0".equals(var4)) {
                  return new DrListItemBindingImpl(var1, var2);
               }

               StringBuilder var15 = new StringBuilder();
               var15.append("The tag for dr_list_item is invalid. Received: ");
               var15.append(var4);
               throw new IllegalArgumentException(var15.toString());
            case 38:
               if ("layout/dr_option_rank_item_0".equals(var4)) {
                  return new DrOptionRankItemBindingImpl(var1, var2);
               }

               StringBuilder var14 = new StringBuilder();
               var14.append("The tag for dr_option_rank_item is invalid. Received: ");
               var14.append(var4);
               throw new IllegalArgumentException(var14.toString());
            case 39:
               if ("layout/dr_state_question_ferrule_0".equals(var4)) {
                  return new DrStateQuestionFerruleBindingImpl(var1, var2);
               }

               StringBuilder var13 = new StringBuilder();
               var13.append("The tag for dr_state_question_ferrule is invalid. Received: ");
               var13.append(var4);
               throw new IllegalArgumentException(var13.toString());
            case 40:
               if ("layout/dr_state_question_judge_0".equals(var4)) {
                  return new DrStateQuestionJudgeBindingImpl(var1, var2);
               }

               StringBuilder var12 = new StringBuilder();
               var12.append("The tag for dr_state_question_judge is invalid. Received: ");
               var12.append(var4);
               throw new IllegalArgumentException(var12.toString());
            case 41:
               if ("layout/dr_view_choice_fill_0".equals(var4)) {
                  return new DrViewChoiceFillBindingImpl(var1, var2);
               }

               StringBuilder var11 = new StringBuilder();
               var11.append("The tag for dr_view_choice_fill is invalid. Received: ");
               var11.append(var4);
               throw new IllegalArgumentException(var11.toString());
            case 42:
               if ("layout/dr_view_choice_fill_mutiple_0".equals(var4)) {
                  return new DrViewChoiceFillMutipleBindingImpl(var1, var2);
               }

               StringBuilder var10 = new StringBuilder();
               var10.append("The tag for dr_view_choice_fill_mutiple is invalid. Received: ");
               var10.append(var4);
               throw new IllegalArgumentException(var10.toString());
            case 43:
               if ("layout/dr_view_quiz_desc_0".equals(var4)) {
                  return new DrViewQuizDescBindingImpl(var1, var2);
               }

               StringBuilder var9 = new StringBuilder();
               var9.append("The tag for dr_view_quiz_desc is invalid. Received: ");
               var9.append(var4);
               throw new IllegalArgumentException(var9.toString());
            case 44:
               if ("layout/fragment_deepread_study_0".equals(var4)) {
                  return new FragmentDeepreadStudyBindingImpl(var1, var2);
               }

               StringBuilder var8 = new StringBuilder();
               var8.append("The tag for fragment_deepread_study is invalid. Received: ");
               var8.append(var4);
               throw new IllegalArgumentException(var8.toString());
            case 45:
               if ("layout/layout_exam_alarm_0".equals(var4)) {
                  return new LayoutExamAlarmBindingImpl(var1, var2);
               }

               StringBuilder var7 = new StringBuilder();
               var7.append("The tag for layout_exam_alarm is invalid. Received: ");
               var7.append(var4);
               throw new IllegalArgumentException(var7.toString());
            case 46:
               if ("layout/layout_option_alarm_0".equals(var4)) {
                  return new LayoutOptionAlarmBindingImpl(var1, var2);
               }

               StringBuilder var6 = new StringBuilder();
               var6.append("The tag for layout_option_alarm is invalid. Received: ");
               var6.append(var4);
               throw new IllegalArgumentException(var6.toString());
            case 47:
               if ("layout/popup_collect_0".equals(var4)) {
                  return new PopupCollectBindingImpl(var1, var2);
               }

               StringBuilder var5 = new StringBuilder();
               var5.append("The tag for popup_collect is invalid. Received: ");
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
         SparseArray var0 = new SparseArray(8);
         sKeys = var0;
         var0.put(0, "_all");
         var0.put(1, "bookstate");
         var0.put(2, "itemDoubleScrollListLeft");
         var0.put(3, "level");
         var0.put(4, "levelstate");
         var0.put(5, "listener");
         var0.put(6, "text");
         var0.put(7, "vm");
      }
   }

   private static class InnerLayoutIdLookup {
      static final HashMap<String, Integer> sKeys;

      static {
         HashMap var1 = new HashMap(49);
         sKeys = var1;
         var1.put("layout/choice_item_img_0", R.layout.choice_item_img);
         var1.put("layout/choice_item_text_0", R.layout.choice_item_text);
         var1.put("layout/choice_result_item_img_0", R.layout.choice_result_item_img);
         var1.put("layout/choice_result_item_text_0", R.layout.choice_result_item_text);
         var1.put("layout/choice_result_view_0", R.layout.choice_result_view);
         var1.put("layout/choice_view_0", R.layout.choice_view);
         var1.put("layout/dialog_lookup_0", R.layout.dialog_lookup);
         var1.put("layout/dr_activity_list_0", R.layout.dr_activity_list);
         var1.put("layout/dr_activity_main_0", R.layout.dr_activity_main);
         var1.put("layout/dr_activity_main_land_0", R.layout.dr_activity_main_land);
         var1.put("layout/dr_activity_option_des_0", R.layout.dr_activity_option_des);
         var1.put("layout/dr_activity_option_entrance_0", R.layout.dr_activity_option_entrance);
         var1.put("layout/dr_activity_option_regular_des_0", R.layout.dr_activity_option_regular_des);
         var1.put("layout/dr_activity_quiz_detail_0", R.layout.dr_activity_quiz_detail);
         var1.put("layout/dr_activity_starts_regular_des_0", R.layout.dr_activity_starts_regular_des);
         var1.put("layout/dr_dialog_level_select_0", R.layout.dr_dialog_level_select);
         int var0 = R.layout.dr_dialog_select;
         var1.put("layout-land/dr_dialog_select_0", var0);
         var1.put("layout/dr_dialog_select_0", var0);
         var1.put("layout/dr_emnlem_item_0", R.layout.dr_emnlem_item);
         var1.put("layout/dr_emnlem_two_item_0", R.layout.dr_emnlem_two_item);
         var1.put("layout/dr_fragment_all_emblem_0", R.layout.dr_fragment_all_emblem);
         var1.put("layout/dr_fragment_entrance_0", R.layout.dr_fragment_entrance);
         var1.put("layout/dr_fragment_my_emnlem_0", R.layout.dr_fragment_my_emnlem);
         var1.put("layout/dr_fragment_option_rank_0", R.layout.dr_fragment_option_rank);
         var1.put("layout/dr_fragment_quiz_detail_0", R.layout.dr_fragment_quiz_detail);
         var1.put("layout/dr_fragment_quiz_result_0", R.layout.dr_fragment_quiz_result);
         var0 = R.layout.dr_fragment_video;
         var1.put("layout/dr_fragment_video_0", var0);
         var1.put("layout-land/dr_fragment_video_0", var0);
         var1.put("layout/dr_item_choice_fill_0", R.layout.dr_item_choice_fill);
         var1.put("layout/dr_item_content_option_regular_des_0", R.layout.dr_item_content_option_regular_des);
         var1.put("layout/dr_item_ferrule_text_0", R.layout.dr_item_ferrule_text);
         var1.put("layout/dr_item_level_area_0", R.layout.dr_item_level_area);
         var1.put("layout/dr_item_level_book_0", R.layout.dr_item_level_book);
         var1.put("layout/dr_item_level_unit_0", R.layout.dr_item_level_unit);
         var1.put("layout/dr_item_quiz_detail_0", R.layout.dr_item_quiz_detail);
         var1.put("layout/dr_item_quiz_result_0", R.layout.dr_item_quiz_result);
         var1.put("layout/dr_item_title_option_regular_des_0", R.layout.dr_item_title_option_regular_des);
         var1.put("layout/dr_item_view_choice_fill_mutiple_0", R.layout.dr_item_view_choice_fill_mutiple);
         var1.put("layout/dr_list_item_0", R.layout.dr_list_item);
         var1.put("layout/dr_option_rank_item_0", R.layout.dr_option_rank_item);
         var1.put("layout/dr_state_question_ferrule_0", R.layout.dr_state_question_ferrule);
         var1.put("layout/dr_state_question_judge_0", R.layout.dr_state_question_judge);
         var1.put("layout/dr_view_choice_fill_0", R.layout.dr_view_choice_fill);
         var1.put("layout/dr_view_choice_fill_mutiple_0", R.layout.dr_view_choice_fill_mutiple);
         var1.put("layout/dr_view_quiz_desc_0", R.layout.dr_view_quiz_desc);
         var1.put("layout/fragment_deepread_study_0", R.layout.fragment_deepread_study);
         var1.put("layout/layout_exam_alarm_0", R.layout.layout_exam_alarm);
         var1.put("layout/layout_option_alarm_0", R.layout.layout_option_alarm);
         var1.put("layout/popup_collect_0", R.layout.popup_collect);
      }
   }
}
