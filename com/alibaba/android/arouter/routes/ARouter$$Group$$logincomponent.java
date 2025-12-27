package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.qihoo360.i.IPluginManager;
import com.tope365.readapp.logincomponent.contactUtil.DeskTopUpdateProviderImpl;
import com.tope365.readapp.logincomponent.contactUtil.UpdateProviderImplKt;
import com.tope365.readapp.logincomponent.ui.activity.AgreementWebViewActivity;
import com.tope365.readapp.logincomponent.ui.activity.GuideViewActivity;
import com.tope365.readapp.logincomponent.ui.activity.InfoSetActivity;
import com.tope365.readapp.logincomponent.ui.activity.MainAgreementWebViewActivity;
import com.tope365.readapp.logincomponent.ui.activity.MainContactWebViewActivity;
import com.tope365.readapp.logincomponent.ui.activity.MainUserInfoActivity;
import com.tope365.readapp.logincomponent.ui.activity.PrimaryPwdSetActivity;
import com.tope365.readapp.logincomponent.ui.activity.SubLoginActivity;
import com.tope365.readapp.logincomponent.ui.activity.SubRegActivity;
import com.tope365.readapp.logincomponent.ui.activity.WelcomeActivity;
import java.util.Map;

public class ARouter$$Group$$logincomponent implements IRouteGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        Map<String, RouteMeta> map2 = map;
        RouteType routeType = RouteType.ACTIVITY;
        map2.put("/logincomponent/agreementwebview", RouteMeta.build(routeType, AgreementWebViewActivity.class, "/logincomponent/agreementwebview", "logincomponent", null, -1, IPluginManager.PROCESS_AUTO));
        RouteType routeType2 = RouteType.PROVIDER;
        map2.put("/logincomponent/desktop/update", RouteMeta.build(routeType2, DeskTopUpdateProviderImpl.class, "/logincomponent/desktop/update", "logincomponent", null, -1, IPluginManager.PROCESS_AUTO));
        map2.put("/logincomponent/guideview", RouteMeta.build(routeType, GuideViewActivity.class, "/logincomponent/guideview", "logincomponent", null, -1, IPluginManager.PROCESS_AUTO));
        map2.put("/logincomponent/infoset", RouteMeta.build(routeType, InfoSetActivity.class, "/logincomponent/infoset", "logincomponent", null, -1, IPluginManager.PROCESS_AUTO));
        map2.put("/logincomponent/login", RouteMeta.build(routeType, SubLoginActivity.class, "/logincomponent/login", "logincomponent", null, -1, IPluginManager.PROCESS_AUTO));
        map2.put("/logincomponent/mainagreementwebview", RouteMeta.build(routeType, MainAgreementWebViewActivity.class, "/logincomponent/mainagreementwebview", "logincomponent", null, -1, IPluginManager.PROCESS_AUTO));
        map2.put("/logincomponent/maincontactwebview", RouteMeta.build(routeType, MainContactWebViewActivity.class, "/logincomponent/maincontactwebview", "logincomponent", null, -1, IPluginManager.PROCESS_AUTO));
        map2.put("/logincomponent/primary_pwd_set", RouteMeta.build(routeType, PrimaryPwdSetActivity.class, "/logincomponent/primary_pwd_set", "logincomponent", null, -1, IPluginManager.PROCESS_AUTO));
        map2.put("/logincomponent/reg", RouteMeta.build(routeType, SubRegActivity.class, "/logincomponent/reg", "logincomponent", null, -1, IPluginManager.PROCESS_AUTO));
        map2.put("/logincomponent/update", RouteMeta.build(routeType2, UpdateProviderImplKt.class, "/logincomponent/update", "logincomponent", null, -1, IPluginManager.PROCESS_AUTO));
        map2.put("/logincomponent/userinfo", RouteMeta.build(routeType, MainUserInfoActivity.class, "/logincomponent/userinfo", "logincomponent", null, -1, IPluginManager.PROCESS_AUTO));
        map2.put("/logincomponent/welcome", RouteMeta.build(routeType, WelcomeActivity.class, "/logincomponent/welcome", "logincomponent", null, -1, IPluginManager.PROCESS_AUTO));
    }
}