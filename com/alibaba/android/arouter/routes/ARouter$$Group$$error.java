package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.qihoo360.i.IPluginManager;
import com.tpln.module.errorsub.error.ErrorQuestionFeedbackActivity;
import com.tpln.module.errorsub.error.ErrorQuestionFeedbackHelpActivity;
import com.tpln.module.errorsub.error.ErrorSubNewActivity;
import java.util.HashMap;
import java.util.Map;

public class ARouter$$Group$$error implements IRouteGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        RouteType routeType = RouteType.ACTIVITY;
        map.put("/error/activity", RouteMeta.build(routeType, ErrorQuestionFeedbackActivity.class, "/error/activity", "error", null, -1, IPluginManager.PROCESS_AUTO));
        RouteType routeType2 = routeType;
        map.put("/error/activity_error_new", RouteMeta.build(routeType2, ErrorSubNewActivity.class, "/error/activity_error_new", "error", new HashMap<String, Integer>() {
            {
                put("listeningId", Integer.valueOf(8));
            }
        }, -1, IPluginManager.PROCESS_AUTO));
        map.put("/error/help/activity", RouteMeta.build(routeType, ErrorQuestionFeedbackHelpActivity.class, "/error/help/activity", "error", null, -1, IPluginManager.PROCESS_AUTO));
    }
}