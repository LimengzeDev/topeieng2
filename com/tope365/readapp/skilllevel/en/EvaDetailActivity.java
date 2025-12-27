package com.tope365.readapp.skilllevel.en;

import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.View.OnClickListener;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.readapp.basecommon.observer.SynObserver.OnSynController;
import com.readapp.basecommonnet.interfaces.OnDismissListener;
import com.readapp.common.mvvm.base.BaseBlueTitleActivity;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tope365.readapp.skilllevel.en.EvaContent.QuestionAndAnswerBean.QuestionListBean;
import com.tpln.core.utils.mediaplayer.MediaPlayerUtil;
import com.tpln.refactor.databinding.ActivityEvaDetailBinding;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 Y2\u00020\u0001:\u0001YB\u0005¢\u0006\u0002\u0010\u0002J\u0006\u00107\u001a\u000208J\u0012\u00109\u001a\u0002082\b\b\u0002\u0010:\u001a\u00020\fH\u0002J\u001a\u0010;\u001a\u0002082\b\u0010<\u001a\u0004\u0018\u00010\u001f2\u0006\u0010:\u001a\u00020\fH\u0002J\u001a\u0010=\u001a\u0002082\b\u0010<\u001a\u0004\u0018\u00010\u001f2\u0006\u0010:\u001a\u00020\fH\u0002J\b\u0010>\u001a\u000208H\u0002J\b\u0010?\u001a\u000208H\u0016J\b\u0010@\u001a\u000208H\u0002J\b\u0010A\u001a\u000208H\u0002J\u0010\u0010B\u001a\u00020\f2\u0006\u0010<\u001a\u00020\u001fH\u0002J\u0016\u0010C\u001a\u0002082\f\u0010D\u001a\b\u0012\u0004\u0012\u00020\u001f01H\u0002J\b\u0010E\u001a\u000208H\u0016J\u0012\u0010F\u001a\u0002082\b\u0010G\u001a\u0004\u0018\u00010HH\u0014J\b\u0010I\u001a\u000208H\u0014J\b\u0010J\u001a\u000208H\u0014J\b\u0010K\u001a\u000208H\u0014J\b\u0010L\u001a\u000208H\u0002J\b\u0010M\u001a\u000208H\u0002J\b\u0010N\u001a\u000208H\u0002J\b\u0010O\u001a\u000208H\u0002J\u0010\u0010P\u001a\u0002082\b\u0010Q\u001a\u0004\u0018\u00010RJ\u0010\u0010S\u001a\u0002082\b\u0010T\u001a\u0004\u0018\u00010&J\b\u0010U\u001a\u000208H\u0002J\u0010\u0010V\u001a\u0002082\u0006\u0010#\u001a\u00020$H\u0002J\b\u0010W\u001a\u000208H\u0002J\b\u0010X\u001a\u000208H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\u00020\f8BX\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f0\u001dX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u001eX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010$X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u0004\u0018\u00010&X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010'\u001a\u0004\u0018\u00010(X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010)\u001a\u0004\u0018\u00010*X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u001eX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u001eX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u001eX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u001eX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u001eX\u000e¢\u0006\u0002\n\u0000R\u0016\u00100\u001a\n\u0012\u0004\u0012\u000202\u0018\u000101X\u000e¢\u0006\u0002\n\u0000R\u0010\u00103\u001a\u0004\u0018\u00010$X\u000e¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u001eX\u000e¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u0011X\u000e¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u001eX\u000e¢\u0006\u0002\n\u0000¨\u0006Z"}, d2 = {"Lcom/tope365/readapp/skilllevel/en/EvaDetailActivity;", "Lcom/readapp/common/mvvm/base/BaseBlueTitleActivity;", "()V", "ID_VOLUME", "", "binding", "Lcom/tpln/refactor/databinding/ActivityEvaDetailBinding;", "dismissListener", "Lcom/readapp/basecommonnet/interfaces/OnDismissListener;", "guideDetail0Fragment", "Lcom/tope365/readapp/skilllevel/en/EvaGuideDetail0Fragment;", "isHasPop", "", "isReading", "()Z", "isTest", "luyinStartTime", "", "mAdapter", "Lcom/tope365/readapp/skilllevel/en/EvaPagerFragmentAdapter;", "mEvaContent", "Lcom/tope365/readapp/skilllevel/en/EvaContent;", "mHandler", "Landroid/os/Handler;", "mOnClickListener", "Landroid/view/View$OnClickListener;", "mOnSynController", "Lcom/readapp/basecommon/observer/SynObserver$OnSynController;", "mapCache", "", "", "Lcom/tope365/readapp/skilllevel/en/EvaAction;", "mediaPlayerUtil", "Lcom/tpln/core/utils/mediaplayer/MediaPlayerUtil;", "minQaScore", "pageType", "", "paperInfo", "Lcom/tope365/readapp/skilllevel/en/PmPowerValueReviewModel;", "popixjEvaFragment", "Lcom/tope365/readapp/skilllevel/en/PopixjEvaFragment;", "popixjFragment", "Lcom/tope365/readapp/skilllevel/en/PopixjFragment;", "position", "qaFirstScore", "qaIndex", "qaSecondScore", "qaTotalScore", "questionList", "", "Lcom/tope365/readapp/skilllevel/en/EvaContent$QuestionAndAnswerBean$QuestionListBean;", "reviewMsg", "skillID", "studentPaperID", "type", "dissMedia", "", "excuteEvaAction", "isContinue", "excuteEvaActionAudio", "evaAction", "excuteEvaActionRecord", "exit", "init", "initData", "initView", "isNeedLoadFrag", "loadAll", "mDatas", "onBackPressed", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "onPause", "onResume", "release", "releaseSentFile", "requestUpload", "showGuideDetail0", "showIxjFragment", "popInfo", "Lcom/tope365/readapp/skilllevel/en/PopInfo;", "showPopixjEvaFragment", "evaUploadResult", "startChooseActivity", "startEvaDetailActivity", "startEvaResultActivity", "stopXsEngine", "Companion", "refactor_tclRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "美国功力值评测详情入口", path = "/maincomponent/evadetail")
/* compiled from: EvaDetailActivity.kt */
public final class EvaDetailActivity extends BaseBlueTitleActivity {
    @NotNull
    private final OnClickListener A;
    @NotNull
    private final OnSynController B;
    @NotNull
    private final OnDismissListener C;
    @Nullable
    private ActivityEvaDetailBinding a;
    @NotNull
    private final Map<Integer, EvaAction> b;
    @Nullable
    private EvaPagerFragmentAdapter c;
    private int d;
    @Nullable
    private String e;
    private int f;
    @Nullable
    private List<? extends QuestionListBean> g;
    @Nullable
    private PopixjFragment h;
    private int i;
    private int j;
    @Nullable
    private EvaContent k;
    @Nullable
    private PopixjEvaFragment l;
    private int m;
    private boolean n;
    private long o;
    @Nullable
    private EvaGuideDetail0Fragment p;
    private int q;
    @Nullable
    private PmPowerValueReviewModel r;
    @Nullable
    private String s;
    private long t;
    @NotNull
    private MediaPlayerUtil u;
    private int v;
    private boolean w;
    private int x;
    @NotNull
    private final int[] y;
    @NotNull
    private final Handler z;

