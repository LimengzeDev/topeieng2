package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.qihoo360.i.IPluginManager;
import com.tpln.dailystory.activity.ListenStoryWebViewActivity;
import com.tpln.dailystory.activity.StoryAllListActivity;
import com.tpln.dailystory.activity.StoryFavoriteListActivity;
import java.util.Map;

public class ARouter$$Group$$daily_stories implements IRouteGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        RouteType routeType = RouteType.ACTIVITY;
        map.put("/daily_stories/listen_story_webview", RouteMeta.build(routeType, ListenStoryWebViewActivity.class, "/daily_stories/listen_story_webview", "daily_stories", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/daily_stories/story_all_list", RouteMeta.build(routeType, StoryAllListActivity.class, "/daily_stories/story_all_list", "daily_stories", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/daily_stories/story_favorite_list", RouteMeta.build(routeType, StoryFavoriteListActivity.class, "/daily_stories/story_favorite_list", "daily_stories", null, -1, IPluginManager.PROCESS_AUTO));
    }
}