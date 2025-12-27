package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.qihoo360.i.IPluginManager;
import com.tpln.passbook.activity.PassBookActivity;
import com.tpln.passbook.fragment.PassBookFragment;
import java.util.Map;

public class ARouter$$Group$$passbook implements IRouteGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("/passbook/cunzhe_entance_new", RouteMeta.build(RouteType.FRAGMENT, PassBookFragment.class, "/passbook/cunzhe_entance_new", "passbook", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/passbook/day_and_month", RouteMeta.build(RouteType.ACTIVITY, PassBookActivity.class, "/passbook/day_and_month", "passbook", null, -1, IPluginManager.PROCESS_AUTO));
    }
}