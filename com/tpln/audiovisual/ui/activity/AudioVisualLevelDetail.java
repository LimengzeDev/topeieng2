package com.tpln.audiovisual.ui.activity;

import com.tpln.audiovisual.databinding.ActivityAudioVisualLevelDetailBinding;
import com.tpln.audiovisual.model.LevelDetailModel;
import com.tpln.audiovisual.viewmodel.AudioVisualLevelDetailViewModel;
import com.tpln.mvvm.activity.UiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.network.entity.Result;
import kotlin.Lazy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u000fH\u0016J\b\u0010\u0011\u001a\u00020\u000fH\u0016J\u0010\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0014H\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0015"}, d2 = {"Lcom/tpln/audiovisual/ui/activity/AudioVisualLevelDetail;", "Lcom/tpln/mvvm/activity/UiStateActivity;", "Lcom/tpln/audiovisual/databinding/ActivityAudioVisualLevelDetailBinding;", "()V", "mViewModel", "Lcom/tpln/audiovisual/viewmodel/AudioVisualLevelDetailViewModel;", "getMViewModel", "()Lcom/tpln/audiovisual/viewmodel/AudioVisualLevelDetailViewModel;", "mViewModel$delegate", "Lkotlin/Lazy;", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "getLayoutId", "", "initData", "", "initObserve", "initView", "showLevelInfo", "levelDetailModel", "Lcom/tpln/audiovisual/model/LevelDetailModel;", "audiovisual_englishDebug"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: AudioVisualLevelDetail.kt */
public final class AudioVisualLevelDetail extends UiStateActivity<ActivityAudioVisualLevelDetailBinding> {
    @NotNull
    private final Lazy mViewModel$delegate;

    public static /* synthetic */ void a(AudioVisualLevelDetail audioVisualLevelDetail, Result result) {
    }

    private final AudioVisualLevelDetailViewModel getMViewModel() {
        return null;
    }

    /* renamed from: initObserve$lambda-1 */
    private static final void m59initObserve$lambda-1(AudioVisualLevelDetail audioVisualLevelDetail, Result result) {
    }

    private final void showLevelInfo(LevelDetailModel levelDetailModel) {
    }

    @NotNull
    public BaseViewModel bindVm() {
        return null;
    }

    public int getLayoutId() {
        return 0;
    }

    public void initData() {
    }

    public void initObserve() {
    }

    public void initView() {
    }
}