package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.qihoo360.i.IPluginManager;
import com.tpln.evaluation.activities.EvaluationActivity;
import java.util.Map;

public class ARouter$$Group$$route_path_evaluation implements IRouteGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("/route_path_evaluation/evaluation", RouteMeta.build(RouteType.ACTIVITY, EvaluationActivity.class, "/route_path_evaluation/evaluation", "route_path_evaluation", null, -1, IPluginManager.PROCESS_AUTO));
    }
}