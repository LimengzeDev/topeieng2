package com.tpln.classword;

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
    private static final int LAYOUT_DIALOGHOMEWORKHOME = 1;
    private static final int LAYOUT_FOOTVIEW = 2;
    private static final int LAYOUT_ITEMDETAILLISTHOMEWORK = 3;
    private static final int LAYOUT_ITEMLISTHOMEWORKNEW = 4;
    private static final int LAYOUT_STUTASKACTIVITYDETAIL = 5;
    private static final int LAYOUT_STUTASKACTIVITYLIST = 6;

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
            HashMap slideDistanceProvider = new SlideDistanceProvider(6);
            sKeys = slideDistanceProvider;
            slideDistanceProvider.put("layout/dialog_homework_home_0", Integer.valueOf(R.layout.dialog_homework_home));
            slideDistanceProvider.put("layout/footview_0", Integer.valueOf(R.layout.footview));
            slideDistanceProvider.put("layout/item_detail_list_homework_0", Integer.valueOf(R.layout.item_detail_list_homework));
            slideDistanceProvider.put("layout/item_list_homework_new_0", Integer.valueOf(R.layout.item_list_homework_new));
            slideDistanceProvider.put("layout/stu_task_activity_detail_0", Integer.valueOf(R.layout.stu_task_activity_detail));
            slideDistanceProvider.put("layout/stu_task_activity_list_0", Integer.valueOf(R.layout.stu_task_activity_list));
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
                        if ("layout/dialog_homework_home_0".equals(tag)) {
                            return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                        }
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("The tag for dialog_homework_home is invalid. Received: ");
                        stringBuilder.append(tag);
                        throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
                    case 2:
                        if ("layout/footview_0".equals(tag)) {
                            return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                        }
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("The tag for footview is invalid. Received: ");
                        stringBuilder.append(tag);
                        throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
                    case 3:
                        if ("layout/item_detail_list_homework_0".equals(tag)) {
                            return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                        }
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("The tag for item_detail_list_homework is invalid. Received: ");
                        stringBuilder.append(tag);
                        throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
                    case 4:
                        if ("layout/item_list_homework_new_0".equals(tag)) {
                            return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                        }
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("The tag for item_list_homework_new is invalid. Received: ");
                        stringBuilder.append(tag);
                        throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
                    case 5:
                        if ("layout/stu_task_activity_detail_0".equals(tag)) {
                            return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                        }
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("The tag for stu_task_activity_detail is invalid. Received: ");
                        stringBuilder.append(tag);
                        throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
                    case 6:
                        if ("layout/stu_task_activity_list_0".equals(tag)) {
                            return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                        }
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("The tag for stu_task_activity_list is invalid. Received: ");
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
        SparseIntArray slideDistanceProvider = new SlideDistanceProvider(6);
        INTERNAL_LAYOUT_ID_LOOKUP = slideDistanceProvider;
        slideDistanceProvider.put(R.layout.dialog_homework_home, 1);
        slideDistanceProvider.put(R.layout.footview, 2);
        slideDistanceProvider.put(R.layout.item_detail_list_homework, 3);
        slideDistanceProvider.put(R.layout.item_list_homework_new, 4);
        slideDistanceProvider.put(R.layout.stu_task_activity_detail, 5);
        slideDistanceProvider.put(R.layout.stu_task_activity_list, 6);
    }

    public List<DataBinderMapper> collectDependencies() {
        ArrayList slideDistanceProvider = new SlideDistanceProvider(4);
        slideDistanceProvider.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        slideDistanceProvider.add(new com.tpln.core.DataBinderMapperImpl());
        slideDistanceProvider.add(new com.tpln.mvvm.DataBinderMapperImpl());
        slideDistanceProvider.add(new com.tpln.view.DataBinderMapperImpl());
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