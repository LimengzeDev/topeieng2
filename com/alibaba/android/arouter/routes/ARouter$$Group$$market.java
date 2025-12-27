package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.qihoo360.i.IPluginManager;
import com.tope365.readapp.applicationmarket.view.activity.MarketMainActivity;
import java.util.Map;

public class ARouter$$Group$$market implements IRouteGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("/market/home", RouteMeta.build(RouteType.ACTIVITY, MarketMainActivity.class, "/market/home", "market", null, -1, IPluginManager.PROCESS_AUTO));
    }
}