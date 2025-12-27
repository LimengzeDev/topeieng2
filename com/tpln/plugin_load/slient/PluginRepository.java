package com.tpln.plugin_load.slient;

import com.tpln.mvvm.repo.BaseRepository;
import com.tpln.network.entity.Result;
import com.tpln.plugin_load.bean.PluginBean;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u001f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH@ø\u0001\u0000¢\u0006\u0002\u0010\tJ%\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u000b0\u00052\u0006\u0010\f\u001a\u00020\bH@ø\u0001\u0000¢\u0006\u0002\u0010\t\u0002\u0004\n\u0002\b\u0019¨\u0006\r"}, d2 = {"Lcom/tpln/plugin_load/slient/PluginRepository;", "Lcom/tpln/mvvm/repo/BaseRepository;", "Lcom/tpln/plugin_load/slient/PluginApiService;", "()V", "getPluginByPackage", "Lcom/tpln/network/entity/Result;", "Lcom/tpln/plugin_load/bean/PluginBean;", "body", "Lokhttp3/RequestBody;", "(Lokhttp3/RequestBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPluginList", "", "requestBody", "plugin-load_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: PluginRepository.kt */
public final class PluginRepository extends BaseRepository<PluginApiService> {
    public PluginRepository() {
        super(PluginApiService.class);
    }

    @Nullable
    public final Object getPluginByPackage(@NotNull RequestBody requestBody, @NotNull Continuation<? super Result<PluginBean>> continuation) {
        return safeApiCall(new PluginRepository$getPluginByPackage$2(this, requestBody, null), continuation);
    }

    @Nullable
    public final Object getPluginList(@NotNull RequestBody requestBody, @NotNull Continuation<? super Result<? extends List<PluginBean>>> continuation) {
        return safeApiCall(new PluginRepository$getPluginByPackage$2(this, requestBody, null), continuation);
    }
}