package com.tpln.plugin_load;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBinderMapper;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.alibaba.android.arouter.base.UniqueKeyTreeMap;
import com.alibaba.android.arouter.thread.CancelableCountDownLatch;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class DataBinderMapperImpl extends DataBinderMapper {
    private static final SparseIntArray INTERNAL_LAYOUT_ID_LOOKUP = new CancelableCountDownLatch(0);

    private static class InnerBrLookup {
        static final SparseArray<String> sKeys;

        static {
            SparseArray cancelableCountDownLatch = new CancelableCountDownLatch(3);
            sKeys = cancelableCountDownLatch;
            cancelableCountDownLatch.put(0, "_all");
            cancelableCountDownLatch.put(1, "itemDoubleScrollListLeft");
            cancelableCountDownLatch.put(2, "listener");
        }

        private InnerBrLookup() {
        }
    }

    private static class InnerLayoutIdLookup {
        static final HashMap<String, Integer> sKeys = new CancelableCountDownLatch(0);

        private InnerLayoutIdLookup() {
        }
    }

    public List<DataBinderMapper> collectDependencies() {
        ArrayList cancelableCountDownLatch = new CancelableCountDownLatch(4);
        cancelableCountDownLatch.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        cancelableCountDownLatch.add(new com.tpln.core.DataBinderMapperImpl());
        cancelableCountDownLatch.add(new com.tpln.mvvm.DataBinderMapperImpl());
        cancelableCountDownLatch.add(new com.tpln.view.DataBinderMapperImpl());
        return cancelableCountDownLatch;
    }

    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        if (viewArr != null) {
            if (viewArr.length != 0) {
                if (INTERNAL_LAYOUT_ID_LOOKUP.get(i) > null) {
                    if (viewArr[0].getTag() == null) {
                        throw new UniqueKeyTreeMap("view must have a tag");
                    }
                }
            }
        }
        return null;
    }

    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i) {
        if (INTERNAL_LAYOUT_ID_LOOKUP.get(i) > null) {
            if (view.getTag() == null) {
                throw new UniqueKeyTreeMap("view must have a tag");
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