package com.tpln.smartpush;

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
    private static final int LAYOUT_FRAGMENTPUSH = 1;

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
            HashMap slideDistanceProvider = new SlideDistanceProvider(1);
            sKeys = slideDistanceProvider;
            slideDistanceProvider.put("layout/fragment_push_0", Integer.valueOf(R.layout.fragment_push));
        }

        private InnerLayoutIdLookup() {
        }
    }

    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i) {
        Object obj = INTERNAL_LAYOUT_ID_LOOKUP.get(i);
        if (obj > null) {
            String tag = view.getTag();
            if (tag == null) {
                throw new EnBookFileUtilsKt$downloadNextBook$1("view must have a tag");
            } else if (obj == 1) {
                if ("layout/fragment_push_0".equals(tag)) {
                    return new DialogHomeworkHomeBindingImpl(dataBindingComponent, view);
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("The tag for fragment_push is invalid. Received: ");
                stringBuilder.append(tag);
                throw new EnBookFileUtilsKt$downloadNextBook$1(stringBuilder.toString());
            }
        }
        return null;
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

    static {
        SparseIntArray slideDistanceProvider = new SlideDistanceProvider(1);
        INTERNAL_LAYOUT_ID_LOOKUP = slideDistanceProvider;
        slideDistanceProvider.put(R.layout.fragment_push, 1);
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