package com.tpln.mailbox.activity;

import com.tpln.core.utils.download.OnDownLoadListener;
import com.tpln.mailbox.model.LetterContent;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0012\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\b\u0010\u0007\u001a\u00020\u0003H\u0016J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, d2 = {"com/tpln/mailbox/activity/LetterDetailActivity$download$1", "Lcom/tpln/core/utils/download/OnDownLoadListener;", "completed", "", "error", "e", "", "onPause", "progress", "progerss", "", "mailbox_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: LetterDetailActivity.kt */
public final class LetterDetailActivity$download$1 implements OnDownLoadListener {
    final /* synthetic */ LetterContent $letter;
    final /* synthetic */ String $name;
    final /* synthetic */ String $playUrl;
    final /* synthetic */ LetterDetailActivity this$0;

    LetterDetailActivity$download$1(String str, LetterDetailActivity letterDetailActivity, String str2, LetterContent letterContent) {
    }

    public void completed() {
    }

    public void error(@Nullable Throwable th) {
    }

    public void onPause() {
    }

    public void progress(int i) {
    }
}