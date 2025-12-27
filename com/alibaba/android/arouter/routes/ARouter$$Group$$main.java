package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.qihoo360.i.IPluginManager;
import com.qihoo360.replugin.RePlugin;
import com.tope365.readapp.maincomponent.provider.GameProviderImpl;
import java.util.Map;

public class ARouter$$Group$$main implements IRouteGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("/main/gameimpl", RouteMeta.build(RouteType.PROVIDER, GameProviderImpl.class, "/main/gameimpl", RePlugin.PLUGIN_NAME_MAIN, null, -1, IPluginManager.PROCESS_AUTO));
    }
}