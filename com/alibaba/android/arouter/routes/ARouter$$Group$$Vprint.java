package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.qihoo360.i.IPluginManager;
import com.tpln.vpr.activity.VprintAgreementWebViewAty;
import com.tpln.vpr.activity.VprintDialogActivity;
import com.tpln.vpr.activity.VprintRegisterAuthActivity;
import java.util.Map;

public class ARouter$$Group$$Vprint implements IRouteGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        RouteType routeType = RouteType.ACTIVITY;
        map.put("/Vprint/AgreementWebViewAty", RouteMeta.build(routeType, VprintAgreementWebViewAty.class, "/vprint/agreementwebviewaty", "vprint", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/Vprint/DialogActivity", RouteMeta.build(routeType, VprintDialogActivity.class, "/vprint/dialogactivity", "vprint", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/Vprint/RegisterAuthActivity", RouteMeta.build(routeType, VprintRegisterAuthActivity.class, "/vprint/registerauthactivity", "vprint", null, -1, IPluginManager.PROCESS_AUTO));
    }
}