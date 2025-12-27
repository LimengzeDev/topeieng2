package com.tpln.plugin_load.slient;

import com.tpln.network.entity.BaseModel;
import com.tpln.plugin_load.bean.PluginBean;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.http.Body;
import retrofit2.http.POST;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0000\bf\u0018\u00002\u00020\u0001J!\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0007J'\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\t0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0007\u0002\u0004\n\u0002\b\u0019¨\u0006\n"}, d2 = {"Lcom/tpln/plugin_load/slient/PluginApiService;", "", "getPluginByPackage", "Lcom/tpln/network/entity/BaseModel;", "Lcom/tpln/plugin_load/bean/PluginBean;", "body", "Lokhttp3/RequestBody;", "(Lokhttp3/RequestBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPluginList", "", "plugin-load_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: PluginApiService.kt */
public interface PluginApiService {
    @POST("/tope-student-web/appHostPlugin/dependentVersionUpgrade")
    @Nullable
    Object getPluginByPackage(@NotNull @Body RequestBody requestBody, @NotNull Continuation<? super BaseModel<PluginBean>> continuation);

    @POST("tope-student-web/appHostPlugin/dependentVersionList")
    @Nullable
    Object getPluginList(@NotNull @Body RequestBody requestBody, @NotNull Continuation<? super BaseModel<List<PluginBean>>> continuation);
}