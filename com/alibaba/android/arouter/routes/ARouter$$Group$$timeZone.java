package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.qihoo360.i.IPluginManager;
import com.tope365.readapp.logincomponent.ui.activity.TimeZoneListActivity;
import java.util.Map;

public class ARouter$$Group$$timeZone implements IRouteGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("/timeZone/list", RouteMeta.build(RouteType.ACTIVITY, TimeZoneListActivity.class, "/timezone/list", "timezone", null, -1, IPluginManager.PROCESS_AUTO));
    }
}