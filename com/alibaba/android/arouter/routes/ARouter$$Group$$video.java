package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.qihoo360.i.IPluginManager;
import com.tpln.module.video.VideoViewActivity;
import java.util.Map;

public class ARouter$$Group$$video implements IRouteGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("/video/play_general", RouteMeta.build(RouteType.ACTIVITY, VideoViewActivity.class, "/video/play_general", "video", null, -1, IPluginManager.PROCESS_AUTO));
    }
}