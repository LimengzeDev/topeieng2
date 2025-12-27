package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.qihoo360.i.IPluginManager;
import com.tope365.readapp.provider.MessageServiceImpl;
import java.util.Map;

public class ARouter$$Group$$main_message implements IRouteGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("/main_message/message_service", RouteMeta.build(RouteType.PROVIDER, MessageServiceImpl.class, "/main_message/message_service", "main_message", null, -1, IPluginManager.PROCESS_AUTO));
    }
}