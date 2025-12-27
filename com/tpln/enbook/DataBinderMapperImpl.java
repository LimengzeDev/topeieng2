package com.tpln.enbook;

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
    private static final int LAYOUT_BOOKSTUBBOOKERR = 1;
    private static final int LAYOUT_BOOKSTUBCHINESE2ENGLISHGAME = 2;
    private static final int LAYOUT_BOOKSTUBCOURSE = 3;
    private static final int LAYOUT_BOOKSTUBDEEPREAD = 4;
    private static final int LAYOUT_BOOKSTUBFLASHCARD = 5;
    private static final int LAYOUT_BOOKSTUBMD = 6;
    private static final int LAYOUT_BOOKSTUBNETERR = 7;
    private static final int LAYOUT_BOOKSTUBPICGAME = 8;
    private static final int LAYOUT_BOOKSTUBREADBOOKGAME = 9;
    private static final int LAYOUT_BOOKSTUBWRITEGAME = 10;
    private static final int LAYOUT_ENBOOKACTIVITYCHINESETOENGLISH = 12;
    private static final int LAYOUT_ENBOOKACTIVITYEXAMTEST = 13;
    private static final int LAYOUT_ENBOOKACTIVITYPAIREDREADING = 14;
    private static final int LAYOUT_ENBOOKACTIVITYPICGAME = 15;
    private static final int LAYOUT_ENBOOKACTIVITYPICGAMEPREVIEW = 16;
    private static final int LAYOUT_ENBOOKCHINESE2ENGACTIVITYLAYOUT = 17;
    private static final int LAYOUT_ENBOOKCHINESETOENGLISHDIALOGEYECOLLECTJUMP = 18;
    private static final int LAYOUT_ENBOOKCHINESETOENGLISHDIALOGHINT = 19;
    private static final int LAYOUT_ENBOOKCHINESETOENGLISHDIALOGRESULTPASS = 20;
    private static final int LAYOUT_ENBOOKCHINESETOENGLISHDIALOGRESULTUNPASS = 21;
    private static final int LAYOUT_ENBOOKCHINESETOENGLISHDIALOGRULE = 22;
    private static final int LAYOUT_ENBOOKCHINESETOENGLISHFRAGMENTINDEX = 11;
    private static final int LAYOUT_ENBOOKCHINESETOENGLISHHEADLAYOUT = 23;
    private static final int LAYOUT_ENBOOKDIALOGBOOKGAMERULE = 24;
    private static final int LAYOUT_ENBOOKDIALOGBOOKLISTENREADRESULTSUCCESS = 25;
    private static final int LAYOUT_ENBOOKDIALOGBOOKRESULTFAILURE = 26;
    private static final int LAYOUT_ENBOOKDIALOGBOOKRESULTFAILUREV2 = 27;
    private static final int LAYOUT_ENBOOKDIALOGBOOKRESULTSUCCESS = 28;
    private static final int LAYOUT_ENBOOKDIALOGBOOKRESULTSUCCESSV2 = 29;
    private static final int LAYOUT_ENBOOKDIALOGCRASHCOURSERULE = 30;
    private static final int LAYOUT_ENBOOKDIALOGDIFFICULTYUP = 31;
    private static final int LAYOUT_ENBOOKDIALOGENBOOKREADMORE = 32;
    private static final int LAYOUT_ENBOOKDIALOGLISTENBOOK = 33;
    private static final int LAYOUT_ENBOOKDIALOGPASS = 34;
    private static final int LAYOUT_ENBOOKDIALOGQUICKESTSYNCHRONOUS = 35;
    private static final int LAYOUT_ENBOOKDIALOGREADOVERMUCH = 36;
    private static final int LAYOUT_ENBOOKFRAGMENTEXAMTESTTAB = 37;
    private static final int LAYOUT_ENBOOKFRAGMENTGUIDEVIDEO = 38;
    private static final int LAYOUT_ENBOOKFRAGMENTJINBIGET = 39;
    private static final int LAYOUT_ENBOOKFRAGMENTONLYLISTENBOOK = 40;
    private static final int LAYOUT_ENBOOKFRAGMENTPICGAME = 41;
    private static final int LAYOUT_ENBOOKFRAGMENTPICGAMEOVER = 42;
    private static final int LAYOUT_ENBOOKFRAGMENTPICGAMEPREVIEW = 43;
    private static final int LAYOUT_ENBOOKFRAGMENTPICTUREGAMEFRAGMENT = 44;
    private static final int LAYOUT_ENBOOKFRAGMENTREADBOOK = 45;
    private static final int LAYOUT_ENBOOKITEMTITLE = 46;
    private static final int LAYOUT_ENBOOKLISTACTIVITYLAYOUT = 47;

    private static class InnerBrLookup {
        static final SparseArray<String> sKeys;

        static {
            SparseArray slideDistanceProvider = new SlideDistanceProvider(16);
            sKeys = slideDistanceProvider;
            slideDistanceProvider.put(1, "UsPowerReadListBean");
            slideDistanceProvider.put(0, "_all");
            slideDistanceProvider.put(2, "answerSheetBean");
            slideDistanceProvider.put(3, "confirmPaperBean");
            slideDistanceProvider.put(4, "evaluationOutput");
            slideDistanceProvider.put(5, "eventLevel");
            slideDistanceProvider.put(6, "history");
            slideDistanceProvider.put(7, "history_main");
            slideDistanceProvider.put(8, "itemDoubleScrollListLeft");
            slideDistanceProvider.put(9, "listener");
            slideDistanceProvider.put(10, "mAgeMode");
            slideDistanceProvider.put(11, "manager");
            slideDistanceProvider.put(12, "paperBean");
            slideDistanceProvider.put(13, "readData");
            slideDistanceProvider.put(14, "stageLevel");
            slideDistanceProvider.put(15, "vm");
        }

        private InnerBrLookup() {
        }
    }

    private static class InnerLayoutIdLookup {
        static final HashMap<String, Integer> sKeys;

        static {
            HashMap slideDistanceProvider = new SlideDistanceProvider(47);
            sKeys = slideDistanceProvider;
            slideDistanceProvider.put("layout/book_stub_bookerr_0", Integer.valueOf(R.layout.book_stub_bookerr));
            slideDistanceProvider.put("layout/book_stub_chinese2englishgame_0", Integer.valueOf(R.layout.book_stub_chinese2englishgame));
            slideDistanceProvider.put("layout/book_stub_course_0", Integer.valueOf(R.layout.book_stub_course));
            slideDistanceProvider.put("layout/book_stub_deepread_0", Integer.valueOf(R.layout.book_stub_deepread));
            slideDistanceProvider.put("layout/book_stub_flashcard_0", Integer.valueOf(R.layout.book_stub_flashcard));
            slideDistanceProvider.put("layout/book_stub_md_0", Integer.valueOf(R.layout.book_stub_md));
            slideDistanceProvider.put("layout/book_stub_neterr_0", Integer.valueOf(R.layout.book_stub_neterr));
            slideDistanceProvider.put("layout/book_stub_picgame_0", Integer.valueOf(R.layout.book_stub_picgame));
            slideDistanceProvider.put("layout/book_stub_readbookgame_0", Integer.valueOf(R.layout.book_stub_readbookgame));
            slideDistanceProvider.put("layout/book_stub_writegame_0", Integer.valueOf(R.layout.book_stub_writegame));
            slideDistanceProvider.put("layout/enbook__chinese_to_english_fragment_index_0", Integer.valueOf(R.layout.enbook__chinese_to_english_fragment_index));
            slideDistanceProvider.put("layout/enbook_activity_chinese_to_english_0", Integer.valueOf(R.layout.enbook_activity_chinese_to_english));
            slideDistanceProvider.put("layout/enbook_activity_exam_test_0", Integer.valueOf(R.layout.enbook_activity_exam_test));
            slideDistanceProvider.put("layout/enbook_activity_paired_reading_0", Integer.valueOf(R.layout.enbook_activity_paired_reading));
            slideDistanceProvider.put("layout/enbook_activity_pic_game_0", Integer.valueOf(R.layout.enbook_activity_pic_game));
            slideDistanceProvider.put("layout/enbook_activity_picgame_preview_0", Integer.valueOf(R.layout.enbook_activity_picgame_preview));
            slideDistanceProvider.put("layout/enbook_chinese2eng_activity_layout_0", Integer.valueOf(R.layout.enbook_chinese2eng_activity_layout));
            slideDistanceProvider.put("layout/enbook_chinese_to_english_dialog_eye_collect_jump_0", Integer.valueOf(R.layout.enbook_chinese_to_english_dialog_eye_collect_jump));
            slideDistanceProvider.put("layout/enbook_chinese_to_english_dialog_hint_0", Integer.valueOf(R.layout.enbook_chinese_to_english_dialog_hint));
            slideDistanceProvider.put("layout/enbook_chinese_to_english_dialog_result_pass_0", Integer.valueOf(R.layout.enbook_chinese_to_english_dialog_result_pass));
            slideDistanceProvider.put("layout/enbook_chinese_to_english_dialog_result_unpass_0", Integer.valueOf(R.layout.enbook_chinese_to_english_dialog_result_unpass));
            slideDistanceProvider.put("layout/enbook_chinese_to_english_dialog_rule_0", Integer.valueOf(R.layout.enbook_chinese_to_english_dialog_rule));
            slideDistanceProvider.put("layout/enbook_chinese_to_english_head_layout_0", Integer.valueOf(R.layout.enbook_chinese_to_english_head_layout));
            slideDistanceProvider.put("layout/enbook_dialog_book_game_rule_0", Integer.valueOf(R.layout.enbook_dialog_book_game_rule));
            slideDistanceProvider.put("layout/enbook_dialog_book_listen_read_result_success_0", Integer.valueOf(R.layout.enbook_dialog_book_listen_read_result_success));
            slideDistanceProvider.put("layout/enbook_dialog_book_result_failure_0", Integer.valueOf(R.layout.enbook_dialog_book_result_failure));
            slideDistanceProvider.put("layout/enbook_dialog_book_result_failure_v2_0", Integer.valueOf(R.layout.enbook_dialog_book_result_failure_v2));
            slideDistanceProvider.put("layout/enbook_dialog_book_result_success_0", Integer.valueOf(R.layout.enbook_dialog_book_result_success));
            slideDistanceProvider.put("layout/enbook_dialog_book_result_success_v2_0", Integer.valueOf(R.layout.enbook_dialog_book_result_success_v2));
            slideDistanceProvider.put("layout/enbook_dialog_crash_course_rule_0", Integer.valueOf(R.layout.enbook_dialog_crash_course_rule));
            slideDistanceProvider.put("layout/enbook_dialog_difficulty_up_0", Integer.valueOf(R.layout.enbook_dialog_difficulty_up));
            slideDistanceProvider.put("layout/enbook_dialog_enbook_read_more_0", Integer.valueOf(R.layout.enbook_dialog_enbook_read_more));
            slideDistanceProvider.put("layout/enbook_dialog_listen_book_0", Integer.valueOf(R.layout.enbook_dialog_listen_book));
            slideDistanceProvider.put("layout/enbook_dialog_pass_0", Integer.valueOf(R.layout.enbook_dialog_pass));
            slideDistanceProvider.put("layout/enbook_dialog_quickest_synchronous_0", Integer.valueOf(R.layout.enbook_dialog_quickest_synchronous));
            slideDistanceProvider.put("layout/enbook_dialog_readovermuch_0", Integer.valueOf(R.layout.enbook_dialog_readovermuch));
            slideDistanceProvider.put("layout/enbook_fragment_examtest_tab_0", Integer.valueOf(R.layout.enbook_fragment_examtest_tab));
            slideDistanceProvider.put("layout/enbook_fragment_guide_video_0", Integer.valueOf(R.layout.enbook_fragment_guide_video));
            slideDistanceProvider.put("layout/enbook_fragment_jinbi_get_0", Integer.valueOf(R.layout.enbook_fragment_jinbi_get));
            slideDistanceProvider.put("layout/enbook_fragment_onlylisten_book_0", Integer.valueOf(R.layout.enbook_fragment_onlylisten_book));
            slideDistanceProvider.put("layout/enbook_fragment_pic_game_0", Integer.valueOf(R.layout.enbook_fragment_pic_game));
            slideDistanceProvider.put("layout/enbook_fragment_pic_game_over_0", Integer.valueOf(R.layout.enbook_fragment_pic_game_over));
            slideDistanceProvider.put("layout/enbook_fragment_picgame_preview_0", Integer.valueOf(R.layout.enbook_fragment_picgame_preview));
            slideDistanceProvider.put("layout/enbook_fragment_picture_game_fragment_0", Integer.valueOf(R.layout.enbook_fragment_picture_game_fragment));
            slideDistanceProvider.put("layout/enbook_fragment_read_book_0", Integer.valueOf(R.layout.enbook_fragment_read_book));
            slideDistanceProvider.put("layout/enbook_item_title_0", Integer.valueOf(R.layout.enbook_item_title));
            slideDistanceProvider.put("layout/enbook_list_activity_layout_0", Integer.valueOf(R.layout.enbook_list_activity_layout));
        }

        private InnerLayoutIdLookup() {
        }
    }

    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i) {
        Object obj = INTERNAL_LAYOUT_ID_LOOKUP.get(i);
        if (obj > null) {
            String tag = view.getTag();
            if (tag != null) {
                StringBuilder stringBuilder;
                switch (obj) {
                    case 1:
                        if ("layout/book_stub_bookerr_0".equals(tag)) {
                            return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                        }
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("The tag for book_stub_bookerr is invalid. Received: ");
                        stringBuilder.append(tag);
                        throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
                    case 2:
                        if ("layout/book_stub_chinese2englishgame_0".equals(tag)) {
                            return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                        }
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("The tag for book_stub_chinese2englishgame is invalid. Received: ");
                        stringBuilder.append(tag);
                        throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
                    case 3:
                        if ("layout/book_stub_course_0".equals(tag)) {
                            return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                        }
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("The tag for book_stub_course is invalid. Received: ");
                        stringBuilder.append(tag);
                        throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
                    case 4:
                        if ("layout/book_stub_deepread_0".equals(tag)) {
                            return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                        }
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("The tag for book_stub_deepread is invalid. Received: ");
                        stringBuilder.append(tag);
                        throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
                    case 5:
                        if ("layout/book_stub_flashcard_0".equals(tag)) {
                            return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                        }
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("The tag for book_stub_flashcard is invalid. Received: ");
                        stringBuilder.append(tag);
                        throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
                    case 6:
                        if ("layout/book_stub_md_0".equals(tag)) {
                            return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                        }
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("The tag for book_stub_md is invalid. Received: ");
                        stringBuilder.append(tag);
                        throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
                    case 7:
                        if ("layout/book_stub_neterr_0".equals(tag)) {
                            return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                        }
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("The tag for book_stub_neterr is invalid. Received: ");
                        stringBuilder.append(tag);
                        throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
                    case 8:
                        if ("layout/book_stub_picgame_0".equals(tag)) {
                            return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                        }
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("The tag for book_stub_picgame is invalid. Received: ");
                        stringBuilder.append(tag);
                        throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
                    case 9:
                        if ("layout/book_stub_readbookgame_0".equals(tag)) {
                            return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                        }
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("The tag for book_stub_readbookgame is invalid. Received: ");
                        stringBuilder.append(tag);
                        throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
                    case 10:
                        if ("layout/book_stub_writegame_0".equals(tag)) {
                            return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                        }
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("The tag for book_stub_writegame is invalid. Received: ");
                        stringBuilder.append(tag);
                        throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
                    case 11:
                        if ("layout/enbook__chinese_to_english_fragment_index_0".equals(tag)) {
                            return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                        }
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("The tag for enbook__chinese_to_english_fragment_index is invalid. Received: ");
                        stringBuilder.append(tag);
                        throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
                    case 12:
                        if ("layout/enbook_activity_chinese_to_english_0".equals(tag)) {
                            return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                        }
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("The tag for enbook_activity_chinese_to_english is invalid. Received: ");
                        stringBuilder.append(tag);
                        throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
                    case 13:
                        if ("layout/enbook_activity_exam_test_0".equals(tag)) {
                            return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                        }
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("The tag for enbook_activity_exam_test is invalid. Received: ");
                        stringBuilder.append(tag);
                        throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
                    case 14:
                        if ("layout/enbook_activity_paired_reading_0".equals(tag)) {
                            return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                        }
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("The tag for enbook_activity_paired_reading is invalid. Received: ");
                        stringBuilder.append(tag);
                        throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
                    case 15:
                        if ("layout/enbook_activity_pic_game_0".equals(tag)) {
                            return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                        }
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("The tag for enbook_activity_pic_game is invalid. Received: ");
                        stringBuilder.append(tag);
                        throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
                    case 16:
                        if ("layout/enbook_activity_picgame_preview_0".equals(tag)) {
                            return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                        }
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("The tag for enbook_activity_picgame_preview is invalid. Received: ");
                        stringBuilder.append(tag);
                        throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
                    case 17:
                        if ("layout/enbook_chinese2eng_activity_layout_0".equals(tag)) {
                            return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                        }
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("The tag for enbook_chinese2eng_activity_layout is invalid. Received: ");
                        stringBuilder.append(tag);
                        throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
                    case 18:
                        if ("layout/enbook_chinese_to_english_dialog_eye_collect_jump_0".equals(tag)) {
                            return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                        }
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("The tag for enbook_chinese_to_english_dialog_eye_collect_jump is invalid. Received: ");
                        stringBuilder.append(tag);
                        throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
                    case 19:
                        if ("layout/enbook_chinese_to_english_dialog_hint_0".equals(tag)) {
                            return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                        }
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("The tag for enbook_chinese_to_english_dialog_hint is invalid. Received: ");
                        stringBuilder.append(tag);
                        throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
                    case 20:
                        if ("layout/enbook_chinese_to_english_dialog_result_pass_0".equals(tag)) {
                            return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                        }
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("The tag for enbook_chinese_to_english_dialog_result_pass is invalid. Received: ");
                        stringBuilder.append(tag);
                        throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
                    case 21:
                        if ("layout/enbook_chinese_to_english_dialog_result_unpass_0".equals(tag)) {
                            return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                        }
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("The tag for enbook_chinese_to_english_dialog_result_unpass is invalid. Received: ");
                        stringBuilder.append(tag);
                        throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
                    case 22:
                        if ("layout/enbook_chinese_to_english_dialog_rule_0".equals(tag)) {
                            return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                        }
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("The tag for enbook_chinese_to_english_dialog_rule is invalid. Received: ");
                        stringBuilder.append(tag);
                        throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
                    case 23:
                        if ("layout/enbook_chinese_to_english_head_layout_0".equals(tag)) {
                            return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                        }
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("The tag for enbook_chinese_to_english_head_layout is invalid. Received: ");
                        stringBuilder.append(tag);
                        throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
                    case 24:
                        if ("layout/enbook_dialog_book_game_rule_0".equals(tag)) {
                            return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                        }
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("The tag for enbook_dialog_book_game_rule is invalid. Received: ");
                        stringBuilder.append(tag);
                        throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
                    case 25:
                        if ("layout/enbook_dialog_book_listen_read_result_success_0".equals(tag)) {
                            return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                        }
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("The tag for enbook_dialog_book_listen_read_result_success is invalid. Received: ");
                        stringBuilder.append(tag);
                        throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
                    case 26:
                        if ("layout/enbook_dialog_book_result_failure_0".equals(tag)) {
                            return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                        }
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("The tag for enbook_dialog_book_result_failure is invalid. Received: ");
                        stringBuilder.append(tag);
                        throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
                    case 27:
                        if ("layout/enbook_dialog_book_result_failure_v2_0".equals(tag)) {
                            return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                        }
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("The tag for enbook_dialog_book_result_failure_v2 is invalid. Received: ");
                        stringBuilder.append(tag);
                        throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
                    case 28:
                        if ("layout/enbook_dialog_book_result_success_0".equals(tag)) {
                            return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                        }
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("The tag for enbook_dialog_book_result_success is invalid. Received: ");
                        stringBuilder.append(tag);
                        throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
                    case 29:
                        if ("layout/enbook_dialog_book_result_success_v2_0".equals(tag)) {
                            return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                        }
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("The tag for enbook_dialog_book_result_success_v2 is invalid. Received: ");
                        stringBuilder.append(tag);
                        throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
                    case 30:
                        if ("layout/enbook_dialog_crash_course_rule_0".equals(tag)) {
                            return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                        }
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("The tag for enbook_dialog_crash_course_rule is invalid. Received: ");
                        stringBuilder.append(tag);
                        throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
                    case 31:
                        if ("layout/enbook_dialog_difficulty_up_0".equals(tag)) {
                            return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                        }
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("The tag for enbook_dialog_difficulty_up is invalid. Received: ");
                        stringBuilder.append(tag);
                        throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
                    case 32:
                        if ("layout/enbook_dialog_enbook_read_more_0".equals(tag)) {
                            return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                        }
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("The tag for enbook_dialog_enbook_read_more is invalid. Received: ");
                        stringBuilder.append(tag);
                        throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
                    case 33:
                        if ("layout/enbook_dialog_listen_book_0".equals(tag)) {
                            return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                        }
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("The tag for enbook_dialog_listen_book is invalid. Received: ");
                        stringBuilder.append(tag);
                        throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
                    case 34:
                        if ("layout/enbook_dialog_pass_0".equals(tag)) {
                            return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                        }
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("The tag for enbook_dialog_pass is invalid. Received: ");
                        stringBuilder.append(tag);
                        throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
                    case 35:
                        if ("layout/enbook_dialog_quickest_synchronous_0".equals(tag)) {
                            return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                        }
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("The tag for enbook_dialog_quickest_synchronous is invalid. Received: ");
                        stringBuilder.append(tag);
                        throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
                    case 36:
                        if ("layout/enbook_dialog_readovermuch_0".equals(tag)) {
                            return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                        }
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("The tag for enbook_dialog_readovermuch is invalid. Received: ");
                        stringBuilder.append(tag);
                        throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
                    case 37:
                        if ("layout/enbook_fragment_examtest_tab_0".equals(tag)) {
                            return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                        }
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("The tag for enbook_fragment_examtest_tab is invalid. Received: ");
                        stringBuilder.append(tag);
                        throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
                    case 38:
                        if ("layout/enbook_fragment_guide_video_0".equals(tag)) {
                            return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                        }
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("The tag for enbook_fragment_guide_video is invalid. Received: ");
                        stringBuilder.append(tag);
                        throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
                    case 39:
                        if ("layout/enbook_fragment_jinbi_get_0".equals(tag)) {
                            return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                        }
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("The tag for enbook_fragment_jinbi_get is invalid. Received: ");
                        stringBuilder.append(tag);
                        throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
                    case 40:
                        if ("layout/enbook_fragment_onlylisten_book_0".equals(tag)) {
                            return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                        }
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("The tag for enbook_fragment_onlylisten_book is invalid. Received: ");
                        stringBuilder.append(tag);
                        throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
                    case 41:
                        if ("layout/enbook_fragment_pic_game_0".equals(tag)) {
                            return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                        }
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("The tag for enbook_fragment_pic_game is invalid. Received: ");
                        stringBuilder.append(tag);
                        throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
                    case 42:
                        if ("layout/enbook_fragment_pic_game_over_0".equals(tag)) {
                            return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                        }
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("The tag for enbook_fragment_pic_game_over is invalid. Received: ");
                        stringBuilder.append(tag);
                        throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
                    case 43:
                        if ("layout/enbook_fragment_picgame_preview_0".equals(tag)) {
                            return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                        }
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("The tag for enbook_fragment_picgame_preview is invalid. Received: ");
                        stringBuilder.append(tag);
                        throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
                    case 44:
                        if ("layout/enbook_fragment_picture_game_fragment_0".equals(tag)) {
                            return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                        }
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("The tag for enbook_fragment_picture_game_fragment is invalid. Received: ");
                        stringBuilder.append(tag);
                        throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
                    case 45:
                        if ("layout/enbook_fragment_read_book_0".equals(tag)) {
                            return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                        }
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("The tag for enbook_fragment_read_book is invalid. Received: ");
                        stringBuilder.append(tag);
                        throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
                    case 46:
                        if ("layout/enbook_item_title_0".equals(tag)) {
                            return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                        }
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("The tag for enbook_item_title is invalid. Received: ");
                        stringBuilder.append(tag);
                        throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
                    case 47:
                        if ("layout/enbook_list_activity_layout_0".equals(tag)) {
                            return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                        }
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("The tag for enbook_list_activity_layout is invalid. Received: ");
                        stringBuilder.append(tag);
                        throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
                    default:
                        break;
                }
            }
            throw new EnBookFileUtilsKt$downloadNextBook$1("view must have a tag");
        }
        return null;
    }

    static {
        SparseIntArray slideDistanceProvider = new SlideDistanceProvider(47);
        INTERNAL_LAYOUT_ID_LOOKUP = slideDistanceProvider;
        slideDistanceProvider.put(R.layout.book_stub_bookerr, 1);
        slideDistanceProvider.put(R.layout.book_stub_chinese2englishgame, 2);
        slideDistanceProvider.put(R.layout.book_stub_course, 3);
        slideDistanceProvider.put(R.layout.book_stub_deepread, 4);
        slideDistanceProvider.put(R.layout.book_stub_flashcard, 5);
        slideDistanceProvider.put(R.layout.book_stub_md, 6);
        slideDistanceProvider.put(R.layout.book_stub_neterr, 7);
        slideDistanceProvider.put(R.layout.book_stub_picgame, 8);
        slideDistanceProvider.put(R.layout.book_stub_readbookgame, 9);
        slideDistanceProvider.put(R.layout.book_stub_writegame, 10);
        slideDistanceProvider.put(R.layout.enbook__chinese_to_english_fragment_index, 11);
        slideDistanceProvider.put(R.layout.enbook_activity_chinese_to_english, 12);
        slideDistanceProvider.put(R.layout.enbook_activity_exam_test, 13);
        slideDistanceProvider.put(R.layout.enbook_activity_paired_reading, 14);
        slideDistanceProvider.put(R.layout.enbook_activity_pic_game, 15);
        slideDistanceProvider.put(R.layout.enbook_activity_picgame_preview, 16);
        slideDistanceProvider.put(R.layout.enbook_chinese2eng_activity_layout, 17);
        slideDistanceProvider.put(R.layout.enbook_chinese_to_english_dialog_eye_collect_jump, 18);
        slideDistanceProvider.put(R.layout.enbook_chinese_to_english_dialog_hint, 19);
        slideDistanceProvider.put(R.layout.enbook_chinese_to_english_dialog_result_pass, 20);
        slideDistanceProvider.put(R.layout.enbook_chinese_to_english_dialog_result_unpass, 21);
        slideDistanceProvider.put(R.layout.enbook_chinese_to_english_dialog_rule, 22);
        slideDistanceProvider.put(R.layout.enbook_chinese_to_english_head_layout, 23);
        slideDistanceProvider.put(R.layout.enbook_dialog_book_game_rule, 24);
        slideDistanceProvider.put(R.layout.enbook_dialog_book_listen_read_result_success, 25);
        slideDistanceProvider.put(R.layout.enbook_dialog_book_result_failure, 26);
        slideDistanceProvider.put(R.layout.enbook_dialog_book_result_failure_v2, 27);
        slideDistanceProvider.put(R.layout.enbook_dialog_book_result_success, 28);
        slideDistanceProvider.put(R.layout.enbook_dialog_book_result_success_v2, 29);
        slideDistanceProvider.put(R.layout.enbook_dialog_crash_course_rule, 30);
        slideDistanceProvider.put(R.layout.enbook_dialog_difficulty_up, 31);
        slideDistanceProvider.put(R.layout.enbook_dialog_enbook_read_more, 32);
        slideDistanceProvider.put(R.layout.enbook_dialog_listen_book, 33);
        slideDistanceProvider.put(R.layout.enbook_dialog_pass, 34);
        slideDistanceProvider.put(R.layout.enbook_dialog_quickest_synchronous, 35);
        slideDistanceProvider.put(R.layout.enbook_dialog_readovermuch, 36);
        slideDistanceProvider.put(R.layout.enbook_fragment_examtest_tab, 37);
        slideDistanceProvider.put(R.layout.enbook_fragment_guide_video, 38);
        slideDistanceProvider.put(R.layout.enbook_fragment_jinbi_get, 39);
        slideDistanceProvider.put(R.layout.enbook_fragment_onlylisten_book, 40);
        slideDistanceProvider.put(R.layout.enbook_fragment_pic_game, 41);
        slideDistanceProvider.put(R.layout.enbook_fragment_pic_game_over, 42);
        slideDistanceProvider.put(R.layout.enbook_fragment_picgame_preview, 43);
        slideDistanceProvider.put(R.layout.enbook_fragment_picture_game_fragment, 44);
        slideDistanceProvider.put(R.layout.enbook_fragment_read_book, 45);
        slideDistanceProvider.put(R.layout.enbook_item_title, 46);
        slideDistanceProvider.put(R.layout.enbook_list_activity_layout, 47);
    }

    public List<DataBinderMapper> collectDependencies() {
        ArrayList slideDistanceProvider = new SlideDistanceProvider(12);
        slideDistanceProvider.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        slideDistanceProvider.add(new com.tpln.bookassist.DataBinderMapperImpl());
        slideDistanceProvider.add(new com.tpln.core.DataBinderMapperImpl());
        slideDistanceProvider.add(new com.tpln.evaluation.DataBinderMapperImpl());
        slideDistanceProvider.add(new com.tpln.mvvm.DataBinderMapperImpl());
        slideDistanceProvider.add(new com.tpln.player.DataBinderMapperImpl());
        slideDistanceProvider.add(new com.tpln.question.DataBinderMapperImpl());
        slideDistanceProvider.add(new com.tpln.realexam.DataBinderMapperImpl());
        slideDistanceProvider.add(new com.tpln.usPower.DataBinderMapperImpl());
        slideDistanceProvider.add(new com.tpln.view.DataBinderMapperImpl());
        slideDistanceProvider.add(new com.tpln.webview.DataBinderMapperImpl());
        slideDistanceProvider.add(new com.tpln.xsengine.DataBinderMapperImpl());
        return slideDistanceProvider;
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