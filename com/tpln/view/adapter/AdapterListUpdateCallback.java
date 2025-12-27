package com.tpln.view.adapter;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.ListUpdateCallback;

public final class AdapterListUpdateCallback implements ListUpdateCallback {
    private boolean isFirstNotification;
    @NonNull
    private final BaseRVSimpleAdapter mAdapter;

    public AdapterListUpdateCallback(@NonNull BaseRVSimpleAdapter baseRVSimpleAdapter) {
    }

    public void onChanged(int i, int i2, Object obj) {
    }

    public void onInserted(int i, int i2) {
    }

    public void onMoved(int i, int i2) {
    }

    public void onRemoved(int i, int i2) {
    }
}