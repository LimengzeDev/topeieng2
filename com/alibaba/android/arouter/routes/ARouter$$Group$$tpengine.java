package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.qihoo360.i.IPluginManager;
import com.tpln.speech.providerImpl.SpeechServiceImpl;
import com.tpln.xsengine.providerImpl.XsServiceImpl;
import java.util.Map;

public class ARouter$$Group$$tpengine implements IRouteGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        RouteType routeType = RouteType.PROVIDER;
        map.put("/tpengine/engine", RouteMeta.build(routeType, XsServiceImpl.class, "/tpengine/engine", "tpengine", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/tpengine/speechEngine", RouteMeta.build(routeType, SpeechServiceImpl.class, "/tpengine/speechengine", "tpengine", null, -1, IPluginManager.PROCESS_AUTO));
    }
}