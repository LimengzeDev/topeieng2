package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.qihoo360.i.IPluginManager;
import com.tpln.sprint.activity.SpurtLisWrtListenActivity;
import com.tpln.sprint.activity.SpurtLisWrtPreviewActivity;
import com.tpln.sprint.activity.SpurtLisWrtWriteActivity;
import java.util.Map;

public class ARouter$$Group$$listenwrit implements IRouteGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        RouteType routeType = RouteType.ACTIVITY;
        map.put("/listenwrit/listen", RouteMeta.build(routeType, SpurtLisWrtListenActivity.class, "/listenwrit/listen", "listenwrit", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/listenwrit/preview", RouteMeta.build(routeType, SpurtLisWrtPreviewActivity.class, "/listenwrit/preview", "listenwrit", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/listenwrit/write", RouteMeta.build(routeType, SpurtLisWrtWriteActivity.class, "/listenwrit/write", "listenwrit", null, -1, IPluginManager.PROCESS_AUTO));
    }
}