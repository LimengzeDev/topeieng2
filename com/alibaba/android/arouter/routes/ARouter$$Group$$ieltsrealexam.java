package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.qihoo360.i.IPluginManager;
import com.tpln.realexam.yasi.activity.IeltRealExamEnterActivity;
import com.tpln.realexam.yasi.activity.IeltsRealExamResultActivity;
import java.util.Map;

public class ARouter$$Group$$ieltsrealexam implements IRouteGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        RouteType routeType = RouteType.ACTIVITY;
        map.put("/ieltsrealexam/enter", RouteMeta.build(routeType, IeltRealExamEnterActivity.class, "/ieltsrealexam/enter", "ieltsrealexam", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/ieltsrealexam/result", RouteMeta.build(routeType, IeltsRealExamResultActivity.class, "/ieltsrealexam/result", "ieltsrealexam", null, -1, IPluginManager.PROCESS_AUTO));
    }
}