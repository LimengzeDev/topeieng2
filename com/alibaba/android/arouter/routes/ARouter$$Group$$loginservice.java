package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.qihoo360.i.IPluginManager;
import com.tope365.readapp.logincomponent.serviceimpl.LoginServiceImpl;
import java.util.Map;

public class ARouter$$Group$$loginservice implements IRouteGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("/loginservice/login", RouteMeta.build(RouteType.PROVIDER, LoginServiceImpl.class, "/loginservice/login", "loginservice", null, -1, IPluginManager.PROCESS_AUTO));
    }
}