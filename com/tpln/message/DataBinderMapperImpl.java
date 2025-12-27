package com.tpln.message;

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
    private static final int LAYOUT_MSGACTIVITYDETAILJINBI = 1;
    private static final int LAYOUT_MSGACTIVITYMESSAGEDETAIL = 2;
    private static final int LAYOUT_MSGFOOTVIEW = 3;
    private static final int LAYOUT_MSGFRAGMENTEMPTY = 4;
    private static final int LAYOUT_MSGFRAGMENTMESSAGE = 5;
    private static final int LAYOUT_MSGFRAGMENTNETERROR = 6;
    private static final int LAYOUT_MSGITEMJINBI = 7;
    private static final int LAYOUT_MSGITEMMAINMESSAGE = 8;
    private static final int LAYOUT_MSGITEMMESSAGELISTDATA = 9;
    private static final int LAYOUT_MSGITEMTIME = 10;
    private static final int LAYOUT_MSGTITLEBAR = 11;

    private static class InnerBrLookup {
        static final SparseArray<String> sKeys;

        static {
            SparseArray slideDistanceProvider = new SlideDistanceProvider(7);
            sKeys = slideDistanceProvider;
            slideDistanceProvider.put(0, "_all");
            slideDistanceProvider.put(1, "itemDoubleScrollListLeft");
            slideDistanceProvider.put(2, "listener");
            slideDistanceProvider.put(3, "message");
            slideDistanceProvider.put(4, "nameValue");
            slideDistanceProvider.put(5, "time");
            slideDistanceProvider.put(6, "vm");
        }

        private InnerBrLookup() {
        }
    }

    private static class InnerLayoutIdLookup {
        static final HashMap<String, Integer> sKeys;

        static {
            HashMap slideDistanceProvider = new SlideDistanceProvider(11);
            sKeys = slideDistanceProvider;
            slideDistanceProvider.put("layout/msg_activity_detail_jinbi_0", Integer.valueOf(R.layout.msg_activity_detail_jinbi));
            slideDistanceProvider.put("layout/msg_activity_message_detail_0", Integer.valueOf(R.layout.msg_activity_message_detail));
            slideDistanceProvider.put("layout/msg_footview_0", Integer.valueOf(R.layout.msg_footview));
            slideDistanceProvider.put("layout/msg_fragment_empty_0", Integer.valueOf(R.layout.msg_fragment_empty));
            slideDistanceProvider.put("layout/msg_fragment_message_0", Integer.valueOf(R.layout.msg_fragment_message));
            slideDistanceProvider.put("layout/msg_fragment_net_error_0", Integer.valueOf(R.layout.msg_fragment_net_error));
            slideDistanceProvider.put("layout/msg_item_jinbi_0", Integer.valueOf(R.layout.msg_item_jinbi));
            slideDistanceProvider.put("layout/msg_item_main_message_0", Integer.valueOf(R.layout.msg_item_main_message));
            slideDistanceProvider.put("layout/msg_item_message_list_data_0", Integer.valueOf(R.layout.msg_item_message_list_data));
            slideDistanceProvider.put("layout/msg_item_time_0", Integer.valueOf(R.layout.msg_item_time));
            slideDistanceProvider.put("layout/msg_title_bar_0", Integer.valueOf(R.layout.msg_title_bar));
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
                        if ("layout/msg_activity_detail_jinbi_0".equals(tag)) {
                            return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                        }
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("The tag for msg_activity_detail_jinbi is invalid. Received: ");
                        stringBuilder.append(tag);
                        throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
                    case 2:
                        if ("layout/msg_activity_message_detail_0".equals(tag)) {
                            return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                        }
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("The tag for msg_activity_message_detail is invalid. Received: ");
                        stringBuilder.append(tag);
                        throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
                    case 3:
                        if ("layout/msg_footview_0".equals(tag)) {
                            return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                        }
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("The tag for msg_footview is invalid. Received: ");
                        stringBuilder.append(tag);
                        throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
                    case 4:
                        if ("layout/msg_fragment_empty_0".equals(tag)) {
                            return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                        }
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("The tag for msg_fragment_empty is invalid. Received: ");
                        stringBuilder.append(tag);
                        throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
                    case 5:
                        if ("layout/msg_fragment_message_0".equals(tag)) {
                            return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                        }
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("The tag for msg_fragment_message is invalid. Received: ");
                        stringBuilder.append(tag);
                        throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
                    case 6:
                        if ("layout/msg_fragment_net_error_0".equals(tag)) {
                            return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                        }
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("The tag for msg_fragment_net_error is invalid. Received: ");
                        stringBuilder.append(tag);
                        throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
                    case 7:
                        if ("layout/msg_item_jinbi_0".equals(tag)) {
                            return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                        }
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("The tag for msg_item_jinbi is invalid. Received: ");
                        stringBuilder.append(tag);
                        throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
                    case 8:
                        if ("layout/msg_item_main_message_0".equals(tag)) {
                            return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                        }
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("The tag for msg_item_main_message is invalid. Received: ");
                        stringBuilder.append(tag);
                        throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
                    case 9:
                        if ("layout/msg_item_message_list_data_0".equals(tag)) {
                            return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                        }
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("The tag for msg_item_message_list_data is invalid. Received: ");
                        stringBuilder.append(tag);
                        throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
                    case 10:
                        if ("layout/msg_item_time_0".equals(tag)) {
                            return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                        }
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("The tag for msg_item_time is invalid. Received: ");
                        stringBuilder.append(tag);
                        throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
                    case 11:
                        if ("layout/msg_title_bar_0".equals(tag)) {
                            return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                        }
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("The tag for msg_title_bar is invalid. Received: ");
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
        SparseIntArray slideDistanceProvider = new SlideDistanceProvider(11);
        INTERNAL_LAYOUT_ID_LOOKUP = slideDistanceProvider;
        slideDistanceProvider.put(R.layout.msg_activity_detail_jinbi, 1);
        slideDistanceProvider.put(R.layout.msg_activity_message_detail, 2);
        slideDistanceProvider.put(R.layout.msg_footview, 3);
        slideDistanceProvider.put(R.layout.msg_fragment_empty, 4);
        slideDistanceProvider.put(R.layout.msg_fragment_message, 5);
        slideDistanceProvider.put(R.layout.msg_fragment_net_error, 6);
        slideDistanceProvider.put(R.layout.msg_item_jinbi, 7);
        slideDistanceProvider.put(R.layout.msg_item_main_message, 8);
        slideDistanceProvider.put(R.layout.msg_item_message_list_data, 9);
        slideDistanceProvider.put(R.layout.msg_item_time, 10);
        slideDistanceProvider.put(R.layout.msg_title_bar, 11);
    }

    public List<DataBinderMapper> collectDependencies() {
        ArrayList slideDistanceProvider = new SlideDistanceProvider(5);
        slideDistanceProvider.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        slideDistanceProvider.add(new com.tpln.core.DataBinderMapperImpl());
        slideDistanceProvider.add(new com.tpln.mvvm.DataBinderMapperImpl());
        slideDistanceProvider.add(new com.tpln.view.DataBinderMapperImpl());
        slideDistanceProvider.add(new com.tpln.webview.DataBinderMapperImpl());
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