package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IProviderGroup;
import com.qihoo360.i.IPluginManager;
import com.tpln.speech.providerImpl.SpeechServiceImpl;
import com.tpln.xsengine.providerImpl.XsServiceImpl;
import java.util.Map;

public class ARouter$$Providers$$xsengine implements IProviderGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        RouteType routeType = RouteType.PROVIDER;
        map.put("com.tpln.core.router.provider.IXsProvider", RouteMeta.build(routeType, XsServiceImpl.class, "/tpengine/engine", "tpengine", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("com.tpln.core.router.provider.ISpeechProvider", RouteMeta.build(routeType, SpeechServiceImpl.class, "/tpengine/speechEngine", "tpengine", null, -1, IPluginManager.PROCESS_AUTO));
    }
}