package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.qihoo360.i.IPluginManager;
import com.readapp.its.fragment.ItsFragmentKt;
import java.util.Map;

public class ARouter$$Group$$its implements IRouteGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("/its/entrance1", RouteMeta.build(RouteType.FRAGMENT, ItsFragmentKt.class, "/its/entrance1", "its", null, -1, IPluginManager.PROCESS_AUTO));
    }
}