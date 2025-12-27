package com.tpln.dub.match.activity;

import android.annotation.SuppressLint;
import android.view.View;
import com.alibaba.android.arouter.facade.annotation.Autowired;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.dub.databinding.DubActivityVoiceResultBinding;
import com.tpln.dub.match.bean.VoiceResultModel;
import com.tpln.dub.match.view.DubFeatsDialog;
import com.tpln.dub.match.viewmode.VoiceResultViewModel;
import com.tpln.mvvm.activity.UiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.network.entity.Result;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0003J\u0010\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\b\u0010 \u001a\u00020!H\u0016J\b\u0010\"\u001a\u00020\u0005H\u0016J\u001c\u0010#\u001a\u00020\u00132\b\u0010$\u001a\u0004\u0018\u00010\u00132\b\u0010%\u001a\u0004\u0018\u00010\u0013H\u0002J\b\u0010&\u001a\u00020\u001aH\u0002J\b\u0010'\u001a\u00020\u001aH\u0016J\b\u0010(\u001a\u00020\u001aH\u0016J\b\u0010)\u001a\u00020\u001aH\u0016J\b\u0010*\u001a\u00020\u001aH\u0016J\u0010\u0010+\u001a\u00020\u001a2\u0006\u0010,\u001a\u00020\u001fH\u0016J\u0018\u0010-\u001a\u00020\u001a2\u0006\u0010.\u001a\u00020/2\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\"\u00100\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u00101\u001a\u00020\u00052\u0006\u00102\u001a\u00020\u0005H\u0002J\u0010\u00103\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\u0010\u00104\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0003J\b\u00105\u001a\u00020\u001aH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005XD¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005XD¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0004\n\u0002\u0010\nR\u001f\u0010\u000b\u001a\u00060\fj\u0002`\r8BX\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0014\u001a\u00020\u00158FX\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0011\u001a\u0004\b\u0016\u0010\u0017¨\u00066"}, d2 = {"Lcom/tpln/dub/match/activity/VoiceResultActivity;", "Lcom/tpln/mvvm/activity/UiStateActivity;", "Lcom/tpln/dub/databinding/DubActivityVoiceResultBinding;", "()V", "aniTime", "", "aniYoff", "dubFeatsDialog", "Lcom/tpln/dub/match/view/DubFeatsDialog;", "dubJumpRaceType", "Ljava/lang/Integer;", "stringBuilder", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "getStringBuilder", "()Ljava/lang/StringBuilder;", "stringBuilder$delegate", "Lkotlin/Lazy;", "studentEbookId", "", "viewModel", "Lcom/tpln/dub/match/viewmode/VoiceResultViewModel;", "getViewModel", "()Lcom/tpln/dub/match/viewmode/VoiceResultViewModel;", "viewModel$delegate", "addChildViews", "", "voiceResultModel", "Lcom/tpln/dub/match/bean/VoiceResultModel;", "addOneNumAnimation", "isRepeat", "", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "getLayoutId", "getStringBottom", "hintMsg", "value", "hideSystemUi", "initData", "initObserve", "initView", "onBackPressed", "onWindowFocusChanged", "hasFocus", "setBottomFourData", "childView", "Landroid/view/View;", "setTextPromotionString", "num", "totalNum", "setTextRepeatViewVisible", "setUIData", "showImageVoiceSmallAIGif", "dub_englishRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "配音组件配音结算界面", path = "/dub/game/voice_result")
/* compiled from: VoiceResultActivity.kt */
public final class VoiceResultActivity extends UiStateActivity<DubActivityVoiceResultBinding> {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    private final int aniTime;
    private final int aniYoff;
    @Nullable
    private DubFeatsDialog dubFeatsDialog;
    @Autowired(name = "dub_jump_race_type")
    @Nullable
    @JvmField
    public Integer dubJumpRaceType;
    @NotNull
    private final Lazy stringBuilder$delegate;
    @Autowired(name = "studentEbookId")
    @Nullable
    @JvmField
    public String studentEbookId;
    @NotNull
    private final Lazy viewModel$delegate;

    public static /* synthetic */ void a(VoiceResultActivity voiceResultActivity, Result result) {
    }

    @SuppressLint({"InflateParams"})
    private final void addChildViews(VoiceResultModel voiceResultModel) {
    }

    private final void addOneNumAnimation(boolean z) {
    }

    public static /* synthetic */ void b(VoiceResultActivity voiceResultActivity, Result result) {
    }

    private final String getStringBottom(String str, String str2) {
        return null;
    }

    private final StringBuilder getStringBuilder() {
        return null;
    }

    private final void hideSystemUi() {
    }

    /* renamed from: initObserve$lambda-2 */
    private static final void m144initObserve$lambda-2(VoiceResultActivity voiceResultActivity, Result result) {
    }

    /* renamed from: initObserve$lambda-4 */
    private static final void m145initObserve$lambda-4(VoiceResultActivity voiceResultActivity, Result result) {
    }

    private final void setBottomFourData(View view, VoiceResultModel voiceResultModel) {
    }

    private final void setTextPromotionString(boolean z, int i, int i2) {
    }

    static /* synthetic */ void setTextPromotionString$default(VoiceResultActivity voiceResultActivity, boolean z, int i, int i2, int i3, Object obj) {
    }

    private final void setTextRepeatViewVisible(boolean z) {
    }

    @SuppressLint({"SetTextI18n"})
    private final void setUIData(VoiceResultModel voiceResultModel) {
    }

    private final void showImageVoiceSmallAIGif() {
    }

    public void _$_clearFindViewByIdCache() {
    }

    @Nullable
    public View _$_findCachedViewById(int i) {
        return null;
    }

    @NotNull
    public BaseViewModel bindVm() {
        return null;
    }

    public int getLayoutId() {
        return 0;
    }

    @NotNull
    public final VoiceResultViewModel getViewModel() {
        return null;
    }

    public void initData() {
    }

    public void initObserve() {
    }

    public void initView() {
    }

    public void onBackPressed() {
    }

    public void onWindowFocusChanged(boolean z) {
    }
}