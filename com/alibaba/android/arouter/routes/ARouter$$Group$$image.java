package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.qihoo360.i.IPluginManager;
import com.tpln.sprint.activity.image.ImagePagerAct;
import java.util.HashMap;
import java.util.Map;

public class ARouter$$Group$$image implements IRouteGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("/image/imagePager", RouteMeta.build(RouteType.ACTIVITY, ImagePagerAct.class, "/image/imagepager", "image", new HashMap<String, Integer>() {
            {
                put("image_index", Integer.valueOf(3));
                put("image_urls", Integer.valueOf(9));
            }
        }, -1, IPluginManager.PROCESS_AUTO));
    }
}