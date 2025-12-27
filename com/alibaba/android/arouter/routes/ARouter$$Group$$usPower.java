package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.qihoo360.i.IPluginManager;
import com.tpln.usPower.activity.USPowerLevelListActivity;
import java.util.Map;

public class ARouter$$Group$$usPower implements IRouteGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("/usPower/leveList", RouteMeta.build(RouteType.ACTIVITY, USPowerLevelListActivity.class, "/uspower/levelist", "uspower", null, -1, IPluginManager.PROCESS_AUTO));
    }
}