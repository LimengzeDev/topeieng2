package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.qihoo360.i.IPluginManager;
import com.tope365.readapp.plugin.utils.PluginProviderImpl;
import java.util.Map;

public class ARouter$$Group$$plugin implements IRouteGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        RouteType routeType = RouteType.PROVIDER;
        map.put("/plugin/main/provider", RouteMeta.build(routeType, PluginProviderImpl.class, "/plugin/main/provider", IPluginManager.KEY_PLUGIN, null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/plugin/plugin_box/provider_plugin_skip", RouteMeta.build(routeType, com.tope365.readapp.plugin.PluginProviderImpl.class, "/plugin/plugin_box/provider_plugin_skip", IPluginManager.KEY_PLUGIN, null, -1, IPluginManager.PROCESS_AUTO));
    }
}