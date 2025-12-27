package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.qihoo360.i.IPluginManager;
import com.tope365.readapp.maincomponent.ui.fragment.GrammarFragment;
import java.util.Map;

public class ARouter$$Group$$highgrammar implements IRouteGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("/highgrammar/grammarfragment", RouteMeta.build(RouteType.FRAGMENT, GrammarFragment.class, "/highgrammar/grammarfragment", "highgrammar", null, -1, IPluginManager.PROCESS_AUTO));
    }
}