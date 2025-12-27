package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.qihoo360.i.IPluginManager;
import com.tope365.readapp.maincomponent.qrcode.ScanOneScanActivity;
import java.util.HashMap;
import java.util.Map;

public class ARouter$$Group$$scan implements IRouteGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("/scan/mine/two_code", RouteMeta.build(RouteType.ACTIVITY, ScanOneScanActivity.class, "/scan/mine/two_code", "scan", new HashMap<String, Integer>() {
            {
                Integer valueOf = Integer.valueOf(8);
                put("student_name", valueOf);
                put("student_head_url", valueOf);
            }
        }, -1, IPluginManager.PROCESS_AUTO));
    }
}