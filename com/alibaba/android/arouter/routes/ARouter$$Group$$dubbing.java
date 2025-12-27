package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.qihoo360.i.IPluginManager;
import com.tpln.dub.seg.activity.SegDubMainActivity;
import java.util.Map;

public class ARouter$$Group$$dubbing implements IRouteGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("/dubbing/seg/main", RouteMeta.build(RouteType.ACTIVITY, SegDubMainActivity.class, "/dubbing/seg/main", "dubbing", null, -1, IPluginManager.PROCESS_AUTO));
    }
}