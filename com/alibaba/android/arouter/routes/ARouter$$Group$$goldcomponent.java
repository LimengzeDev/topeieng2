package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.qihoo360.i.IPluginManager;
import com.tpln.gold.activity.GoldDetailActivity;
import com.tpln.gold.activity.GoldHelpActivity;
import com.tpln.gold.activity.PersonalGoldDetailActivity;
import com.tpln.gold.activity.StealGoldActivity;
import java.util.Map;

public class ARouter$$Group$$goldcomponent implements IRouteGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        RouteType routeType = RouteType.ACTIVITY;
        map.put("/goldcomponent/golddetail", RouteMeta.build(routeType, GoldDetailActivity.class, "/goldcomponent/golddetail", "goldcomponent", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/goldcomponent/goldhelp", RouteMeta.build(routeType, GoldHelpActivity.class, "/goldcomponent/goldhelp", "goldcomponent", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/goldcomponent/personalgolddetail", RouteMeta.build(routeType, PersonalGoldDetailActivity.class, "/goldcomponent/personalgolddetail", "goldcomponent", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/goldcomponent/stealgold", RouteMeta.build(routeType, StealGoldActivity.class, "/goldcomponent/stealgold", "goldcomponent", null, -1, IPluginManager.PROCESS_AUTO));
    }
}