package com.tpln.plugin_load.slient;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.qihoo360.replugin.RePlugin;
import com.qihoo360.replugin.utils.ReflectUtils;
import com.tpln.core.storage.TPSKV;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.network.entity.Result;
import com.tpln.plugin_load.R;
import com.tpln.plugin_load.bean.PluginBean;
import com.tpln.plugin_load.fragment.PluginLoadFragment;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\b\u0002\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\"\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\nJ\u0012\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\rJ\"\u0010\u0010\u001a\u00020\u00062\u001a\u0010\u0011\u001a\u0016\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0013\u0012\u0004\u0012\u00020\u00060\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/tpln/plugin_load/slient/PluginViewModel;", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "repository", "Lcom/tpln/plugin_load/slient/PluginRepository;", "(Lcom/tpln/plugin_load/slient/PluginRepository;)V", "getPluginByPackage", "", "pluginPackage", "", "showLoadingByDialog", "", "isShowLoading", "getPluginInfo", "Landroidx/lifecycle/LiveData;", "Lcom/tpln/network/entity/Result;", "Lcom/tpln/plugin_load/bean/PluginBean;", "getPluginList", "back", "Lkotlin/Function1;", "", "Companion", "plugin-load_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: PluginViewModel.kt */
public final class PluginViewModel extends BaseViewModel {
    @NotNull
    public static final Companion Companion = new com.tpln.plugin_load.fragment.PluginLoadFragment.Companion();
    @NotNull
    public static final String GET_PLUGIN_INFO = "GET_PLUGIN_INFO";
    @NotNull
    private final PluginRepository repository;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/tpln/plugin_load/slient/PluginViewModel$Companion;", "", "()V", "GET_PLUGIN_INFO", "", "plugin-load_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* compiled from: PluginViewModel.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final void getPluginByPackage(@NotNull String str, boolean z, boolean z2) {
        ReflectUtils.g(str, PluginLoadFragment.PLUGINPACKAGE);
        TPSKV tpskv = TPSKV.INSTANCE;
        String productType = tpskv.getProductType();
        Integer valueOf = Integer.valueOf(R.string.dialog_loading_tips);
        r7 = new Pair[8];
        Integer valueOf2 = Integer.valueOf(1);
        r7[0] = TuplesKt.a("appId", valueOf2);
        r7[1] = TuplesKt.a("userId", tpskv.getStudentId());
        r7[2] = TuplesKt.a("schoolId", tpskv.getSchoolId());
        r7[3] = TuplesKt.a("versionCode", Integer.valueOf(RePlugin.getPluginVersion(str)));
        r7[4] = TuplesKt.a("packageName", str);
        r7[5] = TuplesKt.a("hostAppId", valueOf2);
        r7[6] = TuplesKt.a("hostVersionType", productType);
        r7[7] = TuplesKt.a("hostVersionCode", Integer.valueOf(AppManagerKt.getTPVersionCode()));
        execute(valueOf, z, z2, r7, new PluginViewModel$getPluginByPackage$1(this, null));
    }

    public final void getPluginList(@NotNull Function1<? super List<PluginBean>, Unit> function1) {
        ReflectUtils.g(function1, "back");
        TPSKV tpskv = TPSKV.INSTANCE;
        String productType = tpskv.getProductType();
        r7 = new Pair[7];
        Integer valueOf = Integer.valueOf(1);
        r7[0] = TuplesKt.a("appId", valueOf);
        r7[1] = TuplesKt.a("userId", tpskv.getStudentId());
        r7[2] = TuplesKt.a("countryCode", tpskv.getCountryCode());
        r7[3] = TuplesKt.a("productPower", productType);
        r7[4] = TuplesKt.a("hostAppId", valueOf);
        r7[5] = TuplesKt.a("hostVersionType", productType);
        r7[6] = TuplesKt.a("hostVersionCode", Integer.valueOf(AppManagerKt.getTPVersionCode()));
        BaseViewModel.execute$default(this, null, false, false, r7, new PluginViewModel$getPluginList$1(this, function1, null), 3, null);
    }

    @NotNull
    public final LiveData<Result<PluginBean>> getPluginInfo() {
        HashMap mData = getMData();
        String str = GET_PLUGIN_INFO;
        if (mData.get(str) != null) {
            getMData().remove(str);
        }
        MutableLiveData mutableLiveData = new MutableLiveData();
        getMData().put(str, mutableLiveData);
        return mutableLiveData;
    }

    public PluginViewModel(@NotNull PluginRepository pluginRepository) {
        ReflectUtils.g(pluginRepository, "repository");
        this.repository = pluginRepository;
    }

    public /* synthetic */ PluginViewModel(PluginRepository pluginRepository, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            pluginRepository = new PluginRepository();
        }
        this(pluginRepository);
    }

    public static /* synthetic */ void getPluginByPackage$default(PluginViewModel pluginViewModel, String str, boolean z, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        if ((i & 4) != 0) {
            z2 = true;
        }
        pluginViewModel.getPluginByPackage(str, z, z2);
    }

    public PluginViewModel() {
        this(null, 1, null);
    }
}