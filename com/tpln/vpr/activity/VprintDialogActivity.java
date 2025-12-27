package com.tpln.vpr.activity;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.mvvm.activity.StateLessActivity;
import com.tpln.xsengine.databinding.VprintDialogLayoutBinding;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0010\u001a\u00020\u000bH\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0012H\u0016J\b\u0010\u0014\u001a\u00020\u0012H\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0015"}, d2 = {"Lcom/tpln/vpr/activity/VprintDialogActivity;", "Lcom/tpln/mvvm/activity/StateLessActivity;", "Lcom/tpln/xsengine/databinding/VprintDialogLayoutBinding;", "()V", "content", "", "getContent", "()Ljava/lang/String;", "setContent", "(Ljava/lang/String;)V", "type", "", "getType", "()I", "setType", "(I)V", "getLayoutId", "initData", "", "initObserve", "initView", "xsengine_englishRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(path = "/Vprint/DialogActivity")
/* compiled from: VprintDialogActivity.kt */
public final class VprintDialogActivity extends StateLessActivity<VprintDialogLayoutBinding> {
    @Nullable
    private String content;
    private int type;

    @Nullable
    public final String getContent() {
        return null;
    }

    public int getLayoutId() {
        return 0;
    }

    public final int getType() {
        return 0;
    }

    public void initData() {
    }

    public void initObserve() {
    }

    public void initView() {
    }

    public final void setContent(@Nullable String str) {
    }

    public final void setType(int i) {
    }
}