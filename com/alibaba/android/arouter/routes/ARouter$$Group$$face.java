package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.qihoo360.i.IPluginManager;
import com.tpln.authentication.ui.AuthStartActivity;
import java.util.Map;

public class ARouter$$Group$$face implements IRouteGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("/face/facecheck", RouteMeta.build(RouteType.ACTIVITY, AuthStartActivity.class, "/face/facecheck", "face", null, -1, IPluginManager.PROCESS_AUTO));
    }
}