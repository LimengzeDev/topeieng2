package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.qihoo360.i.IPluginManager;
import com.tpln.enbook.BookListActivity;
import java.util.Map;

public class ARouter$$Group$$enBookARouterTest implements IRouteGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("/enBookARouterTest/list", RouteMeta.build(RouteType.ACTIVITY, BookListActivity.class, "/enbookaroutertest/list", "enbookaroutertest", null, -1, IPluginManager.PROCESS_AUTO));
    }
}