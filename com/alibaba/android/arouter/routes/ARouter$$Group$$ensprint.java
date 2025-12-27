package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.qihoo360.i.IPluginManager;
import com.tpln.sprint.activity.GrammarSprintActivity;
import java.util.Map;

public class ARouter$$Group$$ensprint implements IRouteGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("/ensprint/grammar", RouteMeta.build(RouteType.ACTIVITY, GrammarSprintActivity.class, "/ensprint/grammar", "ensprint", null, -1, IPluginManager.PROCESS_AUTO));
    }
}