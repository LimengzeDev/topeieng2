package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.qihoo360.i.IPluginManager;
import com.tope365.readapp.componentservice.AppControlImpl;
import java.util.Map;

public class ARouter$$Group$$appc implements IRouteGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("/appc/open", RouteMeta.build(RouteType.PROVIDER, AppControlImpl.class, "/appc/open", "appc", null, -1, IPluginManager.PROCESS_AUTO));
    }
}