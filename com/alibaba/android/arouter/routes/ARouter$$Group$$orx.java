package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.qihoo360.i.IPluginManager;
import com.tpln.orx.operating.OperatingActivitiesActivity;
import com.tpln.orx.operating.OperatingH5Activity;
import com.tpln.orx.race.RaceEntranceActivity;
import com.tpln.orx.race.RaceH5HelperActivity;
import java.util.Map;

public class ARouter$$Group$$orx implements IRouteGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        RouteType routeType = RouteType.ACTIVITY;
        map.put("/orx/operating/activities_list", RouteMeta.build(routeType, OperatingActivitiesActivity.class, "/orx/operating/activities_list", "orx", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/orx/operating/h5", RouteMeta.build(routeType, OperatingH5Activity.class, "/orx/operating/h5", "orx", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/orx/race/entrance", RouteMeta.build(routeType, RaceEntranceActivity.class, "/orx/race/entrance", "orx", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/orx/race/h5helper", RouteMeta.build(routeType, RaceH5HelperActivity.class, "/orx/race/h5helper", "orx", null, -1, IPluginManager.PROCESS_AUTO));
    }
}