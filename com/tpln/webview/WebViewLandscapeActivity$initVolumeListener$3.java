package com.tpln.webview;

import com.tpln.view.dialog.DialogButtonType;
import com.tpln.view.dialog.EnCommonTipsDialog;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "Lcom/tpln/view/dialog/EnCommonTipsDialog;", "dbt", "Lcom/tpln/view/dialog/DialogButtonType;", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
/* compiled from: WebViewLandscapeActivity.kt */
final class WebViewLandscapeActivity$initVolumeListener$3 extends Lambda implements Function2<EnCommonTipsDialog, DialogButtonType, Unit> {
    final /* synthetic */ WebViewLandscapeActivity this$0;

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    /* compiled from: WebViewLandscapeActivity.kt */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DialogButtonType.values().length];
            iArr[DialogButtonType.SURE.ordinal()] = 1;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    WebViewLandscapeActivity$initVolumeListener$3(WebViewLandscapeActivity webViewLandscapeActivity) {
    }

    public final void invoke(@NotNull EnCommonTipsDialog enCommonTipsDialog, @NotNull DialogButtonType dialogButtonType) {
    }
}