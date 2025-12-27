package com.tope365.readapp.skilllevel.en;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.View.OnClickListener;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.viewpager.widget.ViewPager.OnPageChangeListener;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.readapp.basecommon.observer.SynObserver.OnSynController;
import com.readapp.basecommonnet.interfaces.OnDismissListener;
import com.readapp.common.mvvm.base.BaseBlueTitleActivity;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tope365.readapp.skilllevel.en.EvaChooseTabAdapter.OnItemClickListener;
import com.tope365.readapp.skilllevel.en.EvaContent.ChooseBean;
import com.tpln.core.utils.mediaplayer.MediaPlayerUtil;
import com.tpln.refactor.databinding.ActivityEvaDetailChooseBinding;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010(\u001a\u00020)H\u0017J\b\u0010*\u001a\u00020)H\u0016J\u0012\u0010+\u001a\u00020)2\b\u0010,\u001a\u0004\u0018\u00010-H\u0014J\b\u0010.\u001a\u00020)H\u0014J\b\u0010/\u001a\u00020)H\u0014J\b\u00100\u001a\u00020)H\u0014J\u0010\u00101\u001a\u00020)2\b\u00102\u001a\u0004\u0018\u000103J\b\u00104\u001a\u00020)H\u0002J\b\u00105\u001a\u00020)H\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u00020\u000f8\u0002X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001d0\u001bX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010!X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u001cX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u0004\u0018\u00010&X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u001cX\u000e¢\u0006\u0002\n\u0000¨\u00066"}, d2 = {"Lcom/tope365/readapp/skilllevel/en/EvaDetailChooseActivity;", "Lcom/readapp/common/mvvm/base/BaseBlueTitleActivity;", "()V", "binding", "Lcom/tpln/refactor/databinding/ActivityEvaDetailChooseBinding;", "chooseDataList", "", "Lcom/tope365/readapp/skilllevel/en/EvaChooseData;", "dismissListener", "Lcom/readapp/basecommonnet/interfaces/OnDismissListener;", "evaContent", "Lcom/tope365/readapp/skilllevel/en/EvaContent;", "mAdapter", "Lcom/tope365/readapp/skilllevel/en/EvaChooseAdapter;", "mHandler", "Landroid/os/Handler;", "mLayoutManager", "Landroidx/recyclerview/widget/GridLayoutManager;", "mOnClickListener", "Landroid/view/View$OnClickListener;", "mOnItemClickListener", "Lcom/tope365/readapp/skilllevel/en/EvaChooseTabAdapter$OnItemClickListener;", "mOnPageChangeListener", "Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;", "mOnSynController", "Lcom/readapp/basecommon/observer/SynObserver$OnSynController;", "mapRight", "", "", "Lcom/tope365/readapp/skilllevel/en/EvaOption;", "mediaPlayerUtil", "Lcom/tpln/core/utils/mediaplayer/MediaPlayerUtil;", "popixjEvaFragment", "Lcom/tope365/readapp/skilllevel/en/PopixjEvaFragment;", "skillID", "studentPaperID", "", "tabAdapter", "Lcom/tope365/readapp/skilllevel/en/EvaChooseTabAdapter;", "type", "init", "", "onBackPressed", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "onPause", "onResume", "showPopixjEvaFragment", "evaUploadResult", "Lcom/tope365/readapp/skilllevel/en/PmPowerValueReviewModel;", "startEvaResultActivity", "toEvaluationResultActivity", "refactor_tclRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "美国功力值评测详情阅读理解选择题型", path = "/maincomponent/eva_detail_choice")
/* compiled from: EvaDetailChooseActivity.kt */
public final class EvaDetailChooseActivity extends BaseBlueTitleActivity {
    @Nullable
    private ActivityEvaDetailChooseBinding a;
    @Nullable
    private EvaChooseAdapter b;
    @Nullable
    private List<? extends EvaChooseData> c;
    @Nullable
    private GridLayoutManager d;
    @Nullable
    private EvaChooseTabAdapter e;
    @Nullable
    private EvaContent f;
    @NotNull
    private final Map<Integer, EvaOption> g;
    @Nullable
    private PopixjEvaFragment h;
    private long i;
    private int j;
    private int k;
    @NotNull
    private MediaPlayerUtil l;
    @NotNull
    @SuppressLint({"HandlerLeak"})
    private final Handler m;
    @NotNull
    private final OnPageChangeListener n;
    @NotNull
    private final OnClickListener o;
    @NotNull
    private final OnDismissListener p;
    @NotNull
    private final OnSynController q;
    @NotNull
    private final OnItemClickListener r;

    public static final /* synthetic */ void e(EvaDetailChooseActivity evaDetailChooseActivity, long j) {
    }

    public static final /* synthetic */ void f(EvaDetailChooseActivity evaDetailChooseActivity, int i) {
    }

    public static final /* synthetic */ void g(EvaDetailChooseActivity evaDetailChooseActivity) {
    }

    private static final void h(EvaDetailChooseActivity evaDetailChooseActivity) {
    }

    private static final void i(ChooseBean chooseBean) {
    }

    public static /* synthetic */ void j(EvaDetailChooseActivity evaDetailChooseActivity, int i, Object obj) {
    }

    public static /* synthetic */ void k(ChooseBean chooseBean) {
    }

    public static /* synthetic */ void l(EvaDetailChooseActivity evaDetailChooseActivity, View view) {
    }

    public static /* synthetic */ void m(EvaDetailChooseActivity evaDetailChooseActivity, int i, String str) {
    }

    public static /* synthetic */ void n(EvaDetailChooseActivity evaDetailChooseActivity) {
    }

    @SensorsDataInstrumented
    private static final void o(EvaDetailChooseActivity evaDetailChooseActivity, View view) {
    }

    private static final void p(EvaDetailChooseActivity evaDetailChooseActivity, int i, String str) {
    }

    private static final void q(EvaDetailChooseActivity evaDetailChooseActivity, int i, Object obj) {
    }

    private final void s() {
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
    private final void t() {
        /*
        r8 = this;
        return;	 Catch:{ Exception -> 0x0054 }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tope365.readapp.skilllevel.en.EvaDetailChooseActivity.t():void");
    }

    @SuppressLint({"SetTextI18n"})
    public void init() {
    }

    public void onBackPressed() {
    }

    protected void onCreate(@Nullable Bundle bundle) {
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
    protected void onDestroy() {
        /*
        r2 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tope365.readapp.skilllevel.en.EvaDetailChooseActivity.onDestroy():void");
    }

    protected void onPause() {
    }

    protected void onResume() {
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
    public final void r(@org.jetbrains.annotations.Nullable com.tope365.readapp.skilllevel.en.PmPowerValueReviewModel r3) {
        /*
        r2 = this;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tope365.readapp.skilllevel.en.EvaDetailChooseActivity.r(com.tope365.readapp.skilllevel.en.PmPowerValueReviewModel):void");
    }
}