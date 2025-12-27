package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.alibaba.android.arouter.facade.template.IRouteRoot;
import java.util.Map;

public class ARouter$$Root$$realexam implements IRouteRoot {
    public void loadInto(Map<String, Class<? extends IRouteGroup>> map) {
        map.put("ieltsrealexam", ARouter$$Group$$ieltsrealexam.class);
        map.put("mbarealexam", ARouter$$Group$$mbarealexam.class);
        map.put("realexam", ARouter$$Group$$realexam.class);
    }
}