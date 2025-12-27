package com.tpln.question;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.google.android.material.transition.SlideDistanceProvider;
import com.tpln.classword.databinding.DialogHomeworkHomeBindingImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class DataBinderMapperImpl extends DataBinderMapper {
    private static final SparseIntArray INTERNAL_LAYOUT_ID_LOOKUP;
    private static final int LAYOUT_DIALOGERRORCORRECTION = 1;
    private static final int LAYOUT_DIALOGQUESSTIONPICTUREZOOM = 2;
    private static final int LAYOUT_DIALOGQUESTIONINPUT = 3;
    private static final int LAYOUT_LAYOUTCHOICEWITHHEADINGVIEW = 4;
    private static final int LAYOUT_LAYOUTDRAGQUESTIONVIEW = 5;
    private static final int LAYOUT_LAYOUTMBACHOICEWITHHEADINGVIEW = 6;
    private static final int LAYOUT_LAYOUTMBAENTOCHVIEW = 7;
    private static final int LAYOUT_LAYOUTMBANSEFCITEMQUESTIONFRAGMENT = 8;
    private static final int LAYOUT_LAYOUTNSEFCITEMNODRAYFRAGMENT = 9;
    private static final int LAYOUT_LAYOUTNSEFCITEMQUESTIONFRAGMENT = 10;
    private static final int LAYOUT_LAYOUTWRITEVIEW = 11;
    private static final int LAYOUT_NSEFCANALYSISLAYOUT = 12;
    private static final int LAYOUT_NSEFCINSPIRATIONLAYOUT = 13;
    private static final int LAYOUT_NSEFCINSPIRATIONTABVIEW = 14;
    private static final int LAYOUT_NSEFCLAYOUTCHOICEETIHEADINGVIEW = 15;
    private static final int LAYOUT_NSEFCLAYOUTDRAGBOTTOMVIEW = 16;
    private static final int LAYOUT_NSEFCLAYOUTDRAGCONTEXTIMAGETEXTVIEW = 17;
    private static final int LAYOUT_NSEFCLAYOUTETIITEMQUESTIONFRAGMENT = 18;
    private static final int LAYOUT_NSEFCLAYOUTIMAGETEXTNOSCROLLVIEW = 19;
    private static final int LAYOUT_NSEFCLAYOUTIMAGETEXTVIEW = 20;
    private static final int LAYOUT_NSEFCLAYOUTNODRAGVIEW = 21;
    private static final int LAYOUT_NSEFCLAYOUTSTEPQUESIONVIEW = 22;
    private static final int LAYOUT_NSEFCMBATABLAYOUT = 23;
    private static final int LAYOUT_NSEFCNODRAYTABLAYOUT = 24;
    private static final int LAYOUT_NSEFCNODRAYTABSLAYOUTLAYOUT = 25;
    private static final int LAYOUT_NSEFCSTEPTABLAYOUT = 26;
    private static final int LAYOUT_NSEFCSTEPTABSLAYOUTLAYOUT = 27;
    private static final int LAYOUT_NSEFCTABLAYOUT = 28;
    private static final int LAYOUT_QUESTIONBLANKWRITEEDIT = 29;
    private static final int LAYOUT_QUESTIONCLASSIFYTEXTOPTIONSITEM = 30;
    private static final int LAYOUT_QUESTIONFINDWORDINPUTITEMVIEW = 31;
    private static final int LAYOUT_QUESTIONITEMBLANKNOSTEM = 32;
    private static final int LAYOUT_QUESTIONLAYOUTBLANKCOMPLETEVIEW = 33;
    private static final int LAYOUT_QUESTIONLAYOUTBLANKITEMVIEW = 34;
    private static final int LAYOUT_QUESTIONLAYOUTBLANKNOSTEM = 35;
    private static final int LAYOUT_QUESTIONLAYOUTBLANKROOTVIEW = 36;
    private static final int LAYOUT_QUESTIONLAYOUTBLANKVIEW = 37;
    private static final int LAYOUT_QUESTIONLAYOUTBLANKWRITEROOTVIEW = 38;
    private static final int LAYOUT_QUESTIONLAYOUTBLANKWRITESIMPLEVIEW = 39;
    private static final int LAYOUT_QUESTIONLAYOUTCHOICEANALYSIS = 40;
    private static final int LAYOUT_QUESTIONLAYOUTCHOICEANALYSISOLD = 41;
    private static final int LAYOUT_QUESTIONLAYOUTCHOICEBLANKLINEVIEW = 42;
    private static final int LAYOUT_QUESTIONLAYOUTCHOICEIMGITEM = 43;
    private static final int LAYOUT_QUESTIONLAYOUTCHOICEIMGITEM3 = 44;
    private static final int LAYOUT_QUESTIONLAYOUTCHOICEIMGITEM4 = 45;
    private static final int LAYOUT_QUESTIONLAYOUTCHOICEITEM = 46;
    private static final int LAYOUT_QUESTIONLAYOUTCHOICESEQUENCEVIEW = 47;
    private static final int LAYOUT_QUESTIONLAYOUTCHOICEVIEW = 48;
    private static final int LAYOUT_QUESTIONLAYOUTCLASSWRITEVIEW = 49;
    private static final int LAYOUT_QUESTIONLAYOUTCORRECTBLANKVIEW = 50;
    private static final int LAYOUT_QUESTIONLAYOUTERRORCORRECTIONVIEW = 51;
    private static final int LAYOUT_QUESTIONLAYOUTITEMSCORECHECK = 52;
    private static final int LAYOUT_QUESTIONLAYOUTJUDGEVIEW = 53;
    private static final int LAYOUT_QUESTIONLAYOUTLINEVIEW = 54;
    private static final int LAYOUT_QUESTIONLAYOUTLINEVIEWITEM = 55;
    private static final int LAYOUT_QUESTIONLAYOUTMBACHOICEANALYSIS = 56;
    private static final int LAYOUT_QUESTIONLAYOUTMBACHOICEVIEW = 57;
    private static final int LAYOUT_QUESTIONLAYOUTMBAENTOCHANALYSIS = 58;
    private static final int LAYOUT_QUESTIONLAYOUTMBAENTOCHSELFRATING = 59;
    private static final int LAYOUT_QUESTIONLAYOUTMBAENTOCHVIEW = 60;
    private static final int LAYOUT_QUESTIONLAYOUTMBASCOREGEAR = 61;
    private static final int LAYOUT_QUESTIONLAYOUTMBASCORESCORE = 62;
    private static final int LAYOUT_QUESTIONLAYOUTROLEPLAYVIEW = 63;
    private static final int LAYOUT_QUESTIONLAYOUTVOICEVIEW = 64;
    private static final int LAYOUT_QUESTIONLAYOUTWRITINGFRAGMENT = 65;
    private static final int LAYOUT_QUESTIONLAYOUTWRITINGVIEW = 66;
    private static final int LAYOUT_QUESTIONMBAWIDGETANALYSISBOX = 67;
    private static final int LAYOUT_QUESTIONMBAWIDGETDIRECTIONS = 68;
    private static final int LAYOUT_QUESTIONORDERELEMENTANSWERITEM = 69;
    private static final int LAYOUT_QUESTIONORDERELEMENTOPTIONSITEM = 70;
    private static final int LAYOUT_QUESTIONORGANICVIEW = 71;
    private static final int LAYOUT_QUESTIONSELECTWORDITEM = 72;
    private static final int LAYOUT_QUESTIONSELECTWORDITEM2 = 73;
    private static final int LAYOUT_QUESTIONSELECTWORDITEM3 = 74;
    private static final int LAYOUT_QUESTIONSELECTWORDTOPITEM = 75;
    private static final int LAYOUT_QUESTIONSELECTWORDTOPITEM2 = 76;
    private static final int LAYOUT_QUESTIONSORTANSWERITEM = 77;
    private static final int LAYOUT_QUESTIONSORTOPTIONSITEM = 78;

    private static class InnerBrLookup {
        static final SparseArray<String> sKeys;

        static {
            SparseArray slideDistanceProvider = new SlideDistanceProvider(3);
            sKeys = slideDistanceProvider;
            slideDistanceProvider.put(0, "_all");
            slideDistanceProvider.put(1, "itemDoubleScrollListLeft");
            slideDistanceProvider.put(2, "listener");
        }

        private InnerBrLookup() {
        }
    }

    private static class InnerLayoutIdLookup {
        static final HashMap<String, Integer> sKeys;

        static {
            HashMap slideDistanceProvider = new SlideDistanceProvider(110);
            sKeys = slideDistanceProvider;
            slideDistanceProvider.put("layout/dialog_error_correction_0", Integer.valueOf(R.layout.dialog_error_correction));
            slideDistanceProvider.put("layout/dialog_quesstion_picture_zoom_0", Integer.valueOf(R.layout.dialog_quesstion_picture_zoom));
            slideDistanceProvider.put("layout/dialog_question_input_0", Integer.valueOf(R.layout.dialog_question_input));
            slideDistanceProvider.put("layout/layout_choice_with_heading_view_0", Integer.valueOf(R.layout.layout_choice_with_heading_view));
            slideDistanceProvider.put("layout/layout_drag_question_view_0", Integer.valueOf(R.layout.layout_drag_question_view));
            slideDistanceProvider.put("layout/layout_mba_choice_with_heading_view_0", Integer.valueOf(R.layout.layout_mba_choice_with_heading_view));
            slideDistanceProvider.put("layout/layout_mba_entoch_view_0", Integer.valueOf(R.layout.layout_mba_entoch_view));
            slideDistanceProvider.put("layout/layout_mba_nsefc_item_question_fragment_0", Integer.valueOf(R.layout.layout_mba_nsefc_item_question_fragment));
            slideDistanceProvider.put("layout/layout_nsefc_item_no_dray_fragment_0", Integer.valueOf(R.layout.layout_nsefc_item_no_dray_fragment));
            slideDistanceProvider.put("layout/layout_nsefc_item_question_fragment_0", Integer.valueOf(R.layout.layout_nsefc_item_question_fragment));
            slideDistanceProvider.put("layout/layout_write_view_0", Integer.valueOf(R.layout.layout_write_view));
            slideDistanceProvider.put("layout/nsefc_analysis_layout_0", Integer.valueOf(R.layout.nsefc_analysis_layout));
            slideDistanceProvider.put("layout/nsefc_inspiration_layout_0", Integer.valueOf(R.layout.nsefc_inspiration_layout));
            slideDistanceProvider.put("layout/nsefc_inspiration_tab_view_0", Integer.valueOf(R.layout.nsefc_inspiration_tab_view));
            slideDistanceProvider.put("layout/nsefc_layout_choice_eti_heading_view_0", Integer.valueOf(R.layout.nsefc_layout_choice_eti_heading_view));
            slideDistanceProvider.put("layout/nsefc_layout_drag_bottom_view_0", Integer.valueOf(R.layout.nsefc_layout_drag_bottom_view));
            slideDistanceProvider.put("layout/nsefc_layout_drag_context_image_text_view_0", Integer.valueOf(R.layout.nsefc_layout_drag_context_image_text_view));
            slideDistanceProvider.put("layout/nsefc_layout_eti_item_question_fragment_0", Integer.valueOf(R.layout.nsefc_layout_eti_item_question_fragment));
            slideDistanceProvider.put("layout/nsefc_layout_image_text_no_scroll_view_0", Integer.valueOf(R.layout.nsefc_layout_image_text_no_scroll_view));
            slideDistanceProvider.put("layout/nsefc_layout_image_text_view_0", Integer.valueOf(R.layout.nsefc_layout_image_text_view));
            slideDistanceProvider.put("layout/nsefc_layout_no_drag_view_0", Integer.valueOf(R.layout.nsefc_layout_no_drag_view));
            slideDistanceProvider.put("layout/nsefc_layout_step_quesion_view_0", Integer.valueOf(R.layout.nsefc_layout_step_quesion_view));
            slideDistanceProvider.put("layout/nsefc_mba_tab_layout_0", Integer.valueOf(R.layout.nsefc_mba_tab_layout));
            slideDistanceProvider.put("layout/nsefc_no_dray_tab_layout_0", Integer.valueOf(R.layout.nsefc_no_dray_tab_layout));
            slideDistanceProvider.put("layout/nsefc_no_dray_tabs_layout_layout_0", Integer.valueOf(R.layout.nsefc_no_dray_tabs_layout_layout));
            slideDistanceProvider.put("layout/nsefc_step_tab_layout_0", Integer.valueOf(R.layout.nsefc_step_tab_layout));
            slideDistanceProvider.put("layout/nsefc_step_tabs_layout_layout_0", Integer.valueOf(R.layout.nsefc_step_tabs_layout_layout));
            slideDistanceProvider.put("layout/nsefc_tab_layout_0", Integer.valueOf(R.layout.nsefc_tab_layout));
            slideDistanceProvider.put("layout/question_blank_write_edit_0", Integer.valueOf(R.layout.question_blank_write_edit));
            int i = R.layout.question_classify_text_options_item;
            slideDistanceProvider.put("layout/question_classify_text_options_item_0", Integer.valueOf(i));
            slideDistanceProvider.put("layout-port/question_classify_text_options_item_0", Integer.valueOf(i));
            slideDistanceProvider.put("layout-land/question_classify_text_options_item_0", Integer.valueOf(i));
            slideDistanceProvider.put("layout/question_find_word_input_item_view_0", Integer.valueOf(R.layout.question_find_word_input_item_view));
            slideDistanceProvider.put("layout/question_item_blank_no_stem_0", Integer.valueOf(R.layout.question_item_blank_no_stem));
            slideDistanceProvider.put("layout/question_layout_blank_complete_view_0", Integer.valueOf(R.layout.question_layout_blank_complete_view));
            i = R.layout.question_layout_blank_item_view;
            slideDistanceProvider.put("layout/question_layout_blank_item_view_0", Integer.valueOf(i));
            slideDistanceProvider.put("layout-port/question_layout_blank_item_view_0", Integer.valueOf(i));
            slideDistanceProvider.put("layout-land/question_layout_blank_item_view_0", Integer.valueOf(i));
            slideDistanceProvider.put("layout/question_layout_blank_no_stem_0", Integer.valueOf(R.layout.question_layout_blank_no_stem));
            i = R.layout.question_layout_blank_root_view;
            slideDistanceProvider.put("layout-land/question_layout_blank_root_view_0", Integer.valueOf(i));
            slideDistanceProvider.put("layout-port/question_layout_blank_root_view_0", Integer.valueOf(i));
            slideDistanceProvider.put("layout/question_layout_blank_root_view_0", Integer.valueOf(i));
            i = R.layout.question_layout_blank_view;
            slideDistanceProvider.put("layout-port/question_layout_blank_view_0", Integer.valueOf(i));
            slideDistanceProvider.put("layout/question_layout_blank_view_0", Integer.valueOf(i));
            slideDistanceProvider.put("layout-land/question_layout_blank_view_0", Integer.valueOf(i));
            slideDistanceProvider.put("layout-port/question_layout_blank_write_root_view_0", Integer.valueOf(R.layout.question_layout_blank_write_root_view));
            slideDistanceProvider.put("layout-port/question_layout_blank_write_simple_view_0", Integer.valueOf(R.layout.question_layout_blank_write_simple_view));
            slideDistanceProvider.put("layout/question_layout_choice_analysis_0", Integer.valueOf(R.layout.question_layout_choice_analysis));
            slideDistanceProvider.put("layout/question_layout_choice_analysis_old_0", Integer.valueOf(R.layout.question_layout_choice_analysis_old));
            slideDistanceProvider.put("layout/question_layout_choice_blank_line_view_0", Integer.valueOf(R.layout.question_layout_choice_blank_line_view));
            i = R.layout.question_layout_choice_img_item;
            slideDistanceProvider.put("layout-land/question_layout_choice_img_item_0", Integer.valueOf(i));
            slideDistanceProvider.put("layout/question_layout_choice_img_item_0", Integer.valueOf(i));
            slideDistanceProvider.put("layout-port/question_layout_choice_img_item_0", Integer.valueOf(i));
            slideDistanceProvider.put("layout/question_layout_choice_img_item_3_0", Integer.valueOf(R.layout.question_layout_choice_img_item_3));
            slideDistanceProvider.put("layout/question_layout_choice_img_item_4_0", Integer.valueOf(R.layout.question_layout_choice_img_item_4));
            i = R.layout.question_layout_choice_item;
            slideDistanceProvider.put("layout-land/question_layout_choice_item_0", Integer.valueOf(i));
            slideDistanceProvider.put("layout/question_layout_choice_item_0", Integer.valueOf(i));
            slideDistanceProvider.put("layout-port/question_layout_choice_item_0", Integer.valueOf(i));
            i = R.layout.question_layout_choice_sequence_view;
            slideDistanceProvider.put("layout-port/question_layout_choice_sequence_view_0", Integer.valueOf(i));
            slideDistanceProvider.put("layout-land/question_layout_choice_sequence_view_0", Integer.valueOf(i));
            slideDistanceProvider.put("layout/question_layout_choice_sequence_view_0", Integer.valueOf(i));
            i = R.layout.question_layout_choice_view;
            slideDistanceProvider.put("layout-port/question_layout_choice_view_0", Integer.valueOf(i));
            slideDistanceProvider.put("layout/question_layout_choice_view_0", Integer.valueOf(i));
            slideDistanceProvider.put("layout-land/question_layout_choice_view_0", Integer.valueOf(i));
            i = R.layout.question_layout_class_write_view;
            slideDistanceProvider.put("layout-port/question_layout_class_write_view_0", Integer.valueOf(i));
            slideDistanceProvider.put("layout/question_layout_class_write_view_0", Integer.valueOf(i));
            slideDistanceProvider.put("layout-land/question_layout_class_write_view_0", Integer.valueOf(i));
            slideDistanceProvider.put("layout/question_layout_correct_blank_view_0", Integer.valueOf(R.layout.question_layout_correct_blank_view));
            slideDistanceProvider = sKeys;
            slideDistanceProvider.put("layout/question_layout_error_correction_view_0", Integer.valueOf(R.layout.question_layout_error_correction_view));
            slideDistanceProvider.put("layout/question_layout_item_score_check_0", Integer.valueOf(R.layout.question_layout_item_score_check));
            i = R.layout.question_layout_judge_view;
            slideDistanceProvider.put("layout-land/question_layout_judge_view_0", Integer.valueOf(i));
            slideDistanceProvider.put("layout/question_layout_judge_view_0", Integer.valueOf(i));
            slideDistanceProvider.put("layout-port/question_layout_judge_view_0", Integer.valueOf(i));
            i = R.layout.question_layout_line_view;
            slideDistanceProvider.put("layout-land/question_layout_line_view_0", Integer.valueOf(i));
            slideDistanceProvider.put("layout/question_layout_line_view_0", Integer.valueOf(i));
            slideDistanceProvider.put("layout-port/question_layout_line_view_0", Integer.valueOf(i));
            i = R.layout.question_layout_line_view_item;
            slideDistanceProvider.put("layout-port/question_layout_line_view_item_0", Integer.valueOf(i));
            slideDistanceProvider.put("layout-land/question_layout_line_view_item_0", Integer.valueOf(i));
            slideDistanceProvider.put("layout/question_layout_line_view_item_0", Integer.valueOf(i));
            slideDistanceProvider.put("layout/question_layout_mba_choice_analysis_0", Integer.valueOf(R.layout.question_layout_mba_choice_analysis));
            slideDistanceProvider.put("layout/question_layout_mba_choice_view_0", Integer.valueOf(R.layout.question_layout_mba_choice_view));
            slideDistanceProvider.put("layout/question_layout_mba_entoch_analysis_0", Integer.valueOf(R.layout.question_layout_mba_entoch_analysis));
            slideDistanceProvider.put("layout/question_layout_mba_entoch_selfrating_0", Integer.valueOf(R.layout.question_layout_mba_entoch_selfrating));
            slideDistanceProvider.put("layout/question_layout_mba_entoch_view_0", Integer.valueOf(R.layout.question_layout_mba_entoch_view));
            slideDistanceProvider.put("layout/question_layout_mba_score_gear_0", Integer.valueOf(R.layout.question_layout_mba_score_gear));
            slideDistanceProvider.put("layout/question_layout_mba_score_score_0", Integer.valueOf(R.layout.question_layout_mba_score_score));
            i = R.layout.question_layout_roleplay_view;
            slideDistanceProvider.put("layout-land/question_layout_roleplay_view_0", Integer.valueOf(i));
            slideDistanceProvider.put("layout/question_layout_roleplay_view_0", Integer.valueOf(i));
            slideDistanceProvider.put("layout-port/question_layout_roleplay_view_0", Integer.valueOf(i));
            i = R.layout.question_layout_voice_view;
            slideDistanceProvider.put("layout-land/question_layout_voice_view_0", Integer.valueOf(i));
            slideDistanceProvider.put("layout/question_layout_voice_view_0", Integer.valueOf(i));
            slideDistanceProvider.put("layout-port/question_layout_voice_view_0", Integer.valueOf(i));
            slideDistanceProvider.put("layout/question_layout_writing_fragment_0", Integer.valueOf(R.layout.question_layout_writing_fragment));
            slideDistanceProvider.put("layout/question_layout_writing_view_0", Integer.valueOf(R.layout.question_layout_writing_view));
            slideDistanceProvider.put("layout/question_mba_widget_analysis_box_0", Integer.valueOf(R.layout.question_mba_widget_analysis_box));
            slideDistanceProvider.put("layout/question_mba_widget_directions_0", Integer.valueOf(R.layout.question_mba_widget_directions));
            slideDistanceProvider.put("layout/question_order_element_answer_item_0", Integer.valueOf(R.layout.question_order_element_answer_item));
            slideDistanceProvider.put("layout/question_order_element_options_item_0", Integer.valueOf(R.layout.question_order_element_options_item));
            slideDistanceProvider.put("layout/question_organic_view_0", Integer.valueOf(R.layout.question_organic_view));
            slideDistanceProvider.put("layout/question_select_word_item_0", Integer.valueOf(R.layout.question_select_word_item));
            slideDistanceProvider.put("layout/question_select_word_item_2_0", Integer.valueOf(R.layout.question_select_word_item_2));
            slideDistanceProvider.put("layout/question_select_word_item_3_0", Integer.valueOf(R.layout.question_select_word_item_3));
            slideDistanceProvider.put("layout/question_select_word_top_item_0", Integer.valueOf(R.layout.question_select_word_top_item));
            slideDistanceProvider.put("layout/question_select_word_top_item_2_0", Integer.valueOf(R.layout.question_select_word_top_item_2));
            i = R.layout.question_sort_answer_item;
            slideDistanceProvider.put("layout-port/question_sort_answer_item_0", Integer.valueOf(i));
            slideDistanceProvider.put("layout-land/question_sort_answer_item_0", Integer.valueOf(i));
            slideDistanceProvider.put("layout/question_sort_answer_item_0", Integer.valueOf(i));
            i = R.layout.question_sort_options_item;
            slideDistanceProvider.put("layout-land/question_sort_options_item_0", Integer.valueOf(i));
            slideDistanceProvider.put("layout/question_sort_options_item_0", Integer.valueOf(i));
            slideDistanceProvider.put("layout-port/question_sort_options_item_0", Integer.valueOf(i));
        }

        private InnerLayoutIdLookup() {
        }
    }

    private final ViewDataBinding internalGetViewDataBinding0(DataBindingComponent dataBindingComponent, View view, int i, Object obj) {
        StringBuilder stringBuilder;
        switch (i) {
            case 1:
                if ("layout/dialog_error_correction_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("The tag for dialog_error_correction is invalid. Received: ");
                stringBuilder.append(obj);
                throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
            case 2:
                if ("layout/dialog_quesstion_picture_zoom_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("The tag for dialog_quesstion_picture_zoom is invalid. Received: ");
                stringBuilder.append(obj);
                throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
            case 3:
                if ("layout/dialog_question_input_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("The tag for dialog_question_input is invalid. Received: ");
                stringBuilder.append(obj);
                throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
            case 4:
                if ("layout/layout_choice_with_heading_view_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("The tag for layout_choice_with_heading_view is invalid. Received: ");
                stringBuilder.append(obj);
                throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
            case 5:
                if ("layout/layout_drag_question_view_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("The tag for layout_drag_question_view is invalid. Received: ");
                stringBuilder.append(obj);
                throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
            case 6:
                if ("layout/layout_mba_choice_with_heading_view_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("The tag for layout_mba_choice_with_heading_view is invalid. Received: ");
                stringBuilder.append(obj);
                throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
            case 7:
                if ("layout/layout_mba_entoch_view_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("The tag for layout_mba_entoch_view is invalid. Received: ");
                stringBuilder.append(obj);
                throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
            case 8:
                if ("layout/layout_mba_nsefc_item_question_fragment_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("The tag for layout_mba_nsefc_item_question_fragment is invalid. Received: ");
                stringBuilder.append(obj);
                throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
            case 9:
                if ("layout/layout_nsefc_item_no_dray_fragment_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("The tag for layout_nsefc_item_no_dray_fragment is invalid. Received: ");
                stringBuilder.append(obj);
                throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
            case 10:
                if ("layout/layout_nsefc_item_question_fragment_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("The tag for layout_nsefc_item_question_fragment is invalid. Received: ");
                stringBuilder.append(obj);
                throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
            case 11:
                if ("layout/layout_write_view_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("The tag for layout_write_view is invalid. Received: ");
                stringBuilder.append(obj);
                throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
            case 12:
                if ("layout/nsefc_analysis_layout_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("The tag for nsefc_analysis_layout is invalid. Received: ");
                stringBuilder.append(obj);
                throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
            case 13:
                if ("layout/nsefc_inspiration_layout_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("The tag for nsefc_inspiration_layout is invalid. Received: ");
                stringBuilder.append(obj);
                throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
            case 14:
                if ("layout/nsefc_inspiration_tab_view_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("The tag for nsefc_inspiration_tab_view is invalid. Received: ");
                stringBuilder.append(obj);
                throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
            case 15:
                if ("layout/nsefc_layout_choice_eti_heading_view_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("The tag for nsefc_layout_choice_eti_heading_view is invalid. Received: ");
                stringBuilder.append(obj);
                throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
            case 16:
                if ("layout/nsefc_layout_drag_bottom_view_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("The tag for nsefc_layout_drag_bottom_view is invalid. Received: ");
                stringBuilder.append(obj);
                throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
            case 17:
                if ("layout/nsefc_layout_drag_context_image_text_view_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("The tag for nsefc_layout_drag_context_image_text_view is invalid. Received: ");
                stringBuilder.append(obj);
                throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
            case 18:
                if ("layout/nsefc_layout_eti_item_question_fragment_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("The tag for nsefc_layout_eti_item_question_fragment is invalid. Received: ");
                stringBuilder.append(obj);
                throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
            case 19:
                if ("layout/nsefc_layout_image_text_no_scroll_view_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("The tag for nsefc_layout_image_text_no_scroll_view is invalid. Received: ");
                stringBuilder.append(obj);
                throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
            case 20:
                if ("layout/nsefc_layout_image_text_view_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("The tag for nsefc_layout_image_text_view is invalid. Received: ");
                stringBuilder.append(obj);
                throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
            case 21:
                if ("layout/nsefc_layout_no_drag_view_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("The tag for nsefc_layout_no_drag_view is invalid. Received: ");
                stringBuilder.append(obj);
                throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
            case 22:
                if ("layout/nsefc_layout_step_quesion_view_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("The tag for nsefc_layout_step_quesion_view is invalid. Received: ");
                stringBuilder.append(obj);
                throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
            case 23:
                if ("layout/nsefc_mba_tab_layout_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("The tag for nsefc_mba_tab_layout is invalid. Received: ");
                stringBuilder.append(obj);
                throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
            case 24:
                if ("layout/nsefc_no_dray_tab_layout_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("The tag for nsefc_no_dray_tab_layout is invalid. Received: ");
                stringBuilder.append(obj);
                throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
            case 25:
                if ("layout/nsefc_no_dray_tabs_layout_layout_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("The tag for nsefc_no_dray_tabs_layout_layout is invalid. Received: ");
                stringBuilder.append(obj);
                throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
            case 26:
                if ("layout/nsefc_step_tab_layout_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("The tag for nsefc_step_tab_layout is invalid. Received: ");
                stringBuilder.append(obj);
                throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
            case 27:
                if ("layout/nsefc_step_tabs_layout_layout_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("The tag for nsefc_step_tabs_layout_layout is invalid. Received: ");
                stringBuilder.append(obj);
                throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
            case 28:
                if ("layout/nsefc_tab_layout_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("The tag for nsefc_tab_layout is invalid. Received: ");
                stringBuilder.append(obj);
                throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
            case 29:
                if ("layout/question_blank_write_edit_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("The tag for question_blank_write_edit is invalid. Received: ");
                stringBuilder.append(obj);
                throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
            case 30:
                if ("layout/question_classify_text_options_item_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                if ("layout-port/question_classify_text_options_item_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                if ("layout-land/question_classify_text_options_item_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("The tag for question_classify_text_options_item is invalid. Received: ");
                stringBuilder.append(obj);
                throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
            case 31:
                if ("layout/question_find_word_input_item_view_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("The tag for question_find_word_input_item_view is invalid. Received: ");
                stringBuilder.append(obj);
                throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
            case 32:
                if ("layout/question_item_blank_no_stem_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("The tag for question_item_blank_no_stem is invalid. Received: ");
                stringBuilder.append(obj);
                throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
            case 33:
                if ("layout/question_layout_blank_complete_view_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("The tag for question_layout_blank_complete_view is invalid. Received: ");
                stringBuilder.append(obj);
                throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
            case 34:
                if ("layout/question_layout_blank_item_view_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                if ("layout-port/question_layout_blank_item_view_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                if ("layout-land/question_layout_blank_item_view_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("The tag for question_layout_blank_item_view is invalid. Received: ");
                stringBuilder.append(obj);
                throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
            case 35:
                if ("layout/question_layout_blank_no_stem_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("The tag for question_layout_blank_no_stem is invalid. Received: ");
                stringBuilder.append(obj);
                throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
            case 36:
                if ("layout-land/question_layout_blank_root_view_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                if ("layout-port/question_layout_blank_root_view_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                if ("layout/question_layout_blank_root_view_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("The tag for question_layout_blank_root_view is invalid. Received: ");
                stringBuilder.append(obj);
                throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
            case 37:
                if ("layout-port/question_layout_blank_view_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                if ("layout/question_layout_blank_view_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                if ("layout-land/question_layout_blank_view_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("The tag for question_layout_blank_view is invalid. Received: ");
                stringBuilder.append(obj);
                throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
            case 38:
                if ("layout-port/question_layout_blank_write_root_view_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("The tag for question_layout_blank_write_root_view is invalid. Received: ");
                stringBuilder.append(obj);
                throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
            case 39:
                if ("layout-port/question_layout_blank_write_simple_view_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("The tag for question_layout_blank_write_simple_view is invalid. Received: ");
                stringBuilder.append(obj);
                throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
            case 40:
                if ("layout/question_layout_choice_analysis_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("The tag for question_layout_choice_analysis is invalid. Received: ");
                stringBuilder.append(obj);
                throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
            case 41:
                if ("layout/question_layout_choice_analysis_old_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("The tag for question_layout_choice_analysis_old is invalid. Received: ");
                stringBuilder.append(obj);
                throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
            case 42:
                if ("layout/question_layout_choice_blank_line_view_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("The tag for question_layout_choice_blank_line_view is invalid. Received: ");
                stringBuilder.append(obj);
                throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
            case 43:
                if ("layout-land/question_layout_choice_img_item_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                if ("layout/question_layout_choice_img_item_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                if ("layout-port/question_layout_choice_img_item_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("The tag for question_layout_choice_img_item is invalid. Received: ");
                stringBuilder.append(obj);
                throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
            case 44:
                if ("layout/question_layout_choice_img_item_3_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("The tag for question_layout_choice_img_item_3 is invalid. Received: ");
                stringBuilder.append(obj);
                throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
            case 45:
                if ("layout/question_layout_choice_img_item_4_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("The tag for question_layout_choice_img_item_4 is invalid. Received: ");
                stringBuilder.append(obj);
                throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
            case 46:
                if ("layout-land/question_layout_choice_item_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                if ("layout/question_layout_choice_item_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                if ("layout-port/question_layout_choice_item_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("The tag for question_layout_choice_item is invalid. Received: ");
                stringBuilder.append(obj);
                throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
            case 47:
                if ("layout-port/question_layout_choice_sequence_view_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                if ("layout-land/question_layout_choice_sequence_view_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                if ("layout/question_layout_choice_sequence_view_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("The tag for question_layout_choice_sequence_view is invalid. Received: ");
                stringBuilder.append(obj);
                throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
            case 48:
                if ("layout-port/question_layout_choice_view_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                if ("layout/question_layout_choice_view_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                if ("layout-land/question_layout_choice_view_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("The tag for question_layout_choice_view is invalid. Received: ");
                stringBuilder.append(obj);
                throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
            case 49:
                if ("layout-port/question_layout_class_write_view_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                if ("layout/question_layout_class_write_view_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                if ("layout-land/question_layout_class_write_view_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("The tag for question_layout_class_write_view is invalid. Received: ");
                stringBuilder.append(obj);
                throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
            case 50:
                if ("layout/question_layout_correct_blank_view_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("The tag for question_layout_correct_blank_view is invalid. Received: ");
                stringBuilder.append(obj);
                throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
            default:
                return null;
        }
    }

    private final ViewDataBinding internalGetViewDataBinding1(DataBindingComponent dataBindingComponent, View view, int i, Object obj) {
        StringBuilder stringBuilder;
        switch (i) {
            case 51:
                if ("layout/question_layout_error_correction_view_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("The tag for question_layout_error_correction_view is invalid. Received: ");
                stringBuilder.append(obj);
                throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
            case 52:
                if ("layout/question_layout_item_score_check_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("The tag for question_layout_item_score_check is invalid. Received: ");
                stringBuilder.append(obj);
                throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
            case 53:
                if ("layout-land/question_layout_judge_view_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                if ("layout/question_layout_judge_view_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                if ("layout-port/question_layout_judge_view_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("The tag for question_layout_judge_view is invalid. Received: ");
                stringBuilder.append(obj);
                throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
            case 54:
                if ("layout-land/question_layout_line_view_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                if ("layout/question_layout_line_view_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                if ("layout-port/question_layout_line_view_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("The tag for question_layout_line_view is invalid. Received: ");
                stringBuilder.append(obj);
                throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
            case 55:
                if ("layout-port/question_layout_line_view_item_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                if ("layout-land/question_layout_line_view_item_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                if ("layout/question_layout_line_view_item_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("The tag for question_layout_line_view_item is invalid. Received: ");
                stringBuilder.append(obj);
                throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
            case 56:
                if ("layout/question_layout_mba_choice_analysis_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("The tag for question_layout_mba_choice_analysis is invalid. Received: ");
                stringBuilder.append(obj);
                throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
            case 57:
                if ("layout/question_layout_mba_choice_view_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("The tag for question_layout_mba_choice_view is invalid. Received: ");
                stringBuilder.append(obj);
                throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
            case 58:
                if ("layout/question_layout_mba_entoch_analysis_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("The tag for question_layout_mba_entoch_analysis is invalid. Received: ");
                stringBuilder.append(obj);
                throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
            case 59:
                if ("layout/question_layout_mba_entoch_selfrating_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("The tag for question_layout_mba_entoch_selfrating is invalid. Received: ");
                stringBuilder.append(obj);
                throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
            case 60:
                if ("layout/question_layout_mba_entoch_view_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("The tag for question_layout_mba_entoch_view is invalid. Received: ");
                stringBuilder.append(obj);
                throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
            case 61:
                if ("layout/question_layout_mba_score_gear_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("The tag for question_layout_mba_score_gear is invalid. Received: ");
                stringBuilder.append(obj);
                throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
            case 62:
                if ("layout/question_layout_mba_score_score_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("The tag for question_layout_mba_score_score is invalid. Received: ");
                stringBuilder.append(obj);
                throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
            case 63:
                if ("layout-land/question_layout_roleplay_view_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                if ("layout/question_layout_roleplay_view_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                if ("layout-port/question_layout_roleplay_view_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("The tag for question_layout_roleplay_view is invalid. Received: ");
                stringBuilder.append(obj);
                throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
            case 64:
                if ("layout-land/question_layout_voice_view_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                if ("layout/question_layout_voice_view_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                if ("layout-port/question_layout_voice_view_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("The tag for question_layout_voice_view is invalid. Received: ");
                stringBuilder.append(obj);
                throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
            case 65:
                if ("layout/question_layout_writing_fragment_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("The tag for question_layout_writing_fragment is invalid. Received: ");
                stringBuilder.append(obj);
                throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
            case 66:
                if ("layout/question_layout_writing_view_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("The tag for question_layout_writing_view is invalid. Received: ");
                stringBuilder.append(obj);
                throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
            case 67:
                if ("layout/question_mba_widget_analysis_box_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("The tag for question_mba_widget_analysis_box is invalid. Received: ");
                stringBuilder.append(obj);
                throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
            case 68:
                if ("layout/question_mba_widget_directions_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("The tag for question_mba_widget_directions is invalid. Received: ");
                stringBuilder.append(obj);
                throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
            case 69:
                if ("layout/question_order_element_answer_item_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("The tag for question_order_element_answer_item is invalid. Received: ");
                stringBuilder.append(obj);
                throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
            case 70:
                if ("layout/question_order_element_options_item_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("The tag for question_order_element_options_item is invalid. Received: ");
                stringBuilder.append(obj);
                throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
            case 71:
                if ("layout/question_organic_view_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("The tag for question_organic_view is invalid. Received: ");
                stringBuilder.append(obj);
                throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
            case 72:
                if ("layout/question_select_word_item_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("The tag for question_select_word_item is invalid. Received: ");
                stringBuilder.append(obj);
                throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
            case 73:
                if ("layout/question_select_word_item_2_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("The tag for question_select_word_item_2 is invalid. Received: ");
                stringBuilder.append(obj);
                throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
            case 74:
                if ("layout/question_select_word_item_3_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("The tag for question_select_word_item_3 is invalid. Received: ");
                stringBuilder.append(obj);
                throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
            case 75:
                if ("layout/question_select_word_top_item_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("The tag for question_select_word_top_item is invalid. Received: ");
                stringBuilder.append(obj);
                throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
            case 76:
                if ("layout/question_select_word_top_item_2_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("The tag for question_select_word_top_item_2 is invalid. Received: ");
                stringBuilder.append(obj);
                throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
            case 77:
                if ("layout-port/question_sort_answer_item_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                if ("layout-land/question_sort_answer_item_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                if ("layout/question_sort_answer_item_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("The tag for question_sort_answer_item is invalid. Received: ");
                stringBuilder.append(obj);
                throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
            case 78:
                if ("layout-land/question_sort_options_item_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                if ("layout/question_sort_options_item_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                if ("layout-port/question_sort_options_item_0".equals(obj)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("The tag for question_sort_options_item is invalid. Received: ");
                stringBuilder.append(obj);
                throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
            default:
                return null;
        }
    }

    static {
        SparseIntArray slideDistanceProvider = new SlideDistanceProvider(78);
        INTERNAL_LAYOUT_ID_LOOKUP = slideDistanceProvider;
        slideDistanceProvider.put(R.layout.dialog_error_correction, 1);
        slideDistanceProvider.put(R.layout.dialog_quesstion_picture_zoom, 2);
        slideDistanceProvider.put(R.layout.dialog_question_input, 3);
        slideDistanceProvider.put(R.layout.layout_choice_with_heading_view, 4);
        slideDistanceProvider.put(R.layout.layout_drag_question_view, 5);
        slideDistanceProvider.put(R.layout.layout_mba_choice_with_heading_view, 6);
        slideDistanceProvider.put(R.layout.layout_mba_entoch_view, 7);
        slideDistanceProvider.put(R.layout.layout_mba_nsefc_item_question_fragment, 8);
        slideDistanceProvider.put(R.layout.layout_nsefc_item_no_dray_fragment, 9);
        slideDistanceProvider.put(R.layout.layout_nsefc_item_question_fragment, 10);
        slideDistanceProvider.put(R.layout.layout_write_view, 11);
        slideDistanceProvider.put(R.layout.nsefc_analysis_layout, 12);
        slideDistanceProvider.put(R.layout.nsefc_inspiration_layout, 13);
        slideDistanceProvider.put(R.layout.nsefc_inspiration_tab_view, 14);
        slideDistanceProvider.put(R.layout.nsefc_layout_choice_eti_heading_view, 15);
        slideDistanceProvider.put(R.layout.nsefc_layout_drag_bottom_view, 16);
        slideDistanceProvider.put(R.layout.nsefc_layout_drag_context_image_text_view, 17);
        slideDistanceProvider.put(R.layout.nsefc_layout_eti_item_question_fragment, 18);
        slideDistanceProvider.put(R.layout.nsefc_layout_image_text_no_scroll_view, 19);
        slideDistanceProvider.put(R.layout.nsefc_layout_image_text_view, 20);
        slideDistanceProvider.put(R.layout.nsefc_layout_no_drag_view, 21);
        slideDistanceProvider.put(R.layout.nsefc_layout_step_quesion_view, 22);
        slideDistanceProvider.put(R.layout.nsefc_mba_tab_layout, 23);
        slideDistanceProvider.put(R.layout.nsefc_no_dray_tab_layout, 24);
        slideDistanceProvider.put(R.layout.nsefc_no_dray_tabs_layout_layout, 25);
        slideDistanceProvider.put(R.layout.nsefc_step_tab_layout, 26);
        slideDistanceProvider.put(R.layout.nsefc_step_tabs_layout_layout, 27);
        slideDistanceProvider.put(R.layout.nsefc_tab_layout, 28);
        slideDistanceProvider.put(R.layout.question_blank_write_edit, 29);
        slideDistanceProvider.put(R.layout.question_classify_text_options_item, 30);
        slideDistanceProvider.put(R.layout.question_find_word_input_item_view, 31);
        slideDistanceProvider.put(R.layout.question_item_blank_no_stem, 32);
        slideDistanceProvider.put(R.layout.question_layout_blank_complete_view, 33);
        slideDistanceProvider.put(R.layout.question_layout_blank_item_view, 34);
        slideDistanceProvider.put(R.layout.question_layout_blank_no_stem, 35);
        slideDistanceProvider.put(R.layout.question_layout_blank_root_view, 36);
        slideDistanceProvider.put(R.layout.question_layout_blank_view, 37);
        slideDistanceProvider.put(R.layout.question_layout_blank_write_root_view, 38);
        slideDistanceProvider.put(R.layout.question_layout_blank_write_simple_view, 39);
        slideDistanceProvider.put(R.layout.question_layout_choice_analysis, 40);
        slideDistanceProvider.put(R.layout.question_layout_choice_analysis_old, 41);
        slideDistanceProvider.put(R.layout.question_layout_choice_blank_line_view, 42);
        slideDistanceProvider.put(R.layout.question_layout_choice_img_item, 43);
        slideDistanceProvider.put(R.layout.question_layout_choice_img_item_3, 44);
        slideDistanceProvider.put(R.layout.question_layout_choice_img_item_4, 45);
        slideDistanceProvider.put(R.layout.question_layout_choice_item, 46);
        slideDistanceProvider.put(R.layout.question_layout_choice_sequence_view, 47);
        slideDistanceProvider.put(R.layout.question_layout_choice_view, 48);
        slideDistanceProvider.put(R.layout.question_layout_class_write_view, 49);
        slideDistanceProvider.put(R.layout.question_layout_correct_blank_view, 50);
        slideDistanceProvider = INTERNAL_LAYOUT_ID_LOOKUP;
        slideDistanceProvider.put(R.layout.question_layout_error_correction_view, 51);
        slideDistanceProvider.put(R.layout.question_layout_item_score_check, 52);
        slideDistanceProvider.put(R.layout.question_layout_judge_view, 53);
        slideDistanceProvider.put(R.layout.question_layout_line_view, 54);
        slideDistanceProvider.put(R.layout.question_layout_line_view_item, 55);
        slideDistanceProvider.put(R.layout.question_layout_mba_choice_analysis, 56);
        slideDistanceProvider.put(R.layout.question_layout_mba_choice_view, 57);
        slideDistanceProvider.put(R.layout.question_layout_mba_entoch_analysis, 58);
        slideDistanceProvider.put(R.layout.question_layout_mba_entoch_selfrating, 59);
        slideDistanceProvider.put(R.layout.question_layout_mba_entoch_view, 60);
        slideDistanceProvider.put(R.layout.question_layout_mba_score_gear, 61);
        slideDistanceProvider.put(R.layout.question_layout_mba_score_score, 62);
        slideDistanceProvider.put(R.layout.question_layout_roleplay_view, 63);
        slideDistanceProvider.put(R.layout.question_layout_voice_view, 64);
        slideDistanceProvider.put(R.layout.question_layout_writing_fragment, 65);
        slideDistanceProvider.put(R.layout.question_layout_writing_view, 66);
        slideDistanceProvider.put(R.layout.question_mba_widget_analysis_box, 67);
        slideDistanceProvider.put(R.layout.question_mba_widget_directions, 68);
        slideDistanceProvider.put(R.layout.question_order_element_answer_item, 69);
        slideDistanceProvider.put(R.layout.question_order_element_options_item, 70);
        slideDistanceProvider.put(R.layout.question_organic_view, 71);
        slideDistanceProvider.put(R.layout.question_select_word_item, 72);
        slideDistanceProvider.put(R.layout.question_select_word_item_2, 73);
        slideDistanceProvider.put(R.layout.question_select_word_item_3, 74);
        slideDistanceProvider.put(R.layout.question_select_word_top_item, 75);
        slideDistanceProvider.put(R.layout.question_select_word_top_item_2, 76);
        slideDistanceProvider.put(R.layout.question_sort_answer_item, 77);
        slideDistanceProvider.put(R.layout.question_sort_options_item, 78);
    }

    public List<DataBinderMapper> collectDependencies() {
        ArrayList slideDistanceProvider = new SlideDistanceProvider(5);
        slideDistanceProvider.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        slideDistanceProvider.add(new com.tpln.bookassist.DataBinderMapperImpl());
        slideDistanceProvider.add(new com.tpln.core.DataBinderMapperImpl());
        slideDistanceProvider.add(new com.tpln.mvvm.DataBinderMapperImpl());
        slideDistanceProvider.add(new com.tpln.view.DataBinderMapperImpl());
        return slideDistanceProvider;
    }

    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i) {
        Object obj = INTERNAL_LAYOUT_ID_LOOKUP.get(i);
        if (obj > null) {
            String tag = view.getTag();
            if (tag != null) {
                int i2 = (obj - 1) / 50;
                if (i2 == 0) {
                    return internalGetViewDataBinding0(dataBindingComponent, view, obj, tag);
                }
                if (i2 == 1) {
                    return internalGetViewDataBinding1(dataBindingComponent, view, obj, tag);
                }
            } else {
                throw new EnBookFileUtilsKt$downloadNextBook$1("view must have a tag");
            }
        }
        return null;
    }

    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        if (viewArr != null) {
            if (viewArr.length != 0) {
                if (INTERNAL_LAYOUT_ID_LOOKUP.get(i) > null) {
                    if (viewArr[0].getTag() == null) {
                        throw new EnBookFileUtilsKt$downloadNextBook$1("view must have a tag");
                    }
                }
            }
        }
        return null;
    }

    public int getLayoutId(String str) {
        int i = 0;
        if (str == null) {
            return 0;
        }
        Integer num = (Integer) InnerLayoutIdLookup.sKeys.get(str);
        if (num != null) {
            i = num.intValue();
        }
        return i;
    }

    public String convertBrIdToString(int i) {
        return (String) InnerBrLookup.sKeys.get(i);
    }
}