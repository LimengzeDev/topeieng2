package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.qihoo360.i.IPluginManager;
import com.tpln.classwork.ClassworkActivity;
import com.tpln.classwork.ClassworkDetailActivity;
import java.util.Map;

public class ARouter$$Group$$stu_task implements IRouteGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        RouteType routeType = RouteType.ACTIVITY;
        map.put("/stu_task/detail", RouteMeta.build(routeType, ClassworkDetailActivity.class, "/stu_task/detail", "stu_task", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/stu_task/list", RouteMeta.build(routeType, ClassworkActivity.class, "/stu_task/list", "stu_task", null, -1, IPluginManager.PROCESS_AUTO));
    }
}