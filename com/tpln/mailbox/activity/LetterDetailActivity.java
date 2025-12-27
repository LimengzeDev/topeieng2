package com.tpln.mailbox.activity;

import android.view.View;
import android.view.View.OnClickListener;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tpln.core.utils.ScreenStatusListener;
import com.tpln.mailbox.databinding.LetterActivityDetailBinding;
import com.tpln.mailbox.model.ContactBean;
import com.tpln.mailbox.model.LetterContent;
import com.tpln.mailbox.viewmodel.MailBoxViewModel;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.network.entity.Result.Error;
import com.tpln.network.entity.Result.Success;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010)\u001a\u00020*H\u0016J\u0010\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.H\u0002J\b\u0010/\u001a\u00020\u001aH\u0016J\u0006\u00100\u001a\u00020,J\b\u00101\u001a\u00020,H\u0016J\b\u00102\u001a\u00020,H\u0016J\b\u00103\u001a\u00020,H\u0016J\b\u00104\u001a\u00020,H\u0014J\b\u00105\u001a\u00020,H\u0014J\b\u00106\u001a\u00020,H\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u00058BX\u0002¢\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\u000b\u0010\u0007R\u001b\u0010\r\u001a\u00020\u00058BX\u0002¢\u0006\f\n\u0004\b\u000f\u0010\t\u001a\u0004\b\u000e\u0010\u0007R\u000e\u0010\u0010\u001a\u00020\u0011X\u000e¢\u0006\u0002\n\u0000R\u001d\u0010\u0012\u001a\u0004\u0018\u00010\u00138BX\u0002¢\u0006\f\n\u0004\b\u0016\u0010\t\u001a\u0004\b\u0014\u0010\u0015R\u000e\u0010\u0017\u001a\u00020\u0018X\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0019\u001a\u00020\u001a8BX\u0002¢\u0006\f\n\u0004\b\u001d\u0010\t\u001a\u0004\b\u001b\u0010\u001cR\u000e\u0010\u001e\u001a\u00020\u001fX\u0004¢\u0006\u0002\n\u0000R\u0011\u0010 \u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0007R\u001a\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001a0#X\u0004¢\u0006\u0002\n\u0000R\u001b\u0010$\u001a\u00020%8BX\u0002¢\u0006\f\n\u0004\b(\u0010\t\u001a\u0004\b&\u0010'¨\u00067"}, d2 = {"Lcom/tpln/mailbox/activity/LetterDetailActivity;", "Lcom/tpln/mailbox/activity/BaseLetterBoxActivity;", "Lcom/tpln/mailbox/databinding/LetterActivityDetailBinding;", "()V", "addresseeName", "", "getAddresseeName", "()Ljava/lang/String;", "addresseeName$delegate", "Lkotlin/Lazy;", "addresseeType", "getAddresseeType", "addresseeType$delegate", "heartTalkID", "getHeartTalkID", "heartTalkID$delegate", "isPreviewImage", "", "mGetParentListModel", "Lcom/tpln/mailbox/model/ContactBean;", "getMGetParentListModel", "()Lcom/tpln/mailbox/model/ContactBean;", "mGetParentListModel$delegate", "mOnClickListener", "Landroid/view/View$OnClickListener;", "pageTye", "", "getPageTye", "()I", "pageTye$delegate", "screenStatusListener", "Lcom/tpln/core/utils/ScreenStatusListener;", "sdCardDir", "getSdCardDir", "url2times", "", "viewModel", "Lcom/tpln/mailbox/viewmodel/MailBoxViewModel;", "getViewModel", "()Lcom/tpln/mailbox/viewmodel/MailBoxViewModel;", "viewModel$delegate", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "download", "", "letter", "Lcom/tpln/mailbox/model/LetterContent;", "getLayoutId", "init", "initData", "initObserve", "initView", "onDestroy", "onResume", "showExitDialog", "mailbox_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "信的内容，日有所思内容详情", path = "/letterbox/mail_detail")
/* compiled from: LetterDetailActivity.kt */
public final class LetterDetailActivity extends BaseLetterBoxActivity<LetterActivityDetailBinding> {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    @NotNull
    private final Lazy addresseeName$delegate;
    @NotNull
    private final Lazy addresseeType$delegate;
    @NotNull
    private final Lazy heartTalkID$delegate;
    private boolean isPreviewImage;
    @NotNull
    private final Lazy mGetParentListModel$delegate;
    @NotNull
    private final OnClickListener mOnClickListener;
    @NotNull
    private final Lazy pageTye$delegate;
    @NotNull
    private final ScreenStatusListener screenStatusListener;
    @NotNull
    private final String sdCardDir;
    @NotNull
    private final Map<String, Integer> url2times;
    @NotNull
    private final Lazy viewModel$delegate;

    public static /* synthetic */ void a(LetterDetailActivity letterDetailActivity, Success success) {
    }

    public static final /* synthetic */ void access$download(LetterDetailActivity letterDetailActivity, LetterContent letterContent) {
    }

    public static final /* synthetic */ void access$setPreviewImage$p(LetterDetailActivity letterDetailActivity, boolean z) {
    }

    public static /* synthetic */ void b(LetterDetailActivity letterDetailActivity, Error error) {
    }

    public static /* synthetic */ void c(LetterDetailActivity letterDetailActivity, View view) {
    }

    public static /* synthetic */ void d(LetterDetailActivity letterDetailActivity, View view) {
    }

    private final void download(LetterContent letterContent) {
    }

    private final String getAddresseeName() {
        return null;
    }

    private final String getAddresseeType() {
        return null;
    }

    private final String getHeartTalkID() {
        return null;
    }

    private final ContactBean getMGetParentListModel() {
        return null;
    }

    private final int getPageTye() {
        return 0;
    }

    private final MailBoxViewModel getViewModel() {
        return null;
    }

    /* renamed from: initObserve$lambda-3 */
    private static final void m373initObserve$lambda-3(LetterDetailActivity letterDetailActivity, Success success) {
    }

    /* renamed from: initObserve$lambda-4 */
    private static final void m374initObserve$lambda-4(LetterDetailActivity letterDetailActivity, Error error) {
    }

    @SensorsDataInstrumented
    /* renamed from: initView$lambda-6$lambda-5 */
    private static final void m375initView$lambda-6$lambda-5(LetterDetailActivity letterDetailActivity, View view) {
    }

    @SensorsDataInstrumented
    /* renamed from: mOnClickListener$lambda-7 */
    private static final void m376mOnClickListener$lambda-7(LetterDetailActivity letterDetailActivity, View view) {
    }

    private final void showExitDialog() {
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
    public final String getSdCardDir() {
        return null;
    }

    public final void init() {
    }

    public void initData() {
    }

    public void initObserve() {
    }

    public void initView() {
    }

    protected void onDestroy() {
    }

    protected void onResume() {
    }
}