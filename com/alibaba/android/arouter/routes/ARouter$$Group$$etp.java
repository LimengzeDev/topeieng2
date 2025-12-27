package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.qihoo360.i.IPluginManager;
import com.tpln.tpetp.activity.ETPFriendListNewActivity;
import com.tpln.tpetp.activity.ETPGameWebViewActivity;
import com.tpln.tpetp.activity.ETPOneActivity;
import com.tpln.tpetp.activity.ETPTicketActivity;
import com.tpln.tpetp.dict.DictProviderImpl;
import com.tpln.tpetp.fragment.CMETPFragment;
import com.tpln.tpetp.fragment.ETPHomeFragment;
import com.tpln.tpetp.passbook.ETP2DetailActivity;
import com.tpln.tpetp.passbook.ETPPassBookDetailActivity;
import java.util.Map;

public class ARouter$$Group$$etp implements IRouteGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("/etp/dict_impl", RouteMeta.build(RouteType.PROVIDER, DictProviderImpl.class, "/etp/dict_impl", "etp", null, -1, IPluginManager.PROCESS_AUTO));
        RouteType routeType = RouteType.ACTIVITY;
        map.put("/etp/etppassbook", RouteMeta.build(routeType, ETPPassBookDetailActivity.class, "/etp/etppassbook", "etp", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/etp/friend/list", RouteMeta.build(routeType, ETPFriendListNewActivity.class, "/etp/friend/list", "etp", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/etp/game", RouteMeta.build(routeType, ETPGameWebViewActivity.class, "/etp/game", "etp", null, -1, IPluginManager.PROCESS_AUTO));
        RouteType routeType2 = RouteType.FRAGMENT;
        map.put("/etp/home/", RouteMeta.build(routeType2, ETPHomeFragment.class, "/etp/home/", "etp", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/etp/one/activity", RouteMeta.build(routeType, ETPOneActivity.class, "/etp/one/activity", "etp", null, -1, IPluginManager.PROCESS_AUTO));
        String str = "/etp/one/fragment";
        map.put(str, RouteMeta.build(routeType2, CMETPFragment.class, "/etp/one/fragment", "etp", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/etp/passbook//etp2_detail", RouteMeta.build(routeType, ETP2DetailActivity.class, "/etp/passbook//etp2_detail", "etp", null, -1, IPluginManager.PROCESS_AUTO));
        String str2 = "/etp/ticket";
        map.put(str2, RouteMeta.build(routeType, ETPTicketActivity.class, "/etp/ticket", "etp", null, -1, IPluginManager.PROCESS_AUTO));
    }
}