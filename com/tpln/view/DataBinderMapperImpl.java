package com.tpln.view;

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
    private static final int LAYOUT_COMMONLOADINGDIALOG = 1;
    private static final int LAYOUT_DIALOGCOMMONTIPSLAYOUT = 2;
    private static final int LAYOUT_DIALOGDOUBLESCROLLLISTROOT = 3;
    private static final int LAYOUT_DIALOGENCOMMONTIPSROOT = 4;
    private static final int LAYOUT_DIALOGLANDSCAPEGAMECHILDONE = 5;
    private static final int LAYOUT_DIALOGLANDSCAPEGAMECHILDTWO = 6;
    private static final int LAYOUT_DIALOGLOADINGLAYOUT = 7;
    private static final int LAYOUT_DIALOGMEDTIPSROOT = 8;
    private static final int LAYOUT_DIALOGMEDWEBGAMEABNORMALEXIT = 9;
    private static final int LAYOUT_DIALOGMEDWEBGAMEDUBABNORMALEXIT = 10;
    private static final int LAYOUT_DIALOGNORMALLAYOUT = 11;
    private static final int LAYOUT_DIALOGTIPSWITHPICTURE = 12;
    private static final int LAYOUT_ITEMDOUBLESCROLLLISTLEFT = 13;
    private static final int LAYOUT_ITEMDOUBLESCROLLLISTRIGHT = 14;
    private static final int LAYOUT_MEDSKIPDIALOG = 15;
    private static final int LAYOUT_MEDSKIPDIALOGLAND = 16;
    private static final int LAYOUT_PERSONALDAYTHINKDETAILITEMDETAILHEADER = 17;
    private static final int LAYOUT_PERSONALLETTERITEMWRITERECORD = 18;
    private static final int LAYOUT_USERLETTERFRAGMENTRECORDING = 19;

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
            HashMap slideDistanceProvider = new SlideDistanceProvider(21);
            sKeys = slideDistanceProvider;
            slideDistanceProvider.put("layout/common_loading_dialog_0", Integer.valueOf(R.layout.common_loading_dialog));
            slideDistanceProvider.put("layout/dialog_common_tips_layout_0", Integer.valueOf(R.layout.dialog_common_tips_layout));
            slideDistanceProvider.put("layout/dialog_double_scroll_list_root_0", Integer.valueOf(R.layout.dialog_double_scroll_list_root));
            slideDistanceProvider.put("layout/dialog_en_common_tips_root_0", Integer.valueOf(R.layout.dialog_en_common_tips_root));
            int i = R.layout.dialog_landscape_game_child_one;
            slideDistanceProvider.put("layout-land/dialog_landscape_game_child_one_0", Integer.valueOf(i));
            slideDistanceProvider.put("layout/dialog_landscape_game_child_one_0", Integer.valueOf(i));
            i = R.layout.dialog_landscape_game_child_two;
            slideDistanceProvider.put("layout-land/dialog_landscape_game_child_two_0", Integer.valueOf(i));
            slideDistanceProvider.put("layout/dialog_landscape_game_child_two_0", Integer.valueOf(i));
            slideDistanceProvider.put("layout/dialog_loading_layout_0", Integer.valueOf(R.layout.dialog_loading_layout));
            slideDistanceProvider.put("layout/dialog_med_tips_root_0", Integer.valueOf(R.layout.dialog_med_tips_root));
            slideDistanceProvider.put("layout/dialog_med_web_game_abnormal_exit_0", Integer.valueOf(R.layout.dialog_med_web_game_abnormal_exit));
            slideDistanceProvider.put("layout/dialog_med_web_game_dub_abnormal_exit_0", Integer.valueOf(R.layout.dialog_med_web_game_dub_abnormal_exit));
            slideDistanceProvider.put("layout/dialog_normal_layout_0", Integer.valueOf(R.layout.dialog_normal_layout));
            slideDistanceProvider.put("layout/dialog_tips_with_picture_0", Integer.valueOf(R.layout.dialog_tips_with_picture));
            slideDistanceProvider.put("layout/item_double_scroll_list_left_0", Integer.valueOf(R.layout.item_double_scroll_list_left));
            slideDistanceProvider.put("layout/item_double_scroll_list_right_0", Integer.valueOf(R.layout.item_double_scroll_list_right));
            slideDistanceProvider.put("layout/med_skip_dialog_0", Integer.valueOf(R.layout.med_skip_dialog));
            slideDistanceProvider.put("layout/med_skip_dialog_land_0", Integer.valueOf(R.layout.med_skip_dialog_land));
            slideDistanceProvider.put("layout/personal_daythink_detail_item_detail_header_0", Integer.valueOf(R.layout.personal_daythink_detail_item_detail_header));
            slideDistanceProvider.put("layout/personal_letter_item_write_record_0", Integer.valueOf(R.layout.personal_letter_item_write_record));
            slideDistanceProvider.put("layout/user_letter_fragment_recording_0", Integer.valueOf(R.layout.user_letter_fragment_recording));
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
                        if ("layout/common_loading_dialog_0".equals(tag)) {
                            return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                        }
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("The tag for common_loading_dialog is invalid. Received: ");
                        stringBuilder.append(tag);
                        throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
                    case 2:
                        if ("layout/dialog_common_tips_layout_0".equals(tag)) {
                            return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                        }
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("The tag for dialog_common_tips_layout is invalid. Received: ");
                        stringBuilder.append(tag);
                        throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
                    case 3:
                        if ("layout/dialog_double_scroll_list_root_0".equals(tag)) {
                            return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                        }
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("The tag for dialog_double_scroll_list_root is invalid. Received: ");
                        stringBuilder.append(tag);
                        throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
                    case 4:
                        if ("layout/dialog_en_common_tips_root_0".equals(tag)) {
                            return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                        }
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("The tag for dialog_en_common_tips_root is invalid. Received: ");
                        stringBuilder.append(tag);
                        throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
                    case 5:
                        if ("layout-land/dialog_landscape_game_child_one_0".equals(tag)) {
                            return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                        }
                        if ("layout/dialog_landscape_game_child_one_0".equals(tag)) {
                            return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                        }
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("The tag for dialog_landscape_game_child_one is invalid. Received: ");
                        stringBuilder.append(tag);
                        throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
                    case 6:
                        if ("layout-land/dialog_landscape_game_child_two_0".equals(tag)) {
                            return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                        }
                        if ("layout/dialog_landscape_game_child_two_0".equals(tag)) {
                            return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                        }
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("The tag for dialog_landscape_game_child_two is invalid. Received: ");
                        stringBuilder.append(tag);
                        throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
                    case 7:
                        if ("layout/dialog_loading_layout_0".equals(tag)) {
                            return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                        }
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("The tag for dialog_loading_layout is invalid. Received: ");
                        stringBuilder.append(tag);
                        throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
                    case 8:
                        if ("layout/dialog_med_tips_root_0".equals(tag)) {
                            return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                        }
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("The tag for dialog_med_tips_root is invalid. Received: ");
                        stringBuilder.append(tag);
                        throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
                    case 9:
                        if ("layout/dialog_med_web_game_abnormal_exit_0".equals(tag)) {
                            return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                        }
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("The tag for dialog_med_web_game_abnormal_exit is invalid. Received: ");
                        stringBuilder.append(tag);
                        throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
                    case 10:
                        if ("layout/dialog_med_web_game_dub_abnormal_exit_0".equals(tag)) {
                            return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                        }
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("The tag for dialog_med_web_game_dub_abnormal_exit is invalid. Received: ");
                        stringBuilder.append(tag);
                        throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
                    case 11:
                        if ("layout/dialog_normal_layout_0".equals(tag)) {
                            return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                        }
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("The tag for dialog_normal_layout is invalid. Received: ");
                        stringBuilder.append(tag);
                        throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
                    case 12:
                        if ("layout/dialog_tips_with_picture_0".equals(tag)) {
                            return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                        }
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("The tag for dialog_tips_with_picture is invalid. Received: ");
                        stringBuilder.append(tag);
                        throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
                    case 13:
                        if ("layout/item_double_scroll_list_left_0".equals(tag)) {
                            return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                        }
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("The tag for item_double_scroll_list_left is invalid. Received: ");
                        stringBuilder.append(tag);
                        throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
                    case 14:
                        if ("layout/item_double_scroll_list_right_0".equals(tag)) {
                            return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                        }
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("The tag for item_double_scroll_list_right is invalid. Received: ");
                        stringBuilder.append(tag);
                        throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
                    case 15:
                        if ("layout/med_skip_dialog_0".equals(tag)) {
                            return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                        }
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("The tag for med_skip_dialog is invalid. Received: ");
                        stringBuilder.append(tag);
                        throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
                    case 16:
                        if ("layout/med_skip_dialog_land_0".equals(tag)) {
                            return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                        }
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("The tag for med_skip_dialog_land is invalid. Received: ");
                        stringBuilder.append(tag);
                        throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
                    case 17:
                        if ("layout/personal_daythink_detail_item_detail_header_0".equals(tag)) {
                            return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                        }
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("The tag for personal_daythink_detail_item_detail_header is invalid. Received: ");
                        stringBuilder.append(tag);
                        throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
                    case 18:
                        if ("layout/personal_letter_item_write_record_0".equals(tag)) {
                            return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                        }
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("The tag for personal_letter_item_write_record is invalid. Received: ");
                        stringBuilder.append(tag);
                        throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
                    case 19:
                        if ("layout/user_letter_fragment_recording_0".equals(tag)) {
                            return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                        }
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("The tag for user_letter_fragment_recording is invalid. Received: ");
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
        SparseIntArray slideDistanceProvider = new SlideDistanceProvider(19);
        INTERNAL_LAYOUT_ID_LOOKUP = slideDistanceProvider;
        slideDistanceProvider.put(R.layout.common_loading_dialog, 1);
        slideDistanceProvider.put(R.layout.dialog_common_tips_layout, 2);
        slideDistanceProvider.put(R.layout.dialog_double_scroll_list_root, 3);
        slideDistanceProvider.put(R.layout.dialog_en_common_tips_root, 4);
        slideDistanceProvider.put(R.layout.dialog_landscape_game_child_one, 5);
        slideDistanceProvider.put(R.layout.dialog_landscape_game_child_two, 6);
        slideDistanceProvider.put(R.layout.dialog_loading_layout, 7);
        slideDistanceProvider.put(R.layout.dialog_med_tips_root, 8);
        slideDistanceProvider.put(R.layout.dialog_med_web_game_abnormal_exit, 9);
        slideDistanceProvider.put(R.layout.dialog_med_web_game_dub_abnormal_exit, 10);
        slideDistanceProvider.put(R.layout.dialog_normal_layout, 11);
        slideDistanceProvider.put(R.layout.dialog_tips_with_picture, 12);
        slideDistanceProvider.put(R.layout.item_double_scroll_list_left, 13);
        slideDistanceProvider.put(R.layout.item_double_scroll_list_right, 14);
        slideDistanceProvider.put(R.layout.med_skip_dialog, 15);
        slideDistanceProvider.put(R.layout.med_skip_dialog_land, 16);
        slideDistanceProvider.put(R.layout.personal_daythink_detail_item_detail_header, 17);
        slideDistanceProvider.put(R.layout.personal_letter_item_write_record, 18);
        slideDistanceProvider.put(R.layout.user_letter_fragment_recording, 19);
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

    public List<DataBinderMapper> collectDependencies() {
        ArrayList slideDistanceProvider = new SlideDistanceProvider(2);
        slideDistanceProvider.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        slideDistanceProvider.add(new com.tpln.core.DataBinderMapperImpl());
        return slideDistanceProvider;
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