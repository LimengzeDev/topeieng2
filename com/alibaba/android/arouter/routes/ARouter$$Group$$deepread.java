package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.qihoo360.i.IPluginManager;
import com.tpln.deepread.activity.DrMainActivity;
import com.tpln.deepread.activity.DrOptionDesActivity;
import com.tpln.deepread.activity.DrOptionEntranceActivity;
import com.tpln.deepread.activity.DrOptionRegularDesActivity;
import com.tpln.deepread.activity.DrOptionalListActivity;
import com.tpln.deepread.activity.DrQuizDetailActivity;
import com.tpln.deepread.activity.DrStartsRegularDesActivity;
import com.tpln.deepread.fragment.DeepReadStudyFragment;
import com.tpln.deepread.fragment.DrEntranceFragment;
import com.tpln.deepread.impl.ReadProviderImpl;
import java.util.Map;

public class ARouter$$Group$$deepread implements IRouteGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        RouteType routeType = RouteType.FRAGMENT;
        map.put("/deepread/deepreadstudy", RouteMeta.build(routeType, DeepReadStudyFragment.class, "/deepread/deepreadstudy", "deepread", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/deepread/entrance", RouteMeta.build(routeType, DrEntranceFragment.class, "/deepread/entrance", "deepread", null, -1, IPluginManager.PROCESS_AUTO));
        RouteType routeType2 = RouteType.ACTIVITY;
        map.put("/deepread/main", RouteMeta.build(routeType2, DrMainActivity.class, "/deepread/main", "deepread", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/deepread/option_des", RouteMeta.build(routeType2, DrOptionDesActivity.class, "/deepread/option_des", "deepread", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/deepread/option_entrance", RouteMeta.build(routeType2, DrOptionEntranceActivity.class, "/deepread/option_entrance", "deepread", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/deepread/option_list", RouteMeta.build(routeType2, DrOptionalListActivity.class, "/deepread/option_list", "deepread", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/deepread/option_regular", RouteMeta.build(routeType2, DrOptionRegularDesActivity.class, "/deepread/option_regular", "deepread", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/deepread/provider", RouteMeta.build(RouteType.PROVIDER, ReadProviderImpl.class, "/deepread/provider", "deepread", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/deepread/quiz_detail", RouteMeta.build(routeType2, DrQuizDetailActivity.class, "/deepread/quiz_detail", "deepread", null, -1, IPluginManager.PROCESS_AUTO));
        String str = "/deepread/starts_regular";
        map.put(str, RouteMeta.build(routeType2, DrStartsRegularDesActivity.class, "/deepread/starts_regular", "deepread", null, -1, IPluginManager.PROCESS_AUTO));
    }
}