package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.qihoo360.i.IPluginManager;
import com.tpln.realexam.activity.RealExamAnswerSheetActivity;
import com.tpln.realexam.activity.RealExamConfirmInfoActivity;
import com.tpln.realexam.activity.RealExamEnterActivity;
import com.tpln.realexam.activity.RealExamHistoryActivity;
import com.tpln.realexam.activity.RealExamPaperListActivity;
import com.tpln.realexam.activity.RealExamResultActivity;
import com.tpln.realexam.activity.RealExamResultAnswerSheetActivity;
import com.tpln.realexam.booktest.activity.BookPointTestResultActivity;
import java.util.Map;

public class ARouter$$Group$$realexam implements IRouteGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        RouteType routeType = RouteType.ACTIVITY;
        map.put("/realexam/answerdetail", RouteMeta.build(routeType, RealExamPaperListActivity.class, "/realexam/answerdetail", "realexam", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/realexam/answersheet", RouteMeta.build(routeType, RealExamAnswerSheetActivity.class, "/realexam/answersheet", "realexam", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/realexam/confirminfo", RouteMeta.build(routeType, RealExamConfirmInfoActivity.class, "/realexam/confirminfo", "realexam", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/realexam/enter", RouteMeta.build(routeType, RealExamEnterActivity.class, "/realexam/enter", "realexam", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/realexam/history", RouteMeta.build(routeType, RealExamHistoryActivity.class, "/realexam/history", "realexam", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/realexam/result", RouteMeta.build(routeType, RealExamResultActivity.class, "/realexam/result", "realexam", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/realexam/resultanswersheet", RouteMeta.build(routeType, RealExamResultAnswerSheetActivity.class, "/realexam/resultanswersheet", "realexam", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/realexam/resultbooktest", RouteMeta.build(routeType, BookPointTestResultActivity.class, "/realexam/resultbooktest", "realexam", null, -1, IPluginManager.PROCESS_AUTO));
    }
}