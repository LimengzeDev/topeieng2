package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.qihoo360.i.IPluginManager;
import com.tpln.habitclock.HabitClockProviderImpl;
import com.tpln.habitclock.activity.DailyHabitSetActivity;
import com.tpln.habitclock.activity.HabitClockActivity;
import com.tpln.habitclock.activity.HabitListActivity;
import com.tpln.habitclock.activity.HabitSetGuideActivity;
import com.tpln.habitclock.activity.LearnHabitSetActivity;
import com.tpln.habitclock.activity.MyHabitActivity;
import com.tpln.habitclock.activity.RecordListActivity;
import com.tpln.habitclock.activity.RuleActivity;
import java.util.Map;

public class ARouter$$Group$$habitclock implements IRouteGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        Map<String, RouteMeta> map2 = map;
        RouteType routeType = RouteType.ACTIVITY;
        map2.put("/habitclock/alarm_daily", RouteMeta.build(routeType, DailyHabitSetActivity.class, "/habitclock/alarm_daily", "habitclock", null, -1, IPluginManager.PROCESS_AUTO));
        map2.put("/habitclock/alarm_learning", RouteMeta.build(routeType, LearnHabitSetActivity.class, "/habitclock/alarm_learning", "habitclock", null, -1, IPluginManager.PROCESS_AUTO));
        map2.put("/habitclock/guide", RouteMeta.build(routeType, HabitSetGuideActivity.class, "/habitclock/guide", "habitclock", null, -1, IPluginManager.PROCESS_AUTO));
        map2.put("/habitclock/home", RouteMeta.build(routeType, HabitClockActivity.class, "/habitclock/home", "habitclock", null, -1, IPluginManager.PROCESS_AUTO));
        map2.put("/habitclock/list", RouteMeta.build(routeType, HabitListActivity.class, "/habitclock/list", "habitclock", null, -1, IPluginManager.PROCESS_AUTO));
        map2.put("/habitclock/my_habit", RouteMeta.build(routeType, MyHabitActivity.class, "/habitclock/my_habit", "habitclock", null, -1, IPluginManager.PROCESS_AUTO));
        map2.put("/habitclock/provider", RouteMeta.build(RouteType.PROVIDER, HabitClockProviderImpl.class, "/habitclock/provider", "habitclock", null, -1, IPluginManager.PROCESS_AUTO));
        map2.put("/habitclock/reword", RouteMeta.build(routeType, RecordListActivity.class, "/habitclock/reword", "habitclock", null, -1, IPluginManager.PROCESS_AUTO));
        map2.put("/habitclock/rule", RouteMeta.build(routeType, RuleActivity.class, "/habitclock/rule", "habitclock", null, -1, IPluginManager.PROCESS_AUTO));
    }
}