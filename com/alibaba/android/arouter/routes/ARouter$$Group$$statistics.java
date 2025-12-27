package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.qihoo360.i.IPluginManager;
import com.tope365.readapp.maincomponent.serviceimpl.StatisticServiceImpl;
import java.util.Map;

public class ARouter$$Group$$statistics implements IRouteGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("/statistics/serviceimpl", RouteMeta.build(RouteType.PROVIDER, StatisticServiceImpl.class, "/statistics/serviceimpl", "statistics", null, -1, IPluginManager.PROCESS_AUTO));
    }
}