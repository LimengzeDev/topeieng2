package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.qihoo360.i.IPluginManager;
import com.tpln.realexam.mba.activity.MbaRealExamAnswerSheetActivity;
import com.tpln.realexam.mba.activity.MbaRealExamConfirmInfoActivity;
import com.tpln.realexam.mba.activity.MbaRealExamEnterActivity;
import com.tpln.realexam.mba.activity.MbaRealExamHistoryActivity;
import com.tpln.realexam.mba.activity.MbaRealExamPaperListActivity;
import com.tpln.realexam.mba.activity.MbaRealExamResultActivity;
import com.tpln.realexam.mba.activity.MbaRealExamResultAnswerSheetActivity;
import com.tpln.realexam.mba.activity.MbaRealExamSelfScoreActivity;
import com.tpln.realexam.mba.image.ImagePagerActivity;
import java.util.HashMap;
import java.util.Map;

public class ARouter$$Group$$mbarealexam implements IRouteGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        RouteType routeType = RouteType.ACTIVITY;
        map.put("/mbarealexam/answerdetail", RouteMeta.build(routeType, MbaRealExamPaperListActivity.class, "/mbarealexam/answerdetail", "mbarealexam", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/mbarealexam/answersheet", RouteMeta.build(routeType, MbaRealExamAnswerSheetActivity.class, "/mbarealexam/answersheet", "mbarealexam", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/mbarealexam/confirminfo", RouteMeta.build(routeType, MbaRealExamConfirmInfoActivity.class, "/mbarealexam/confirminfo", "mbarealexam", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/mbarealexam/enter", RouteMeta.build(routeType, MbaRealExamEnterActivity.class, "/mbarealexam/enter", "mbarealexam", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/mbarealexam/history", RouteMeta.build(routeType, MbaRealExamHistoryActivity.class, "/mbarealexam/history", "mbarealexam", null, -1, IPluginManager.PROCESS_AUTO));
        RouteType routeType2 = routeType;
        map.put("/mbarealexam/imagePager", RouteMeta.build(routeType2, ImagePagerActivity.class, "/mbarealexam/imagepager", "mbarealexam", new HashMap<String, Integer>() {
            {
                put("image_index", Integer.valueOf(3));
                put("image_urls", Integer.valueOf(9));
            }
        }, -1, IPluginManager.PROCESS_AUTO));
        map.put("/mbarealexam/result", RouteMeta.build(routeType, MbaRealExamResultActivity.class, "/mbarealexam/result", "mbarealexam", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/mbarealexam/resultanswersheet", RouteMeta.build(routeType, MbaRealExamResultAnswerSheetActivity.class, "/mbarealexam/resultanswersheet", "mbarealexam", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/mbarealexam/selfscore", RouteMeta.build(routeType, MbaRealExamSelfScoreActivity.class, "/mbarealexam/selfscore", "mbarealexam", null, -1, IPluginManager.PROCESS_AUTO));
    }
}