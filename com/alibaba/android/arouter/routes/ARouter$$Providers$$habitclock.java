package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IProviderGroup;
import com.qihoo360.i.IPluginManager;
import com.tpln.habitclock.HabitClockProviderImpl;
import java.util.Map;

public class ARouter$$Providers$$habitclock implements IProviderGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("com.tpln.core.router.provider.HabitClockProvider", RouteMeta.build(RouteType.PROVIDER, HabitClockProviderImpl.class, "/habitclock/provider", "habitclock", null, -1, IPluginManager.PROCESS_AUTO));
    }
}