package com.tpln.authentication.ui;

import com.webank.facelight.api.listeners.WbCloudFaceVerifyLoginListener;
import com.webank.facelight.api.result.WbFaceError;
import com.webank.facelight.api.result.WbFaceVerifyResult;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016¨\u0006\u0007"}, d2 = {"com/tpln/authentication/ui/AuthStartActivity$openCloudFaceService$1", "Lcom/webank/facelight/api/listeners/WbCloudFaceVerifyLoginListener;", "onLoginFailed", "", "error", "Lcom/webank/facelight/api/result/WbFaceError;", "onLoginSuccess", "authentication_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: AuthStartActivity.kt */
public final class AuthStartActivity$openCloudFaceService$1 implements WbCloudFaceVerifyLoginListener {
    final /* synthetic */ AuthStartActivity this$0;

    AuthStartActivity$openCloudFaceService$1(AuthStartActivity authStartActivity) {
    }

    public static /* synthetic */ void a(AuthStartActivity authStartActivity, WbFaceVerifyResult wbFaceVerifyResult) {
    }

    /* renamed from: onLoginSuccess$lambda-0 */
    private static final void m97onLoginSuccess$lambda-0(AuthStartActivity authStartActivity, WbFaceVerifyResult wbFaceVerifyResult) {
    }

    public void onLoginFailed(@NotNull WbFaceError wbFaceError) {
    }

    public void onLoginSuccess() {
    }
}