package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.qihoo360.i.IPluginManager;
import com.tpln.webview.WebViewLandscapeActivity;
import com.tpln.webview.WebViewPortraitActivity;
import java.util.Map;

public class ARouter$$Group$$web implements IRouteGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        RouteType routeType = RouteType.ACTIVITY;
        map.put("/web/landscape", RouteMeta.build(routeType, WebViewLandscapeActivity.class, "/web/landscape", "web", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/web/portrait", RouteMeta.build(routeType, WebViewPortraitActivity.class, "/web/portrait", "web", null, -1, IPluginManager.PROCESS_AUTO));
    }
}