package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.qihoo360.i.IPluginManager;
import com.tpln.tpetplistening.activity.EtpListenMacroListeningActivity;
import java.util.Map;

public class ARouter$$Group$$app implements IRouteGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("/app/macrolistening", RouteMeta.build(RouteType.ACTIVITY, EtpListenMacroListeningActivity.class, "/app/macrolistening", "app", null, -1, IPluginManager.PROCESS_AUTO));
    }
}