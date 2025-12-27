package com.tpln.view.adapter.adapterHelper.listener;

import android.view.View;
import androidx.annotation.NonNull;
import com.tpln.view.adapter.adapterHelper.BaseQuickAdapter;

public interface OnItemChildClickListener {
    void onItemChildClick(@NonNull BaseQuickAdapter<?, ?> baseQuickAdapter, @NonNull View view, int i);
}