    public static final /* synthetic */ void A(EvaDetailActivity evaDetailActivity, int i) {
    }

    public static final /* synthetic */ void B(EvaDetailActivity evaDetailActivity, int i) {
    }

    public static final /* synthetic */ void C(EvaDetailActivity evaDetailActivity, int i) {
    }

    public static final /* synthetic */ void D(EvaDetailActivity evaDetailActivity, long j) {
    }

    public static final /* synthetic */ void E(EvaDetailActivity evaDetailActivity) {
    }

    public static final /* synthetic */ void F(EvaDetailActivity evaDetailActivity, String str) {
    }

    public static final /* synthetic */ void G(EvaDetailActivity evaDetailActivity) {
    }

    private static final void H(EvaDetailActivity evaDetailActivity) {
    }

    private final void I(boolean z) {
    }

    static /* synthetic */ void J(EvaDetailActivity evaDetailActivity, boolean z, int i, Object obj) {
    }

    private final void K(EvaAction evaAction, boolean z) {
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:1:0x0001
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.modifyBlocksTree(Unknown Source:82)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.processBlocksTree(Unknown Source:19)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.visit(Unknown Source:7)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:9)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:41)
        	at jadx.core.ProcessClass.process(Unknown Source:54)
        	at jadx.core.ProcessClass.processDependencies(Unknown Source:22)
        	at jadx.core.ProcessClass.process(Unknown Source:68)
        	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
        	at jadx.api.JavaClass.decompile(Unknown Source:19)
        */
    private final void L(com.tope365.readapp.skilllevel.en.EvaAction r11, boolean r12) {
        /*
        r10 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tope365.readapp.skilllevel.en.EvaDetailActivity.L(com.tope365.readapp.skilllevel.en.EvaAction, boolean):void");
    }

    private static final void M(EvaDetailActivity evaDetailActivity) {
    }

    private final boolean N(EvaAction evaAction) {
        return false;
    }

    private final boolean O() {
        return false;
    }

    public static /* synthetic */ void P(EvaDetailActivity evaDetailActivity, EvaGuideDetail0Fragment evaGuideDetail0Fragment) {
    }

    public static /* synthetic */ void Q(EvaDetailActivity evaDetailActivity) {
    }

    public static /* synthetic */ void R(EvaDetailActivity evaDetailActivity, int i, Object obj) {
    }

    public static /* synthetic */ void S(EvaDetailActivity evaDetailActivity) {
    }

    public static /* synthetic */ void T(EvaDetailActivity evaDetailActivity, View view) {
    }

    @SensorsDataInstrumented
    private static final void U(EvaDetailActivity evaDetailActivity, View view) {
    }

    private static final void V(EvaDetailActivity evaDetailActivity, int i, Object obj) {
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:2:0x0001
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.modifyBlocksTree(Unknown Source:82)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.processBlocksTree(Unknown Source:19)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.visit(Unknown Source:7)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:9)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:41)
        	at jadx.core.ProcessClass.process(Unknown Source:54)
        	at jadx.core.ProcessClass.processDependencies(Unknown Source:22)
        	at jadx.core.ProcessClass.process(Unknown Source:68)
        	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
        	at jadx.api.JavaClass.decompile(Unknown Source:19)
        */
    private final void W() {
        /*
        r3 = this;
        return;	 Catch:{ Exception -> 0x0021 }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tope365.readapp.skilllevel.en.EvaDetailActivity.W():void");
    }

    private final void X() {
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:1:0x0001
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.modifyBlocksTree(Unknown Source:82)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.processBlocksTree(Unknown Source:19)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.visit(Unknown Source:7)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:9)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:41)
        	at jadx.core.ProcessClass.process(Unknown Source:54)
        	at jadx.core.ProcessClass.processDependencies(Unknown Source:22)
        	at jadx.core.ProcessClass.process(Unknown Source:68)
        	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
        	at jadx.api.JavaClass.decompile(Unknown Source:19)
        */
    private final void Y() {
        /*
        r3 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tope365.readapp.skilllevel.en.EvaDetailActivity.Y():void");
    }

    private static final void Z(EvaDetailActivity evaDetailActivity, EvaGuideDetail0Fragment evaGuideDetail0Fragment) {
    }

    public static final /* synthetic */ void a(EvaDetailActivity evaDetailActivity, boolean z) {
    }

    public static final /* synthetic */ void b(EvaDetailActivity evaDetailActivity) {
    }

    /*  JADX ERROR: IndexOutOfBoundsException in pass: MethodInlineVisitor
        java.lang.IndexOutOfBoundsException: Index: 0, Size: 0
        	at java.util.ArrayList.get(ArrayList.java:437)
        	at jadx.core.dex.visitors.MethodInlineVisitor.inlineMth(Unknown Source:26)
        	at jadx.core.dex.visitors.MethodInlineVisitor.visit(Unknown Source:67)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:9)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:41)
        	at jadx.core.ProcessClass.process(Unknown Source:54)
        	at jadx.core.ProcessClass.processDependencies(Unknown Source:22)
        	at jadx.core.ProcessClass.process(Unknown Source:68)
        	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
        	at jadx.api.JavaClass.decompile(Unknown Source:19)
        */
    public static final /* synthetic */ void c(com.tope365.readapp.skilllevel.en.EvaDetailActivity r0) {
        /*
        r0 = 0;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tope365.readapp.skilllevel.en.EvaDetailActivity.c(com.tope365.readapp.skilllevel.en.EvaDetailActivity):void");
    }

    private final void c0() {
    }

    /*  JADX ERROR: IndexOutOfBoundsException in pass: MethodInlineVisitor
        java.lang.IndexOutOfBoundsException: Index: 0, Size: 0
        	at java.util.ArrayList.get(ArrayList.java:437)
        	at jadx.core.dex.visitors.MethodInlineVisitor.inlineMth(Unknown Source:26)
        	at jadx.core.dex.visitors.MethodInlineVisitor.visit(Unknown Source:67)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:9)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:41)
        	at jadx.core.ProcessClass.process(Unknown Source:54)
        	at jadx.core.ProcessClass.processDependencies(Unknown Source:22)
        	at jadx.core.ProcessClass.process(Unknown Source:68)
        	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
        	at jadx.api.JavaClass.decompile(Unknown Source:19)
        */
    public static final /* synthetic */ void d(com.tope365.readapp.skilllevel.en.EvaDetailActivity r0) {
        /*
        r0 = 0;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tope365.readapp.skilllevel.en.EvaDetailActivity.d(com.tope365.readapp.skilllevel.en.EvaDetailActivity):void");
    }

    private final void d0(String str) {
    }

    /*  JADX ERROR: IndexOutOfBoundsException in pass: MethodInlineVisitor
        java.lang.IndexOutOfBoundsException: Index: 0, Size: 0
        	at java.util.ArrayList.get(ArrayList.java:437)
        	at jadx.core.dex.visitors.MethodInlineVisitor.inlineMth(Unknown Source:26)
        	at jadx.core.dex.visitors.MethodInlineVisitor.visit(Unknown Source:67)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:9)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:41)
        	at jadx.core.ProcessClass.process(Unknown Source:54)
        	at jadx.core.ProcessClass.processDependencies(Unknown Source:22)
        	at jadx.core.ProcessClass.process(Unknown Source:68)
        	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
        	at jadx.api.JavaClass.decompile(Unknown Source:19)
        */
    public static final /* synthetic */ void e(com.tope365.readapp.skilllevel.en.EvaDetailActivity r2) {
        /*
        r0 = 0;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tope365.readapp.skilllevel.en.EvaDetailActivity.e(com.tope365.readapp.skilllevel.en.EvaDetailActivity):void");
    }

    private final void e0() {
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:1:0x0001
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.modifyBlocksTree(Unknown Source:82)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.processBlocksTree(Unknown Source:19)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.visit(Unknown Source:7)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:9)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:41)
        	at jadx.core.ProcessClass.process(Unknown Source:54)
        	at jadx.core.ProcessClass.processDependencies(Unknown Source:22)
        	at jadx.core.ProcessClass.process(Unknown Source:68)
        	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
        	at jadx.api.JavaClass.decompile(Unknown Source:19)
        */
    private final void exit() {
        /*
        r4 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tope365.readapp.skilllevel.en.EvaDetailActivity.exit():void");
    }

    private final void f0() {
    }

    /*  JADX ERROR: IndexOutOfBoundsException in pass: MethodInlineVisitor
        java.lang.IndexOutOfBoundsException: Index: 0, Size: 0
        	at java.util.ArrayList.get(ArrayList.java:437)
        	at jadx.core.dex.visitors.MethodInlineVisitor.inlineMth(Unknown Source:26)
        	at jadx.core.dex.visitors.MethodInlineVisitor.visit(Unknown Source:67)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:9)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:41)
        	at jadx.core.ProcessClass.process(Unknown Source:54)
        	at jadx.core.ProcessClass.processDependencies(Unknown Source:22)
        	at jadx.core.ProcessClass.process(Unknown Source:68)
        	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
        	at jadx.api.JavaClass.decompile(Unknown Source:19)
        */
    public static final /* synthetic */ void g(com.tope365.readapp.skilllevel.en.EvaDetailActivity r0) {
        /*
        r0 = 0;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tope365.readapp.skilllevel.en.EvaDetailActivity.g(com.tope365.readapp.skilllevel.en.EvaDetailActivity):void");
    }

    /*  JADX ERROR: IndexOutOfBoundsException in pass: MethodInlineVisitor
        java.lang.IndexOutOfBoundsException: Index: 0, Size: 0
        	at java.util.ArrayList.get(ArrayList.java:437)
        	at jadx.core.dex.visitors.MethodInlineVisitor.inlineMth(Unknown Source:26)
        	at jadx.core.dex.visitors.MethodInlineVisitor.visit(Unknown Source:67)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:9)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:41)
        	at jadx.core.ProcessClass.process(Unknown Source:54)
        	at jadx.core.ProcessClass.processDependencies(Unknown Source:22)
        	at jadx.core.ProcessClass.process(Unknown Source:68)
        	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
        	at jadx.api.JavaClass.decompile(Unknown Source:19)
        */
    public static final /* synthetic */ void h(com.tope365.readapp.skilllevel.en.EvaDetailActivity r0) {
        /*
        r0 = 0;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tope365.readapp.skilllevel.en.EvaDetailActivity.h(com.tope365.readapp.skilllevel.en.EvaDetailActivity):void");
    }

    private final void initData() {
    }

    private final void initView() {
    }

    private final void loadAll(List<? extends EvaAction> list) {
    }

    private final void release() {
    }

    public static final /* synthetic */ void t(EvaDetailActivity evaDetailActivity) {
    }

    public static final /* synthetic */ void v(EvaDetailActivity evaDetailActivity, List list) {
    }

    public static final /* synthetic */ void w(EvaDetailActivity evaDetailActivity) {
    }

    public static final /* synthetic */ void x(EvaDetailActivity evaDetailActivity, boolean z) {
    }

    public static final /* synthetic */ void y(EvaDetailActivity evaDetailActivity, int i) {
    }

    public static final /* synthetic */ void z(EvaDetailActivity evaDetailActivity, int i) {
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:1:0x0001
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.modifyBlocksTree(Unknown Source:82)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.processBlocksTree(Unknown Source:19)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.visit(Unknown Source:7)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:9)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:41)
        	at jadx.core.ProcessClass.process(Unknown Source:54)
        	at jadx.core.ProcessClass.processDependencies(Unknown Source:22)
        	at jadx.core.ProcessClass.process(Unknown Source:68)
        	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
        	at jadx.api.JavaClass.decompile(Unknown Source:19)
        */
    public final void a0(@org.jetbrains.annotations.Nullable com.tope365.readapp.skilllevel.en.PopInfo r3) {
        /*
        r2 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tope365.readapp.skilllevel.en.EvaDetailActivity.a0(com.tope365.readapp.skilllevel.en.PopInfo):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:1:0x0001
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.modifyBlocksTree(Unknown Source:82)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.processBlocksTree(Unknown Source:19)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.visit(Unknown Source:7)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:9)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:41)
        	at jadx.core.ProcessClass.process(Unknown Source:54)
        	at jadx.core.ProcessClass.processDependencies(Unknown Source:22)
        	at jadx.core.ProcessClass.process(Unknown Source:68)
        	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
        	at jadx.api.JavaClass.decompile(Unknown Source:19)
        */
    public final void b0(@org.jetbrains.annotations.Nullable com.tope365.readapp.skilllevel.en.PmPowerValueReviewModel r3) {
        /*
        r2 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tope365.readapp.skilllevel.en.EvaDetailActivity.b0(com.tope365.readapp.skilllevel.en.PmPowerValueReviewModel):void");
    }

    public final void dissMedia() {
    }

    public void init() {
    }

    public void onBackPressed() {
    }

    protected void onCreate(@Nullable Bundle bundle) {
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:2:0x0001
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.modifyBlocksTree(Unknown Source:82)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.processBlocksTree(Unknown Source:19)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.visit(Unknown Source:7)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:9)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:41)
        	at jadx.core.ProcessClass.process(Unknown Source:54)
        	at jadx.core.ProcessClass.processDependencies(Unknown Source:22)
        	at jadx.core.ProcessClass.process(Unknown Source:68)
        	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
        	at jadx.api.JavaClass.decompile(Unknown Source:19)
        */
    protected void onDestroy() {
        /*
        r2 = this;
        return;	 Catch:{ Exception -> 0x0025 }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tope365.readapp.skilllevel.en.EvaDetailActivity.onDestroy():void");
    }

    protected void onPause() {
    }

    protected void onResume() {
    }
}