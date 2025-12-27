package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.qihoo360.i.IPluginManager;
import com.tpln.audiovisual.AudioVisualGameProviderImpl;
import com.tpln.audiovisual.ui.activity.AudioVisualFollowReadActivity;
import com.tpln.audiovisual.ui.activity.AudioVisualVideoActivityV4;
import com.tpln.audiovisual.ui.activity.AvSettlementPortraitActivity;
import com.tpln.audiovisual.ui.activity.FollowReadActivity;
import com.tpln.audiovisual.ui.activity.FriendRankListV41Activity;
import com.tpln.audiovisual.ui.activity.PassbookDetailActivityV41;
import com.tpln.audiovisual.ui.activity.SeasonDetailActivity;
import com.tpln.audiovisual.ui.activity.SelectRoleV4Activity;
import com.tpln.audiovisual.ui.activity.TicketListActivity;
import com.tpln.audiovisual.ui.fragment.SeasonDetailFragment;
import java.util.Map;

public class ARouter$$Group$$audiovisual implements IRouteGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        Map<String, RouteMeta> map2 = map;
        RouteType routeType = RouteType.ACTIVITY;
        map2.put("/audiovisual/audiovisual_follow_read_mode", RouteMeta.build(routeType, FollowReadActivity.class, "/audiovisual/audiovisual_follow_read_mode", "audiovisual", null, -1, IPluginManager.PROCESS_AUTO));
        map2.put("/audiovisual/audiovisual_select_friend", RouteMeta.build(routeType, FriendRankListV41Activity.class, "/audiovisual/audiovisual_select_friend", "audiovisual", null, -1, IPluginManager.PROCESS_AUTO));
        map2.put("/audiovisual/audiovisual_service", RouteMeta.build(RouteType.PROVIDER, AudioVisualGameProviderImpl.class, "/audiovisual/audiovisual_service", "audiovisual", null, -1, IPluginManager.PROCESS_AUTO));
        map2.put("/audiovisual/audiovisual_tickets", RouteMeta.build(routeType, TicketListActivity.class, "/audiovisual/audiovisual_tickets", "audiovisual", null, -1, IPluginManager.PROCESS_AUTO));
        map2.put("/audiovisual/avSettlementOpen", RouteMeta.build(routeType, AvSettlementPortraitActivity.class, "/audiovisual/avsettlementopen", "audiovisual", null, -1, IPluginManager.PROCESS_AUTO));
        map2.put("/audiovisual/follow_read", RouteMeta.build(routeType, AudioVisualFollowReadActivity.class, "/audiovisual/follow_read", "audiovisual", null, -1, IPluginManager.PROCESS_AUTO));
        map2.put("/audiovisual/passbook_detail", RouteMeta.build(routeType, PassbookDetailActivityV41.class, "/audiovisual/passbook_detail", "audiovisual", null, -1, IPluginManager.PROCESS_AUTO));
        map2.put("/audiovisual/season_detail", RouteMeta.build(routeType, SeasonDetailActivity.class, "/audiovisual/season_detail", "audiovisual", null, -1, IPluginManager.PROCESS_AUTO));
        map2.put("/audiovisual/season_detail_fragment", RouteMeta.build(RouteType.FRAGMENT, SeasonDetailFragment.class, "/audiovisual/season_detail_fragment", "audiovisual", null, -1, IPluginManager.PROCESS_AUTO));
        map2.put("/audiovisual/select_role", RouteMeta.build(routeType, SelectRoleV4Activity.class, "/audiovisual/select_role", "audiovisual", null, -1, IPluginManager.PROCESS_AUTO));
        map2.put("/audiovisual/start_play", RouteMeta.build(routeType, AudioVisualVideoActivityV4.class, "/audiovisual/start_play", "audiovisual", null, -1, IPluginManager.PROCESS_AUTO));
    }
}