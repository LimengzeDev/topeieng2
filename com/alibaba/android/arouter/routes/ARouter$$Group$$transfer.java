package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.qihoo360.i.IPluginManager;
import com.tpln.module.story.TransferSkipProviderImpl;
import java.util.Map;

public class ARouter$$Group$$transfer implements IRouteGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("/transfer/provider_skip/ProviderImpl", RouteMeta.build(RouteType.PROVIDER, TransferSkipProviderImpl.class, "/transfer/provider_skip/providerimpl", "transfer", null, -1, IPluginManager.PROCESS_AUTO));
    }
}