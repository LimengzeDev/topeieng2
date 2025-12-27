package com.tpln.deepread.activity;

import android.content.res.AssetFileDescriptor;
import android.view.View;
import android.view.View.OnClickListener;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tpln.core.utils.mediaplayer.MediaPlayerUtil;
import com.tpln.deepread.databinding.DrActivityOptionDesBinding;
import com.tpln.mvvm.activity.StateLessActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(name = "精读自选说明", path = "/deepread/option_des")
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u001d2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u001dB\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\n\u001a\u00020\u000bH\u0016J\u0006\u0010\f\u001a\u00020\rJ\b\u0010\u000e\u001a\u00020\rH\u0016J\b\u0010\u000f\u001a\u00020\rH\u0016J\b\u0010\u0010\u001a\u00020\rH\u0002J\b\u0010\u0011\u001a\u00020\rH\u0016J\u0010\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\rH\u0014J\u0012\u0010\u0016\u001a\u00020\r2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0002J\b\u0010\u0019\u001a\u00020\rH\u0002J\u0010\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u0006H\u0002J\u0010\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u0006H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/tpln/deepread/activity/DrOptionDesActivity;", "Lcom/tpln/mvvm/activity/StateLessActivity;", "Lcom/tpln/deepread/databinding/DrActivityOptionDesBinding;", "Landroid/view/View$OnClickListener;", "()V", "mIsEntranceStart", "", "mIsSelect", "mediaPlayerUtil", "Lcom/tpln/core/utils/mediaplayer/MediaPlayerUtil;", "getLayoutId", "", "init", "", "initData", "initObserve", "initSelfView", "initView", "onClick", "v", "Landroid/view/View;", "onPause", "startMediaPlayer", "assetFileDescriptor", "Landroid/content/res/AssetFileDescriptor;", "stopPlayerView", "voiceAttention", "isShow", "voiceEntrance", "Companion", "deepread_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: DrOptionDesActivity.kt */
public final class DrOptionDesActivity extends StateLessActivity<DrActivityOptionDesBinding> implements OnClickListener {
    @NotNull
    public static final Companion Companion = new com.tpln.classwork.ClassworkDetailActivity.Companion();
    @NotNull
    private static final String TAG = "DrOptionDesActivity";
    private boolean mIsEntranceStart;
    private boolean mIsSelect;
    @Nullable
    private MediaPlayerUtil mediaPlayerUtil;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/tpln/deepread/activity/DrOptionDesActivity$Companion;", "", "()V", "TAG", "", "deepread_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* compiled from: DrOptionDesActivity.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public static /* synthetic */ void a(DrOptionDesActivity drOptionDesActivity, View view) {
    }

    public static final /* synthetic */ void access$stopPlayerView(DrOptionDesActivity drOptionDesActivity) {
    }

    public static /* synthetic */ void b(DrOptionDesActivity drOptionDesActivity, View view) {
    }

    private final void initSelfView() {
    }

    @SensorsDataInstrumented
    /* renamed from: initView$lambda-0 */
    private static final void m110initView$lambda-0(DrOptionDesActivity drOptionDesActivity, View view) {
    }

    @SensorsDataInstrumented
    /* renamed from: initView$lambda-1 */
    private static final void m111initView$lambda-1(DrOptionDesActivity drOptionDesActivity, View view) {
    }

    private final void startMediaPlayer(AssetFileDescriptor assetFileDescriptor) {
    }

    private final void stopPlayerView() {
    }

    private final void voiceAttention(boolean z) {
    }

    private final void voiceEntrance(boolean z) {
    }

    public int getLayoutId() {
        return 0;
    }

    public final void init() {
    }

    public void initData() {
    }

    public void initObserve() {
    }

    public void initView() {
    }

    @SensorsDataInstrumented
    public void onClick(@NotNull View view) {
    }

    protected void onPause() {
    }
}