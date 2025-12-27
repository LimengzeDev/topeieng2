package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.qihoo360.i.IPluginManager;
import com.tpln.tpetplistening.EtpListeningMainActivity;
import com.tpln.tpetplistening.activity.AdvancedRetellingActivity;
import java.util.Map;

public class ARouter$$Group$$ETPListen implements IRouteGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        RouteType routeType = RouteType.ACTIVITY;
        map.put("/ETPListen/advanced_retelling", RouteMeta.build(routeType, AdvancedRetellingActivity.class, "/etplisten/advanced_retelling", "etplisten", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/ETPListen/main", RouteMeta.build(routeType, EtpListeningMainActivity.class, "/etplisten/main", "etplisten", null, -1, IPluginManager.PROCESS_AUTO));
    }
}