package com.tpln.message.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.ViewDataBinding.IncludedLayouts;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.lifecycle.LifecycleOwner;
import com.google.android.material.transition.SlideDistanceProvider;
import com.tpln.core.utils.BindingUtil;
import com.tpln.message.BR;
import com.tpln.message.R;
import com.tpln.message.model.NameValuePairs;

public class MsgItemJinbiBindingImpl extends MsgItemJinbiBinding {
    @Nullable
    private static final IncludedLayouts sIncludes;
    @Nullable
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;
    @Nullable
    private final MsgItemTimeBinding mboundView0;
    @NonNull
    private final LinearLayout mboundView01;

    protected void executeBindings() {
        long j;
        synchronized (this) {
            j = this.mDirtyFlags;
            this.mDirtyFlags = 0;
        }
        NameValuePairs nameValuePairs = this.mNameValue;
        String str = null;
        String str2 = this.mTime;
        int i = ((5 & j) > 0 ? 1 : ((5 & j) == 0 ? 0 : -1));
        if (!(i == 0 || nameValuePairs == null)) {
            str = nameValuePairs.getRewardContent();
        }
        if ((j & 6) != 0) {
            this.mboundView0.setTime(BindingUtil.convertNullToString(str2));
        }
        if (i != 0) {
            TextViewBindingAdapter.d(this.tvMessage, BindingUtil.convertNullToString(str));
        }
        ViewDataBinding.executeBindingsOn(this.mboundView0);
    }

    private MsgItemJinbiBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextView) objArr[5], (TextView) objArr[3], (TextView) objArr[1], (TextView) objArr[4]);
        this.mDirtyFlags = -1;
        MsgItemTimeBinding msgItemTimeBinding = (MsgItemTimeBinding) objArr[2];
        this.mboundView0 = msgItemTimeBinding;
        setContainedBinding(msgItemTimeBinding);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.mboundView01 = linearLayout;
        linearLayout.setTag(null);
        this.tvMessage.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    public void setNameValue(@Nullable NameValuePairs nameValuePairs) {
        this.mNameValue = nameValuePairs;
        synchronized (this) {
            this.mDirtyFlags |= 1;
        }
        notifyPropertyChanged(BR.nameValue);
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

    static {
        IncludedLayouts slideDistanceProvider = new SlideDistanceProvider(6);
        sIncludes = slideDistanceProvider;
        slideDistanceProvider.a(0, new String[]{"msg_item_time"}, new int[]{2}, new int[]{R.layout.msg_item_time});
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.tv_gold_count, 3);
        sparseIntArray.put(R.id.tv_teacher_comment, 4);
        sparseIntArray.put(R.id.messageTvLingQu, 5);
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
        if (BR.nameValue == i) {
            setNameValue((NameValuePairs) obj);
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

    public MsgItemJinbiBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        super(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 6, sIncludes, sViewsWithIds));
    }

    protected boolean onFieldChange(int i, Object obj, int i2) {
        return false;
    }
}