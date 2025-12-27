package com.tpln.question.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.ViewDataBinding.IncludedLayouts;
import com.tpln.question.R;
import com.tpln.question.mba.widget.MbaWidgetDirectionsView;
import com.tpln.question.widget.ExamTestViewPager;
import com.tpln.question.widget.ExamVDHLayout;
import com.tpln.question.widget.font.TimesFontTextView;
import com.tpln.view.widget.iv.round.RoundImageView;

public class LayoutMbaChoiceWithHeadingViewBindingImpl extends LayoutMbaChoiceWithHeadingViewBinding {
    @Nullable
    private static final IncludedLayouts sIncludes = null;
    @Nullable
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.scroll, 1);
        sparseIntArray.put(R.id.contentLayout, 2);
        sparseIntArray.put(R.id.v_empty, 3);
        sparseIntArray.put(R.id.widget_directions_view, 4);
        sparseIntArray.put(R.id.stemTv, 5);
        sparseIntArray.put(R.id.attachImg, 6);
        sparseIntArray.put(R.id.question_choice_stemTvPlaceholder, 7);
        sparseIntArray.put(R.id.dragBottomLayout, 8);
        sparseIntArray.put(R.id.dragView, 9);
        sparseIntArray.put(R.id.cl_tab_title, 10);
        sparseIntArray.put(R.id.tv_exam_type, 11);
        sparseIntArray.put(R.id.tv_total_exam_number, 12);
        sparseIntArray.put(R.id.tabScroll, 13);
        sparseIntArray.put(R.id.tabsLayout, 14);
        sparseIntArray.put(R.id.pager, 15);
        sparseIntArray.put(R.id.subLayout, 16);
        sparseIntArray.put(R.id.submitTv, 17);
    }

    private LayoutMbaChoiceWithHeadingViewBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (RoundImageView) objArr[6], (ConstraintLayout) objArr[10], (LinearLayout) objArr[2], (RelativeLayout) objArr[8], (View) objArr[9], (ExamTestViewPager) objArr[15], (TextView) objArr[7], (ScrollView) objArr[1], (TimesFontTextView) objArr[5], (RelativeLayout) objArr[16], (TextView) objArr[17], (HorizontalScrollView) objArr[13], (LinearLayout) objArr[14], (TextView) objArr[11], (TextView) objArr[12], (View) objArr[3], (ExamVDHLayout) objArr[0], (MbaWidgetDirectionsView) objArr[4]);
        this.mDirtyFlags = -1;
        this.vdLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    public void invalidateAll() {
        synchronized (this) {
            this.mDirtyFlags = 1;
        }
        requestRebind();
    }

    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.mDirtyFlags != 0) {
                return true;
            }
            return false;
        }
    }

    protected void executeBindings() {
        synchronized (this) {
            this.mDirtyFlags = 0;
        }
    }

    public LayoutMbaChoiceWithHeadingViewBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        super(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 18, sIncludes, sViewsWithIds));
    }

    protected boolean onFieldChange(int i, Object obj, int i2) {
        return false;
    }

    public boolean setVariable(int i, @Nullable Object obj) {
        return true;
    }
}