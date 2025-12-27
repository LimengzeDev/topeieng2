package com.tpln.message.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.ViewDataBinding.IncludedLayouts;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.lifecycle.LifecycleOwner;
import com.google.android.material.transition.SlideDistanceProvider;
import com.tpln.core.utils.BindingUtil;
import com.tpln.message.BR;
import com.tpln.message.R;
import com.tpln.message.model.MainMesssageData;
import com.tpln.view.widget.iv.round.RoundImageView;

public class MsgItemMessageListDataBindingImpl extends MsgItemMessageListDataBinding {
    @Nullable
    private static final IncludedLayouts sIncludes;
    @Nullable
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    @Nullable
    private final MsgItemTimeBinding mboundView0;

    protected void executeBindings() {
        long j;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0;
        }
        String str = null;
        MainMesssageData mainMesssageData = this.mMessage;
        String str2 = this.mTime;
        int i = ((5 & j) > 0 ? 1 : ((5 & j) == 0 ? 0 : -1));
        if (!(i == 0 || mainMesssageData == null)) {
            str = mainMesssageData.getTitle();
        }
        if ((j & 6) != 0) {
            this.mboundView0.setTime(BindingUtil.convertNullToString(str2));
        }
        if (i != 0) {
            TextViewBindingAdapter.d(this.tvTitle, BindingUtil.convertNullToString(str));
        }
        ViewDataBinding.executeBindingsOn(this.mboundView0);
    }

    static {
        IncludedLayouts slideDistanceProvider = new SlideDistanceProvider(8);
        sIncludes = slideDistanceProvider;
        slideDistanceProvider.a(0, new String[]{"msg_item_time"}, new int[]{2}, new int[]{R.layout.msg_item_time});
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.rel_conver_content, 3);
        sparseIntArray.put(R.id.iv_cover, 4);
        sparseIntArray.put(R.id.iv_isread, 5);
        sparseIntArray.put(R.id.tv_content_simple, 6);
        sparseIntArray.put(R.id.tv_mask, 7);
    }

    private MsgItemMessageListDataBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (RoundImageView) objArr[4], (AppCompatImageView) objArr[5], (LinearLayout) objArr[0], (RelativeLayout) objArr[3], (TextView) objArr[6], (TextView) objArr[7], (TextView) objArr[1]);
        this.mDirtyFlags = -1;
        this.llItemContent.setTag(null);
        MsgItemTimeBinding msgItemTimeBinding = (MsgItemTimeBinding) objArr[2];
        this.mboundView0 = msgItemTimeBinding;
        setContainedBinding(msgItemTimeBinding);
        this.tvTitle.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    public void setMessage(@Nullable MainMesssageData mainMesssageData) {
        this.mMessage = mainMesssageData;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.message);
        super.requestRebind();
    }

    public void setTime(@Nullable String str) {
        this.mTime = str;
        synchronized (this) {
            this.mDirtyFlags |= 2;
        }
        notifyPropertyChanged(BR.time);
        super.requestRebind();
    }

    /* JADX WARNING: Missing block: B:8:0x0013, code:
            if (r6.mboundView0.hasPendingBindings() == false) goto L_0x0016;
     */
    /* JADX WARNING: Missing block: B:9:0x0015, code:
            return true;
     */
    /* JADX WARNING: Missing block: B:11:0x0017, code:
            return false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.mDirtyFlags != 0) {
                return true;
            }
        }
    }

    public void invalidateAll() {
        synchronized (this) {
            this.mDirtyFlags = 4;
        }
        this.mboundView0.invalidateAll();
        requestRebind();
    }

    public boolean setVariable(int i, @Nullable Object obj) {
        if (BR.message == i) {
            setMessage((MainMesssageData) obj);
        } else if (BR.time != i) {
            return false;
        } else {
            setTime((String) obj);
        }
        return true;
    }

    public void setLifecycleOwner(@Nullable LifecycleOwner lifecycleOwner) {
        super.setLifecycleOwner(lifecycleOwner);
        this.mboundView0.setLifecycleOwner(lifecycleOwner);
    }

    public MsgItemMessageListDataBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        super(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 8, sIncludes, sViewsWithIds));
    }

    protected boolean onFieldChange(int i, Object obj, int i2) {
        return false;
    }
}