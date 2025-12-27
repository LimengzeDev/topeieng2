package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.qihoo360.i.IPluginManager;
import com.tpln.sprint.activity.EnsprintNewLongDifficultSentenceQuestionActivity;
import java.util.HashMap;
import java.util.Map;

public class ARouter$$Group$$difficultsentencenew implements IRouteGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("/difficultsentencenew/drill", RouteMeta.build(RouteType.ACTIVITY, EnsprintNewLongDifficultSentenceQuestionActivity.class, "/difficultsentencenew/drill", "difficultsentencenew", new HashMap<String, Integer>() {
            {
                Integer valueOf = Integer.valueOf(3);
                put("currentMaxIndex", valueOf);
                Integer valueOf2 = Integer.valueOf(8);
                put("SPRINT_DATA", valueOf2);
                put("currentIndex", valueOf);
                put("SPRINTCOURSEID", valueOf2);
            }
        }, -1, IPluginManager.PROCESS_AUTO));
    }
}