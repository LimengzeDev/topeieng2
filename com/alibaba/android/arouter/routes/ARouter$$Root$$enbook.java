package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.alibaba.android.arouter.facade.template.IRouteRoot;
import java.util.Map;

public class ARouter$$Root$$enbook implements IRouteRoot {
    public void loadInto(Map<String, Class<? extends IRouteGroup>> map) {
        map.put("enBookARouterTest", ARouter$$Group$$enBookARouterTest.class);
        map.put("enbook", ARouter$$Group$$enbook.class);
    }
}