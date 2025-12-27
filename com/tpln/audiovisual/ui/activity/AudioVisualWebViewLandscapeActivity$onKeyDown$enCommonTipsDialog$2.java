package com.tpln.audiovisual.ui.activity;

import com.tpln.view.dialog.DialogButtonType;
import com.tpln.view.dialog.EnCommonTipsDialog;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "Lcom/tpln/view/dialog/EnCommonTipsDialog;", "dbt", "Lcom/tpln/view/dialog/DialogButtonType;", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
/* compiled from: AudioVisualWebViewLandscapeActivity.kt */
final class AudioVisualWebViewLandscapeActivity$onKeyDown$enCommonTipsDialog$2 extends Lambda implements Function2<EnCommonTipsDialog, DialogButtonType, Unit> {
    final /* synthetic */ AudioVisualWebViewLandscapeActivity this$0;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.tpln.audiovisual.ui.activity.AudioVisualWebViewLandscapeActivity$onKeyDown$enCommonTipsDialog$2$1", f = "AudioVisualWebViewLandscapeActivity.kt", i = {}, l = {592}, m = "invokeSuspend", n = {}, s = {})
    /* compiled from: AudioVisualWebViewLandscapeActivity.kt */
    /* renamed from: com.tpln.audiovisual.ui.activity.AudioVisualWebViewLandscapeActivity$onKeyDown$enCommonTipsDialog$2$1 */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ AudioVisualWebViewLandscapeActivity this$0;

        AnonymousClass1(AudioVisualWebViewLandscapeActivity audioVisualWebViewLandscapeActivity, Continuation<? super AnonymousClass1> continuation) {
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return null;
        }

        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return null;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            return null;
        }
    }

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    /* compiled from: AudioVisualWebViewLandscapeActivity.kt */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DialogButtonType.values().length];
            iArr[DialogButtonType.CANCEL.ordinal()] = 1;
            iArr[DialogButtonType.SURE.ordinal()] = 2;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    AudioVisualWebViewLandscapeActivity$onKeyDown$enCommonTipsDialog$2(AudioVisualWebViewLandscapeActivity audioVisualWebViewLandscapeActivity) {
    }

    public final void invoke(@NotNull EnCommonTipsDialog enCommonTipsDialog, @NotNull DialogButtonType dialogButtonType) {
    }
}