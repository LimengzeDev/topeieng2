package com.tpln.view.adapter.adapterHelper.dragswipe;

import android.graphics.Canvas;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.ItemTouchHelper.Callback;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.tpln.view.adapter.adapterHelper.module.BaseDraggableModule;

public class DragAndSwipeCallback extends Callback {
    private int mDragMoveFlags;
    private BaseDraggableModule mDraggableModule;
    private float mMoveThreshold;
    private int mSwipeMoveFlags;
    private float mSwipeThreshold;

    public DragAndSwipeCallback(BaseDraggableModule baseDraggableModule) {
    }

    private boolean isViewCreateByAdapter(@NonNull ViewHolder viewHolder) {
        return false;
    }

    public void clearView(@NonNull RecyclerView recyclerView, @NonNull ViewHolder viewHolder) {
    }

    public float getMoveThreshold(@NonNull ViewHolder viewHolder) {
        return 0.0f;
    }

    public int getMovementFlags(@NonNull RecyclerView recyclerView, @NonNull ViewHolder viewHolder) {
        return 0;
    }

    public float getSwipeThreshold(@NonNull ViewHolder viewHolder) {
        return 0.0f;
    }

    public boolean isItemViewSwipeEnabled() {
        return false;
    }

    public boolean isLongPressDragEnabled() {
        return false;
    }

    public void onChildDrawOver(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView, @NonNull ViewHolder viewHolder, float f, float f2, int i, boolean z) {
    }

    public boolean onMove(@NonNull RecyclerView recyclerView, @NonNull ViewHolder viewHolder, @NonNull ViewHolder viewHolder2) {
        return false;
    }

    public void onMoved(@NonNull RecyclerView recyclerView, @NonNull ViewHolder viewHolder, int i, @NonNull ViewHolder viewHolder2, int i2, int i3, int i4) {
    }

    public void onSelectedChanged(ViewHolder viewHolder, int i) {
    }

    public void onSwiped(@NonNull ViewHolder viewHolder, int i) {
    }

    public void setDragMoveFlags(int i) {
    }

    public void setMoveThreshold(float f) {
    }

    public void setSwipeMoveFlags(int i) {
    }

    public void setSwipeThreshold(float f) {
    }
}