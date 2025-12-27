package com.tope365.readapp.maincomponent.cinema;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tope365.readapp.maincomponent.cinema.bean.FilmCategory;
import com.tope365.readapp.maincomponent.cinema.viewmodel.WeekendCinemaViewModel;
import com.tpln.mvvm.activity.UiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.refactor.databinding.ActivityWeekendCinemaBinding;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\n\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u0006H\u0016J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\u0016\u0010\u001c\u001a\u00020\u001b2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0002J\b\u0010 \u001a\u00020\u001bH\u0016J\u001e\u0010!\u001a\u00020\u001b2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0006\u0010\"\u001a\u00020#H\u0002J\b\u0010$\u001a\u00020\u001bH\u0016J\b\u0010%\u001a\u00020\u001bH\u0014J\u0010\u0010&\u001a\u00020\u001b2\u0006\u0010'\u001a\u00020\u0006H\u0002R\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\tX\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0011\u001a\u00020\u00128FX\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014¨\u0006("}, d2 = {"Lcom/tope365/readapp/maincomponent/cinema/WeekendCinemaActivity;", "Lcom/tpln/mvvm/activity/UiStateActivity;", "Lcom/tpln/refactor/databinding/ActivityWeekendCinemaBinding;", "()V", "drawables", "", "", "[Ljava/lang/Integer;", "icons", "", "Landroid/widget/ImageView;", "onPageChangeCallback", "Landroidx/viewpager2/widget/ViewPager2$OnPageChangeCallback;", "selectIcon", "selectTitle", "Landroid/widget/TextView;", "titles", "viewModel", "Lcom/tope365/readapp/maincomponent/cinema/viewmodel/WeekendCinemaViewModel;", "getViewModel", "()Lcom/tope365/readapp/maincomponent/cinema/viewmodel/WeekendCinemaViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "getLayoutId", "initData", "", "initIcons", "it", "", "Lcom/tope365/readapp/maincomponent/cinema/bean/FilmCategory;", "initObserve", "initTitles", "left", "", "initView", "onDestroy", "selectItem", "index", "refactor_tclRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "周末影院", path = "/maincomponent/weekendcinema")
/* compiled from: WeekendCinemaActivity.kt */
public final class WeekendCinemaActivity extends UiStateActivity<ActivityWeekendCinemaBinding> {
    @NotNull
    private final Lazy a;
    @NotNull
    private final Integer[] b;
    @NotNull
    private final List<ImageView> c;
    @Nullable
    private ImageView d;
    @Nullable
    private OnPageChangeCallback e;
    @NotNull
    private final List<TextView> f;
    @Nullable
    private TextView g;

    public static final /* synthetic */ void d(WeekendCinemaActivity weekendCinemaActivity, List list) {
    }

    public static final /* synthetic */ void e(WeekendCinemaActivity weekendCinemaActivity, List list, float f) {
    }

    public static final /* synthetic */ void f(WeekendCinemaActivity weekendCinemaActivity, int i) {
    }

    public static final /* synthetic */ void g(WeekendCinemaActivity weekendCinemaActivity, OnPageChangeCallback onPageChangeCallback) {
    }

    private final void i(List<FilmCategory> list) {
    }

    private final void j(List<FilmCategory> list, float f) {
    }

    @SensorsDataInstrumented
    private static final void k(WeekendCinemaActivity weekendCinemaActivity, int i, View view) {
    }

    @SensorsDataInstrumented
    private static final void l(View view) {
    }

    @SensorsDataInstrumented
    private static final void m(View view) {
    }

    @SensorsDataInstrumented
    private static final void n(WeekendCinemaActivity weekendCinemaActivity, View view) {
    }

    public static /* synthetic */ void o(View view) {
    }

    public static /* synthetic */ void p(WeekendCinemaActivity weekendCinemaActivity, View view) {
    }

    public static /* synthetic */ void q(WeekendCinemaActivity weekendCinemaActivity, int i, View view) {
    }

    public static /* synthetic */ void r(View view) {
    }

    private final void selectItem(int i) {
    }

    @Nullable
    public BaseViewModel bindVm() {
        return null;
    }

    public int getLayoutId() {
        return 0;
    }

    @NotNull
    public final WeekendCinemaViewModel h() {
        return null;
    }

    public void initData() {
    }

    public void initObserve() {
    }

    public void initView() {
    }

    protected void onDestroy() {
    }
}