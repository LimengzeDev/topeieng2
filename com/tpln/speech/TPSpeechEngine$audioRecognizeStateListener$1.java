package com.tpln.speech;

import com.tencent.aai.listener.AudioRecognizeStateListener;
import com.tencent.aai.model.AudioRecognizeRequest;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0017\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH\u0016J\u0018\u0010\f\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0007H\u0016J\u0018\u0010\u000e\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0007H\u0016J\u0018\u0010\u000f\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0007H\u0016J\u0018\u0010\u0010\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0007H\u0016J\u0018\u0010\u0011\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0007H\u0016¨\u0006\u0013"}, d2 = {"com/tpln/speech/TPSpeechEngine$audioRecognizeStateListener$1", "Lcom/tencent/aai/listener/AudioRecognizeStateListener;", "onNextAudioData", "", "audioDatas", "", "readBufferLength", "", "onStartRecord", "request", "Lcom/tencent/aai/model/AudioRecognizeRequest;", "onStopRecord", "onVoiceFlowFinish", "seq", "onVoiceFlowFinishRecognize", "onVoiceFlowStart", "onVoiceFlowStartRecognize", "onVoiceVolume", "volume", "xsengine_englishRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: TPSpeechEngine.kt */
public final class TPSpeechEngine$audioRecognizeStateListener$1 implements AudioRecognizeStateListener {
    final /* synthetic */ TPSpeechEngine this$0;

    TPSpeechEngine$audioRecognizeStateListener$1(TPSpeechEngine tPSpeechEngine) {
    }

    public static /* synthetic */ void a(TPSpeechEngine tPSpeechEngine, short[] sArr, int i) {
    }

    public static /* synthetic */ void b(TPSpeechEngine tPSpeechEngine) {
    }

    /* renamed from: onNextAudioData$lambda-1 */
    private static final void m461onNextAudioData$lambda-1(TPSpeechEngine tPSpeechEngine, short[] sArr, int i) {
    }

    /* renamed from: onStopRecord$lambda-0 */
    private static final void m462onStopRecord$lambda-0(TPSpeechEngine tPSpeechEngine) {
    }

    public void onNextAudioData(@NotNull short[] sArr, int i) {
    }

    public void onStartRecord(@NotNull AudioRecognizeRequest audioRecognizeRequest) {
    }

    public void onStopRecord(@NotNull AudioRecognizeRequest audioRecognizeRequest) {
    }

    public void onVoiceFlowFinish(@NotNull AudioRecognizeRequest audioRecognizeRequest, int i) {
    }

    public void onVoiceFlowFinishRecognize(@NotNull AudioRecognizeRequest audioRecognizeRequest, int i) {
    }

    public void onVoiceFlowStart(@NotNull AudioRecognizeRequest audioRecognizeRequest, int i) {
    }

    public void onVoiceFlowStartRecognize(@NotNull AudioRecognizeRequest audioRecognizeRequest, int i) {
    }

    public void onVoiceVolume(@NotNull AudioRecognizeRequest audioRecognizeRequest, int i) {
    }
}