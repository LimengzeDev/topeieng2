package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.qihoo360.i.IPluginManager;
import com.tpln.question.view.writing.WritingFragment;
import java.util.Map;

public class ARouter$$Group$$question implements IRouteGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("/question/writingfragment", RouteMeta.build(RouteType.FRAGMENT, WritingFragment.class, "/question/writingfragment", "question", null, -1, IPluginManager.PROCESS_AUTO));
    }
}