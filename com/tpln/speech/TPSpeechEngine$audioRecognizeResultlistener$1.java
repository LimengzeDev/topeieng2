package com.tpln.speech;

import com.tencent.aai.exception.ClientException;
import com.tencent.aai.exception.ServerException;
import com.tencent.aai.listener.AudioRecognizeResultListener;
import com.tencent.aai.model.AudioRecognizeRequest;
import com.tencent.aai.model.AudioRecognizeResult;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00009\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J.\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J \u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J \u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0018\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000bH\u0016¨\u0006\u0013"}, d2 = {"com/tpln/speech/TPSpeechEngine$audioRecognizeResultlistener$1", "Lcom/tencent/aai/listener/AudioRecognizeResultListener;", "onFailure", "", "request", "Lcom/tencent/aai/model/AudioRecognizeRequest;", "clientException", "Lcom/tencent/aai/exception/ClientException;", "serverException", "Lcom/tencent/aai/exception/ServerException;", "response", "", "onSegmentSuccess", "result", "Lcom/tencent/aai/model/AudioRecognizeResult;", "seq", "", "onSliceSuccess", "onSuccess", "xsengine_englishRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: TPSpeechEngine.kt */
public final class TPSpeechEngine$audioRecognizeResultlistener$1 implements AudioRecognizeResultListener {
    final /* synthetic */ TPSpeechEngine this$0;

    TPSpeechEngine$audioRecognizeResultlistener$1(TPSpeechEngine tPSpeechEngine) {
    }

    public void onFailure(@NotNull AudioRecognizeRequest audioRecognizeRequest, @Nullable ClientException clientException, @Nullable ServerException serverException, @Nullable String str) {
    }

    public void onSegmentSuccess(@NotNull AudioRecognizeRequest audioRecognizeRequest, @NotNull AudioRecognizeResult audioRecognizeResult, int i) {
    }

    public void onSliceSuccess(@NotNull AudioRecognizeRequest audioRecognizeRequest, @NotNull AudioRecognizeResult audioRecognizeResult, int i) {
    }

    public void onSuccess(@NotNull AudioRecognizeRequest audioRecognizeRequest, @NotNull String str) {
    }
}