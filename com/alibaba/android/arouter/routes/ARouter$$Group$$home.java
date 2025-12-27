package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.qihoo360.i.IPluginManager;
import com.tpln.module.login.HomeProviderImpl;
import java.util.Map;

public class ARouter$$Group$$home implements IRouteGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("/home/homeProviderImpl", RouteMeta.build(RouteType.PROVIDER, HomeProviderImpl.class, "/home/homeproviderimpl", "home", null, -1, IPluginManager.PROCESS_AUTO));
    }
}