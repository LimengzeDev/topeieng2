package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.qihoo360.i.IPluginManager;
import com.tpln.crashlib.crash.CrashListActivity;
import java.util.Map;

public class ARouter$$Group$$tplink implements IRouteGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("/tplink/crash/list", RouteMeta.build(RouteType.ACTIVITY, CrashListActivity.class, "/tplink/crash/list", "tplink", null, -1, IPluginManager.PROCESS_AUTO));
    }
}