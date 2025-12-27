package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.qihoo360.i.IPluginManager;
import com.tpln.grindingears.ui.activity.GrindingEarsVideoNewActivity;
import com.tpln.grindingears.ui.activity.GrindingEarsVideoPlayActivity;
import com.tpln.grindingears.ui.activity.MedListActivity;
import com.tpln.grindingears.view.GrindingEarsMainFragment;
import java.util.Map;

public class ARouter$$Group$$GrindingEars implements IRouteGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        RouteType routeType = RouteType.ACTIVITY;
        map.put("/GrindingEars/detail", RouteMeta.build(routeType, GrindingEarsVideoPlayActivity.class, "/grindingears/detail", "grindingears", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/GrindingEars/list", RouteMeta.build(routeType, MedListActivity.class, "/grindingears/list", "grindingears", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/GrindingEars/sort_list", RouteMeta.build(routeType, GrindingEarsVideoNewActivity.class, "/grindingears/sort_list", "grindingears", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/GrindingEars/tab_list", RouteMeta.build(RouteType.FRAGMENT, GrindingEarsMainFragment.class, "/grindingears/tab_list", "grindingears", null, -1, IPluginManager.PROCESS_AUTO));
    }
}