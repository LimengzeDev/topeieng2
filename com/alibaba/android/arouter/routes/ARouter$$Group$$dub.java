package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.qihoo360.i.IPluginManager;
import com.tpln.dub.book.activity.BookPreViewActivity;
import com.tpln.dub.book.activity.MakeBookActivity;
import com.tpln.dub.match.activity.VoiceResultActivity;
import com.tpln.dub.seg.activity.SegDubHomeActivity;
import com.tpln.dub.seg.activity.SegDubPublishActivity;
import com.tpln.dub.studycircle.activity.EbookFansListActivity;
import com.tpln.dub.studycircle.activity.EbookFollowListActivity;
import com.tpln.dub.studycircle.activity.EbookListDetailViewActivity;
import com.tpln.dub.studycircle.activity.EbookMainActivity;
import com.tpln.dub.studycircle.activity.EbookOtherMainActivity;
import com.tpln.dub.video.activity.VideoListActivity;
import com.tpln.dub.video.activity.VideoMainActivity;
import com.tpln.dub.video.activity.VideoPreViewActivity;
import com.tpln.dub.video.activity.VideoRankActivity;
import java.util.HashMap;
import java.util.Map;

public class ARouter$$Group$$dub implements IRouteGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        RouteType routeType = RouteType.ACTIVITY;
        map.put("/dub/book/make", RouteMeta.build(routeType, MakeBookActivity.class, "/dub/book/make", "dub", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/dub/book/preview", RouteMeta.build(routeType, BookPreViewActivity.class, "/dub/book/preview", "dub", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/dub/circle/ebookfanslist", RouteMeta.build(routeType, EbookFansListActivity.class, "/dub/circle/ebookfanslist", "dub", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/dub/circle/ebookfollowlist", RouteMeta.build(routeType, EbookFollowListActivity.class, "/dub/circle/ebookfollowlist", "dub", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/dub/circle/ebooklistdetailview", RouteMeta.build(routeType, EbookListDetailViewActivity.class, "/dub/circle/ebooklistdetailview", "dub", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/dub/circle/ebookmain", RouteMeta.build(routeType, EbookMainActivity.class, "/dub/circle/ebookmain", "dub", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/dub/circle/ebookothermain", RouteMeta.build(routeType, EbookOtherMainActivity.class, "/dub/circle/ebookothermain", "dub", null, -1, IPluginManager.PROCESS_AUTO));
        RouteType routeType2 = routeType;
        map.put("/dub/game/voice_result", RouteMeta.build(routeType2, VoiceResultActivity.class, "/dub/game/voice_result", "dub", new HashMap<String, Integer>() {
            {
                put("studentEbookId", Integer.valueOf(8));
                put("dub_jump_race_type", Integer.valueOf(3));
            }
        }, -1, IPluginManager.PROCESS_AUTO));
        map.put("/dub/seg/home", RouteMeta.build(routeType, SegDubHomeActivity.class, "/dub/seg/home", "dub", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/dub/seg/publish", RouteMeta.build(routeType, SegDubPublishActivity.class, "/dub/seg/publish", "dub", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/dub/video/main", RouteMeta.build(routeType, VideoMainActivity.class, "/dub/video/main", "dub", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/dub/video/preview", RouteMeta.build(routeType, VideoPreViewActivity.class, "/dub/video/preview", "dub", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/dub/video/rank", RouteMeta.build(routeType, VideoRankActivity.class, "/dub/video/rank", "dub", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/dub/video/videolist", RouteMeta.build(routeType, VideoListActivity.class, "/dub/video/videolist", "dub", null, -1, IPluginManager.PROCESS_AUTO));
    }
}