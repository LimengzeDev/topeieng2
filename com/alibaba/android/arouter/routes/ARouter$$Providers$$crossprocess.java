package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IProviderGroup;
import com.qihoo360.i.IPluginManager;
import com.tpln.crossprocess.ClockProviderImpl;
import com.tpln.crossprocess.EyeProtectionProviderImpl;
import java.util.Map;

public class ARouter$$Providers$$crossprocess implements IProviderGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        RouteType routeType = RouteType.PROVIDER;
        map.put("com.tpln.crossprocess.ClockProvider", RouteMeta.build(routeType, ClockProviderImpl.class, "/tpprotection/clock/", "tpprotection", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("com.tpln.crossprocess.EyeProtectionProvider", RouteMeta.build(routeType, EyeProtectionProviderImpl.class, "/tpprotection/protection", "tpprotection", null, -1, IPluginManager.PROCESS_AUTO));
    }
}