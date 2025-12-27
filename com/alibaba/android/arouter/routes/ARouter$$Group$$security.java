package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.qihoo360.i.IPluginManager;
import com.tope365.readapp.security.activity.SecuritySetPwdActivity;
import com.tope365.readapp.security.provider.impl.SecurityLoginPwdProviderImpl;
import com.tope365.readapp.security.provider.impl.SecurityProviderImpl;
import java.util.Map;

public class ARouter$$Group$$security implements IRouteGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        RouteType routeType = RouteType.PROVIDER;
        map.put("/security/provider_pwd_box", RouteMeta.build(routeType, SecurityProviderImpl.class, "/security/provider_pwd_box", "security", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/security/provider_pwd_box_login", RouteMeta.build(routeType, SecurityLoginPwdProviderImpl.class, "/security/provider_pwd_box_login", "security", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/security/pwd_set", RouteMeta.build(RouteType.ACTIVITY, SecuritySetPwdActivity.class, "/security/pwd_set", "security", null, -1, IPluginManager.PROCESS_AUTO));
    }
}