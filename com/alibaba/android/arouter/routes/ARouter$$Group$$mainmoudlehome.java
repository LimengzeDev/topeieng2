package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.qihoo360.i.IPluginManager;
import com.tpln.module.personal.wisdom.PersonalWisdomBallActivity;
import com.tpln.module.personal.wisdom.PersonalWisdomBallListActivity;
import com.tpln.module.personal.word.ETPWordActivity;
import com.tpln.module.personal.word.EtpThreeWordActivity;
import java.util.Map;

public class ARouter$$Group$$mainmoudlehome implements IRouteGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        RouteType routeType = RouteType.ACTIVITY;
        map.put("/mainmoudlehome/favorite_etp_five_word_list", RouteMeta.build(routeType, ETPWordActivity.class, "/mainmoudlehome/favorite_etp_five_word_list", "mainmoudlehome", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/mainmoudlehome/favorite_word_detail_list", RouteMeta.build(routeType, EtpThreeWordActivity.class, "/mainmoudlehome/favorite_word_detail_list", "mainmoudlehome", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/mainmoudlehome/personalWisdomdetail", RouteMeta.build(routeType, PersonalWisdomBallActivity.class, "/mainmoudlehome/personalwisdomdetail", "mainmoudlehome", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/mainmoudlehome/personalWisdomdetail_list", RouteMeta.build(routeType, PersonalWisdomBallListActivity.class, "/mainmoudlehome/personalwisdomdetail_list", "mainmoudlehome", null, -1, IPluginManager.PROCESS_AUTO));
    }
}