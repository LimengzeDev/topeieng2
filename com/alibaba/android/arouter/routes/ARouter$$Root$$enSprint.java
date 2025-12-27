package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.alibaba.android.arouter.facade.template.IRouteRoot;
import java.util.Map;

public class ARouter$$Root$$enSprint implements IRouteRoot {
    public void loadInto(Map<String, Class<? extends IRouteGroup>> map) {
        map.put("difficultsentence", ARouter$$Group$$difficultsentence.class);
        map.put("difficultsentencenew", ARouter$$Group$$difficultsentencenew.class);
        map.put("ensprint", ARouter$$Group$$ensprint.class);
        map.put("image", ARouter$$Group$$image.class);
        map.put("listenwrit", ARouter$$Group$$listenwrit.class);
        map.put("sprint", ARouter$$Group$$sprint.class);
    }
}