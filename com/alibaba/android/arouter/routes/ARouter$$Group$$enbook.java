package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.qihoo360.i.IPluginManager;
import com.tpln.enbook.knowledge.activity.ExamKnowledgeTestActivity;
import com.tpln.enbook.knowledge.activity.ExamTestActivity;
import com.tpln.enbook.picgame.activity.PicGameActivity;
import com.tpln.enbook.picgame.activity.PicGamePreviewActivity;
import com.tpln.enbook.picgame.fragment.PictureGameFragment;
import java.util.Map;

public class ARouter$$Group$$enbook implements IRouteGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        RouteType routeType = RouteType.ACTIVITY;
        map.put("/enbook/examknowledgetest", RouteMeta.build(routeType, ExamKnowledgeTestActivity.class, "/enbook/examknowledgetest", "enbook", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/enbook/examtest", RouteMeta.build(routeType, ExamTestActivity.class, "/enbook/examtest", "enbook", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/enbook/pic_game_aar", RouteMeta.build(routeType, PicGameActivity.class, "/enbook/pic_game_aar", "enbook", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/enbook/pic_game_pre_aar", RouteMeta.build(routeType, PicGamePreviewActivity.class, "/enbook/pic_game_pre_aar", "enbook", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/enbook/picture_fragment", RouteMeta.build(RouteType.FRAGMENT, PictureGameFragment.class, "/enbook/picture_fragment", "enbook", null, -1, IPluginManager.PROCESS_AUTO));
    }
}