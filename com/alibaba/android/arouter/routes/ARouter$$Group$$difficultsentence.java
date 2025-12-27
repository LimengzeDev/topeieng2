package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.qihoo360.i.IPluginManager;
import com.tpln.sprint.activity.DifficultSentenceDrillActivity;
import com.tpln.sprint.fragment.DifficultSentenceDrillFragment;
import java.util.HashMap;
import java.util.Map;

public class ARouter$$Group$$difficultsentence implements IRouteGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("/difficultsentence/drill", RouteMeta.build(RouteType.ACTIVITY, DifficultSentenceDrillActivity.class, "/difficultsentence/drill", "difficultsentence", new HashMap<String, Integer>() {
            {
                Integer valueOf = Integer.valueOf(8);
                put("SPRINT_DATA", valueOf);
                put("currentIndex", Integer.valueOf(3));
                put("SPRINTCOURSEID", valueOf);
            }
        }, -1, IPluginManager.PROCESS_AUTO));
        map.put("/difficultsentence/drillfragment", RouteMeta.build(RouteType.FRAGMENT, DifficultSentenceDrillFragment.class, "/difficultsentence/drillfragment", "difficultsentence", null, -1, IPluginManager.PROCESS_AUTO));
    }
}