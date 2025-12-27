package com.tpln.view.adapter.adapterHelper.diff;

import androidx.annotation.NonNull;

public interface DifferImp<T> {
    void addListListener(@NonNull ListChangeListener<T> listChangeListener);
}